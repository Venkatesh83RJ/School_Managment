document.addEventListener("DOMContentLoaded", function () {

    const form = document.getElementById("addUserForm");
    const closeButton = document.querySelector(".close-btn");
    const cancelButton = document.querySelector(".cancel-btn");

    form.addEventListener("submit", async function (event) {

        event.preventDefault();

        const firstName = document.getElementById("firstName").value.trim();
        const lastName = document.getElementById("lastName").value.trim();
        const password = document.getElementById("password").value.trim();

        const confirmPassword = document.getElementById("confirmPassword").value.trim();
        const email = document.getElementById("email").value.trim();
        const role = document.getElementById("role").value;
        const status = document.getElementById("status").value;

        if (firstName === "") {
            alert("Please enter First Name");
            return;
        }

        if (lastName === "") {
            alert("Please enter Last Name");
            return;
        }

        if (email === "") {
            alert("Please enter Email");
            return;
        }

        if (password === "") {
            alert("Please enter Password");
            return;
        }

        if (confirmPassword === "") {
            alert("Please enter Confirm Password");
            return;
        }

        if (role === "") {
            alert("Please select Role");
            return;
        }

        if (status === "") {
            alert("Please select Status");
            return;
        }

        const request = {

            firstName: firstName,

            lastName: lastName,

            email: email,

            password: password,

            confirmPassword: confirmPassword,

            role: role,

            adminStatus: status

        };

        try {

            const response = await fetch("http://localhost:9090/api/auth/register", {
                method: "POST",
                headers: {
                    "Content-Type": "application/json"
                },
                body: JSON.stringify(request)
            });

            const result = await response.json();

            if (response.ok) {

                alert("User Added Successfully");

                console.log(result);

                form.reset();

            } else {

                alert(result.message || "Failed to add user");

            }

        } catch (error) {

            console.error(error);

            alert("Unable to connect to Spring Boot");

        }

    });

    cancelButton.addEventListener("click", function () {

        window.location.href = "Loginpage.html";

    });

    closeButton.addEventListener("click", function () {

        window.location.href = "Loginpage.html";

    });

});




// Password Eye

const passwordInput = document.getElementById("password");
const togglePassword = document.getElementById("togglePassword");

togglePassword.addEventListener("click", function () {

    if (passwordInput.type === "password") {

        passwordInput.type = "text";

        this.classList.remove("fa-eye");
        this.classList.add("fa-eye-slash");

    } else {

        passwordInput.type = "password";

        this.classList.remove("fa-eye-slash");
        this.classList.add("fa-eye");

    }

});


// Confirm Password Eye

const confirmPasswordInput = document.getElementById("confirmPassword");
const toggleConfirmPassword = document.getElementById("toggleConfirmPassword");

toggleConfirmPassword.addEventListener("click", function () {

    if (confirmPasswordInput.type === "password") {

        confirmPasswordInput.type = "text";

        this.classList.remove("fa-eye");
        this.classList.add("fa-eye-slash");

    } else {

        confirmPasswordInput.type = "password";

        this.classList.remove("fa-eye-slash");
        this.classList.add("fa-eye");

    }

});


