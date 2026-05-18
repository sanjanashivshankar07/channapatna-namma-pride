package com.channapatna.namma.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.channapatna.namma.R
import com.channapatna.namma.databinding.ItemToyBinding
import com.channapatna.namma.databinding.ItemWorkshopBinding
import com.channapatna.namma.models.Toy
import com.channapatna.namma.models.Workshop

// ─── Toy Catalog Adapter ────────────────────────────────────────────────────

class ToyAdapter(
    private val toys: List<Toy>
) : RecyclerView.Adapter<ToyAdapter.ToyViewHolder>() {

    inner class ToyViewHolder(val binding: ItemToyBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ToyViewHolder {
        val binding = ItemToyBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return ToyViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ToyViewHolder, position: Int) {
        val toy = toys[position]
        with(holder.binding) {
            tvToyName.text = toy.name
            tvToyNameKannada.text = toy.nameKannada
            tvPrice.text = root.context.getString(R.string.price_format, toy.price)
            tvDescription.text = toy.description
            tvWoodType.text = toy.woodType
            ivGiBadge.visibility = if (toy.isGiTagged) android.view.View.VISIBLE else android.view.View.GONE

            if (toy.imageUrl.isNotEmpty()) {
                Glide.with(root.context)
                    .load(toy.imageUrl)
                    .placeholder(R.drawable.ic_toy_placeholder)
                    .centerCrop()
                    .into(ivToy)
            } else {
                ivToy.setImageResource(R.drawable.ic_toy_placeholder)
            }
        }
    }

    override fun getItemCount() = toys.size
}

// ─── Workshop List Adapter ───────────────────────────────────────────────────

class WorkshopAdapter(
    private val workshops: List<Workshop>,
    private val onItemClick: (Workshop) -> Unit
) : RecyclerView.Adapter<WorkshopAdapter.WorkshopViewHolder>() {

    inner class WorkshopViewHolder(val binding: ItemWorkshopBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): WorkshopViewHolder {
        val binding = ItemWorkshopBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return WorkshopViewHolder(binding)
    }

    override fun onBindViewHolder(holder: WorkshopViewHolder, position: Int) {
        val workshop = workshops[position]
        with(holder.binding) {
            tvWorkshopName.text = workshop.name
            tvAddress.text = workshop.address
            tvTimings.text = workshop.timings
            tvRating.text = workshop.rating.toString()
            tvBadge.text = workshop.badge
            chipGiCertified.visibility =
                if (workshop.isGiCertified) android.view.View.VISIBLE else android.view.View.GONE

            root.setOnClickListener { onItemClick(workshop) }
        }
    }

    override fun getItemCount() = workshops.size
}
