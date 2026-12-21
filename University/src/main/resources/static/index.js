let users = [];

function options() {
    $('person').innerHTML = users
        .filter(u => u.role === $('role').value)
        .map(u => `
            <option value="${u.userId}">
                ${esc(u.fullName)}
            </option>
        `)
        .join('');
}

$('role').onchange = options;

$('login').onsubmit = e => {
    e.preventDefault();

    sessionStorage.setItem(
        'userId',
        $('person').value
    );

    location.href = $('role').value === 'STUDENT'
        ? '/student.html'
        : '/teacher.html';
};

request('users')
    .then(v => {
        users = v;

        options();
    })
    .catch(notify);