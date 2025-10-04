package com.ayaan.retrofit_sample.presentation.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ayaan.retrofit_sample.data.Post
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject
@HiltViewModel
class HomeViewModel @Inject constructor(
    private val homeRepository: HomeRepository
): ViewModel(){
    private val _postList=mutableListOf<Post>()
    val postList:List<Post> = _postList
    init{
        viewModelScope.launch {
            val posts=homeRepository.getPosts()
            _postList.addAll(posts)
        }
    }
}