document.getElementById("sendBtn").addEventListener("click", async function (event) {

    event.preventDefault();

    const email = document.getElementById("email").value.trim();

    if(email === ""){

        alert("Please enter your email.");

        return;

    }

    try{

        const response = await fetch("http://localhost:9090/api/auth/forgot-password",{

            method:"POST",

            headers:{
                "Content-Type":"application/json"
            },

            body:JSON.stringify({
                email:email
            })

        });

        const data = await response.json();

        if(response.ok){

            alert("Password reset link sent successfully.");

        }else{

            alert(data.message);

        }

    }catch(error){

        console.error(error);

        alert("Unable to connect to Spring Boot.");

    }

});