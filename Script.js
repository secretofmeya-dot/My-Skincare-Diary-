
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
