package host.stjin.anonaddy.ui.aliases.manage

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.content.Intent
import android.content.res.Configuration
import android.graphics.Bitmap
import android.graphics.Canvas
import android.net.Uri
import androidx.core.net.toUri
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.HapticFeedbackConstants
import android.view.View
import android.widget.LinearLayout
import android.widget.Toast
import androidx.core.content.ContextCompat
import androidx.core.content.pm.ShortcutInfoCompat
import androidx.core.content.pm.ShortcutManagerCompat
import androidx.core.graphics.createBitmap
import androidx.core.graphics.drawable.IconCompat
import androidx.lifecycle.lifecycleScope
import app.futured.donut.DonutSection
import com.google.android.gms.wearable.Wearable
import com.google.android.material.snackbar.Snackbar
import host.stjin.anonaddy.ui.base.BaseActivity
import host.stjin.anonaddy.BuildConfig
import host.stjin.anonaddy.R
import host.stjin.anonaddy.ServiceLocator
import host.stjin.anonaddy.databinding.ActivityManageAliasBinding
import host.stjin.anonaddy.service.AliasWatcher
import host.stjin.anonaddy.ui.customviews.SectionView
import host.stjin.anonaddy.utils.AnonAddyUtils
import host.stjin.anonaddy.utils.AnonAddyUtils.getSendAddress
import host.stjin.anonaddy.utils.InsetUtils
import host.stjin.anonaddy.utils.MaterialDialogHelper
import host.stjin.anonaddy.utils.SnackbarHelper
import host.stjin.anonaddy_shared.AddyIoApp
import host.stjin.anonaddy_shared.managers.SettingsManager
import host.stjin.anonaddy_shared.models.Aliases
import host.stjin.anonaddy_shared.models.LOGIMPORTANCE
import host.stjin.anonaddy_shared.network.NetworkResult
import host.stjin.anonaddy_shared.utils.DateTimeUtils
import host.stjin.anonaddy_shared.utils.LoggingHelper
import kotlinx.coroutines.launch


import androidx.activity.viewModels

class ManageAliasActivity : BaseActivity(),
    EditAliasDescriptionBottomDialogFragment.AddEditAliasDescriptionBottomDialogListener,
    EditAliasLabelsBottomDialogFragment.AddEditAliasLabelsBottomDialogListener,
    EditAliasFromNameBottomDialogFragment.AddEditAliasFromNameBottomDialogListener,
    EditAliasRecipientsBottomDialogFragment.AddEditAliasRecipientsBottomDialogListener,
    EditAliasSendMailRecipientBottomDialogFragment.AddEditAliasSendMailRecipientBottomDialogListener {
    private val viewModel: ManageAliasViewModel by viewModels()

    private lateinit var aliasWatcher: AliasWatcher

    private var shouldRefreshOnFinish = false

    private var editAliasDescriptionBottomDialogFragment: EditAliasDescriptionBottomDialogFragment? = null
    private var editAliasLabelsBottomDialogFragment: EditAliasLabelsBottomDialogFragment? = null

    private var editAliasFromNameBottomDialogFragment: EditAliasFromNameBottomDialogFragment? = null

    private var editAliasRecipientsBottomDialogFragment: EditAliasRecipientsBottomDialogFragment? = null

    private var editAliasSendMailRecipientBottomDialogFragment: EditAliasSendMailRecipientBottomDialogFragment? = null

    private var alias: Aliases? = null
        set(value) {
            field = value
            value?.let { updateUi(it) }
        }

    private var forceSwitch = false

    private var shouldDeactivateThisAlias = false

    // This value is here to keep track if the activity to which we return on finishWithUpdate should update its data.
    // Basically, whenever some information is changed we flip the boolean to true.
    private lateinit var binding: ActivityManageAliasBinding

    private lateinit var restoreAliasSnackbar: Snackbar

    private lateinit var deleteAliasSnackbar: Snackbar

    private lateinit var forgetAliasSnackbar: Snackbar

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityManageAliasBinding.inflate(layoutInflater)
        InsetUtils.applyBottomInset(binding.activityManageAliasLL1)

        val view = binding.root
        // Since this activity can be directly launched, set the dark mode.
        checkForDarkModeAndSetFlags()
        setContentView(view)

        setupToolbar(
            R.string.edit_alias,
            binding.activityManageAliasNSV,
            binding.activityManageAliasToolbar,
            R.drawable.ic_email_at
        )

        setRefreshLayout()

        aliasWatcher = AliasWatcher(this)

        val intent = intent
        val b = intent.extras
        if (b?.getString("alias_id") != null) {
            // Intents
            val aliasId = b.getString("alias_id")

            // Used in ActionReceiver
            shouldDeactivateThisAlias = b.getBoolean("shouldDeactivateThisAlias", false)

            if (aliasId == null) {
                finish()
                return
            }
            setPage(aliasId)
        } else if (b?.getString("android.app.appsearch.extra.DOCUMENT_ID") != null) {
            // AppSearch system search result extra
            val aliasId = b.getString("android.app.appsearch.extra.DOCUMENT_ID")
            if (aliasId == null) {
                finish()
                return
            }
            setPage(aliasId)
        } else if (intent.action != null) {
            // URIs (addy://alias/{id} or /deactivate)
            val data: Uri? = intent?.data
            if (data?.scheme == "addy" && data.host == "alias") {
                val aliasId = data.lastPathSegment
                if (!aliasId.isNullOrEmpty()) {
                    setPage(aliasId)
                } else {
                    finish()
                }
            } else if (data.toString().contains("/deactivate")) {
                val aliasId = data.toString().substringAfter("deactivate/").substringBefore("?")
                shouldDeactivateThisAlias = true
                setPage(aliasId)
            }
        }
    }

    private fun setOnClickListeners() {

        binding.activityManageAliasGeneralActions.activityManageAliasActiveSwitchLayout.setOnLayoutClickedListener {
            forceSwitch = true
            binding.activityManageAliasGeneralActions.activityManageAliasActiveSwitchLayout.setSwitchChecked(!binding.activityManageAliasGeneralActions.activityManageAliasActiveSwitchLayout.getSwitchChecked())
        }


        binding.activityManageAliasGeneralActions.activityManageAliasWatchSwitchLayout.setOnLayoutClickedListener {
            forceSwitch = true
            binding.activityManageAliasGeneralActions.activityManageAliasWatchSwitchLayout.setSwitchChecked(!binding.activityManageAliasGeneralActions.activityManageAliasWatchSwitchLayout.getSwitchChecked())
        }

        binding.activityManageAliasGeneralActions.activityManageAliasLimitAttachedRecipientsSwitchLayout.setOnLayoutClickedListener {
            forceSwitch = true
            binding.activityManageAliasGeneralActions.activityManageAliasLimitAttachedRecipientsSwitchLayout.setSwitchChecked(!binding.activityManageAliasGeneralActions.activityManageAliasLimitAttachedRecipientsSwitchLayout.getSwitchChecked())
        }

        binding.activityManageAliasGeneralActions.activityManageAliasLabelsEdit.setOnLayoutClickedListener {
            if (editAliasLabelsBottomDialogFragment?.isAdded != true && supportFragmentManager.findFragmentByTag("editAliasLabelsBottomDialogFragment") == null) {
                editAliasLabelsBottomDialogFragment?.show(
                    supportFragmentManager,
                    "editAliasLabelsBottomDialogFragment"
                )
            }
        }

        binding.activityManageAliasGeneralActions.activityManageAliasDescEdit.setOnLayoutClickedListener {
            if (editAliasDescriptionBottomDialogFragment?.isAdded != true && supportFragmentManager.findFragmentByTag("editAliasDescriptionBottomDialogFragment") == null) {
                editAliasDescriptionBottomDialogFragment?.show(
                    supportFragmentManager,
                    "editAliasDescriptionBottomDialogFragment"
                )
            }
        }

        binding.activityManageAliasGeneralActions.activityManageAliasRecipientsEdit.setOnLayoutClickedListener {
            if (editAliasRecipientsBottomDialogFragment?.isAdded != true && supportFragmentManager.findFragmentByTag("editAliasRecipientsBottomDialogFragment") == null) {
                editAliasRecipientsBottomDialogFragment?.show(
                    supportFragmentManager,
                    "editAliasRecipientsBottomDialogFragment"
                )
            }
        }

        binding.activityManageAliasGeneralActions.activityManageAliasFromNameEdit.setOnLayoutClickedListener {
            if (editAliasFromNameBottomDialogFragment?.isAdded != true && supportFragmentManager.findFragmentByTag("editAliasFromNameBottomDialogFragment") == null) {
                editAliasFromNameBottomDialogFragment?.show(
                    supportFragmentManager,
                    "editAliasFromNameBottomDialogFragment"
                )
            }
        }

        binding.activityManageAliasGeneralActions.activityManageAliasDelete.setOnLayoutClickedListener { deleteAlias() }

        binding.activityManageAliasGeneralActions.activityManageAliasForget.setOnLayoutClickedListener { forgetAlias() }

        binding.activityManageAliasGeneralActions.activityManageAliasRestore.setOnLayoutClickedListener { restoreAlias() }

        binding.activityManageAliasCopy.setOnClickListener {
            val clipboard: ClipboardManager =
                this.getSystemService(CLIPBOARD_SERVICE) as ClipboardManager
            val clip = ClipData.newPlainText("alias", binding.activityManageAliasEmail.text)
            clipboard.setPrimaryClip(clip)
            SnackbarHelper.createSnackbar(this, this.resources.getString(R.string.copied_alias), binding.activityManageAliasCL).show()
        }

        binding.activityManageAliasSend.setOnClickListener {
            if (editAliasSendMailRecipientBottomDialogFragment?.isAdded != true && supportFragmentManager.findFragmentByTag("editAliasSendMailRecipientBottomDialogFragment") == null) {
                editAliasSendMailRecipientBottomDialogFragment?.show(
                    supportFragmentManager,
                    "editAliasSendMailRecipientBottomDialogFragment"
                )
            }
        }
    }

    override fun finish() {
        val resultIntent = Intent()
        resultIntent.putExtra("shouldRefresh", shouldRefreshOnFinish)
        setResult(RESULT_OK, resultIntent)
        super.finish()
    }

    override fun labelsEdited() {
        shouldRefreshOnFinish = true
        (supportFragmentManager.findFragmentByTag("editAliasLabelsBottomDialogFragment") as? EditAliasLabelsBottomDialogFragment
            ?: editAliasLabelsBottomDialogFragment)?.takeIf { it.isAdded }?.dismissAllowingStateLoss()

        // Fetch alias again since we updated labels
        lifecycleScope.launch {
            getAliasInfo(this@ManageAliasActivity.alias!!.id)
        }
    }

    override fun descriptionEdited(alias: Aliases) {
        shouldRefreshOnFinish = true
        (supportFragmentManager.findFragmentByTag("editAliasDescriptionBottomDialogFragment") as? EditAliasDescriptionBottomDialogFragment
            ?: editAliasDescriptionBottomDialogFragment)?.takeIf { it.isAdded }?.dismissAllowingStateLoss()

        // Do this last, will trigger updateUI as well as re-init editAliasDescriptionBottomDialogFragment
        this.alias = alias
    }

    override fun fromNameEdited(alias: Aliases) {
        shouldRefreshOnFinish = true
        (supportFragmentManager.findFragmentByTag("editAliasFromNameBottomDialogFragment") as? EditAliasFromNameBottomDialogFragment
            ?: editAliasFromNameBottomDialogFragment)?.takeIf { it.isAdded }?.dismissAllowingStateLoss()

        // Do this last, will trigger updateUI as well as re-init editAliasFromNameBottomDialogFragment
        this.alias = alias
    }

    override fun recipientsEdited(alias: Aliases) {
        // This changes the last updated time of the alias which is being shown in the recyclerview in the aliasesFragment.
        // So we update the list when coming back
        shouldRefreshOnFinish = true
        (supportFragmentManager.findFragmentByTag("editAliasRecipientsBottomDialogFragment") as? EditAliasRecipientsBottomDialogFragment
            ?: editAliasRecipientsBottomDialogFragment)?.takeIf { it.isAdded }?.dismissAllowingStateLoss()

        // Do this last, will trigger updateUI as well as re-init editAliasDescriptionBottomDialogFragment
        this.alias = alias
    }

    override fun bulkRecipientsEdited(recipientIds: ArrayList<String>) {
        // Not used in single alias management
    }

    override fun onPressSend(toString: String) {
        // Get recipients
        val recipients = alias?.let { getSendAddress(toString, it) }

        // In case some email apps do not receive EXTRA_EMAIL properly. Copy the email addresses to clipboard as well
        onPressCopy(toString)

        val intent = AnonAddyUtils.buildEmailIntent(recipients = recipients)
        if (intent.resolveActivity(packageManager) != null) {
            AnonAddyUtils.sendEmail(this, intent, this.resources.getString(R.string.send_mail), supportFragmentManager)
        }
        (supportFragmentManager.findFragmentByTag("editAliasSendMailRecipientBottomDialogFragment") as? EditAliasSendMailRecipientBottomDialogFragment
            ?: editAliasSendMailRecipientBottomDialogFragment)?.takeIf { it.isAdded }?.dismissAllowingStateLoss()
    }

    override fun onPressCopy(toString: String) {
        // Get recipients
        val recipients = alias?.let { getSendAddress(toString, it) }

        // In case some email apps do not receive EXTRA_EMAIL properly. Copy the email addresses to clipboard as well
        val clipboard: ClipboardManager =
            this.getSystemService(CLIPBOARD_SERVICE) as ClipboardManager
        val clip = ClipData.newPlainText("recipients", recipients?.joinToString(";"))
        clipboard.setPrimaryClip(clip)
        Toast.makeText(this, this.resources.getString(R.string.copied_recipients), Toast.LENGTH_LONG).show()
        (supportFragmentManager.findFragmentByTag("editAliasSendMailRecipientBottomDialogFragment") as? EditAliasSendMailRecipientBottomDialogFragment
            ?: editAliasSendMailRecipientBottomDialogFragment)?.takeIf { it.isAdded }?.dismissAllowingStateLoss()
    }

    private fun setRefreshLayout() {
        binding.activityManageAliasSwiperefresh.setOnRefreshListener {
            binding.activityManageAliasSwiperefresh.isRefreshing = true

            alias?.let { setPage(it.id) }
        }
    }

    private fun getBitmapFromView(view: View): Bitmap {
        val bitmap = createBitmap(view.width, view.height)
        val canvas = Canvas(bitmap)
        view.draw(canvas)
        return bitmap
    }

    private fun addAliasAsShortcut() {
        val encryptedSettingsManager = ServiceLocator.encryptedSettingsManager
        if (!encryptedSettingsManager.getSettingsBool(SettingsManager.PREFS.PRIVACY_MODE)) {
            val aliasObj = alias ?: return

            val intent = Intent(this, ManageAliasActivity::class.java).apply {
                action = Intent.ACTION_VIEW
                data = "addy://alias/${aliasObj.id}".toUri()
                putExtra("alias_id", aliasObj.id)
                flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TOP
            }

            val bitmap = getBitmapFromView(binding.activityManageAliasChart)
            val icon = IconCompat.createWithBitmap(bitmap)

            val longLabel = if (!aliasObj.description.isNullOrBlank()) {
                "${aliasObj.email} (${aliasObj.description})"
            } else {
                aliasObj.email
            }

            val shortcut = ShortcutInfoCompat.Builder(this, "alias_${aliasObj.id}")
                .setShortLabel(aliasObj.email)
                .setLongLabel(longLabel)
                .setIcon(icon)
                .setIntent(intent)
                .setLongLived(true)
                .setCategories(setOf("host.stjin.anonaddy.category.ALIAS"))
                .build()

            try {
                ShortcutManagerCompat.pushDynamicShortcut(this, shortcut)
            } catch (exception: Throwable) {
                LoggingHelper(this).addLog(
                    LOGIMPORTANCE.WARNING.int,
                    "Failed to add alias shortcut: ${exception.message}",
                    "ManageAliasActivity.addAliasAsShortcut",
                    null
                )
            }
        }
    }

    private fun setPage(aliasId: String) {
        /**
         * This activity can be called by an URI or Widget/Notification Intent.
         * Protect this part
         */
        lifecycleScope.launch {
            isAuthenticated { isAuthenticated ->
                if (isAuthenticated) {
                    setPageInfo(aliasId)
                }
            }
        }

    }

    private fun setPageInfo(aliasId: String) {
        // Get the alias
        lifecycleScope.launch {
            getAliasInfo(aliasId)
            loadNodes()
        }
    }

    private fun loadNodes() {
        if (BuildConfig.FLAVOR == "gplay") {
            try {
                val nodeClient = Wearable.getNodeClient(this)
                nodeClient.connectedNodes.addOnSuccessListener { nodes ->
                    // Send a message to all connected nodes
                    // Nodes with the app installed will receive this message and open the ManageAliasActivity
                    if (nodes.any()) {
                        if (this@ManageAliasActivity.alias != null) {
                            toolbarSetSecondAction(binding.activityManageAliasToolbar, R.drawable.ic_send_to_device_watch) {
                                if (nodes.size > 1) {
                                    val nodeListItems = arrayListOf<CharSequence>()
                                    nodes.forEach { nodeListItems.add(it.displayName) }
                                    val nodeListItemsCS: Array<CharSequence> = nodeListItems.toArray(arrayOfNulls<CharSequence>(nodeListItems.size))

                                    val materialDialog = MaterialDialogHelper.showMaterialDialog(
                                        context = this@ManageAliasActivity,
                                        title = resources.getString(R.string.select_wearable_device),
                                        icon = R.drawable.ic_device_watch,
                                        neutralButtonText = resources.getString(R.string.cancel),
                                    )

                                    materialDialog.setSingleChoiceItems(
                                        nodeListItemsCS,
                                        -1
                                    ) { dialog, which ->
                                        sendToWearableNode(nodes[which].id)
                                        dialog.dismiss()
                                    }
                                    materialDialog.show()
                                } else {
                                    sendToWearableNode(nodes[0].id)
                                }
                            }
                        }

                    }
                }
            } catch (ex: Exception) {
                LoggingHelper(this).addLog(LOGIMPORTANCE.WARNING.int, ex.toString(), "loadNodes", null)
            }
        }
    }

    private fun sendToWearableNode(nodeId: String) {
        Wearable.getMessageClient(this)
            .sendMessage(nodeId, "/showAlias", this@ManageAliasActivity.alias!!.id.toByteArray())
        SnackbarHelper.createSnackbar(
            this,
            this.resources.getString(R.string.check_your_wearable),
            binding.activityManageAliasCL
        ).show()
    }

    private fun setChart(forwarded: Float, replied: Float, blocked: Float, sent: Float) {
        val listOfDonutSection: ArrayList<DonutSection> = arrayListOf()
        // DONUT

        // If there are no statistics, sent the emptyDonut value to 1 so that a donut can be drawn
        val emptyDonut = if (forwarded == 0f &&
            replied == 0f &&
            sent == 0f &&
            blocked == 0f
        ) 1 else 0

        val section1 = DonutSection(
            name = binding.activityManageAliasChart.context.resources.getQuantityString(R.plurals.d_forwarded, forwarded.toInt(), forwarded.toInt()),
            color = ContextCompat.getColor(this, R.color.portalOrange),
            amount = forwarded + emptyDonut
        )
        // Always show section 1
        listOfDonutSection.add(section1)

        if (replied > 0) {
            val section2 = DonutSection(
                name = binding.activityManageAliasChart.context.resources.getQuantityString(R.plurals.d_replied, replied.toInt(), replied.toInt()),
                color = ContextCompat.getColor(this, R.color.portalBlue),
                amount = replied
            )
            listOfDonutSection.add(section2)
        }

        if (sent > 0) {
            val section3 = DonutSection(
                name = binding.activityManageAliasChart.context.resources.getQuantityString(R.plurals.d_sent, sent.toInt(), sent.toInt()),
                color = ContextCompat.getColor(this, R.color.easternBlue),
                amount = sent
            )
            listOfDonutSection.add(section3)
        }

        if (blocked > 0) {
            val section4 = DonutSection(
                name = binding.activityManageAliasChart.context.resources.getQuantityString(R.plurals.d_blocked, blocked.toInt(), blocked.toInt()),
                color = ContextCompat.getColor(this, R.color.softRed),
                amount = blocked
            )
            listOfDonutSection.add(section4)
        }
        binding.activityManageAliasChart.cap = listOfDonutSection.sumOf { it.amount.toInt() }.toFloat()

        // Sort the list by amount so that the biggest number will fill the whole ring
        binding.activityManageAliasChart.submitData(listOfDonutSection.sortedBy { it.amount })
        // DONUT

        binding.activityManageAliasForwardedCount.text = this.resources.getQuantityString(R.plurals.d_forwarded, forwarded.toInt(), forwarded.toInt())
        binding.activityManageAliasRepliesBlockedCount.text = this.resources.getQuantityString(R.plurals.d_blocked, blocked.toInt(), blocked.toInt())
        binding.activityManageAliasSentCount.text = this.resources.getQuantityString(R.plurals.d_sent, sent.toInt(), sent.toInt())
        binding.activityManageAliasRepliedCount.text = this.resources.getQuantityString(R.plurals.d_replied, replied.toInt(), replied.toInt())
    }

    private fun setOnSwitchChangeListeners() {
        binding.activityManageAliasGeneralActions.activityManageAliasActiveSwitchLayout.setOnSwitchCheckedChangedListener { compoundButton, checked -> // Using forceswitch can toggle onCheckedChangeListener programmatically without having to press the actual switch
            if (compoundButton.isPressed || forceSwitch) {
                forceSwitch = false
                if (checked) {
                    binding.activityManageAliasGeneralActions.activityManageAliasActiveSwitchLayout.showProgressBar(true)
                    shouldRefreshOnFinish = true
                    lifecycleScope.launch {
                        activateAlias()
                    }
                } else if (!shouldDeactivateThisAlias && ServiceLocator.settingsManager.getSettingsBool(SettingsManager.PREFS.CONFIRM_ALIAS_DEACTIVATION)) {
                    MaterialDialogHelper.showMaterialDialog(
                        context = this@ManageAliasActivity,
                        title = resources.getString(R.string.deactivate_alias),
                        message = resources.getString(R.string.deactivate_alias_confirmation_desc),
                        icon = R.drawable.ic_circle_check,
                        positiveButtonText = resources.getString(R.string.deactivate_alias),
                        positiveButtonAction = {
                            binding.activityManageAliasGeneralActions.activityManageAliasActiveSwitchLayout.showProgressBar(true)
                            shouldRefreshOnFinish = true
                            lifecycleScope.launch {
                                deactivateAlias()
                            }
                        },
                        negativeButtonText = resources.getString(R.string.cancel),
                        negativeButtonAction = {
                            binding.activityManageAliasGeneralActions.activityManageAliasActiveSwitchLayout.setSwitchChecked(true)
                        }
                    ).setOnCancelListener {
                        binding.activityManageAliasGeneralActions.activityManageAliasActiveSwitchLayout.setSwitchChecked(true)
                    }.show()
                } else {
                    binding.activityManageAliasGeneralActions.activityManageAliasActiveSwitchLayout.showProgressBar(true)
                    shouldRefreshOnFinish = true
                    lifecycleScope.launch {
                        deactivateAlias()
                    }
                }
            }
        }


        binding.activityManageAliasGeneralActions.activityManageAliasWatchSwitchLayout.setOnSwitchCheckedChangedListener { compoundButton, checked ->
            // Using forceswitch can toggle onCheckedChangeListener programmatically without having to press the actual switch
            if (compoundButton.isPressed || forceSwitch) {
                forceSwitch = false
                shouldRefreshOnFinish = true
                if (checked) {
                    // In case the alias could not be added to watchlist, the switch will be reverted
                    binding.activityManageAliasGeneralActions.activityManageAliasWatchSwitchLayout.setSwitchChecked(
                        aliasWatcher.addAliasToWatch(
                            this@ManageAliasActivity.alias!!.id
                        )
                    )

                } else {
                    aliasWatcher.removeAliasToWatch(this@ManageAliasActivity.alias!!.id)
                }
            }
        }

        binding.activityManageAliasGeneralActions.activityManageAliasLimitAttachedRecipientsSwitchLayout.setOnSwitchCheckedChangedListener { compoundButton, checked -> // Using forceswitch can toggle onCheckedChangeListener programmatically without having to press the actual switch
            if (compoundButton.isPressed || forceSwitch) {
                binding.activityManageAliasGeneralActions.activityManageAliasLimitAttachedRecipientsSwitchLayout.showProgressBar(true)
                forceSwitch = false
                shouldRefreshOnFinish = true
                if (checked) {
                    lifecycleScope.launch {
                        enableAttachedRecipientsOnly()
                    }
                } else {
                    lifecycleScope.launch {
                        disableAttachedRecipientsOnly()
                    }
                }
            }
        }

    }

    private suspend fun deactivateAlias() {
        val result = viewModel.deactivateAlias(this@ManageAliasActivity.alias!!.id)
        binding.activityManageAliasGeneralActions.activityManageAliasActiveSwitchLayout.showProgressBar(false)
        if (result is NetworkResult.Success) {
            this.alias!!.active = false
            shouldRefreshOnFinish = true
            updateUi(this.alias!!)

            if (shouldDeactivateThisAlias) {
                shouldDeactivateThisAlias = false
                SnackbarHelper.createSnackbar(
                    this,
                    this.resources.getString(R.string.alias_deactivated),
                    binding.activityManageAliasCL
                ).show()
            }

        } else {
            val error = (result as? NetworkResult.Error)?.error
            binding.activityManageAliasGeneralActions.activityManageAliasActiveSwitchLayout.setSwitchChecked(true)
            SnackbarHelper.createSnackbar(
                this,
                this.resources.getString(R.string.error_edit_active) + "\n" + error,
                binding.activityManageAliasCL,
                LoggingHelper.LOGFILES.DEFAULT
            ).show()
        }
    }

    private suspend fun activateAlias() {
        val result = viewModel.activateAlias(this@ManageAliasActivity.alias!!.id)
        binding.activityManageAliasGeneralActions.activityManageAliasActiveSwitchLayout.showProgressBar(false)
        if (result is NetworkResult.Success) {
            this.alias = result.data
            shouldRefreshOnFinish = true
        } else {
            val error = (result as? NetworkResult.Error)?.error
            binding.activityManageAliasGeneralActions.activityManageAliasActiveSwitchLayout.setSwitchChecked(false)
            SnackbarHelper.createSnackbar(
                this,
                this.resources.getString(R.string.error_edit_active) + "\n" + error,
                binding.activityManageAliasCL,
                LoggingHelper.LOGFILES.DEFAULT
            ).show()
        }
    }

    private suspend fun unpinAlias() {
        binding.activityManageAliasToolbar.customToolbarOneHandedActionProgressbar.visibility = View.VISIBLE
        val result = viewModel.unpinAlias(this@ManageAliasActivity.alias!!.id)
        binding.activityManageAliasGeneralActions.activityManageAliasActiveSwitchLayout.showProgressBar(false)
        binding.activityManageAliasToolbar.customToolbarOneHandedActionProgressbar.visibility = View.GONE
        if (result is NetworkResult.Success) {
            this.alias!!.pinned = false
            shouldRefreshOnFinish = true
            binding.activityManageAliasToolbar.customToolbarOneHandedActionButton.performHapticFeedback(HapticFeedbackConstants.LONG_PRESS)
            updateUi(this.alias!!)

            if (shouldDeactivateThisAlias) {
                shouldDeactivateThisAlias = false
                SnackbarHelper.createSnackbar(
                    this,
                    this.resources.getString(R.string.alias_deactivated),
                    binding.activityManageAliasCL
                ).show()
            }

        } else {
            val error = (result as? NetworkResult.Error)?.error
            binding.activityManageAliasGeneralActions.activityManageAliasActiveSwitchLayout.setSwitchChecked(true)
            SnackbarHelper.createSnackbar(
                this,
                this.resources.getString(R.string.error_edit_pinned) + "\n" + error,
                binding.activityManageAliasCL,
                LoggingHelper.LOGFILES.DEFAULT
            ).show()
        }
    }

    private suspend fun pinAlias() {
        binding.activityManageAliasToolbar.customToolbarOneHandedActionProgressbar.visibility = View.VISIBLE
        val result = viewModel.pinAlias(this@ManageAliasActivity.alias!!.id)
        binding.activityManageAliasToolbar.customToolbarOneHandedActionProgressbar.visibility = View.GONE
        if (result is NetworkResult.Success) {
            this.alias = result.data
            shouldRefreshOnFinish = true
            binding.activityManageAliasToolbar.customToolbarOneHandedActionButton.performHapticFeedback(HapticFeedbackConstants.LONG_PRESS)
        } else {
            val error = (result as? NetworkResult.Error)?.error
            binding.activityManageAliasGeneralActions.activityManageAliasActiveSwitchLayout.setSwitchChecked(false)
            SnackbarHelper.createSnackbar(
                this,
                this.resources.getString(R.string.error_edit_pinned) + "\n" + error,
                binding.activityManageAliasCL,
                LoggingHelper.LOGFILES.DEFAULT
            ).show()
        }
    }

    private suspend fun disableAttachedRecipientsOnly() {
        val result = viewModel.deactivateAttachedRecipientsOnly(this@ManageAliasActivity.alias!!.id)
        binding.activityManageAliasGeneralActions.activityManageAliasLimitAttachedRecipientsSwitchLayout.showProgressBar(false)
        if (result is NetworkResult.Success) {
            this.alias!!.attached_recipients_only = false
            shouldRefreshOnFinish = true
            updateUi(this.alias!!)
        } else {
            val error = (result as? NetworkResult.Error)?.error
            binding.activityManageAliasGeneralActions.activityManageAliasLimitAttachedRecipientsSwitchLayout.setSwitchChecked(true)
            SnackbarHelper.createSnackbar(
                this,
                this.resources.getString(R.string.error_edit_active) + "\n" + error,
                binding.activityManageAliasCL,
                LoggingHelper.LOGFILES.DEFAULT
            ).show()
        }
    }

    private suspend fun enableAttachedRecipientsOnly() {
        val result = viewModel.activateAttachedRecipientsOnly(this@ManageAliasActivity.alias!!.id)
        binding.activityManageAliasGeneralActions.activityManageAliasLimitAttachedRecipientsSwitchLayout.showProgressBar(false)
        if (result is NetworkResult.Success) {
            this.alias = result.data
            shouldRefreshOnFinish = true
        } else {
            val error = (result as? NetworkResult.Error)?.error
            binding.activityManageAliasGeneralActions.activityManageAliasLimitAttachedRecipientsSwitchLayout.setSwitchChecked(false)
            SnackbarHelper.createSnackbar(
                this,
                this.resources.getString(R.string.error_edit_active) + "\n" + error,
                binding.activityManageAliasCL,
                LoggingHelper.LOGFILES.DEFAULT
            ).show()
        }
    }

    private fun restoreAlias() {
        MaterialDialogHelper.aliasRestoreDialog(
            context = this
        ) {
            restoreAliasSnackbar = SnackbarHelper.createSnackbar(
                this,
                this.resources.getString(R.string.restoring_alias),
                binding.activityManageAliasCL,
                length = Snackbar.LENGTH_INDEFINITE
            )
            restoreAliasSnackbar.show()
            lifecycleScope.launch {
                restoreAliasHttpRequest(this@ManageAliasActivity.alias!!.id, this@ManageAliasActivity)
            }
        }
    }

    private fun deleteAlias() {
        MaterialDialogHelper.aliasDeleteDialog(
            context = this
        ) {
            deleteAliasSnackbar = SnackbarHelper.createSnackbar(
                this,
                this.resources.getString(R.string.deleting_alias),
                binding.activityManageAliasCL,
                length = Snackbar.LENGTH_INDEFINITE
            )
            deleteAliasSnackbar.show()
            lifecycleScope.launch {
                deleteAliasHttpRequest(this@ManageAliasActivity.alias!!.id, this@ManageAliasActivity)
            }
        }
    }

    private fun forgetAlias() {
        MaterialDialogHelper.aliasForgetDialog(
            context = this
        ) {
            forgetAliasSnackbar = SnackbarHelper.createSnackbar(
                this,
                this.resources.getString(R.string.forgetting_alias),
                binding.activityManageAliasCL,
                length = Snackbar.LENGTH_INDEFINITE
            )
            forgetAliasSnackbar.show()
            lifecycleScope.launch {
                forgetAliasHttpRequest(this@ManageAliasActivity.alias!!.id, this@ManageAliasActivity)
            }
        }
    }

    private suspend fun deleteAliasHttpRequest(id: String, context: Context) {
        val result = viewModel.deleteAlias(id)
        if (result is NetworkResult.Success) {
            deleteAliasSnackbar.dismiss()
            shouldRefreshOnFinish = true
            ServiceLocator.aliasSearchManager.deindexAlias(id)
            finish()
        } else {
            val error = (result as? NetworkResult.Error)?.error
            SnackbarHelper.createSnackbar(
                this,
                context.resources.getString(
                    R.string.s_s,
                    context.resources.getString(R.string.error_deleting_alias), error
                ),
                binding.activityManageAliasCL,
                LoggingHelper.LOGFILES.DEFAULT
            ).show()
        }
    }

    private suspend fun forgetAliasHttpRequest(id: String, context: Context) {
        val result = viewModel.forgetAlias(id)
        if (result is NetworkResult.Success) {
            forgetAliasSnackbar.dismiss()
            shouldRefreshOnFinish = true
            ServiceLocator.aliasSearchManager.deindexAlias(id)
            finish()
        } else {
            val error = (result as? NetworkResult.Error)?.error
            SnackbarHelper.createSnackbar(
                this,
                context.resources.getString(
                    R.string.s_s,
                    context.resources.getString(R.string.error_forgetting_alias), error
                ),
                binding.activityManageAliasCL,
                LoggingHelper.LOGFILES.DEFAULT
            ).show()
        }
    }

    private suspend fun restoreAliasHttpRequest(id: String, context: Context) {
        val result = viewModel.restoreAlias(id)
        if (result is NetworkResult.Success) {
            restoreAliasSnackbar.dismiss()
            shouldRefreshOnFinish = true
            this.alias = result.data
            ServiceLocator.aliasSearchManager.indexAlias(result.data)
        } else {
            val error = (result as? NetworkResult.Error)?.error
            SnackbarHelper.createSnackbar(
                this,
                context.resources.getString(
                    R.string.s_s,
                    context.resources.getString(R.string.error_restoring_alias), error
                ),
                binding.activityManageAliasCL,
                LoggingHelper.LOGFILES.DEFAULT
            ).show()
        }
    }

    private suspend fun getAliasInfo(id: String) {
        val result = viewModel.getAlias(id)
        if (result is NetworkResult.Success) {
            // Triggers updateUi
            this.alias = result.data
        } else {
            val error = (result as? NetworkResult.Error)?.error
            SnackbarHelper.createSnackbar(
                this,
                this.resources.getString(R.string.error_obtaining_alias) + "\n" + error,
                binding.activityManageAliasCL
            ).show()

            // Show error animations
            binding.activityManageAliasSettingsLL.visibility = View.GONE
            binding.animationFragment.playAnimation(false, R.drawable.ic_loading_logo_error)
        }
        binding.activityManageAliasSwiperefresh.isRefreshing = false
    }

    private fun updateUi(alias: Aliases) {
        lifecycleScope.launch {
            ServiceLocator.aliasSearchManager.indexAlias(alias)
        }

        // Set the AliasShortcut here, to make sure the donut is rendered
        Handler(Looper.getMainLooper()).postDelayed({
            // Unauthenticated, clear settings
            addAliasAsShortcut()
        }, binding.activityManageAliasChart.animationDurationMs)

        // Set email in textview
        binding.activityManageAliasEmail.text = alias.email

        editAliasSendMailRecipientBottomDialogFragment = EditAliasSendMailRecipientBottomDialogFragment.newInstance(alias.email)

        /**
         * CHART
         */

        // Update chart
        setChart(
            alias.emails_forwarded.toFloat(),
            alias.emails_replied.toFloat(),
            alias.emails_blocked.toFloat(),
            alias.emails_sent.toFloat()
        )

        /**
         *  SWITCH STATUS
         */

        // Set switch status
        binding.activityManageAliasGeneralActions.activityManageAliasActiveSwitchLayout.setSwitchChecked(alias.active)
        binding.activityManageAliasGeneralActions.activityManageAliasActiveSwitchLayout.setTitle(
            if (alias.active) resources.getString(R.string.alias_activated) else resources.getString(
                R.string.alias_deactivated
            )
        )

        // Set watch switch status
        binding.activityManageAliasGeneralActions.activityManageAliasWatchSwitchLayout.setSwitchChecked(
            aliasWatcher.getAliasesToWatch().contains(this@ManageAliasActivity.alias!!.id)
        )

        // Set watch switch status
        binding.activityManageAliasGeneralActions.activityManageAliasLimitAttachedRecipientsSwitchLayout.setSwitchChecked(alias.attached_recipients_only)


        /**
         * LAYOUT
         */

        // This layout only contains SectionViews
        val layout =
            findViewById<View>(R.id.activity_manage_alias_general_actions) as LinearLayout
        if (alias.deleted_at != null) {
            // Aliasdeleted is not null, thus deleted. disable all the layouts and alpha them

            // Show restore and hide delete
            binding.activityManageAliasGeneralActions.activityManageAliasRestore.visibility = View.VISIBLE
            binding.activityManageAliasGeneralActions.activityManageAliasForget.visibility = View.VISIBLE
            binding.activityManageAliasGeneralActions.activityManageAliasDelete.visibility = View.GONE
            for (i in 0 until layout.childCount) {
                val child = layout.getChildAt(i)

                // As the childs are only sections, cast and set enabled state
                // Do not disable the restore button. So disabled everything except the activity_manage_alias_restore
                if (child.id != R.id.activity_manage_alias_restore && child.id != R.id.activity_manage_alias_forget) {
                    (child as SectionView).setLayoutEnabled(false)
                }
            }
        } else {
            // Show delete and hide restore
            binding.activityManageAliasGeneralActions.activityManageAliasRestore.visibility = View.GONE
            binding.activityManageAliasGeneralActions.activityManageAliasDelete.visibility = View.VISIBLE
            binding.activityManageAliasGeneralActions.activityManageAliasForget.visibility = View.VISIBLE

            // As the childs are only sections, cast and set enabled state
            // Aliasdeleted is null, thus not deleted. enable all the layouts
            for (i in 0 until layout.childCount) {
                val child = layout.getChildAt(i)

                (child as SectionView).setLayoutEnabled(true)
            }
        }

        /**
         * RECIPIENTS
         */

        // Set recipients
        var recipients: String
        var count = 0
        if (alias.recipients != null && alias.recipients!!.isNotEmpty()) {
            // get the first 2 recipients and list them

            val buf = StringBuilder()
            for (recipient in alias.recipients!!) {
                if (count < 2) {
                    if (buf.isNotEmpty()) {
                        buf.append("\n")
                    }
                    buf.append(recipient.email)
                    count++
                }
            }
            recipients = buf.toString()

            // Check if there are more than 2 recipients in the list
            if (alias.recipients!!.size > 2) {
                // If this is the case add a "x more" on the third rule
                // X is the total amount minus the 2 listed above
                recipients += "\n"
                recipients += this.resources.getString(
                    R.string._more,
                    alias.recipients!!.size - 2
                )
            }
        } else {
            recipients = this.resources.getString(
                R.string.default_recipient
            )
        }

        binding.activityManageAliasGeneralActions.activityManageAliasRecipientsEdit.setDescription(recipients)


        // Initialise the bottomdialog
        editAliasRecipientsBottomDialogFragment =
            EditAliasRecipientsBottomDialogFragment.newInstance(this@ManageAliasActivity.alias!!.id, alias.recipients)



        if (alias.last_forwarded.isNullOrEmpty()) {
            binding.activityManageAliasGeneralActions.activityManageAliasLastForwarded.setDescription(this.resources.getString(R.string.unknown))
        } else {
            binding.activityManageAliasGeneralActions.activityManageAliasLastForwarded.setDescription(
                DateTimeUtils.convertStringToLocalTimeZoneString(
                    alias.last_forwarded
                )
            )
        }

        if (alias.last_replied.isNullOrEmpty()) {
            binding.activityManageAliasGeneralActions.activityManageAliasLastReplied.setDescription(this.resources.getString(R.string.unknown))
        } else {
            binding.activityManageAliasGeneralActions.activityManageAliasLastReplied.setDescription(
                DateTimeUtils.convertStringToLocalTimeZoneString(
                    alias.last_replied
                )
            )
        }

        if (alias.last_sent.isNullOrEmpty()) {
            binding.activityManageAliasGeneralActions.activityManageAliasLastSent.setDescription(this.resources.getString(R.string.unknown))
        } else {
            binding.activityManageAliasGeneralActions.activityManageAliasLastSent.setDescription(
                DateTimeUtils.convertStringToLocalTimeZoneString(
                    alias.last_sent
                )
            )
        }

        if (alias.last_blocked.isNullOrEmpty()) {
            binding.activityManageAliasGeneralActions.activityManageAliasLastBlocked.setDescription(this.resources.getString(R.string.unknown))
        } else {
            binding.activityManageAliasGeneralActions.activityManageAliasLastBlocked.setDescription(
                DateTimeUtils.convertStringToLocalTimeZoneString(
                    alias.last_blocked
                )
            )
        }


        // Set created at and updated at
        DateTimeUtils.convertStringToLocalTimeZoneString(alias.created_at)
            ?.let { binding.activityManageAliasGeneralActions.activityManageAliasCreatedAt.setDescription(it) }
        DateTimeUtils.convertStringToLocalTimeZoneString(alias.updated_at)
            ?.let { binding.activityManageAliasGeneralActions.activityManageAliasUpdatedAt.setDescription(it) }


        /**
         * LABELS
         */

        val labelNames = alias.labels?.joinToString(", ") { it.name }
        if (!labelNames.isNullOrEmpty()) {
            binding.activityManageAliasGeneralActions.activityManageAliasLabelsEdit.setDescription(labelNames)
        } else {
            binding.activityManageAliasGeneralActions.activityManageAliasLabelsEdit.setDescription(
                this.resources.getString(R.string.alias_no_labels)
            )
        }

        editAliasLabelsBottomDialogFragment = EditAliasLabelsBottomDialogFragment.newInstance(
            listOf(alias.id),
            alias.labels
        )

        /**
         * DESCRIPTION
         */

        // Set description and initialise the bottomDialogFragment
        if (alias.description != null) {
            binding.activityManageAliasGeneralActions.activityManageAliasDescEdit.setDescription(alias.description)
        } else {
            binding.activityManageAliasGeneralActions.activityManageAliasDescEdit.setDescription(
                this.resources.getString(
                    R.string.alias_no_description
                )
            )
        }

        // reset this value as it now includes the description
        editAliasDescriptionBottomDialogFragment = EditAliasDescriptionBottomDialogFragment.newInstance(
            alias.id,
            alias.description
        )


        /**
         * FROM NAME
         */


        // Not available for free subscriptions
        if ((this.application as? AddyIoApp)?.userResourceOrNull?.hasUserFreeSubscription == true) {
            binding.activityManageAliasGeneralActions.activityManageAliasFromNameEdit.setLayoutEnabled(false)
            binding.activityManageAliasGeneralActions.activityManageAliasFromNameEdit.setDescription(
                this.resources.getString(
                    R.string.feature_not_available_subscription
                )
            )
        } else {
            // Set description and initialise the bottomDialogFragment
            if (alias.from_name != null) {
                binding.activityManageAliasGeneralActions.activityManageAliasFromNameEdit.setDescription(alias.from_name)
            } else {
                binding.activityManageAliasGeneralActions.activityManageAliasFromNameEdit.setDescription(
                    this.resources.getString(
                        R.string.alias_no_from_name
                    )
                )
            }

            // reset this value as it now includes the description
            editAliasFromNameBottomDialogFragment = EditAliasFromNameBottomDialogFragment.newInstance(
                alias.id,
                alias.email,
                alias.from_name
            )


        }

        /**
         * Pinned
         */
        val icon = if (alias.pinned) R.drawable.ic_pinned else R.drawable.ic_pinned_off
        toolbarSetAction(binding.activityManageAliasToolbar, icon) {
            if (alias.pinned) {
                lifecycleScope.launch {
                    unpinAlias()
                }
            } else {
                lifecycleScope.launch {
                    pinAlias()
                }
            }
        }

        binding.animationFragment.stopAnimation()
        binding.activityManageAliasNSV.animate().alpha(1.0f)
        binding.activityManageAliasSettingsLL.visibility = View.VISIBLE

        setOnSwitchChangeListeners()
        setOnClickListeners()

        // Is set true by the intent action, do this after the switchchangelistener is set.
        if (shouldDeactivateThisAlias) {
            // Deactive switch
            forceSwitch = true
            binding.activityManageAliasGeneralActions.activityManageAliasActiveSwitchLayout.setSwitchChecked(false)
        }
    }

    override fun onConfigurationChanged(newConfig: Configuration) {
        super.onConfigurationChanged(newConfig)

        // Checks the orientation of the screen
        val isTablet = resources.configuration.screenLayout and Configuration.SCREENLAYOUT_SIZE_MASK >= Configuration.SCREENLAYOUT_SIZE_LARGE
        if (newConfig.orientation == Configuration.ORIENTATION_LANDSCAPE && !isTablet) {
            val intent = Intent(this, ManageAliasNATOActivity::class.java)
            intent.putExtra("alias", alias?.email)
            this.startActivity(intent)
        }
    }
}
