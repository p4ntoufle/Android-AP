package com.miseauvert.ui.fase

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.miseauvert.databinding.ItemFactureBinding
import com.miseauvert.models.Facture

class FactureAdapter(private val factures: List<Facture>) :
    RecyclerView.Adapter<FactureAdapter.ViewHolder>() {

    inner class ViewHolder(private val binding: ItemFactureBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(f: Facture) {
            binding.tvFactureNumero.text  = "N° ${f.numero}"
            binding.tvFacturePension.text = ""
            binding.tvFactureDate.text    = f.date
            binding.tvFactureMontant.text = "%.2f €".format(f.montantTtc)
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int) =
        ViewHolder(ItemFactureBinding.inflate(LayoutInflater.from(parent.context), parent, false))

    override fun onBindViewHolder(holder: ViewHolder, position: Int) =
        holder.bind(factures[position])

    override fun getItemCount() = factures.size
}
