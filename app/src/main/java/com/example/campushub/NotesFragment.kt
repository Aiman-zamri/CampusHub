package com.example.campushub

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.example.campushub.databinding.FragmentNotesBinding

class NotesFragment : Fragment() {
    private var _binding: FragmentNotesBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _binding = FragmentNotesBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Listen for the one-off result from NoteInputDialogFragment
        parentFragmentManager.setFragmentResultListener(
            NoteInputDialogFragment.REQUEST_KEY, viewLifecycleOwner
        ) { _, bundle ->
            val note = bundle.getString(NoteInputDialogFragment.KEY_TEXT).orEmpty()
            binding.tvNoteResult.text = "Saved Note: $note"
        }

        binding.btnAddNote.setOnClickListener {
            NoteInputDialogFragment().show(parentFragmentManager, "note_dialog")
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}