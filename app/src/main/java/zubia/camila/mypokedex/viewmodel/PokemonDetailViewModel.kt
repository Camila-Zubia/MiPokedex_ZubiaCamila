package zubia.camila.mypokedex.viewmodel

import android.util.Log
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import zubia.camila.mypokedex.R
import zubia.camila.mypokedex.model.data.CompanionPreferences
import zubia.camila.mypokedex.model.data.pokemonList
import zubia.camila.mypokedex.model.data.retrofit.RetrofitClient
import zubia.camila.mypokedex.model.domain.Pokemon
import zubia.camila.mypokedex.model.dto.AbilityDTO
import zubia.camila.mypokedex.model.dto.TypeDTO
import zubia.camila.mypokedex.model.preferences.PokemonSerializer

class PokemonDetailViewModel(private val companionDataStore: CompanionPreferences,
    private val pokemonNum: Int = 0): ViewModel() {
    private val api = RetrofitClient.apiService
    var pokemon by mutableStateOf<Pokemon?>(null)
    var pokemonStatus by mutableStateOf("")
        private set

    val companion = companionDataStore.pokemonCompanion().stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = PokemonSerializer.defaultValue
    )

    fun getPokemonByNumber(number: Int): Pokemon =
        pokemonList.first { it.num == number }

    fun saveCompanion(pokemon: Pokemon){
        viewModelScope.launch {
            companionDataStore.saveCompanion(pokemon)
        }
    }

    fun loadPokemon(){
        viewModelScope.launch {
            try{
               val response = api.getPokemon(pokemonNum)
                if (response.isSuccessful){
                    val pokemonDTO = response.body()
                    val pokemon = Pokemon(
                        name = pokemonDTO?.name ?: "",
                        num = pokemonDTO?.number ?: 0,
                        type = toStringType(pokemonDTO?.types) ,
                        description = "no disponible",
                        height = pokemonDTO?.height ?: .0f,
                        weight = pokemonDTO?.weight ?: .0f,
                        fav = false,
                        ability = toStringAbility(pokemonDTO?.abilities),
                        image = R.drawable.wtp,
                        imageURL = pokemonDTO?.image?.frontDefault
                    )
                }else{
                    pokemonStatus = "Error en la petición: ${response.code()}"
                }
            }catch (e: Exception){
                pokemonStatus = "Error de conexión"
                Log.e("ERROR PETIXION", e.toString())
            }
        }
    }

    fun toStringType(typeArray: Array<TypeDTO>?): String{
        var type = ""
        if (typeArray != null){
            for (a:TypeDTO in typeArray){
                type += a.type.name
            }
        }

        return type
    }

    fun toStringAbility(abilityArray: Array<AbilityDTO>?): String{
        var ability = ""
        if (abilityArray != null){
            for (a:AbilityDTO in abilityArray){
                ability += a.ability.name
            }
        }

        return ability
    }
}
