
// MY SKINCARE DIARY

// Mengambil tanggal hari ini
const today = new Date();

// Mengatur format tanggal Indonesia
const dateOptions = {
    weekday: "long",
    day: "numeric",
    month: "long",
    year: "numeric"
};

// Menampilkan tanggal pada Dashboard
const dateElement = document.getElementById("today-date");

if (dateElement) {
    dateElement.textContent =
        today.toLocaleDateString("id-ID", dateOptions);
}

// Progress awal
const progressElement = document.getElementById("progress");

if (progressElement) {
    progressElement.textContent = "0%";
}

console.log("My Skincare Diary berhasil dijalankan!");

// Membuka Morning Skincare Routine
function openRoutine(type) {
    if (type === "morning") {
        const routine = document.getElementById("morning-routine");

        if (routine) {
            routine.style.display = "block";
            routine.scrollIntoView({
                behavior: "smooth"
            });
        }
    }
}

// Menghitung progress skincare pagi
const morningTasks = document.querySelectorAll(".morning-task");

function updateMorningProgress() {
    const total = morningTasks.length;

    const completed = document.querySelectorAll(
        ".morning-task:checked"
    ).length;

    const progress = total === 0
        ? 0
        : Math.round((completed / total) * 100);

    const progressElement = document.getElementById("progress");

    if (progressElement) {
        progressElement.textContent = progress + "%";
    }
}

morningTasks.forEach(task => {
    task.addEventListener("change", updateMorningProgress);
});

updateMorningProgress();
