let user;

let courses = [];
let enrollments = [];
let users = [];

async function load() {
    [courses, enrollments, users] = await Promise.all([
        request('courses'),
        request('enrollments'),
        request('users')
    ]);

    courses = courses.filter(
        c => c.teacherId === user.userId
    );

    enrollments = enrollments.filter(
        e => courses.some(
            c => c.courseId === e.courseId
        )
    );

    $('stats').textContent = `
        My courses: ${courses.length} |
        Enrollments: ${enrollments.length}
    `;

    // Render courses

    $('courses').innerHTML = courses
        .map(c => `
            <article>

                <small>
                    ${esc(c.courseCode)}
                </small>

                <h3>
                    ${esc(c.courseName)}
                </h3>

                <p>
                    ${esc(c.description)}
                </p>

                <p>
                    ${c.credits} credits
                </p>

                <button onclick="edit(${c.courseId})">
                    Edit
                </button>

                <button
                    class="danger"
                    onclick="removeCourse(${c.courseId})"
                >
                    Delete
                </button>

            </article>
        `)
        .join('') || 'No courses';


    $('mine').innerHTML = enrollments
        .map(e => `
            <article>

                <h3>
                    ${esc(
                        users.find(
                            u => u.userId === e.userId
                        )?.fullName
                    )}
                </h3>

                <p>
                    ${esc(
                        courses.find(
                            c => c.courseId === e.courseId
                        )?.courseName
                    )}
                </p>

                <button
                    class="danger"
                    onclick="removeEnrollment(
                        ${e.enrollmentId}
                    )"
                >
                    Remove enrollment
                </button>

            </article>
        `)
        .join('') || 'No enrollments';
}

function clearForm() {
    $('courseForm').reset();

    $('courseId').value = '';
}

$('reset').onclick = clearForm;

// Edit course

function edit(id) {
    const c = courses.find(
        c => c.courseId === id
    );

    $('courseId').value = id;

    $('code').value = c.courseCode;

    $('courseName').value = c.courseName;

    $('description').value = c.description ?? '';

    $('credits').value = c.credits;

    $('courseForm').scrollIntoView();
}

$('courseForm').onsubmit = e => {
    e.preventDefault();

    action(async () => {
        const id = $('courseId').value;

        await request(
            'courses' + (id ? '/' + id : ''),
            id ? 'PUT' : 'POST',
            {
                courseCode: $('code').value,

                courseName: $('courseName').value,

                description: $('description').value,

                credits: Number($('credits').value),

                teacherId: user.userId
            }
        );

        clearForm();

        await load();
    });
};

function removeCourse(id) {
    if (confirm('Delete course and all its enrollments?')) {
        action(async () => {
            await request(
                'courses/' + id,
                'DELETE'
            );

            await load();
        });
    }
}
function removeEnrollment(id) {
    if (confirm('Remove enrollment?')) {
        action(async () => {
            await request(
                'enrollments/' + id,
                'DELETE'
            );

            await load();
        });
    }
}
current('TEACHER')
    .then(u => {
        user = u;

        return load();
    })
    .catch(notify);