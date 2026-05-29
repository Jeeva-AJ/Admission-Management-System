function showDepartments(){
    fetch("http://localhost:8080/departments") //API End point
    .then((response) => response.json())
    .then((Departments) => {
        const dataTable = document.getElementById("coursetable")

        Departments.forEach(dept => {
            var row = `<tr>
            <td>${dept.courseId}</td>
            <td>${dept.branchName}</td>
            <td>${dept.degree}</td>
            <td>${dept.totalSeats}</td>
            </tr>`

            dataTable.innerHTML+=row;
        });
    });
}

function showRegisteredStudents(){
    fetch("http://localhost:8080/departments/registered") //API End point
    .then((response) => response.json()) //Http response into json object
    .then((students) => {
        const dataTable = document.getElementById("enrolledtable")

        students.forEach(student => {
            var row = `<tr>
            <td>${student.regNo}</td>
            <td>${student.name}</td>
            <td>${student.mobileNo}</td>
            <td>${student.mark}</td>
            <td>${student.examNo}</td>
            <td>${student.departmentName}</td>
            </tr>`

            dataTable.innerHTML+=row;
        });
    });
}