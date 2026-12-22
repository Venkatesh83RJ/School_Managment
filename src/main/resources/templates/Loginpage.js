document.addEventListener("DOMContentLoaded", function () {

    const loginButton = document.getElementById("loginBtn");

    loginButton.addEventListener("click", async function (event) {

        event.preventDefault();

        const email = document.querySelector('input[type="email"]').value.trim();
        const password = document.querySelector('input[type="password"]').value.trim();

        if (email === "") {
            alert("Please enter Email");
            return;
        }

        if (password === "") {
            alert("Please enter Password");
            return;
        }

        try {

            const response = await fetch("http://localhost:9090/api/auth/login", {

                method: "POST",

                headers: {
                    "Content-Type": "application/json"
                },

                body: JSON.stringify({
                    email: email,
                    password: password
                })

            });

            const data = await response.json();

            if (response.ok) {

                alert("Login Successful");

                console.log(data);

            } else {

                alert(data.message || "Login Failed");

            }

        } catch (error) {

            console.error(error);

            alert("Unable to connect to Spring Boot.");

        }

    });

});



const passwordField = document.getElementById("password");
const togglePassword = document.getElementById("togglePassword");

togglePassword.addEventListener("click", function () {

    if (passwordField.type === "password") {

        passwordField.type = "text";

        togglePassword.classList.remove("fa-eye");
        togglePassword.classList.add("fa-eye-slash");

    } else {

        passwordField.type = "password";

        togglePassword.classList.remove("fa-eye-slash");
        togglePassword.classList.add("fa-eye");

    }

});


document.getElementById("registerBtn").addEventListener("click", function () {

    window.location.href = "Adminuser.html";

});