package com.example.campushub

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.os.bundleOf
import androidx.fragment.app.Fragment
import com.example.campushub.databinding.FragmentProfileBinding

class ProfileFragment : Fragment() {
    private var _binding: FragmentProfileBinding? = null
    private val binding get() = _binding!!

    companion object {
        private const val ARG_NAME = "arg_name"
        fun newInstance(name: String) = ProfileFragment().apply {
            arguments = bundleOf(ARG_NAME to name)
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _binding = FragmentProfileBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val name = requireArguments().getString(ARG_NAME, "Student")
        binding.tvWelcome.text = "Welcome, $name!"
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}