package com.example.campushub

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import com.example.campushub.databinding.FragmentCourseListBinding

class CourseListFragment : Fragment() {
    private var _binding: FragmentCourseListBinding? = null
    private val binding get() = _binding!!
    private val courseViewModel: CourseViewModel by activityViewModels()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _binding = FragmentCourseListBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val courses = listOf("CSM3123 Mobile Programming", "CSM3013 Web Dev", "CSM3203 Cybersecurity")
        binding.listView.adapter = ArrayAdapter(requireContext(), android.R.layout.simple_list_item_1, courses)

        binding.listView.setOnItemClickListener { _, _, position, _ ->
            courseViewModel.selectCourse(courses[position])
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}