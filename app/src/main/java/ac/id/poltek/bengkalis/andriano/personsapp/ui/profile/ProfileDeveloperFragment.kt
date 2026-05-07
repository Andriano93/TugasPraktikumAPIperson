package ac.id.poltek.bengkalis.andriano.personsapp.ui.profile

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import ac.id.poltek.bengkalis.andriano.personsapp.databinding.FragmentProfileDeveloperBinding

class ProfileDeveloperFragment : Fragment() {

    private var _binding: FragmentProfileDeveloperBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        _binding = FragmentProfileDeveloperBinding.inflate(inflater, container, false)

        return binding.root
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}