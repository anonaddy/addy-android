package host.stjin.anonaddy.ui.appsettings.features

import android.os.Bundle
import host.stjin.anonaddy.ui.base.BaseActivity
import host.stjin.anonaddy.R
import host.stjin.anonaddy.ServiceLocator
import host.stjin.anonaddy.databinding.ActivityAppSettingsFeaturesWatchAliasBinding
import host.stjin.anonaddy.ui.customviews.SectionView
import host.stjin.anonaddy.utils.InsetUtils
import host.stjin.anonaddy_shared.managers.SettingsManager


class AppSettingsFeaturesWatchAliasActivity : BaseActivity() {
    private lateinit var binding: ActivityAppSettingsFeaturesWatchAliasBinding
    private lateinit var settingsManager: SettingsManager
    private var forceSwitch = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAppSettingsFeaturesWatchAliasBinding.inflate(layoutInflater)
        InsetUtils.applyBottomInset(binding.appsettingsFeaturesWatchAliasNSVLL)

        val view = binding.root
        setContentView(view)

        settingsManager = ServiceLocator.settingsManager

        setupToolbar(
            R.string.watch_alias,
            binding.appsettingsFeaturesWatchAliasNSV,
            binding.appsettingsFeaturesWatchAliasToolbar,
            R.drawable.ic_watch_alias
        )

        loadSettings()
        setOnClickListeners()
        setOnSwitchListeners()
    }

    override fun onResume() {
        super.onResume()
        loadSettings()
    }

    private fun loadSettings() {
        binding.appsettingsFeaturesWatchAliasShowDescriptionSection.setSwitchChecked(
            settingsManager.getSettingsBool(SettingsManager.PREFS.WATCH_ALIAS_SHOW_DESCRIPTION)
        )
    }

    private fun setOnClickListeners() {
        binding.appsettingsFeaturesWatchAliasShowDescriptionSection.setOnLayoutClickedListener {
            forceSwitch = true
            binding.appsettingsFeaturesWatchAliasShowDescriptionSection.setSwitchChecked(
                !binding.appsettingsFeaturesWatchAliasShowDescriptionSection.getSwitchChecked()
            )
        }
    }

    private fun setOnSwitchListeners() {
        binding.appsettingsFeaturesWatchAliasShowDescriptionSection.setOnSwitchCheckedChangedListener(
            object : SectionView.OnSwitchCheckedChangedListener {
                override fun onCheckedChange(compoundButton: android.widget.CompoundButton, checked: Boolean) {
                    if (forceSwitch || compoundButton.isPressed) {
                        forceSwitch = false
                        settingsManager.putSettingsBool(SettingsManager.PREFS.WATCH_ALIAS_SHOW_DESCRIPTION, checked)
                    }
                }
            }
        )
    }
}
