package com.tourism.app.data

import android.content.Context
import android.content.SharedPreferences
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.Saver
import androidx.compose.runtime.saveable.listSaver
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import kotlin.reflect.KClass

// Single source of truth for offline Demo Mode persistence.
// All changes are saved to SharedPreferences so they survive app restarts.
class DemoStateRepository(private val context: Context) {

    private val prefs: SharedPreferences by lazy {
        context.getSharedPreferences("travelshield_demo", Context.MODE_PRIVATE)
    }
    private val gson = Gson()

    // ---------- Auth / Profile ----------
    var isSignedUp by mutableStateOf(false)
        private set

    var userName by mutableStateOf("")
        private set

    var userPhone by mutableStateOf("")
        private set

    var otpVerified by mutableStateOf(false)
        private set

    var profilePhotoAdded by mutableStateOf(false)
        private set

    var travelPreferencesAdded by mutableStateOf(false)
        private set

    var locationSet by mutableStateOf(false)
        private set

    // ---------- Itinerary ----------
    val itineraryItems = mutableStateListOf<ItineraryItem>()

    // ---------- Bookings ----------
    val bookings = mutableStateListOf<BookingItem>()

    // ---------- Deals ----------
    val copiedDealCode = mutableStateOf<String?>(null)

    // ---------- Safety / Documents ----------
    val docChecklist = mutableStateListOf<DocItem>()

    var emergencyContactName by mutableStateOf("")
        private set

    var emergencyContactPhone by mutableStateOf("")
        private set

    var emergencyContactRelation by mutableStateOf("")
        private set

    var trustedContactSharing by mutableStateOf(false)
        private set

    init {
        loadAll()
    }

    // ---------- Persistence helpers ----------

    private fun loadAll() {
        isSignedUp = prefs.getBoolean("isSignedUp", false)
        userName = prefs.getString("userName", "") ?: ""
        userPhone = prefs.getString("userPhone", "") ?: ""
        otpVerified = prefs.getBoolean("otpVerified", false)
        profilePhotoAdded = prefs.getBoolean("profilePhotoAdded", false)
        travelPreferencesAdded = prefs.getBoolean("travelPreferencesAdded", false)
        locationSet = prefs.getBoolean("locationSet", false)

        itineraryItems.clear()
        itineraryItems.addAll(loadList<ItineraryItem>("itineraryItems"))

        bookings.clear()
        bookings.addAll(loadList<BookingItem>("bookings"))

        docChecklist.clear()
        docChecklist.addAll(loadList<DocItem>("docChecklist"))

        emergencyContactName = prefs.getString("emergencyContactName", "") ?: ""
        emergencyContactPhone = prefs.getString("emergencyContactPhone", "") ?: ""
        emergencyContactRelation = prefs.getString("emergencyContactRelation", "") ?: ""
        trustedContactSharing = prefs.getBoolean("trustedContactSharing", false)
    }

    private fun saveBoolean(key: String, value: Boolean) {
        prefs.edit().putBoolean(key, value).apply()
    }

    private fun saveString(key: String, value: String?) {
        prefs.edit().putString(key, value ?: "").apply()
    }

    private fun <T> saveList(key: String, list: List<T>) {
        val json = gson.toJson(list)
        prefs.edit().putString(key, json).apply()
    }

    private fun <T> loadList(key: String, type: KClass<T>): List<T> {
        val json = prefs.getString(key, null) ?: return emptyList()
        return try {
            val listType = object : TypeToken<List<T>>() {}.type
            gson.fromJson(json, listType) ?: emptyList()
        } catch (e: Exception) {
            emptyList()
        }
    }

    // ---------- Actions ----------

    fun signUp(name: String, phone: String) {
        userName = name
        userPhone = phone
        isSignedUp = true
        saveString("userName", name)
        saveString("userPhone", phone)
        saveBoolean("isSignedUp", true)
    }

    fun verifyOtp() {
        otpVerified = true
        saveBoolean("otpVerified", true)
    }

    fun toggleProfilePhoto(added: Boolean) {
        profilePhotoAdded = added
        saveBoolean("profilePhotoAdded", added)
    }

    fun toggleTravelPreferences(added: Boolean) {
        travelPreferencesAdded = added
        saveBoolean("travelPreferencesAdded", added)
    }

    fun toggleLocationSet(set: Boolean) {
        locationSet = set
        saveBoolean("locationSet", set)
    }

    fun addItineraryItem(item: ItineraryItem) {
        itineraryItems.add(item)
        saveList("itineraryItems", itineraryItems.toList())
    }

    fun removeItineraryItem(id: String) {
        itineraryItems.removeIf { it.id == id }
        saveList("itineraryItems", itineraryItems.toList())
    }

    fun toggleItineraryItem(id: String, completed: Boolean) {
        val item = itineraryItems.firstOrNull { it.id == id } ?: return
        val index = itineraryItems.indexOfFirst { it.id == id }
        itineraryItems[index] = item.copy(completed = completed)
        saveList("itineraryItems", itineraryItems.toList())
    }

    fun addBooking(item: BookingItem) {
        // Remove any existing cancelled/past duplicate with same id, then add/replace confirmed
        bookings.removeIf { it.id == item.id }
        bookings.add(0, item.copy(status = "Confirmed"))
        saveList("bookings", bookings.toList())
    }

    fun cancelBooking(id: String) {
        val item = bookings.firstOrNull { it.id == id } ?: return
        val index = bookings.indexOfFirst { it.id == id }
        bookings[index] = item.copy(status = "Cancelled")
        saveList("bookings", bookings.toList())
    }

    fun copyDealCode(code: String) {
        copiedDealCode.value = code
    }

    fun saveDocItem(index: Int, checked: Boolean) {
        if (index in docChecklist.indices) {
            docChecklist[index] = docChecklist[index].copy(checked = checked)
            saveList("docChecklist", docChecklist.toList())
        }
    }

    fun saveEmergencyContact(name: String, phone: String, relation: String) {
        emergencyContactName = name
        emergencyContactPhone = phone
        emergencyContactRelation = relation
        saveString("emergencyContactName", name)
        saveString("emergencyContactPhone", phone)
        saveString("emergencyContactRelation", relation)
    }

    fun toggleTrustedContactSharing(enabled: Boolean) {
        trustedContactSharing = enabled
        saveBoolean("trustedContactSharing", enabled)
    }

    // ---------- Saver for Compose state restoration ----------

    companion object {
        val ItineraryItemSaver = listSaver<ItineraryItem, Any>(
            save = { listOf(it.id, it.day, it.time, it.title, it.subtitle, it.completed) },
            restore = { ItineraryItem(it[0] as String, it[1] as Int, it[2] as String, it[3] as String, it[4] as String, it[5] as Boolean) }
        )

        val BookingItemSaver = listSaver<BookingItem, Any>(
            save = { listOf(it.id, it.title, it.subtitle, it.price, it.status, it.emoji, it.dateRange) },
            restore = { BookingItem(it[0] as String, it[1] as String, it[2] as String, it[3] as Int, it[4] as String, it[5] as String, it[6] as? String) }
        )

        val DocItemSaver = listSaver<DocItem, Any>(
            save = { listOf(it.title, it.subtitle, it.checked) },
            restore = { DocItem(it[0] as String, it[1] as String, it[2] as Boolean) }
        )
    }
}
