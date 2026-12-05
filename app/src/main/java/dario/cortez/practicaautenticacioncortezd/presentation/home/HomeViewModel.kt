package dario.cortez.practicaautenticacioncortezd.presentation.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.google.firebase.Firebase
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.firestore
import dario.cortez.practicaautenticacioncortezd.presentation.model.Artist
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.tasks.await
import kotlinx.coroutines.withContext

class HomeViewModel: ViewModel() {
    private lateinit var db: FirebaseFirestore
    private val _artist = MutableStateFlow<List<Artist>>(emptyList())
    val artist: StateFlow<List<Artist>> = _artist
    init {
        db = Firebase.firestore
        getArtist()
    }
    private fun getArtist(){
        viewModelScope.launch {
            val result: List<Artist> = withContext(Dispatchers.IO){
                getAllArtist()
            }
            _artist.value = result
        }
    }
    suspend fun getAllArtist(): List<Artist>{
        return try {
            db.collection("artist").get().await().documents.mapNotNull { snapshot -> snapshot.toObject(
                Artist::class.java) }

        }catch (e: Exception){
            emptyList()
        }
    }
}