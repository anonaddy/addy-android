package host.stjin.anonaddy.ui.appsettings.features

import android.content.Intent
import android.os.Bundle
import host.stjin.anonaddy.ui.base.BaseActivity
import host.stjin.anonaddy.R
import host.stjin.anonaddy.ServiceLocator
import host.stjin.anonaddy.databinding.ActivityAppSettingsFeaturesNotifyAccountNotificationsBinding
import host.stjin.anonaddy.service.BackgroundWorkerHelper
import host.stjin.anonaddy.ui.accountnotifications.AccountNotificationsActivity
import host.stjin.anonaddy.utils.InsetUtils
import host.stjin.anonaddy_shared.managers.SettingsManager


class AppSettingsFeaturesNotifyAccountNotificationsActivity : BaseActivity() {
    private lateinit var settingsManager: SettingsManager

    private var forceSwitch = false

    private lateinit var binding: ActivityAppSettingsFeaturesNotifyAccountNotificationsBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAppSettingsFeaturesNotifyAccountNotificationsBinding.inflate(layoutInflater)
        InsetUtils.applyBottomInset(binding.activityAppSettingsFeaturesNotifyAccountNotificationsNSVLL)

        val view = binding.root
        setContentView(view)

        settingsManager = ServiceLocator.settingsManager
        setupToolbar(
            R.string.feature_notify_account_notifications,
            binding.activityAppSettingsFeaturesNotifyAccountNotificationsNSV,
            binding.appsettingsFeaturesNotifyAccountNotificationsToolbar,
            R.drawable.ic_bell
        )

        loadSettings()
        setOnClickListeners()
        setOnSwitchListeners()


    }

    // If the user comes back from eg. settings re-check + enable biometricswitch
    override fun onResume() {
        super.onResume()
        loadSettings()
    }

    private fun setOnClickListeners() {
        binding.activityAppSettingsFeaturesNotifyAccountNotificationsSection.setOnLayoutClickedListener {
            forceSwitch = true
            binding.activityAppSettingsFeaturesNotifyAccountNotificationsSection.setSwitchChecked(!binding.activityAppSettingsFeaturesNotifyAccountNotificationsSection.getSwitchChecked())
        }
        binding.activityAppSettingsFeaturesNotifyAccountNotificationsOffersSection.setOnLayoutClickedListener {
            forceSwitch = true
            binding.activityAppSettingsFeaturesNotifyAccountNotificationsOffersSection.setSwitchChecked(!binding.activityAppSettingsFeaturesNotifyAccountNotificationsOffersSection.getSwitchChecked())
        }
        binding.activityAppSettingsFeaturesNotifyAccountNotificationsActivity.setOnLayoutClickedListener {
            val intent = Intent(this@AppSettingsFeaturesNotifyAccountNotificationsActivity, AccountNotificationsActivity::class.java)
            startActivity(intent)
        }


    }

    private fun loadSettings() {
        binding.activityAppSettingsFeaturesNotifyAccountNotificationsSection.setSwitchChecked(
            settingsManager.getSettingsBool(SettingsManager.PREFS.NOTIFY_ACCOUNT_NOTIFICATIONS)
        )
        binding.activityAppSettingsFeaturesNotifyAccountNotificationsOffersSection.setSwitchChecked(
            settingsManager.getSettingsBool(SettingsManager.PREFS.NOTIFY_ACCOUNT_NOTIFICATIONS_OFFERS)
        )
    }

    private fun setOnSwitchListeners() {
        binding.activityAppSettingsFeaturesNotifyAccountNotificationsSection.setOnSwitchCheckedChangedListener { compoundButton, checked ->
            if (compoundButton.isPressed || forceSwitch) {
                forceSwitch = false
                settingsManager.putSettingsBool(SettingsManager.PREFS.NOTIFY_ACCOUNT_NOTIFICATIONS, checked)

                // Since account notifications should be monitored in the background, call scheduleBackgroundWorker. This method will schedule the service if its required
                BackgroundWorkerHelper(this@AppSettingsFeaturesNotifyAccountNotificationsActivity).scheduleBackgroundWorker()
            }
        }
        binding.activityAppSettingsFeaturesNotifyAccountNotificationsOffersSection.setOnSwitchCheckedChangedListener { compoundButton, checked ->
            if (compoundButton.isPressed || forceSwitch) {
                forceSwitch = false
                settingsManager.putSettingsBool(SettingsManager.PREFS.NOTIFY_ACCOUNT_NOTIFICATIONS_OFFERS, checked)
            }
        }
    }
}
