var pw = document.getElementById("pw");
var pw2 = document.getElementById("pw2");
var messages = document.getElementById("messages");
var button = document.getElementById("button");

pw2.addEventListener("input", function () {
    if (pw.value == pw2.value) {
        messages.innerHTML = "";
        button.style.display = "block";
    } else {
        button.style.display = "none";
        messages.innerHTML = "Açarsözler gabat gelenok!";
    }
})

pw.addEventListener("input", function () {
    if (pw.value == pw2.value) {
        messages.innerHTML = "";
        button.style.display = "block";
    } else {
        button.style.display = "none";
        messages.innerHTML = "Açarsözler gabat gelenok!";
    }
})

button.addEventListener("mouseover", function () {
    if (pw.value == pw2.value) {
        messages.innerHTML = "";
        button.style.display = "block";
    } else {
        button.style.display = "none";
        messages.innerHTML = "Açarsözler gabat gelenok!";
    }
})
