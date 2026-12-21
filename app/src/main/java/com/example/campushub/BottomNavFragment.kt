package com.example.campushub

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import com.example.campushub.databinding.FragmentBottomNavBinding

class BottomNavFragment : Fragment() {
    private var _binding: FragmentBottomNavBinding? = null
    private val binding get() = _binding!!
    private val navViewModel: NavViewModel by activityViewModels()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _binding = FragmentBottomNavBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.bottomNav.setOnItemSelectedListener { item ->
            navViewModel.navigateTo(item.itemId)
            true
        }

        // Sync highlight when navigation changes from the Drawer or another button
        navViewModel.destination.observe(viewLifecycleOwner) { id ->
            if (binding.bottomNav.selectedItemId != id) {
                binding.bottomNav.selectedItemId = id
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}