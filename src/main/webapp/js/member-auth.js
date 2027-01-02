
var authContainer = document.getElementById("authContainer");

// Keep signup form open when registration fails
if (authContainer.getAttribute("data-signup-failed") === "true") {
    authContainer.classList.add("right-panel-active");
}

document.getElementById("showSignup").addEventListener("click", function() {
    authContainer.classList.add("right-panel-active");
});

document.getElementById("showLogin").addEventListener("click", function() {
    authContainer.classList.remove("right-panel-active");
});

document.getElementById("mobileSignup").addEventListener("click", function(event) {
    event.preventDefault();
    authContainer.classList.add("right-panel-active");
});

document.getElementById("mobileLogin").addEventListener("click", function(event) {
    event.preventDefault();
    authContainer.classList.remove("right-panel-active");
});


