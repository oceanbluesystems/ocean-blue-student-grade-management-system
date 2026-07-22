const API_URL = "/api/students";


let editingStudentId = null;



// ==========================================
// PAGE LOAD
// ==========================================

document.addEventListener(
    "DOMContentLoaded",
    () => {


        loadStudents();



        document
            .getElementById("studentForm")
            .addEventListener(
                "submit",
                saveStudent
            );



        document
            .getElementById("cancelButton")
            .addEventListener(
                "click",
                cancelEdit
            );


    }
);







// ==========================================
// GET ALL STUDENTS
// ==========================================

function loadStudents() {


    fetch(API_URL)


        .then(response => {


            if(!response.ok){

                throw new Error(
                    "Unable to load students"
                );

            }


            return response.json();


        })


        .then(students => {


            console.log(
                "Students Loaded:",
                students
            );


            displayStudents(students);



        })


        .catch(error => {


            console.error(
                "Loading Error:",
                error
            );


        });


}









// ==========================================
// DISPLAY STUDENTS TABLE
// ==========================================

function displayStudents(students){



    const tableBody =
        document.getElementById(
            "studentTableBody"
        );



    tableBody.innerHTML = "";





    students.forEach(student => {



        const row =
            document.createElement("tr");





        row.innerHTML = `


            <td>
                ${student.studentId}
            </td>


            <td>
                ${student.studentName}
            </td>


            <td>
                ${student.average}
            </td>


            <td>
                ${student.letterGrade}
            </td>


            <td class="status-pass">
                ${student.status}
            </td>


            <td class="actions">


                <button
                    class="edit-btn"
                    onclick="editStudent(${student.studentId})">

                    ✏️ Edit

                </button>



                <button
                    class="delete-btn"
                    onclick="deleteStudent(${student.studentId})">

                    🗑 Delete

                </button>



            </td>


        `;



        tableBody.appendChild(row);



    });



}









// ==========================================
// CREATE OR UPDATE STUDENT
// ==========================================

function saveStudent(event){


    event.preventDefault();




    const student = {


        firstName:
            document.getElementById("firstName").value,


        lastName:
            document.getElementById("lastName").value,


        average:
            Number(
                document.getElementById("average").value
            ),


        letterGrade:
            document.getElementById("letterGrade").value,


        status:
            document.getElementById("status").value


    };





    let requestURL = API_URL;

    let methodType = "POST";





    // UPDATE MODE

    if(editingStudentId !== null){


        requestURL =
            `${API_URL}/${editingStudentId}`;


        methodType = "PUT";


    }







    fetch(requestURL, {


        method: methodType,


        headers:{


            "Content-Type":
                "application/json"


        },


        body:
            JSON.stringify(student)



    })



    .then(response => {


        if(!response.ok){


            throw new Error(
                "Unable to save student"
            );


        }


        return response.json();


    })



    .then(result => {


        console.log(
            "Saved:",
            result
        );



        resetForm();



        loadStudents();



    })



    .catch(error => {


        console.error(
            "Save Error:",
            error
        );


    });



}









// ==========================================
// EDIT STUDENT
// ==========================================

function editStudent(id){



    fetch(`${API_URL}/${id}`)



    .then(response => response.json())



    .then(student => {



        editingStudentId =
            student.studentId;





        let nameParts =
            student.studentName.split(" ");





        document
            .getElementById("firstName")
            .value =
            nameParts[0];




        document
            .getElementById("lastName")
            .value =
            nameParts.slice(1).join(" ");





        document
            .getElementById("average")
            .value =
            student.average;





        document
            .getElementById("letterGrade")
            .value =
            student.letterGrade;





        document
            .getElementById("status")
            .value =
            student.status;





        document
            .getElementById("saveButton")
            .innerHTML =
            "✏️ Update Student";





        document
            .getElementById("cancelButton")
            .style.display =
            "block";





    })



    .catch(error => {


        console.error(
            "Edit Error:",
            error
        );


    });



}









// ==========================================
// DELETE STUDENT
// ==========================================

function deleteStudent(id){



    const confirmDelete =
        confirm(
            "Are you sure you want to delete student ID "
            + id
            + "?"
        );




    if(!confirmDelete){

        return;

    }






    fetch(`${API_URL}/${id}`,{


        method:"DELETE"


    })



    .then(response => {



        if(!response.ok){


            throw new Error(
                "Delete failed"
            );


        }


        loadStudents();



    })



    .catch(error => {


        console.error(
            "Delete Error:",
            error
        );


    });



}









// ==========================================
// CANCEL EDIT
// ==========================================

function cancelEdit(){


    resetForm();


}









// ==========================================
// RESET FORM
// ==========================================

function resetForm(){



    document
        .getElementById("studentForm")
        .reset();





    editingStudentId = null;





    document
        .getElementById("saveButton")
        .innerHTML =
        "💾 Save Student";





    document
        .getElementById("cancelButton")
        .style.display =
        "none";



}