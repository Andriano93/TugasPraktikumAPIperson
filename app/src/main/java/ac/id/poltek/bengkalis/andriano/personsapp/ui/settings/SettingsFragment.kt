package ac.id.poltek.bengkalis.andriano.personsapp.ui.settings

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.appcompat.app.AppCompatDelegate
import androidx.fragment.app.Fragment
import com.google.android.material.snackbar.Snackbar
import ac.id.poltek.bengkalis.andriano.personsapp.R
import ac.id.poltek.bengkalis.andriano.personsapp.data.preferences.SettingsManager
import ac.id.poltek.bengkalis.andriano.personsapp.databinding.FragmentSettingsBinding
import ac.id.poltek.bengkalis.andriano.personsapp.util.Constants

class SettingsFragment : Fragment() {

    private var _binding: FragmentSettingsBinding? = null
    private val binding get() = _binding!!

    private lateinit var sm: SettingsManager

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentSettingsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        sm = SettingsManager(requireContext())

        // Set state awal
        binding.switchDark.isChecked = sm.darkMode

        when (sm.defaultGender) {
            Constants.GENDER_MALE -> binding.rgGender.check(R.id.rb_male)
            Constants.GENDER_FEMALE -> binding.rgGender.check(R.id.rb_female)
            else -> binding.rgGender.check(R.id.rb_all)
        }

        when (sm.quantity) {
            20 -> binding.rgQuantity.check(R.id.rb_qty_20)
            50 -> binding.rgQuantity.check(R.id.rb_qty_50)
            else -> binding.rgQuantity.check(R.id.rb_qty_10)
        }

        binding.btnApplySettings.setOnClickListener {
            applySettings()
        }
    }

    private fun applySettings() {
        // Dark mode
        val newDark = binding.switchDark.isChecked
        val darkChanged = newDark != sm.darkMode
        sm.darkMode = newDark

        // Default gender
        sm.defaultGender = when (binding.rgGender.checkedRadioButtonId) {
            R.id.rb_male -> Constants.GENDER_MALE
            R.id.rb_female -> Constants.GENDER_FEMALE
            else -> Constants.GENDER_ALL
        }

        // Quantity
        sm.quantity = when (binding.rgQuantity.checkedRadioButtonId) {
            R.id.rb_qty_20 -> 20
            R.id.rb_qty_50 -> 50
            else -> 10
        }

        Snackbar.make(binding.root, R.string.settings_applied, Snackbar.LENGTH_SHORT).show()

        if (darkChanged) {
            // Apply tema baru
            AppCompatDelegate.setDefaultNightMode(
                if (newDark) AppCompatDelegate.MODE_NIGHT_YES
                else AppCompatDelegate.MODE_NIGHT_NO
            )
            // Recreate activity supaya tema baru terlihat di seluruh aplikasi
            requireActivity().recreate()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
