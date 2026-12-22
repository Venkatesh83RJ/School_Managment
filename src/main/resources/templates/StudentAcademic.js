document.addEventListener("DOMContentLoaded", function () {
    const form = document.getElementById("academicForm");
    const backBtn = document.getElementById("backBtn");
    const storageKey = "studentRegistrationAcademicInfo";

    function getAcademicInfo() {
        return {
            applyingForGrade: document.getElementById("applyingForGrade").value,
            gpa: document.getElementById("gpa").value,
            previousSchool: document.getElementById("previousSchool").value.trim(),
            guardianFullName: document.getElementById("guardianFullName").value.trim(),
            guardianPhone: document.getElementById("guardianPhone").value.trim(),
            guardianEmail: document.getElementById("guardianEmail").value.trim(),
            medicalNotes: document.getElementById("medicalNotes").value.trim()
        };
    }

    function saveAcademicInfo() {
        sessionStorage.setItem(storageKey, JSON.stringify(getAcademicInfo()));
    }

    function restoreAcademicInfo() {
        const savedInfo = sessionStorage.getItem(storageKey);

        if (!savedInfo) {
            return;
        }

        const academicInfo = JSON.parse(savedInfo);

        document.getElementById("applyingForGrade").value = academicInfo.applyingForGrade || "";
        document.getElementById("gpa").value = academicInfo.gpa || "";
        document.getElementById("previousSchool").value = academicInfo.previousSchool || "";
        document.getElementById("guardianFullName").value = academicInfo.guardianFullName || "";
        document.getElementById("guardianPhone").value = academicInfo.guardianPhone || "";
        document.getElementById("guardianEmail").value = academicInfo.guardianEmail || "";
        document.getElementById("medicalNotes").value = academicInfo.medicalNotes || "";
    }

    restoreAcademicInfo();

    form.addEventListener("input", saveAcademicInfo);
    form.addEventListener("change", saveAcademicInfo);

    backBtn.addEventListener("click", function () {
        saveAcademicInfo();
        window.location.href = "StudentAdd.html";
    });

    form.addEventListener("submit", function (event) {
        event.preventDefault();

        if (!form.checkValidity()) {
            form.reportValidity();
            return;
        }

        saveAcademicInfo();

        window.location.href = "StudentStatement.html";
    });
});
