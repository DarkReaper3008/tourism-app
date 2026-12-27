package com.tourism.app.data

// Demo-mode data models and seeded demo data. All content is offline —
// zero live network calls, zero required API keys.

data class Stay(
    val name: String,
    val tag: String,                 // Hotel / Resort / Homestay
    val location: String,
    val pricePerNight: Int,
    val rating: Double,
    val reviews: Int,
    val emoji: String = "🏨"
)

data class TransportItem(
    val mode: String,                // Flights / Trains / Buses
    val carrier: String,
    val depart: String,
    val arrive: String,
    val duration: String,
    val price: Int,
    val color: Int
)

data class Vehicle(
    val name: String,
    val category: String,            // Bike / Car
    val pricePerDay: Int,
    val rating: Double,
    val emoji: String
)

data class Place(
    val name: String,
    val category: String,            // Beach / Fort / Nature / Activity
    val price: String,
    val rating: Double,
    val emoji: String
)

data class ItineraryItem(
    val id: String,
    val day: Int,
    val time: String,
    val title: String,
    val subtitle: String = "",
    val completed: Boolean = false
)

data class BookingItem(
    val id: String,
    val title: String,
    val subtitle: String,
    val price: Int,
    val status: String,              // Confirmed / Cancelled / Past
    val emoji: String,
    val dateRange: String? = null
)

data class Deal(
    val title: String,
    val subtitle: String,
    val code: String,
    val category: String,
    val emoji: String
)

data class EmergencyContact(
    val name: String,
    val phone: String,
    val relation: String
)

data class DocItem(
    val title: String,
    val subtitle: String,
    val checked: Boolean
)

object DemoData {

    const val DEMO_PHONE = "+91 98765 43210"
    const val DEMO_OTP = "472915"

    val popularDestinations = listOf(
        PopularDestination("Goa", "Beaches · Nightlife · Heritage", "🌴"),
        PopularDestination("Kerala", "Backwaters · Nature", "🚤"),
        PopularDestination("Rajasthan", "Forts · Culture", "🏰")
    )

    data class PopularDestination(
        val name: String,
        val badge: String,
        val emoji: String
    )

    val stays = listOf(
        Stay(
            name = "Taj Exotica Resort & Spa",
            tag = "Hotel",
            location = "Baga Beach, Goa",
            pricePerNight = 8500,
            rating = 4.6,
            reviews = 2400,
            emoji = "🏨"
        ),
        Stay(
            name = "The Lalit Golf & Spa Resort",
            tag = "Resort",
            location = "Candolim, Goa",
            pricePerNight = 6800,
            rating = 4.4,
            reviews = 1800,
            emoji = "🏖️"
        ),
        Stay(
            name = "Siolim House Homestay",
            tag = "Homestay",
            location = "Siolim, Goa",
            pricePerNight = 2500,
            rating = 4.7,
            reviews = 512,
            emoji = "🏡"
        )
    )

    val flights = listOf(
        TransportItem("Flights", "IndiGo", "06:45", "08:20", "Non-stop · 1h 35m", 4999, 0xFF1A6FE8.toInt()),
        TransportItem("Flights", "Air India", "10:15", "12:00", "Non-stop · 1h 45m", 5800, 0xFFD93F3C.toInt()),
        TransportItem("Flights", "Vistara", "14:30", "16:10", "Non-stop · 1h 40m", 6200, 0xFF6B4FA3.toInt())
    )

    val trains = listOf(
        TransportItem("Trains", "Rajdhani Express", "07:10", "13:40", "6h 30m", 1850, 0xFF1E8E5A.toInt()),
        TransportItem("Trains", "Shatabdi Express", "08:30", "14:15", "5h 45m", 1450, 0xFF1E8E5A.toInt()),
        TransportItem("Trains", "Intercity Express", "15:00", "21:20", "6h 20m", 1200, 0xFF1E8E5A.toInt())
    )

    val buses = listOf(
        TransportItem("Buses", "Volvo Sleeper", "21:00", "06:30", "9h 30m", 1200, 0xFFF5A623.toInt()),
        TransportItem("Buses", "ABC Travels", "22:15", "07:45", "9h 30m", 950, 0xFFF5A623.toInt()),
        TransportItem("Buses", "RedBus Express", "23:00", "08:30", "9h 30m", 850, 0xFFF5A623.toInt())
    )

    val vehicles = listOf(
        Vehicle("Honda Activa", "Bike", 300, 4.6, "🛵"),
        Vehicle("Royal Enfield Classic", "Bike", 700, 4.8, "🏍️"),
        Vehicle("Hyundai i20", "Car", 2000, 4.5, "🚗")
    )

    val places = listOf(
        Place("Baga Beach", "Beach", "Free", 4.6, "🏖️"),
        Place("Fort Aguada", "Fort", "₹50 entry", 4.4, "🏰"),
        Place("Dudhsagar Falls", "Nature", "₹100", 4.7, "🌊"),
        Place("Scuba Diving", "Activity", "₹2,500", 4.8, "🤿")
    )

    val deals = listOf(
        Deal(
            title = "UP TO 40% OFF on Selected Hotels",
            subtitle = "Partner hotels across Goa",
            code = "DEMO-HOTEL40",
            category = "Hotels",
            emoji = "🏨"
        ),
        Deal(
            title = "Flat 20% OFF on Bike Rentals",
            subtitle = "Scooters & motorbikes",
            code = "DEMO-BIKE20",
            category = "Rent",
            emoji = "🛵"
        ),
        Deal(
            title = "Special Activity Offers",
            subtitle = "Scuba Diving · Island Tours · More",
            code = "DEMO-ACT15",
            category = "Activities",
            emoji = "🤿"
        )
    )

    val emergencyContacts = listOf(
        EmergencyContact("Police", "100", "Emergency"),
        EmergencyContact("Ambulance", "108", "Medical"),
        EmergencyContact("Fire Brigade", "101", "Emergency"),
        EmergencyContact("Tourist Helpline", "1363", "Travel")
    )

    val docChecklist = listOf(
        DocItem("Government ID Proof", "Aadhaar / PAN / Voter ID", checked = false),
        DocItem("Passport", "Valid for international travel", checked = false),
        DocItem("Travel Insurance", "Policy document", checked = false),
        DocItem("Tickets", "Flight / Train / Bus confirmations", checked = false)
    )
}
