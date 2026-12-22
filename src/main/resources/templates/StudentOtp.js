document.addEventListener("DOMContentLoaded", function () {

    const params = new URLSearchParams(window.location.search);

    const verificationToken = params.get("token");

    if (!verificationToken) {

        alert("Verification Token Missing");

        window.location.href = "StudentLoginForget.html";

        return;

    }

    const inputs = document.querySelectorAll(".otp-input");

    const verifyBtn = document.getElementById("verifyBtn");

    inputs[0].focus();

    inputs.forEach((input,index)=>{

        input.addEventListener("input",function(){

            if(this.value.length===1 && index<5){

                inputs[index+1].focus();

            }

        });

        input.addEventListener("keydown",function(e){

            if(e.key==="Backspace" && this.value==="" && index>0){

                inputs[index-1].focus();

            }

        });

    });

    verifyBtn.addEventListener("click", async function(){

        let otp="";

        inputs.forEach(input=>{

            otp += input.value;

        });

        if(otp.length!==6){

            alert("Please Enter 6 Digit OTP");

            return;

        }

        const request = {

            verificationToken: verificationToken,

            otp: otp

        };

        console.log(request);

        try{

            const response = await fetch(
                "http://localhost:9090/api/v1/students/verify-otp",
                {

                    method:"POST",

                    headers:{
                        "Content-Type":"application/json"
                    },

                    body: JSON.stringify(request)

                });

            const result = await response.json();

            if(response.ok){

                alert("OTP Verified Successfully");

                const resetToken = result.data && result.data.resetToken;

                if(!resetToken){

                    alert("Reset Token Missing");

                    return;

                }

                window.location.href =
                    "StudentPasswordReset.html?token=" + encodeURIComponent(resetToken);

            }else{

                alert(result.message);

            }

        }catch(error){

            console.error(error);

            alert("Unable to connect to Spring Boot");

        }

    });

});
