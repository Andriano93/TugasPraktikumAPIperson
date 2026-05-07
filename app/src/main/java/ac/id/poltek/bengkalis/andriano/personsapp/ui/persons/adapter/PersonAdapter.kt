package ac.id.poltek.bengkalis.andriano.personsapp.ui.persons.adapter

import android.util.Log
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import ac.id.poltek.bengkalis.andriano.personsapp.R
import ac.id.poltek.bengkalis.andriano.personsapp.data.model.Person
import ac.id.poltek.bengkalis.andriano.personsapp.databinding.ItemPersonBinding
import ac.id.poltek.bengkalis.andriano.personsapp.util.Constants

class PersonAdapter(
    private val onItemClick: (Person) -> Unit
) : ListAdapter<Person, PersonAdapter.PersonViewHolder>(DIFF_CALLBACK) {

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): PersonViewHolder {

        val binding = ItemPersonBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )

        return PersonViewHolder(binding)
    }

    override fun onBindViewHolder(
        holder: PersonViewHolder,
        position: Int
    ) {

        val person = getItem(position)

        holder.bind(person)

        holder.itemView.setOnClickListener {
            onItemClick(person)
        }
    }

    class PersonViewHolder(
        private val binding: ItemPersonBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(person: Person) {

            // Nama
            binding.tvName.text = person.fullName

            // Email
            binding.tvEmail.text =
                person.email ?: "Email tidak tersedia"

            // Kota + Negara
            val city = person.address?.city ?: "-"
            val country = person.address?.country ?: ""

            binding.tvCity.text =
                if (country.isNotEmpty()) {
                    "$city • $country"
                } else {
                    city
                }

            // Gender
            binding.chipGender.text =
                person.gender?.replaceFirstChar {
                    it.uppercase()
                } ?: "-"

            val chipColor = when (person.gender) {

                Constants.GENDER_MALE ->
                    R.color.stat_card_green

                Constants.GENDER_FEMALE ->
                    R.color.stat_card_orange

                else ->
                    R.color.brand_primary_light
            }

            binding.chipGender
                .setChipBackgroundColorResource(chipColor)

            binding.chipGender.setTextColor(
                ContextCompat.getColor(
                    binding.root.context,
                    R.color.white
                )
            )

            // DEBUG FOTO
            Log.d("PHOTO_DEBUG", "IMAGE URL = ${person.image}")

            // FOTO PROFIL
            Glide.with(binding.root.context)
                .load(person.image?.replace("http://", "https://"))
                .placeholder(R.drawable.ic_person)
                .error(R.drawable.ic_person)
                .circleCrop()
                .into(binding.imgAvatar)
        }
    }

    companion object {

        val DIFF_CALLBACK =
            object : DiffUtil.ItemCallback<Person>() {

                override fun areItemsTheSame(
                    oldItem: Person,
                    newItem: Person
                ): Boolean {

                    return oldItem.id == newItem.id
                }

                override fun areContentsTheSame(
                    oldItem: Person,
                    newItem: Person
                ): Boolean {

                    return oldItem == newItem
                }
            }
    }
}