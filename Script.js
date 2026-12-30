// MY SKINCARE DIARY

console.log("My Skincare Diary berhasil dijalankan!");

const today = new Date();

const options = {
    weekday: "long",
    day: "numeric",
    month: "long",
    year: "numeric"
};

const todayDate = today.toLocaleDateString(
    "id-ID",
    options
);

console.log("Hari ini: " + todayDate);
