package zubia.camila.mypokedex.model.dto

import kotlinx.serialization.Serializable

@Serializable
data class PokemonDTO(val name: String, val url: String)