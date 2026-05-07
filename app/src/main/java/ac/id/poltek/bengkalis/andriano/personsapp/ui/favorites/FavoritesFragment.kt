package ac.id.poltek.bengkalis.andriano.personsapp.ui.favorites

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.google.gson.Gson
import ac.id.poltek.bengkalis.andriano.personsapp.data.repository.FavoritesRepository
import ac.id.poltek.bengkalis.andriano.personsapp.databinding.FragmentFavoritesBinding
import ac.id.poltek.bengkalis.andriano.personsapp.ui.detail.PersonDetailActivity
import ac.id.poltek.bengkalis.andriano.personsapp.ui.persons.adapter.PersonAdapter
import ac.id.poltek.bengkalis.andriano.personsapp.util.Constants

class FavoritesFragment : Fragment() {

    private var _binding: FragmentFavoritesBinding? = null
    private val binding get() = _binding!!

    private lateinit var adapter: PersonAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentFavoritesBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        adapter = PersonAdapter { person ->
            val json = Gson().toJson(person)
            val intent = Intent(requireContext(), PersonDetailActivity::class.java)
            intent.putExtra(Constants.EXTRA_PERSON_JSON, json)
            startActivity(intent)
        }
        binding.recyclerFavorites.layoutManager = LinearLayoutManager(requireContext())
        binding.recyclerFavorites.adapter = adapter

        FavoritesRepository.favorites.observe(viewLifecycleOwner) { list ->
            adapter.submitList(list)
            binding.emptyFavoritesView.visibility =
                if (list.isEmpty()) View.VISIBLE else View.GONE
            binding.recyclerFavorites.visibility =
                if (list.isEmpty()) View.GONE else View.VISIBLE
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
