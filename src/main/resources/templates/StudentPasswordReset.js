document.addEventListener("DOMContentLoaded", function () {

    const params = new URLSearchParams(window.location.search);
    const resetToken = params.get("token");

    if(!resetToken){

        alert("Reset Token Missing");

        window.location.href = "StudentLoginForget.html";

        return;

    }

    const password = document.getElementById("password");
    const confirmPassword = document.getElementById("confirmPassword");

    const togglePassword = document.getElementById("togglePassword");
    const toggleConfirmPassword = document.getElementById("toggleConfirmPassword");

    // Password Eye

    togglePassword.addEventListener("click", function () {

        if(password.type==="password"){

            password.type="text";

            this.classList.replace("fa-eye","fa-eye-slash");

        }else{

            password.type="password";

            this.classList.replace("fa-eye-slash","fa-eye");

        }

    });

    // Confirm Password Eye

    toggleConfirmPassword.addEventListener("click", function () {

        if(confirmPassword.type==="password"){

            confirmPassword.type="text";

            this.classList.replace("fa-eye","fa-eye-slash");

        }else{

            confirmPassword.type="password";

            this.classList.replace("fa-eye-slash","fa-eye");

        }

    });

    // Reset Password

    document.getElementById("resetBtn").addEventListener("click", async function () {

        const newPassword = password.value.trim();
        const confirm = confirmPassword.value.trim();

        if(newPassword===""){

            alert("Please Enter Password");

            return;

        }

        if(confirm===""){

            alert("Please Enter Confirm Password");

            return;

        }

        if(newPassword!==confirm){

            alert("Passwords do not match");

            return;

        }

        const request={

            token:resetToken,

            newPassword:newPassword,

            confirmNewPassword:confirm

        };

        console.log(request);

        try{

            const response = await fetch("http://localhost:9090/api/v1/students/reset-password",{

                method:"POST",

                headers:{
                    "Content-Type":"application/json"
                },

                body:JSON.stringify(request)

            });

            const result=await response.json();

            if(response.ok){

                alert("Password Updated Successfully");

                window.location.href="StudentLogin.html";

            }else{

                alert(result.message || "Failed to reset password");

            }

        }catch(error){

            console.error(error);

            alert("Unable to connect to Spring Boot");

        }

    });

});
