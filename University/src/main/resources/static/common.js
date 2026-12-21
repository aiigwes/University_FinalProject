const $ = id => document.getElementById(id);

const esc = v => String(v ?? '').replace(/[&<>"']/g, c => ({
    '&': '&amp;',
    '<': '&lt;',
    '>': '&gt;',
    '"': '&quot;',
    "'": '&#39;'
}[c]));

async function request(url, method = 'GET', body) {
    const response = await fetch('/api/' + url, {
        method,
        headers: {
            'Content-Type': 'application/json'
        },
        ...(body === undefined ? {} : {
            body: JSON.stringify(body)
        })
    });

    if (!response.ok) {
        const e = await response.json().catch(() => ({}));

        throw Error(
            e.error || 'Request failed: ' + response.status
        );
    }

    const text = await response.text();

    return text ? JSON.parse(text) : null;
}

function notify(e) {
    $('message').textContent = e.message || e;
}

function logout() {
    sessionStorage.removeItem('userId');

    location.href = '/index.html';
}

async function current(role) {
    const id = sessionStorage.getItem('userId');

    if (!id) {
        logout();
        throw Error('Choose an account');
    }

    const user = await request('users/' + id);

    if (user.role !== role) {
        logout();
        throw Error('Choose the correct role');
    }

    $('name').textContent = user.fullName;

    return user;
}

async function action(fn) {
    try {
        await fn();

        notify('Saved successfully');
    } catch (e) {
        notify(e);
    }
}