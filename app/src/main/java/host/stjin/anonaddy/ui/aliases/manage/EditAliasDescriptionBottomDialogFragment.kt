package host.stjin.anonaddy.ui.aliases.manage

import android.app.Dialog
import android.content.Context
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.activityViewModels
import androidx.lifecycle.lifecycleScope
import com.google.android.material.bottomsheet.BottomSheetBehavior
import com.google.android.material.bottomsheet.BottomSheetDialog
import host.stjin.anonaddy.R
import host.stjin.anonaddy.databinding.BottomsheetEditDescriptionAliasBinding
import host.stjin.anonaddy.ui.base.BaseBottomSheetDialogFragment
import host.stjin.anonaddy_shared.models.Aliases
import host.stjin.anonaddy_shared.network.NetworkResult
import kotlinx.coroutines.launch


class EditAliasDescriptionBottomDialogFragment : BaseBottomSheetDialogFragment(), View.OnClickListener {
    private val viewModel: ManageAliasViewModel by activityViewModels()
    private var aliasId: String? = null
    private var description: String? = null

    private var listener: AddEditAliasDescriptionBottomDialogListener? = null

    private var _binding: BottomsheetEditDescriptionAliasBinding? = null

    // This property is only valid between onCreateView and onDestroyView.
    private val binding get() = _binding!!

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        arguments?.let {
            aliasId = it.getString(ARG_ALIAS_ID)
            description = it.getString(ARG_DESCRIPTION)
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = BottomsheetEditDescriptionAliasBinding.inflate(inflater, container, false)
        val root = binding.root

        if (aliasId != null) {
            listener = (parentFragment as? AddEditAliasDescriptionBottomDialogListener) ?: (activity as? AddEditAliasDescriptionBottomDialogListener)

            // Set button listeners and current description
            binding.bsEditaliasAliasSaveButton.setOnClickListener(this)
            binding.bsEditaliasAliasDescTiet.setText(description)
            enableScrollableEditText(binding.bsEditaliasAliasDescTiet)
        } else {
            dismiss()
        }
        return root
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    override fun onCreateDialog(savedInstanceState: Bundle?): Dialog {
        val dialog = BottomSheetDialog(requireContext(), theme)
        configureResizableDescriptionSheet(dialog)
        return dialog
    }

    override fun onClick(p0: View?) {
        if (p0 != null) {
            if (p0.id == R.id.bs_editalias_alias_save_button) {
                save(
                    requireContext()
                )
            }
        }
    }

    private fun save(context: Context) {
        val description = binding.bsEditaliasAliasDescTiet.text.toString()

        // Animate the button to progress
        binding.bsEditaliasAliasSaveButton.startAnimation()

        viewLifecycleOwner.lifecycleScope.launch {
            editDescriptionHttp(context, description)
        }
    }

    private suspend fun editDescriptionHttp(context: Context, description: String) {
        when (val result = viewModel.updateDescriptionAlias(aliasId!!, description)) {
            is NetworkResult.Success -> {
                listener?.descriptionEdited(result.data)
            }
            is NetworkResult.Error -> {
                // Animate the button to progress
                binding.bsEditaliasAliasSaveButton.revertAnimation()

                binding.bsEditaliasAliasDescTil.error =
                    context.resources.getString(R.string.error_edit_description) + "\n" + result.error
            }
        }
    }

    // 1. Defines the listener interface with a method passing back data result.
    interface AddEditAliasDescriptionBottomDialogListener {
        fun descriptionEdited(alias: Aliases)
    }

    companion object {
        private const val ARG_ALIAS_ID = "arg_alias_id"
        private const val ARG_DESCRIPTION = "arg_description"

        fun newInstance(id: String?, description: String?): EditAliasDescriptionBottomDialogFragment {
            return EditAliasDescriptionBottomDialogFragment().apply {
                arguments = Bundle().apply {
                    putString(ARG_ALIAS_ID, id)
                    putString(ARG_DESCRIPTION, description)
                }
            }
        }
    }
}
