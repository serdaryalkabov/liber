function showCats() {
    cats = document.getElementById("catalogue");
    cats.classList.toggle("visibleCats");
    document.getElementById("menu-arrow").classList.toggle("rotate180");
}

function showMbMenu() {
    menu = document.getElementById("mb-menu");
    menu.classList.toggle("shownMbMenu");
}

//function showLogWin() {
//    logWin = document.getElementById("login-window");
//    dark = document.getElementById("dark");
//    logWin.style.display = "block";
//    dark.style.display = "block";
//}
//
//function hideLogWin() {
//    logWin = document.getElementById("login-window");
//    dark = document.getElementById("dark");
//    logWin.style.display = "none";
//    dark.style.display = "none";
//}

function showDwWin() {
    dwWin = document.getElementById("download-window");
    dark = document.getElementById("dark");
    dwWin.style.display = "block";
    dark.style.display = "block";
}

function hideDwWin() {
    dwWin = document.getElementById("download-window");
    dark = document.getElementById("dark");
    dwWin.style.display = "none";
    dark.style.display = "none";
}

function showDltWin() {
    dltWin = document.getElementById("del-acc");
    dark = document.getElementById("dark");
    dltWin.style.display = "block";
    dark.style.display = "block";
}

function hideDltWin() {
    dltWin = document.getElementById("del-acc");
    dark = document.getElementById("dark");
    dltWin.style.display = "none";
    dark.style.display = "none";
}

function showLangs() {
    lngs = document.getElementById("langs");
    lngs.classList.toggle("visibleLangs");
    document.getElementById("menu-arrow2").classList.toggle("rotate180");
}




// let slideIndex = 1;
// showSlides(slideIndex);

// // Next/previous controls
// function plusSlides(n) {
//   showSlides(slideIndex += n);
// }

// // Thumbnail image controls
// function currentSlide(n) {
//   showSlides(slideIndex = n);
// }

// function showSlides(n) {
//   let i;
//   let slides = document.getElementsByClassName("mySlides");
//   let dots = document.getElementsByClassName("dot");
//   if (n > slides.length) {slideIndex = 1}
//   if (n < 1) {slideIndex = slides.length}
//   for (i = 0; i < slides.length; i++) {
//     slides[i].style.display = "none";
//   }
//   for (i = 0; i < dots.length; i++) {
//     dots[i].className = dots[i].className.replace(" active", "");
//   }
//   slides[slideIndex-1].style.display = "block";
//   dots[slideIndex-1].className += " active";
// }