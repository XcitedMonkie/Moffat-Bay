// Load attractions when the page opens.
document.addEventListener("DOMContentLoaded", loadAttractions);

// Retrieve attraction information from the Java backend.
async function loadAttractions() {

    const attractionsList =
        document.getElementById("attractionsList");

    const attractionsStatus =
        document.getElementById("attractionsStatus");

    try {

        // Request information from the server.
        const response = await fetch("/api/attractions");

        // Check whether the request was successful.
        if (!response.ok) {
            throw new Error("Unable to load attractions.");
        }

        // Convert the response into JavaScript data.
        const attractions = await response.json();

        attractionsList.innerHTML = "";

        // Create a card for each attraction.
        attractions.forEach(function(attraction) {

            const card = document.createElement("article");
            card.className = "attraction-card";

            const fallbackImages = {
                "fishing": "images/adventure-fishing.webp",
                "zip-lining": "images/adventure-ziplining.webp"
            };
            const imagePath = attraction.image || fallbackImages[attraction.name.toLowerCase()];
            if (imagePath) {
                const image = document.createElement("img");
                image.src = imagePath;
                image.alt = attraction.name;
                card.appendChild(image);
            }

            const title = document.createElement("h3");
            title.textContent = attraction.name;

            const description = document.createElement("p");
            description.textContent = attraction.description;

            card.appendChild(title);
            card.appendChild(description);

            attractionsList.appendChild(card);
        });

        attractionsStatus.textContent = "";

    } catch (error) {

        // Display a message if the request fails.
        attractionsStatus.textContent =
            "Unable to load attractions. Please try again later.";

        console.error(error);
    }
}
