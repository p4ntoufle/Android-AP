package com.miseauvert.ui.gap

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.miseauvert.databinding.ItemAnimalBinding
import com.miseauvert.models.Animal

class AnimalAdapter(
    private val animaux: List<Animal>,
    private val onClick: (Animal) -> Unit
) : RecyclerView.Adapter<AnimalAdapter.ViewHolder>() {

    inner class ViewHolder(private val binding: ItemAnimalBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(animal: Animal) {
            val isChat = animal.espece.lowercase().contains("chat")
            binding.tvAnimalEmoji.text  = if (isChat) "🐱" else "🐶"
            binding.tvAnimalNom.text    = animal.nom
            binding.tvAnimalEspece.text = animal.espece
            binding.tvAnimalDetail.text = animal.age?.let { "$it an(s)" } ?: ""
            binding.root.setOnClickListener { onClick(animal) }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int) =
        ViewHolder(ItemAnimalBinding.inflate(LayoutInflater.from(parent.context), parent, false))

    override fun onBindViewHolder(holder: ViewHolder, position: Int) =
        holder.bind(animaux[position])

    override fun getItemCount() = animaux.size
}