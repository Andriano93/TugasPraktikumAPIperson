package ac.id.poltek.bengkalis.andriano.personsapp.ui.statistics

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.LinearLayout
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import ac.id.poltek.bengkalis.andriano.personsapp.R
import ac.id.poltek.bengkalis.andriano.personsapp.data.model.Person
import ac.id.poltek.bengkalis.andriano.personsapp.data.preferences.SettingsManager
import ac.id.poltek.bengkalis.andriano.personsapp.databinding.FragmentStatisticsBinding
import ac.id.poltek.bengkalis.andriano.personsapp.util.Constants
import java.util.Calendar

class StatisticsFragment : Fragment() {

    private var _binding: FragmentStatisticsBinding? = null
    private val binding get() = _binding!!

    private val viewModel: StatisticsViewModel by viewModels()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentStatisticsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        viewModel.persons.observe(viewLifecycleOwner) { persons ->
            renderStats(persons)
        }
        viewModel.isLoading.observe(viewLifecycleOwner) { loading ->
            binding.progressStats.visibility = if (loading) View.VISIBLE else View.GONE
            binding.statsContent.visibility = if (loading) View.GONE else View.VISIBLE
        }

        // Load data dengan menggunakan setting quantity user
        val sm = SettingsManager(requireContext())
        viewModel.loadStats(sm.quantity)
    }

    private fun renderStats(persons: List<Person>) {
        val total = persons.size
        val male = persons.count { it.gender == Constants.GENDER_MALE }
        val female = persons.count { it.gender == Constants.GENDER_FEMALE }
        val avgAge = if (persons.isNotEmpty()) persons.mapNotNull { computeAge(it.birthday) }.average() else 0.0

        // 4 stat cards
        bindStatCard(
            binding.cardTotal.root,
            R.drawable.ic_people,
            total.toString(),
            getString(R.string.stats_total),
            R.color.stat_card_blue
        )
        bindStatCard(
            binding.cardAvgAge.root,
            R.drawable.ic_cake,
            if (avgAge.isNaN()) "-" else String.format("%.0f thn", avgAge),
            getString(R.string.stats_avg_age),
            R.color.stat_card_orange
        )
        bindStatCard(
            binding.cardMale.root,
            R.drawable.ic_person,
            male.toString(),
            getString(R.string.stats_male),
            R.color.stat_card_blue
        )
        bindStatCard(
            binding.cardFemale.root,
            R.drawable.ic_person,
            female.toString(),
            getString(R.string.stats_female),
            R.color.stat_card_pink
        )

        // Top cities (top 3)
        binding.containerTopCity.removeAllViews()
        val cityCount = persons.mapNotNull { it.address?.city }
            .groupingBy { it }.eachCount()
            .entries.sortedByDescending { it.value }
            .take(3)
        if (cityCount.isEmpty()) {
            addRow(binding.containerTopCity, "-", "")
        } else {
            cityCount.forEach { entry ->
                addRow(binding.containerTopCity, entry.key, "${entry.value} orang")
            }
        }

        // Year distribution
        binding.containerYearDist.removeAllViews()
        val yearCount = persons.mapNotNull { extractYear(it.birthday) }
            .groupingBy { it }.eachCount()
            .entries.sortedByDescending { it.key }
        if (yearCount.isEmpty()) {
            addRow(binding.containerYearDist, "-", "")
        } else {
            yearCount.forEach { entry ->
                addRow(binding.containerYearDist, entry.key.toString(), "${entry.value} orang")
            }
        }
    }

    private fun bindStatCard(
        cardRoot: View,
        iconRes: Int,
        value: String,
        label: String,
        bgColorRes: Int
    ) {
        val iv = cardRoot.findViewById<android.widget.ImageView>(R.id.iv_stat_icon)
        val tvValue = cardRoot.findViewById<TextView>(R.id.tv_stat_value)
        val tvLabel = cardRoot.findViewById<TextView>(R.id.tv_stat_label)
        iv?.setImageResource(iconRes)
        tvValue?.text = value
        tvLabel?.text = label
        // CardView background color
        if (cardRoot is androidx.cardview.widget.CardView) {
            cardRoot.setCardBackgroundColor(
                androidx.core.content.ContextCompat.getColor(requireContext(), bgColorRes)
            )
        }
    }

    private fun addRow(container: LinearLayout, key: String, value: String) {
        val row = LinearLayout(requireContext()).apply {
            orientation = LinearLayout.HORIZONTAL
            layoutParams = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            ).apply { setMargins(0, 8, 0, 8) }
        }
        val tvKey = TextView(requireContext()).apply {
            text = key
            textSize = 14f
            layoutParams = LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 1f)
        }
        val tvValue = TextView(requireContext()).apply {
            text = value
            textSize = 14f
            setTypeface(typeface, android.graphics.Typeface.BOLD)
        }
        row.addView(tvKey)
        row.addView(tvValue)
        container.addView(row)
    }

    private fun computeAge(birthday: String?): Int? {
        if (birthday.isNullOrEmpty()) return null
        val year = extractYear(birthday) ?: return null
        return Calendar.getInstance().get(Calendar.YEAR) - year
    }

    private fun extractYear(birthday: String?): Int? {
        if (birthday.isNullOrEmpty()) return null
        // Format yang umum: "1995-12-31" atau "31-12-1995"
        val parts = birthday.split("-", "/")
        return parts.firstOrNull { it.length == 4 }?.toIntOrNull()
            ?: parts.lastOrNull { it.length == 4 }?.toIntOrNull()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
