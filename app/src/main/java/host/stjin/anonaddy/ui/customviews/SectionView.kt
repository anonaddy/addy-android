package host.stjin.anonaddy.ui.customviews

import android.annotation.SuppressLint
import android.content.Context
import android.content.res.ColorStateList
import android.util.AttributeSet
import android.view.HapticFeedbackConstants
import android.view.LayoutInflater
import android.view.MotionEvent
import android.widget.CompoundButton
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.ProgressBar
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.core.content.withStyledAttributes
import androidx.core.widget.ImageViewCompat
import com.google.android.material.card.MaterialCardView
import com.google.android.material.materialswitch.MaterialSwitch
import host.stjin.anonaddy.R
import host.stjin.anonaddy.utils.AttributeHelper


class SectionView @JvmOverloads constructor(context: Context?, attrs: AttributeSet? = null, defStyle: Int = 0) :
    LinearLayout(context, attrs, defStyle) {
    private var listener: OnSwitchCheckedChangedListener? = null

    private var onClicklistener: OnLayoutClickedListener? = null

    private var onLongClicklistener: OnLayoutLongClickedListener? = null

    private var materialSwitch: MaterialSwitch? = null

    var description: TextView? = null

    private var progressBar: ProgressBar? = null

    private var title: TextView? = null

    private var iconStart: ImageView? = null

    private var iconEnd: ImageView? = null

    private var linearLayout: LinearLayout? = null

    private var cardView: MaterialCardView? = null

    private val switchCheckedChangeListener =

        CompoundButton.OnCheckedChangeListener { compoundButton, b ->
            materialSwitch?.thumbIconDrawable = ContextCompat.getDrawable(
                context!!,
                if (b) R.drawable.ic_check else R.drawable.ic_close
                )
            listener?.onCheckedChange(compoundButton, b)
        }

    private val layoutClickedListener =

        OnClickListener {
            // If the OnClickListener was set (an action was assigned) call Onclick.
            // Else flip the switch
            if (onClicklistener != null) {
                onClicklistener?.onClick()
            } else {
                setSwitchChecked(!getSwitchChecked())
            }
        }

    private val layoutLongClickedListener =

        OnLongClickListener {
            // If the OnLongClickListener was set (an action was assigned) call onLongClick.
            // Else flip the switch
            if (onLongClicklistener != null) {
                onLongClicklistener?.onLongClick()
            } else {
                // Allow users to show all text by long pressing the section
                linearLayout?.performHapticFeedback(HapticFeedbackConstants.LONG_PRESS)
                description?.maxLines = 10
            }
            true
        }

    init {
        val inflater = LayoutInflater.from(context)
        inflater.inflate(R.layout.custom_view_section, this)
        cardView = findViewById(R.id.custom_view_section_CV)
        linearLayout = findViewById(R.id.custom_view_section_LL)
        iconStart = findViewById(R.id.custom_view_section_start_icon)
        iconEnd = findViewById(R.id.custom_view_section_end_icon)
        title = findViewById(R.id.custom_view_section_title)
        description = findViewById(R.id.custom_view_section_desc)
        materialSwitch = findViewById(R.id.custom_view_section_switch)
        progressBar = findViewById(R.id.custom_view_section_progressbar)


        if (attrs != null) {
            // Get attributes
            getContext()
                .withStyledAttributes(
                    attrs,
                    R.styleable.SectionView,
                    0, 0
                ) {

                    // Set ripple, default is enabled. Ripple pref is only set once
                    if (!getBoolean(R.styleable.SectionView_sectionRippleEffect, true)) {
                        linearLayout?.background = null
                    }

                    // Set elevation (if set)
                    if (getFloat(R.styleable.SectionView_sectionElevation, 999F) != 999F) {
                        cardView?.cardElevation = getFloat(R.styleable.SectionView_sectionElevation, 999F)
                    }


                    // Set stroke (if set)
                    if (getInteger(R.styleable.SectionView_sectionOutlineWidth, 999) != 999) {
                        cardView?.strokeWidth = getInteger(R.styleable.SectionView_sectionOutlineWidth, 999)
                    }

                    // Set stroke (if set)
                    if (getInteger(R.styleable.SectionView_sectionBackgroundColor, 999) != 999) {
                        cardView?.setCardBackgroundColor(getInteger(R.styleable.SectionView_sectionBackgroundColor, 999))
                    }

                    // Set title and description
                    setTitle(getString(R.styleable.SectionView_sectionTitle))
                    setDescription(getString(R.styleable.SectionView_sectionDescription))

                    // Set section starticon background and change icon color to white
                    setSectionAlert(getBoolean(R.styleable.SectionView_sectionAlert, false))

                    // Get colorAccent
                    val hasColorAccentDefined = hasValue(R.styleable.SectionView_sectionColorAccent)

                    // Set colorAccent on the title and the startIcon only if set
                    if (hasColorAccentDefined) {
                        val accentColorResource = getResourceId(
                            R.styleable.SectionView_sectionColorAccent,
                            0
                        )
                        val imageTintColor = context?.let { ContextCompat.getColor(it, accentColorResource) }
                        imageTintColor?.let { title?.setTextColor(it) }

                        if (iconStart != null) {
                            // The tint color is only set once, won't be changes at runtime.
                            ImageViewCompat.setImageTintList(iconStart!!, imageTintColor?.let { ColorStateList.valueOf(it) })
                        }
                    }


                    // Set icons
                    setImageResourceIcons(
                        getResourceId(R.styleable.SectionView_sectionStartIcon, 0),
                        getResourceId(R.styleable.SectionView_sectionEndIcon, 0)
                    )

                    // Set switch this is ony done at init, default is invisible
                    if (getBoolean(R.styleable.SectionView_sectionShowSwitch, false)) {
                        materialSwitch?.visibility = VISIBLE
                        materialSwitch?.setOnCheckedChangeListener(switchCheckedChangeListener)
                    }

                    // Set if switch is checked or not
                    materialSwitch?.isChecked = getBoolean(R.styleable.SectionView_sectionSwitchChecked, false)


                    // Set layout enabled
                    setLayoutEnabled(getBoolean(R.styleable.SectionView_sectionEnabled, true))

                    setSwitchVibrationEffects()

                }
        }
    }

    fun getOnLayoutLongClickedListener(): OnLayoutLongClickedListener? {
        return onLongClicklistener
    }

    fun setOnLayoutLongClickedListener(listener: OnLayoutLongClickedListener?) {
        this.onLongClicklistener = listener
    }

    fun getOnLayoutClickedListener(): OnLayoutClickedListener? {
        return onClicklistener
    }

    fun setOnLayoutClickedListener(listener: OnLayoutClickedListener?) {
        this.onClicklistener = listener
    }

    fun getOnSwitchCheckedChangedListener(): OnSwitchCheckedChangedListener? {
        return listener
    }

    fun setOnSwitchCheckedChangedListener(listener: OnSwitchCheckedChangedListener?) {
        this.listener = listener
    }

    fun setSwitchChecked(boolean: Boolean) {
        materialSwitch?.thumbIconDrawable = ContextCompat.getDrawable(
            context!!,
            if (boolean) R.drawable.ic_check else R.drawable.ic_close
            )
        materialSwitch?.isChecked = boolean
    }

    fun getSwitchChecked(): Boolean {
        return materialSwitch?.isChecked == true
    }

    private var layoutEnabled: Boolean = true

    fun isLayoutEnabled(): Boolean {
        return layoutEnabled
    }

    fun setLayoutEnabled(boolean: Boolean) {
        layoutEnabled = boolean
        isEnabled = boolean
        isClickable = boolean
        cardView?.isEnabled = boolean
        cardView?.isClickable = boolean
        materialSwitch?.isEnabled = boolean
        materialSwitch?.isClickable = boolean

        linearLayout?.alpha = if (boolean) 1f else 0.5f

        if (boolean) {
            linearLayout?.setOnClickListener(layoutClickedListener)
            linearLayout?.setOnLongClickListener(layoutLongClickedListener)
        } else {
            linearLayout?.setOnClickListener(null)
            linearLayout?.setOnLongClickListener(null)
        }
    }

    override fun onInterceptTouchEvent(ev: MotionEvent?): Boolean {
        if (!isLayoutEnabled()) {
            return true
        }
        return super.onInterceptTouchEvent(ev)
    }

    @SuppressLint("ClickableViewAccessibility")
    override fun onTouchEvent(event: MotionEvent?): Boolean {
        if (!isLayoutEnabled()) {
            return true
        }
        return super.onTouchEvent(event)
    }

    fun showProgressBar(boolean: Boolean) {
        progressBar?.visibility = if (boolean) VISIBLE else GONE
    }

    fun setDescription(text: String?) {
        if (text.isNullOrEmpty()) {
            description?.text = null
            description?.visibility = GONE
        } else {
            description?.text = text
            description?.visibility = VISIBLE
        }
    }

    fun setTitle(text: String?) {
        if (text.isNullOrEmpty()) {
            title?.text = text
            title?.visibility = GONE
        } else {
            title?.text = text
            title?.visibility = VISIBLE
        }
    }

    fun setSectionAlert(boolean: Boolean) {
        iconStart?.let { icon ->
            if (boolean) {
                ImageViewCompat.setImageTintList(icon, ContextCompat.getColorStateList(context, R.color.softRed))
            } else {
                ImageViewCompat.setImageTintList(icon, ColorStateList.valueOf(AttributeHelper.getValueByAttr(context, R.attr.colorControlNormal)))
            }
        }
    }

    fun setImageResourceIcons(startIcon: Int?, endIcon: Int?) {
        if (startIcon != null) {
            iconStart?.setImageResource(startIcon)
        }
        if (endIcon != null) {
            iconEnd?.setImageResource(endIcon)
        }
    }

    fun showSwitch(b: Boolean) {
        materialSwitch?.visibility = if (b) VISIBLE else GONE
    }

    @SuppressLint("ClickableViewAccessibility")
    private fun setSwitchVibrationEffects() {
        materialSwitch?.setOnTouchListener { _, event ->
            if (event.action == MotionEvent.ACTION_DOWN || event.action == MotionEvent.ACTION_UP) {
                materialSwitch?.performHapticFeedback(HapticFeedbackConstants.LONG_PRESS)
            }
            false
        }
    }

    fun interface OnSwitchCheckedChangedListener {
        fun onCheckedChange(compoundButton: CompoundButton, checked: Boolean)
    }

    fun interface OnLayoutClickedListener {
        fun onClick()
    }

    fun interface OnLayoutLongClickedListener {
        fun onLongClick()
    }
}
