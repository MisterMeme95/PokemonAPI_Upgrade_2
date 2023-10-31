package com.example.pokemonapi

import PokemonAdapter
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.RadioButton
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.codepath.asynchttpclient.AsyncHttpClient
import com.codepath.asynchttpclient.callback.JsonHttpResponseHandler
import com.bumptech.glide.Glide
import okhttp3.Headers
import org.json.JSONArray
import java.util.Random

class MainActivity : AppCompatActivity() {

    private lateinit var button: Button
    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: PokemonAdapter
    private val pokemonList = mutableListOf<Pokemon>() // for storing the list of Pokémon

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        button = findViewById(R.id.petButton)
        val radioNormal = findViewById<RadioButton>(R.id.radioNormal)
        val radioShiny: RadioButton = findViewById(R.id.radioShiny)

        radioNormal.setOnClickListener {
            radioNormal.isChecked = true
            radioShiny.isChecked = false
        }

        radioShiny.setOnClickListener {
            radioShiny.isChecked = true
            radioNormal.isChecked = false
        }

        radioNormal.isChecked = true

        recyclerView = findViewById(R.id.recyclerView)
        adapter = PokemonAdapter(pokemonList)
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = adapter

        button.setOnClickListener {
            getRandomPokemon()
        }


    }

    private fun getRandomPokemon() {
        val randomId = Random().nextInt(898) + 1
        val apiUrl = "https://pokeapi.co/api/v2/pokemon/$randomId"
        val client = AsyncHttpClient()
        client.get(apiUrl, object : JsonHttpResponseHandler() {

            override fun onSuccess(statusCode: Int, headers: Headers, json: JsonHttpResponseHandler.JSON) {
                val jsonObject = json.jsonObject
                val pokemonName = jsonObject.getString("name")
                val sprites = jsonObject.getJSONObject("sprites")
                val typesArray = jsonObject.getJSONArray("types")
                val radioNormal = findViewById<RadioButton>(R.id.radioNormal)

                val imageUrl = if(radioNormal.isChecked){
                    sprites.getString("front_default")
                } else {
                    sprites.getString("front_shiny")
                }

                var type1: String? = null
                var type2: String? = null

                for (i in 0 until typesArray.length()) {
                    val typeObject = typesArray.getJSONObject(i).getJSONObject("type")
                    val typeName = typeObject.getString("name")

                    when(typesArray.getJSONObject(i).getInt("slot")) {
                        1 -> type1 = typeName
                        2 -> type2 = typeName
                    }
                }

                val newPokemon = Pokemon(pokemonName, type1 ?: "", type2 ?: "", imageUrl)
                pokemonList.add(newPokemon)
                adapter.notifyDataSetChanged()
            }

            override fun onFailure(
                statusCode: Int,
                headers: Headers?,
                errorResponse: String,
                throwable: Throwable?
            ) {
                Log.d("Pokemon Error", errorResponse)
            }
        })
    }
}
