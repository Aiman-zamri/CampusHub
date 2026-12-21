package com.example.campushub

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class CourseViewModel :ViewModel() {

    private val _selectedCourse = MutableLiveData<String>()
    val selectedCourse : LiveData<String> = _selectedCourse

    fun selectCourse(course: String){
        _selectedCourse.value = course
    }
}