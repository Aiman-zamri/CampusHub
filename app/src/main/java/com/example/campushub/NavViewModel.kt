package com.example.campushub
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class NavViewModel : ViewModel() {

    private val _destination = MutableLiveData(R.id.nav_courses)
    val destination: LiveData<Int> = _destination

    fun navigateTo(itemId: Int){
        if(_destination.value != itemId){
            _destination.value = itemId
        }
    }

}