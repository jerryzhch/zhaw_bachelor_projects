package ch.zhaw.moba1.memotrack.utils

import com.google.firebase.database.ktx.database
import com.google.firebase.ktx.Firebase
import com.google.gson.Gson

class GlobalObjects {
    companion object {
        var databaseRef =
            Firebase.database("https://memotrack-project-default-rtdb.europe-west1.firebasedatabase.app")
        var gson = Gson()
    }
}