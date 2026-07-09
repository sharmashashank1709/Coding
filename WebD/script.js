function GetWeather() {
    const location = document.getElementById("locationInput").value.trim();
    const errorMsg = document.getElementById("errorMsg");
    const resultBox = document.getElementById("weatherResult");

    errorMsg.textContent = "";
    resultBox.classList.add("hidden");

    if (location === "") {
        errorMsg.textContent = "Please enter a city name.";
        return;
    }

    // Replace 'YOUR_API_KEY_HERE' with your actual API key
    const apiKey = "dd783478d78160138eef73c33820718e";
    const apiURL = `https://api.weatherapi.com/v1/current.json?key=${apiKey}&q=${location}`;

    fetch(apiURL)
        .then(response => response.json())
        .then(data => {
            console.log(data); // DEBUG

            if (data.error) {
                errorMsg.textContent = data.error.message;
                return;
            }

            document.getElementById("cityName").textContent =
                `${data.location.name}, ${data.location.country}`;

            document.getElementById("temperature").textContent =
                `Temperature: ${data.current.temp_c}°C`;

            document.getElementById("condition").textContent =
                data.current.condition.text;

            document.getElementById("weatherIcon").src =
                "https:" + data.current.condition.icon;

            resultBox.classList.remove("hidden");
        })
        .catch(err => {
            errorMsg.textContent = "Network or API error.";
            console.error(err);
        });
}