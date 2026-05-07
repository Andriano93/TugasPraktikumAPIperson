package ac.id.poltek.bengkalis.andriano.personsapp

import android.app.Application
import androidx.appcompat.app.AppCompatDelegate
import ac.id.poltek.bengkalis.andriano.personsapp.data.preferences.SettingsManager

class PersonsApp : Application() {

    override fun onCreate() {
        super.onCreate()
        // Terapkan tema sesuai pilihan user di Settings
        val sm = SettingsManager(this)
        val mode = if (sm.darkMode) {
            AppCompatDelegate.MODE_NIGHT_YES
        } else {
            AppCompatDelegate.MODE_NIGHT_NO
        }
        AppCompatDelegate.setDefaultNightMode(mode)
    }
}
