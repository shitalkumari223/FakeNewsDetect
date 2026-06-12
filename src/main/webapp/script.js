// Form Validation
function validateForm() {

    let news =
    document.getElementById("news").value;

    // Empty Check
    if(news.trim() == "") {

        alert("Please Enter News");

        return false;
    }

    // Loading Message
    document.getElementById("result")
    .innerHTML =
    "Analyzing News...";

    return true;
}

// Character Counter
function countChars() {

    let news =
    document.getElementById("news").value;

    let count =
    news.length;

    document.getElementById("count")
    .innerHTML =
    "Characters : " + count;
}

// Clear Text
function clearText() {

    document.getElementById("news").value = "";

    document.getElementById("count")
    .innerHTML =
    "Characters : 0";

    document.getElementById("result")
    .innerHTML = "";
}/**
 * 
 */