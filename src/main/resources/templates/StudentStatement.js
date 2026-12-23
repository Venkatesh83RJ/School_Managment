document.addEventListener("DOMContentLoaded", function () {
    const form = document.getElementById("statementForm");
    const backBtn = document.getElementById("backBtn");
    const personalStorageKey = "studentRegistrationPersonalInfo";
    const academicStorageKey = "studentRegistrationAcademicInfo";
    const statementStorageKey = "studentRegistrationStatementInfo";

    function readStorage(key) {
        const value = sessionStorage.getItem(key);

        if (!value) {
            return {};
        }

        return JSON.parse(value);
    }

    function formatGrade(grade) {
        if (!grade) {
            return "-";
        }

        if (grade === "KG") {
            return "KG";
        }

        return grade.replace("GRADE_", "Grade ");
    }

    function getStatementInfo() {
        return {
            reason: document.getElementById("reason").value.trim(),
            termsAccepted: document.getElementById("termsAccepted").checked
        };
    }

    function saveStatementInfo() {
        sessionStorage.setItem(
            statementStorageKey,
            JSON.stringify(getStatementInfo())
        );
    }

    function restoreStatementInfo() {
        const statementInfo = readStorage(statementStorageKey);

        document.getElementById("reason").value = statementInfo.reason || "";
        document.getElementById("termsAccepted").checked = Boolean(statementInfo.termsAccepted);
    }

    function clearRegistrationDraft() {
        sessionStorage.removeItem(personalStorageKey);
        sessionStorage.removeItem(academicStorageKey);
        sessionStorage.removeItem(statementStorageKey);
    }

    function saveSubmittedApplication() {
        const personalInfo = readStorage(personalStorageKey);
        const academicInfo = readStorage(academicStorageKey);
        const statementInfo = getStatementInfo();

        sessionStorage.setItem(
            "lastSubmittedStudentApplication",
            JSON.stringify({
                personalInfo: personalInfo,
                academicInfo: academicInfo,
                statementInfo: statementInfo,
                submittedAt: new Date().toISOString()
            })
        );
    }

    function renderSummary() {
        const personalInfo = readStorage(personalStorageKey);
        const academicInfo = readStorage(academicStorageKey);
        const fullName = [personalInfo.firstName, personalInfo.lastName]
            .filter(Boolean)
            .join(" ");

        document.getElementById("summaryName").textContent = fullName || "-";
        document.getElementById("summaryEmail").textContent = personalInfo.email || "-";
        document.getElementById("summaryGrade").textContent = formatGrade(academicInfo.applyingForGrade);
        document.getElementById("summaryGuardian").textContent = academicInfo.guardianFullName || "-";
    }

    renderSummary();
    restoreStatementInfo();

    form.addEventListener("input", saveStatementInfo);
    form.addEventListener("change", saveStatementInfo);

    backBtn.addEventListener("click", function () {
        saveStatementInfo();
        window.location.href = "StudentAcademic.html";
    });

    form.addEventListener("submit", async function (event) {

        event.preventDefault();

        if (!form.checkValidity()) {

            form.reportValidity();

            return;

        }

        saveStatementInfo();

        const personalInfo = readStorage(personalStorageKey);

        const academicInfo = readStorage(academicStorageKey);

        const statementInfo = getStatementInfo();

        const request = {

            firstName: personalInfo.firstName,
            lastName: personalInfo.lastName,
            email: personalInfo.email,
            phone: personalInfo.phone,
            address: personalInfo.address,
            gender: personalInfo.gender,
            dateOfBirth: personalInfo.dateOfBirth,

            academicDetails: {

                applyingForGrade: academicInfo.applyingForGrade,

                gpa: parseFloat(academicInfo.gpa),

                previousSchool: academicInfo.previousSchool,

                guardianFullName: academicInfo.guardianFullName,

                guardianPhone: academicInfo.guardianPhone,

                guardianEmail: academicInfo.guardianEmail,

                medicalNotes: academicInfo.medicalNotes
            },

            reason: statementInfo.reason,

            termsAccepted: statementInfo.termsAccepted
        };

        try {

            const registrationUrl = window.location.origin === "http://localhost:63342"
                ? "http://localhost:9090/api/auth/stureg"
                : "/api/auth/stureg";
            const response = await fetch(registrationUrl, {

                method: "POST",

                headers: {

                    "Content-Type": "application/json"

                },

                body: JSON.stringify(request)

            });

            const result = await response.json().catch(() => null);

            if (response.status === 201) {

                alert("Application Submitted Successfully");

                console.log(result);

                clearRegistrationDraft();

                window.location.href = "Main.html";

            } else {

                alert(result?.message || `Application submission failed (HTTP ${response.status}).`);

            }

        } catch (error) {

            console.error(error);

            alert("Unable to connect to Spring Boot");

        }

    });
});
