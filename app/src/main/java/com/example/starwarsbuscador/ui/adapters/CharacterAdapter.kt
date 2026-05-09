package com.example.starwarsbuscador.ui.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import coil.load
import com.example.starwarsbuscador.R
import com.example.starwarsbuscador.data.model.Character

class CharacterAdapter : RecyclerView.Adapter<CharacterAdapter.ViewHolder>() {

    private var characters = listOf<Character>()

    fun submitList(list: List<Character>) {
        characters = list
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_character, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(characters[position])
    }

    override fun getItemCount() = characters.size

    inner class ViewHolder(itemView: android.view.View) : RecyclerView.ViewHolder(itemView) {
        private val tvName = itemView.findViewById<android.widget.TextView>(R.id.tvName)
        private val ivCharacter = itemView.findViewById<android.widget.ImageView>(R.id.ivCharacter)

        fun bind(character: Character) {
            tvName.text = character.name
            val genericImageUrl = "https://picsum.photos/id/100/200/200"
            ivCharacter.load(genericImageUrl) {
                crossfade(true)
                // Sin placeholder ni error
            }
        }
    }
}