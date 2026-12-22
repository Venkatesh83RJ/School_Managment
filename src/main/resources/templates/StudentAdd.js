document.addEventListener("DOMContentLoaded", function () {
    const form = document.getElementById("studentForm");
    const storageKey = "studentRegistrationPersonalInfo";
    const academicStorageKey = "studentRegistrationAcademicInfo";
    const statementStorageKey = "studentRegistrationStatementInfo";

    function clearRegistrationDraftForNewApplication() {
        const params = new URLSearchParams(window.location.search);

        if (params.get("new") !== "1") {
            return;
        }

        sessionStorage.removeItem(storageKey);
        sessionStorage.removeItem(academicStorageKey);
        sessionStorage.removeItem(statementStorageKey);
        window.history.replaceState(null, "", "StudentAdd.html");
    }

    function getPersonalInfo() {
        return {
            firstName: document.getElementById("firstName").value.trim(),
            lastName: document.getElementById("lastName").value.trim(),
            dateOfBirth: document.getElementById("dateOfBirth").value,
            gender: document.getElementById("gender").value,
            email: document.getElementById("email").value.trim(),
            phone: document.getElementById("phone").value.trim(),
            address: document.getElementById("address").value.trim()
        };
    }

    function savePersonalInfo() {
        sessionStorage.setItem(storageKey, JSON.stringify(getPersonalInfo()));
    }

    function restorePersonalInfo() {
        const savedInfo = sessionStorage.getItem(storageKey);

        if (!savedInfo) {
            return;
        }

        const personalInfo = JSON.parse(savedInfo);

        document.getElementById("firstName").value = personalInfo.firstName || "";
        document.getElementById("lastName").value = personalInfo.lastName || "";
        document.getElementById("dateOfBirth").value = personalInfo.dateOfBirth || "";
        document.getElementById("gender").value = personalInfo.gender || "";
        document.getElementById("email").value = personalInfo.email || "";
        document.getElementById("phone").value = personalInfo.phone || "";
        document.getElementById("address").value = personalInfo.address || "";
    }

    clearRegistrationDraftForNewApplication();
    restorePersonalInfo();

    form.addEventListener("input", savePersonalInfo);
    form.addEventListener("change", savePersonalInfo);

    form.addEventListener("submit", function (event) {
        event.preventDefault();

        if (!form.checkValidity()) {
            form.reportValidity();
            return;
        }

        savePersonalInfo();

        window.location.href = "StudentAcademic.html";
    });
});
