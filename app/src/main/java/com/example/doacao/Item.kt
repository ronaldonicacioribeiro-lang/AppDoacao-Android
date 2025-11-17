package com.example.doacao

import com.google.firebase.firestore.DocumentId
import java.io.Serializable

data class Item(
    @DocumentId
    val id: String = "",
    val title: String? = null,
    val description: String? = null,
    val category: String? = null,
    val imageUrl: String? = null,
    val userId: String? = null
) : Serializable
