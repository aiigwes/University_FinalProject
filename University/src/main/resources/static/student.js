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

    enrollments = enrollments.filter(
        e => e.userId === user.userId
    );

    render();
}

function render() {
    const q = $('search').value.toLowerCase();
    $('stats').textContent = `
        Courses: ${courses.length} |
        Enrolled: ${enrollments.length} |
        Credits: ${
            courses
                .filter(c => enrollments.some(
                    e => e.courseId === c.courseId
                ))
                .reduce((a, c) => a + c.credits, 0)
        }
    `;

    $('courses').innerHTML = courses
        .filter(c =>
            (c.courseName + ' ' + c.courseCode)
                .toLowerCase()
                .includes(q)
        )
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
                    ${esc(
                        users.find(
                            u => u.userId === c.teacherId
                        )?.fullName
                    )}
                    · ${c.credits} credits
                </p>

                <button
                    onclick="enroll(${c.courseId})"
                    ${
                        enrollments.some(
                            e => e.courseId === c.courseId
                        ) ? 'disabled' : ''
                    }
                >
                    ${
                        enrollments.some(
                            e => e.courseId === c.courseId
                        ) ? 'Enrolled' : 'Enroll now'
                    }
                </button>

            </article>
        `)
        .join('') || 'No courses';

    $('mine').innerHTML = enrollments
        .map(e => `
            <article>

                <h3>
                    ${esc(
                        courses.find(
                            c => c.courseId === e.courseId
                        )?.courseName
                    )}
                </h3>

                <p>
                    ${esc(e.enrollmentDate)}
                </p>

                <button
                    class="danger"
                    onclick="cancel(${e.enrollmentId})"
                >
                    Cancel enrollment
                </button>

            </article>
        `)
        .join('') || 'No enrollments';
}
function enroll(id) {
    action(async () => {
        await request('enrollments', 'POST', {
            userId: user.userId,
            courseId: id
        });

        await load();
    });
}

function cancel(id) {
    if (confirm('Cancel enrollment?')) {
        action(async () => {
            await request(
                'enrollments/' + id,
                'DELETE'
            );

            await load();
        });
    }
}

$('search').oninput = render;

current('STUDENT')
    .then(u => {
        user = u;

        return load();
    })
    .catch(notify);