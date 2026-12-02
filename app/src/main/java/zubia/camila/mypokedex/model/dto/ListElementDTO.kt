package zubia.camila.mypokedex.model.dto

import kotlinx.serialization.Serializable

@Serializable
data class ListElementDTO(val name: String, val url: String)