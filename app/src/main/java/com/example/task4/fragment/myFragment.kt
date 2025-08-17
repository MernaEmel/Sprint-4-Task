package com.example.task4.fragment

import android.os.Bundle
import android.util.Log
import android.view.View
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.lifecycle.viewmodel.CreationExtras
import com.example.task4.R
import com.example.task4.data.MyDatabase
import com.example.task4.viewmodel.myViewModel
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch



class myFragment:Fragment(R.layout.my_fragment) {
    private lateinit var viewModel: myViewModel
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
    val db =MyDatabase.getInstance(requireContext())
        val factory = object : ViewModelProvider.Factory{
            override fun <T : ViewModel> create(modelClass: Class<T>, extras: CreationExtras): T {
                    return super.create(modelClass, extras)
            }
        }
        viewModel = ViewModelProvider(this , factory)[myViewModel::class.java]


        ////observee
        viewModel.allProjects.observe(viewLifecycleOwner){
            projects -> Log.d("FRAGMENT_TEST","Observed LiveData Projects: $projects")

        }


        ///collect flow
        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(androidx.lifecycle.Lifecycle.State.STARTED){
                viewModel.getTaskForProject(listOf(1,2,3)).collectLatest { tasks -> Log.d("FRAGMENT_TEST","Colleted Flow Tasks: $tasks") }
            }
        }
    }
}