// [13주차] 단계 0 : 동시 신청 실험 — 요청을 모두 만들어 둔 뒤 Promise.all 로 "같은 순간" 출발시킨다
// 회원마다 Basic 인증 헤더를 따로 붙인다 (credentials: 'omit' : 지금 로그인한 세션 쿠키는 보내지 않는다)
(() => {
    const $ = (s) => document.querySelector(s);
    const el = (tag, text, cls) => { const e = document.createElement(tag); e.textContent = text; if (cls) e.className = cls; return e; };

    $('#rushForm').onsubmit = async (ev) => {
        ev.preventDefault();
        const f = new FormData(ev.target);
        const ids = String(f.get('postIds')).split(',').map(s => s.trim()).filter(Boolean);
        const count = Math.min(30, Math.max(1, Number(f.get('count')) || 1));
        const many = f.get('who') === 'many';
        const reverse = f.get('reverse') === 'on';
        const button = ev.target.querySelector('button');
        button.disabled = true;
        $('#rows').replaceChildren();

        let arrived = 0;
        const t0 = performance.now();
        const jobs = Array.from({ length: count }, (_, i) => {
            const user = many ? 'user' + String(i + 1).padStart(2, '0') : 'user01';
            const order = reverse && i % 2 === 1 ? [...ids].reverse() : ids; // 짝수 번째(2, 4, …)는 거꾸로
            return { user, postIds: order.join(',') };
        });

        await Promise.all(jobs.map(async (job) => {
            let status, body;
            try {
                const res = await fetch('/api/enrollments?postIds=' + encodeURIComponent(job.postIds), {
                    method: 'POST',
                    credentials: 'omit',
                    headers: { Authorization: 'Basic ' + btoa(job.user + ':1234') }
                });
                status = res.status;
                const text = await res.text();
                try { const j = JSON.parse(text); body = j.message || j.error || text; } catch { body = text.slice(0, 80); }
            } catch (e) { status = 0; body = '연결 실패'; }
            const ms = Math.round(performance.now() - t0);
            arrived++;
            const tr = document.createElement('tr');
            tr.className = 's' + String(status)[0];
            tr.append(el('td', arrived), el('td', job.user), el('td', job.postIds), el('td', status, 'st'), el('td', body), el('td', ms));
            $('#rows').append(tr); // 도착한 순서대로 한 줄씩
        }));

        const rows = [...$('#rows').children];
        const n = (code) => rows.filter(r => r.className === 's' + code).length;
        $('#ok').textContent = n(2);
        $('#conflict').textContent = n(4);
        $('#err').textContent = n(5) + n(0);
        $('#ms').textContent = Math.round(performance.now() - t0);
        $('#sum').hidden = false;
        button.disabled = false;
    };
})();
