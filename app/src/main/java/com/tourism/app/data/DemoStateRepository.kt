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
    private val _isSignedUp = mutableStateOf(false)
    var isSignedUp: Boolean
        get() = _isSignedUp.value
        private set(value) {
            _isSignedUp.value = value
            saveBoolean("isSignedUp", value)
        }

    private val _userName = mutableStateOf("")
    var userName: String
        get() = _userName.value
        private set(value) {
            _userName.value = value
            saveString("userName", value)
        }

    private val _userPhone = mutableStateOf("")
    var userPhone: String
        get() = _userPhone.value
        private set(value) {
            _userPhone.value = value
            saveString("userPhone", value)
        }

    private val _otpVerified = mutableStateOf(false)
    var otpVerified: Boolean
        get() = _otpVerified.value
        private set(value) {
            _otpVerified.value = value
            saveBoolean("otpVerified", value)
        }

    private val _profilePhotoAdded = mutableStateOf(false)
    var profilePhotoAdded: Boolean
        get() = _profilePhotoAdded.value
        private set(value) {
            _profilePhotoAdded.value = value
            saveBoolean("profilePhotoAdded", value)
        }

    private val _travelPreferencesAdded = mutableStateOf(false)
    var travelPreferencesAdded: Boolean
        get() = _travelPreferencesAdded.value
        private set(value) {
            _travelPreferencesAdded.value = value
            saveBoolean("travelPreferencesAdded", value)
        }

    private val _locationSet = mutableStateOf(false)
    var locationSet: Boolean
        get() = _locationSet.value
        private set(value) {
            _locationSet.value = value
            saveBoolean("locationSet", value)
        }

    // ---------- Itinerary ----------
    val itineraryItems = mutableStateListOf<ItineraryItem>()

    // ---------- Bookings ----------
    val bookings = mutableStateListOf<BookingItem>()

    // ---------- Deals ----------
    private val _copiedDealCode = mutableStateOf<String?>(null)
    var copiedDealCode: String?
        get() = _copiedDealCode.value
        private set(value) {
            _copiedDealCode.value = value
        }

    // ---------- Safety / Documents ----------
    val docChecklist = mutableStateListOf<DocItem>()

    private val _emergencyContactName = mutableStateOf("")
    var emergencyContactName: String
        get() = _emergencyContactName.value
        private set(value) {
            _emergencyContactName.value = value
            saveString("emergencyContactName", value)
        }

    private val _emergencyContactPhone = mutableStateOf("")
    var emergencyContactPhone: String
        get() = _emergencyContactPhone.value
        private set(value) {
            _emergencyContactPhone.value = value
            saveString("emergencyContactPhone", value)
        }

    private val _emergencyContactRelation = mutableStateOf("")
    var emergencyContactRelation: String
        get() = _emergencyContactRelation.value
        private set(value) {
            _emergencyContactRelation.value = value
            saveString("emergencyContactRelation", value)
        }

    private val _trustedContactSharing = mutableStateOf(false)
    var trustedContactSharing: Boolean
        get() = _trustedContactSharing.value
        private set(value) {
            _trustedContactSharing.value = value
            saveBoolean("trustedContactSharing", value)
        }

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

    private fun <T> loadList(key: String): List<T> {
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
    }

    fun verifyOtp() {
        otpVerified = true
    }

    fun toggleProfilePhoto(added: Boolean) {
        profilePhotoAdded = added
    }

    fun toggleTravelPreferences(added: Boolean) {
        travelPreferencesAdded = added
    }

    fun toggleLocationSet(set: Boolean) {
        locationSet = set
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
        copiedDealCode = code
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
    }

    fun toggleTrustedContactSharing(enabled: Boolean) {
        trustedContactSharing = enabled
    }

    // ---------- Saver for Compose state restoration ----------

    companion object {
        val ItineraryItemSaver = listSaver<ItineraryItem, Any>(
            save = { listOf<Any>(it.id, it.day, it.time, it.title, it.subtitle, it.completed) },
            restore = { ItineraryItem(it[0] as String, it[1] as Int, it[2] as String, it[3] as String, it[4] as String, it[5] as Boolean) }
        )

        val BookingItemSaver = listSaver<BookingItem, Any>(
            save = { listOf<Any>(it.id, it.title, it.subtitle, it.price, it.status, it.emoji, it.dateRange ?: "") },
            restore = { BookingItem(it[0] as String, it[1] as String, it[2] as String, it[3] as Int, it[4] as String, it[5] as String, (it[6] as? String)?.ifEmpty { null }) }
        )

        val DocItemSaver = listSaver<DocItem, Any>(
            save = { listOf<Any>(it.title, it.subtitle, it.checked) },
            restore = { DocItem(it[0] as String, it[1] as String, it[2] as Boolean) }
        )
    }
}
