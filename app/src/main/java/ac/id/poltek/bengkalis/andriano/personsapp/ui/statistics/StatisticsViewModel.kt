package ac.id.poltek.bengkalis.andriano.personsapp.ui.statistics

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import ac.id.poltek.bengkalis.andriano.personsapp.data.model.Person
import ac.id.poltek.bengkalis.andriano.personsapp.data.model.PersonsResponse
import ac.id.poltek.bengkalis.andriano.personsapp.data.remote.ApiConfig
import ac.id.poltek.bengkalis.andriano.personsapp.util.Constants
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class StatisticsViewModel : ViewModel() {

    companion object {
        private const val TAG = "StatisticsViewModel"
    }

    private val _persons = MutableLiveData<List<Person>>(emptyList())
    val persons: LiveData<List<Person>> = _persons

    private val _isLoading = MutableLiveData(false)
    val isLoading: LiveData<Boolean> = _isLoading

    fun loadStats(quantity: Int) {
        _isLoading.value = true
        ApiConfig.getApiService().getPersons(
            quantity = quantity,
            locale = Constants.LOCALE,
            gender = null
        ).enqueue(object : Callback<PersonsResponse> {
            override fun onResponse(
                call: Call<PersonsResponse>,
                response: Response<PersonsResponse>
            ) {
                _isLoading.value = false
                if (response.isSuccessful) {
                    _persons.value = response.body()?.data ?: emptyList()
                }
            }

            override fun onFailure(call: Call<PersonsResponse>, t: Throwable) {
                _isLoading.value = false
                Log.e(TAG, "onFailure: ${t.message}", t)
            }
        })
    }
}
