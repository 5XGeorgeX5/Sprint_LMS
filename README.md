# Student-Course Management Backend

This project is using H2 database and saves data in `./data/myDB` file.

## API Endpoints

### Student Controller - `/api/students`

| Method | Endpoint              | Description                        | Request Body          | Response                |
|--------|-----------------------|----------------------------------|-----------------------|-------------------------|
| POST   | `/api/students`        | Create a new student              | StudentDto JSON       | Created Student object  |
| GET    | `/api/students`        | Get all students                 | None                  | List of Student objects |
| GET    | `/api/students/{id}`   | Get a student by ID              | None                  | Student object          |
| PUT    | `/api/students/{id}`   | Update a student by ID           | StudentDto JSON       | Updated Student object  |
| PATCH  | `/api/students/{id}/add-course` | Add a course to a student | Integer (courseId) JSON | Success message         |
| DELETE | `/api/students/{id}`   | Delete a student by ID           | None                  | HTTP 204 No Content     |

---

### Course Controller - `/api/courses`

| Method | Endpoint             | Description                  | Request Body         | Response             |
|--------|----------------------|------------------------------|----------------------|----------------------|
| POST   | `/api/courses`        | Create a new course           | CourseDto JSON       | Created Course object |
| GET    | `/api/courses`        | Get all courses               | None                 | List of Course objects |
| GET    | `/api/courses/{id}`   | Get a course by ID            | None                 | Course object        |
| PUT    | `/api/courses/{id}`   | Update a course by ID         | CourseDto JSON       | Updated Course object |
| DELETE | `/api/courses/{id}`   | Delete a course by ID         | None                 | HTTP 204 No Content  |

---

### Category Controller - `/api/categories`

| Method | Endpoint             | Description                   | Request Body         | Response              |
|--------|----------------------|-------------------------------|----------------------|-----------------------|
| POST   | `/api/categories`     | Create a new category          | CategoryDto JSON     | Created Category object |
| GET    | `/api/categories`     | Get all categories             | None                 | List of Category objects |
| GET    | `/api/categories/{id}`| Get a category by ID           | None                 | Category object       |
| PUT    | `/api/categories/{id}`| Update a category by ID        | CategoryDto JSON     | Updated Category object |
| DELETE | `/api/categories/{id}`| Delete a category by ID        | None                 | HTTP 204 No Content   |


