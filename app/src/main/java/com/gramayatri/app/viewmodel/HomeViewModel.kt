package com.gramayatri.app.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MediatorLiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.gramayatri.app.model.RouteSummary
import com.gramayatri.app.repository.RoutesRepository

class HomeViewModel(
    private val repo: RoutesRepository = RoutesRepository(),
) : ViewModel() {
    private val _searchQuery = MutableLiveData("")
    
    val routes: LiveData<List<RouteSummary>> = MediatorLiveData<List<RouteSummary>>().apply {
        addSource(repo.routes) { list ->
            value = filterRoutes(list, _searchQuery.value ?: "")
        }
        addSource(_searchQuery) { query ->
            value = filterRoutes(repo.routes.value ?: emptyList(), query)
        }
    }

    fun setSearchQuery(query: String) {
        _searchQuery.value = query
    }

    private fun filterRoutes(list: List<RouteSummary>, query: String): List<RouteSummary> {
        if (query.isBlank()) return list
        return list.filter { 
            it.routeName.contains(query, ignoreCase = true) || 
            it.busStatusText.contains(query, ignoreCase = true)
        }
    }

    fun start() = repo.startListeningRoutes()
    fun stop() = repo.stopListeningRoutes()
}
