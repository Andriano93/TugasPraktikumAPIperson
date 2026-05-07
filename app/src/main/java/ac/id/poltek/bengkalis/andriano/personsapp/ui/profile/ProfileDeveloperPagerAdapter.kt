package ac.id.poltek.bengkalis.andriano.personsapp.ui.profile

import androidx.fragment.app.Fragment
import androidx.viewpager2.adapter.FragmentStateAdapter

class ProfileDeveloperPagerAdapter(parent: Fragment) : FragmentStateAdapter(parent) {

    override fun getItemCount(): Int = 3

    override fun createFragment(position: Int): Fragment {
        return when (position) {
            0 -> DevAboutFragment()
            1 -> DevSkillsFragment()
            2 -> DevContactFragment()
            else -> DevAboutFragment()
        }
    }
}
