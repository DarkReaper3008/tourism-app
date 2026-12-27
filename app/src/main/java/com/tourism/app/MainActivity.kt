package com.tourism.app

import android.content.Context
import android.content.SharedPreferences
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.Snackbar
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.SnackbarDuration
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.navController
import androidx.navigation.compose.rememberNavController
import com.tourism.app.data.DemoStateRepository
import com.tourism.app.ui.Routes
import com.tourism.app.ui.components.TravelBottomNav
import com.tourism.app.ui.components.TravelShieldTheme
import com.tourism.app.ui.screens.BookingsScreen
import com.tourism.app.ui.screens.DealsScreen
import com.tourism.app.ui.screens.ExploreScreen
import com.tourism.app.ui.screens.ItineraryScreen
import com.tourism.app.ui.screens.PlacesScreen
import com.tourism.app.ui.screens.RentScreen
import com.tourism.app.ui.screens.SafetyScreen
import com.tourism.app.ui.screens.StayScreen
import com.tourism.app.ui.screens.TransportScreen
import com.tourism.app.ui.screens.TripReadyScreen
import com.tourism.app.ui.screens.VerifyScreen
import com.tourism.app.ui.screens.WelcomeScreen
import com.tourism.app.ui.screens.SignUpScreen

class MainActivity : ComponentActivity() {

    private val repository: DemoStateRepository by lazy {
        DemoStateRepository(LocalContext.current)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            TravelShieldTheme {
                TravelShieldApp(repository = repository)
            }
        }
    }
}

/** Root navigation host connecting all 13 routes. */
@Composable
internal fun TravelShieldApp(repository: DemoStateRepository) {
    val navController = rememberNavController()
    val snackbarHostState = remember { SnackbarHostState() }

    // Bottom navigation visibility: hide on onboarding/auth/closing screens
    val bottomNavRoutes = listOf(
        Routes.EXPLORE, Routes.ITINERARY, Routes.BOOKINGS, Routes.DEALS, Routes.SAFETY
    )

    SnackbarHost(hostState = snackbarHostState)

    NavHost(
        navController = navController,
        startDestination = Routes.WELCOME
    ) {
        composable(route = Routes.WELCOME) {
            WelcomeScreen(
                onGetStarted = { navController.navigate(Routes.SIGN_UP) },
                onLogIn = {
                    // Simulate existing user: go straight to explore
                    repository.signUp(name = "Demo User", phone = DemoDataPhone)
                    navController.navigate(Routes.EXPLORE)
                }
            )
        }
        composable(route = Routes.SIGN_UP) {
            SignUpScreen(
                onSignUp = { name, email, phone, password ->
                    repository.signUp(name = name, phone = phone)
                    navController.navigate(Routes.VERIFY)
                },
                onLogIn = {
                    repository.signUp(name = "Demo User", phone = DemoDataPhone)
                    navController.navigate(Routes.EXPLORE)
                },
                onBack = { navController.popBackStack() }
            )
        }
        composable(route = Routes.VERIFY) {
            VerifyScreen(
                onVerify = {
                    repository.verifyOtp()
                    navController.navigate(Routes.EXPLORE) {
                        // Pop everything so verify is not reachable via back
                        popUpTo(Routes.WELCOME) { inclusive = true }
                    }
                    Snackbar(
                        snackbarHostState = snackbarHostState,
                        message = "Phone verified. Welcome to Travel Shield!",
                        duration = SnackbarDuration.Short
                    )
                },
                onBack = { navController.popBackStack() }
            )
        }
        composable(route = Routes.EXPLORE) {
            ExploreScreen(
                onSearch = { navController.navigate(Routes.STAY) },
                onPlan = { navController.navigate(Routes.ITINERARY) },
                onDeals = { navController.navigate(Routes.DEALS) },
                onBookings = { navController.navigate(Routes.BOOKINGS) },
                onSafety = { navController.navigate(Routes.SAFETY) },
                onStay = { navController.navigate(Routes.STAY) },
                onNavigateBottomTab = { route ->
                    if (route != Routes.EXPLORE) navController.navigate(route)
                },
                currentRoute = Routes.EXPLORE
            )
        }
        composable(route = Routes.STAY) {
            StayScreen(
                onBook = { stay ->
                    val total = stay.pricePerNight * 3
                    repository.addBooking(
                        com.tourism.app.data.BookingItem(
                            id = "stay_${stay.name.hashCode()}",
                            title = stay.name,
                            subtitle = "12 Oct - 15 Oct · 3 nights · $total",
                            price = total,
                            status = "Confirmed",
                            emoji = "🏨",
                            dateRange = "12 Oct - 15 Oct"
                        )
                    )
                    navController.navigate(Routes.TRANSPORT)
                    Snackbar(
                        snackbarHostState = snackbarHostState,
                        message = "Stay added to My Bookings (Confirmed).",
                        duration = SnackbarDuration.Short
                    )
                },
                onDeals = { navController.navigate(Routes.DEALS) },
                onBack = { navController.popBackStack() },
                onNavigateBottomTab = { route ->
                    if (route != Routes.STAY) navController.navigate(route)
                },
                currentRoute = Routes.STAY
            )
        }
        composable(route = Routes.TRANSPORT) {
            TransportScreen(
                onBook = { item ->
                    repository.addBooking(
                        com.tourism.app.data.BookingItem(
                            id = "transport_${item.carrier.hashCode()}",
                            title = "${item.carrier} ${item.mode}",
                            subtitle = "${item.depart} - ${item.arrive} · ₹${item.price}",
                            price = item.price,
                            status = "Confirmed",
                            emoji = when (item.mode) {
                                "Flights" -> "✈️"
                                "Trains" -> "🚆"
                                else -> "🚌"
                            }
                        )
                    )
                    Snackbar(
                        snackbarHostState = snackbarHostState,
                        message = "Transport added to My Bookings (Confirmed).",
                        duration = SnackbarDuration.Short
                    )
                },
                onBack = { navController.popBackStack() },
                onNavigateBottomTab = { route ->
                    if (route != Routes.TRANSPORT) navController.navigate(route)
                },
                currentRoute = Routes.TRANSPORT
            )
        }
        composable(route = Routes.RENT) {
            RentScreen(
                onBook = { vehicle ->
                    val total = vehicle.pricePerDay * 3
                    repository.addBooking(
                        com.tourism.app.data.BookingItem(
                            id = "rent_${vehicle.name.hashCode()}",
                            title = vehicle.name,
                            subtitle = "3 days · ₹$total",
                            price = total,
                            status = "Confirmed",
                            emoji = vehicle.emoji
                        )
                    )
                    Snackbar(
                        snackbarHostState = snackbarHostState,
                        message = "Vehicle rental added to My Bookings (Confirmed).",
                        duration = SnackbarDuration.Short
                    )
                },
                onBack = { navController.popBackStack() },
                onNavigateBottomTab = { route ->
                    if (route != Routes.RENT) navController.navigate(route)
                },
                currentRoute = Routes.RENT
            )
        }
        composable(route = Routes.PLACES) {
            PlacesScreen(
                onAddToItinerary = { place ->
                    repository.addItineraryItem(
                        com.tourism.app.data.ItineraryItem(
                            id = "place_${place.name.hashCode()}_${System.currentTimeMillis()}",
                            day = 1,
                            time = "10:00",
                            title = place.name,
                            subtitle = place.category
                        )
                    )
                    Snackbar(
                        snackbarHostState = snackbarHostState,
                        message = "${place.name} added to Day 1 itinerary.",
                        duration = SnackbarDuration.Short
                    )
                },
                onBack = { navController.popBackStack() },
                onNavigateBottomTab = { route ->
                    if (route != Routes.PLACES) navController.navigate(route)
                },
                currentRoute = Routes.PLACES
            )
        }
        composable(route = Routes.ITINERARY) {
            ItineraryScreen(
                onAddActivity = {
                    // Simple inline add: append a demo activity to Day 1
                    repository.addItineraryItem(
                        com.tourism.app.data.ItineraryItem(
                            id = "custom_${System.currentTimeMillis()}",
                            day = 1,
                            time = "12:00",
                            title = "New Activity",
                            subtitle = "Custom addition"
                        )
                    )
                    Snackbar(
                        snackbarHostState = snackbarHostState,
                        message = "Activity added to itinerary.",
                        duration = SnackbarDuration.Short
                    )
                },
                onTripReady = { navController.navigate(Routes.TRIP_READY) },
                onBack = { navController.popBackStack() },
                onNavigateBottomTab = { route ->
                    if (route != Routes.ITINERARY) navController.navigate(route)
                },
                currentRoute = Routes.ITINERARY
            )
        }
        composable(route = Routes.DEALS) {
            DealsScreen(
                onBack = { navController.popBackStack() },
                onNavigateBottomTab = { route ->
                    if (route != Routes.DEALS) navController.navigate(route)
                },
                currentRoute = Routes.DEALS
            )
        }
        composable(route = Routes.BOOKINGS) {
            BookingsScreen(
                onBookingTap = { booking ->
                    Snackbar(
                        snackbarHostState = snackbarHostState,
                        message = "${booking.title} — ${booking.status}",
                        duration = SnackbarDuration.Short
                    )
                },
                onCancel = { id ->
                    repository.cancelBooking(id)
                    Snackbar(
                        snackbarHostState = snackbarHostState,
                        message = "Booking cancelled and moved to Past.",
                        duration = SnackbarDuration.Short
                    )
                },
                onTripReady = { navController.navigate(Routes.TRIP_READY) },
                onBack = { navController.popBackStack() },
                onNavigateBottomTab = { route ->
                    if (route != Routes.BOOKINGS) navController.navigate(route)
                },
                currentRoute = Routes.BOOKINGS
            )
        }
        composable(route = Routes.TRIP_READY) {
            TripReadyScreen(
                onExplore = { navController.navigate(Routes.EXPLORE) },
                onBookings = { navController.navigate(Routes.BOOKINGS) },
                onSafety = { navController.navigate(Routes.SAFETY) },
                onBack = { navController.popBackStack() }
            )
        }
        composable(route = Routes.SAFETY) {
            SafetyScreen(
                onBack = { navController.popBackStack() },
                onNavigateBottomTab = { route ->
                    if (route != Routes.SAFETY) navController.navigate(route)
                },
                currentRoute = Routes.SAFETY
            )
        }
    }

    // Bottom navigation bar (shown only on core main tabs)
    if (bottomNavRoutes.contains(navController.currentBackStackEntryAsState().value.route)) {
        TravelBottomNav(
            currentRoute = navController.currentBackStackEntryAsState().value.route,
            onTabSelected = { route ->
                navController.navigate(route) {
                    popUpTo(navController.graph.startDestination) { inclusive = true }
                }
            }
        )
    }
}

/** Shared demo phone constant. */
private val DemoDataPhone = "+91 98765 43210"
