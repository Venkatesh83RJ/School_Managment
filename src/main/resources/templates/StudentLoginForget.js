document.addEventListener("DOMContentLoaded", function () {

    const sendOtpBtn = document.getElementById("sendOtpBtn");

    sendOtpBtn.addEventListener("click", async function (event) {

        event.preventDefault();

        const phone = document.getElementById("phone").value.trim();

        if (phone === "") {

            alert("Please enter Phone Number");

            return;

        }

        try {

            const response = await fetch("http://localhost:9090/api/v1/students/send-otp", {

                method: "POST",

                headers: {
                    "Content-Type": "application/json"
                },

                body: JSON.stringify({
                    phone: phone
                })

            });

            const result = await response.json();

            if (response.ok) {

                alert("OTP sent successfully.");

                console.log(result);

                window.location.href =
                    "StudentOtp.html?token=" + encodeURIComponent(result.data.verificationToken);

            } else {

                alert(result.message || "Failed to send OTP.");

            }

        } catch (error) {

            console.error(error);

            alert("Unable to connect to Spring Boot.");

        }

    });

});