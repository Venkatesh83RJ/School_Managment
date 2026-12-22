document.addEventListener("DOMContentLoaded", function () {

    const cards = document.querySelectorAll(".student-card");
    const studentId = document.getElementById("studentId");
    const password = document.getElementById("password");
    const loginBtn = document.getElementById("loginBtn");
    const togglePassword = document.getElementById("togglePassword");

    // Student Selection

    cards.forEach(card => {

        card.addEventListener("click", function () {

            cards.forEach(c => c.classList.remove("active"));

            this.classList.add("active");

            studentId.value = this.dataset.id;

        });

    });

    // Show / Hide Password

    togglePassword.addEventListener("click", function () {

        if (password.type === "password") {

            password.type = "text";

            this.classList.remove("fa-eye");

            this.classList.add("fa-eye-slash");

        } else {

            password.type = "password";

            this.classList.remove("fa-eye-slash");

            this.classList.add("fa-eye");

        }

    });

    // Login

    loginBtn.addEventListener("click", async function (e) {

        e.preventDefault();

        if(studentId.value.trim()===""){

            alert("Please enter Student ID");

            return;

        }

        if(password.value.trim()===""){

            alert("Please enter Password");

            return;

        }

        const request={

            studentid:studentId.value.trim(),

            password:password.value.trim()

        };

        console.log(request);

        try{
            console.log(request);

            const response=await fetch("http://localhost:9090/api/auth/student/login",{

                method:"POST",

                headers:{
                    "Content-Type":"application/json"
                },

                body:JSON.stringify(request)

            });

            const result=await response.json();

            if(response.ok){

                alert("Student Login Successful");

                console.log(result);

                // Redirect after login
                // window.location.href="StudentDashboard.html";

            }else{

                alert(result.message || "Login Failed");

            }

        }catch(error){

            console.error(error);

            alert("Unable to connect to Spring Boot");

        }

    });

});



document.getElementById("registerBtn").addEventListener("click", function () {

    window.location.href = "StudentAdd.html?new=1";

});
