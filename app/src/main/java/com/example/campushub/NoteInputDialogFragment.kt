package com.example.campushub

import android.app.Dialog
import android.os.Bundle
import android.widget.EditText
import androidx.core.os.bundleOf
import androidx.fragment.app.DialogFragment
import com.google.android.material.dialog.MaterialAlertDialogBuilder

class NoteInputDialogFragment : DialogFragment() {
    companion object {
        const val REQUEST_KEY = "note_request"
        const val KEY_TEXT = "note_text"
    }

    override fun onCreateDialog(savedInstanceState: Bundle?): Dialog {
        val editText = EditText(requireContext()).apply { hint = "Type a quick note" }

        return MaterialAlertDialogBuilder(requireContext())
            .setTitle("New Note")
            .setView(editText)
            .setNegativeButton("Cancel", null)
            .setPositiveButton("Save") { _, _ ->
                parentFragmentManager.setFragmentResult(
                    REQUEST_KEY,
                    bundleOf(KEY_TEXT to editText.text.toString())
                )
            }
            .create()
    }
}