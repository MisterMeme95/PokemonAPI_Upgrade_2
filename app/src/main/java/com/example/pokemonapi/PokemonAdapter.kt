import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.pokemonapi.Pokemon
import com.example.pokemonapi.R

class PokemonAdapter(private val pokemonList: List<Pokemon>) : RecyclerView.Adapter<PokemonAdapter.PokemonViewHolder>() {

    inner class PokemonViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val nameTextView: TextView = itemView.findViewById(R.id.pokemon_name)
        val type1TextView: TextView = itemView.findViewById(R.id.pokemon_type1)
        val type2TextView: TextView = itemView.findViewById(R.id.pokemon_type2)
        val imageView: ImageView = itemView.findViewById(R.id.pokemon_image)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PokemonViewHolder {
        val itemView = LayoutInflater.from(parent.context).inflate(R.layout.pokemon_item, parent, false)
        return PokemonViewHolder(itemView)
    }

    override fun onBindViewHolder(holder: PokemonViewHolder, position: Int) {
        val currentPokemon = pokemonList[position]
        holder.nameTextView.text = currentPokemon.name
        holder.type1TextView.text = currentPokemon.type1
        holder.type2TextView.text = currentPokemon.type2
        Glide.with(holder.imageView.context).load(currentPokemon.imageUrl).into(holder.imageView)
    }

    override fun getItemCount() = pokemonList.size
}
