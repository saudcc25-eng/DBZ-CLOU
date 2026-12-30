package com.dbzcloud.launcher

import android.app.Activity
import android.app.AlertDialog
import android.content.Intent
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.net.Uri
import android.os.Bundle
import android.view.Gravity
import android.view.ViewGroup
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast

class MainActivity : Activity() {

    // NetherSX2/AetherSX2 commonly uses this Android package ID.
    // If your installed build uses another ID, update it here.
    private val emulatorPackage = "xyz.aethersx2.android"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val page = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER_HORIZONTAL
            setPadding(24, 36, 24, 28)
            background = GradientDrawable(
                GradientDrawable.Orientation.TL_BR,
                intArrayOf(Color.rgb(18, 22, 43), Color.rgb(106, 35, 20), Color.rgb(22, 18, 36))
            )
        }

        val logo = TextView(this).apply {
            text = "DBZ"
            textSize = 54f
            setTextColor(Color.rgb(255, 196, 35))
            typeface = Typeface.create("sans-serif-black", Typeface.BOLD)
            gravity = Gravity.CENTER
        }
        page.addView(logo, matchWidth(0))

        val title = TextView(this).apply {
            text = "C L O U D"
            textSize = 27f
            setTextColor(Color.WHITE)
            typeface = Typeface.DEFAULT_BOLD
            gravity = Gravity.CENTER
        }
        page.addView(title, matchWidth(0))

        val subtitle = TextView(this).apply {
            text = "BUDAKAI 3 • LOCAL EDITION"
            textSize = 12f
            setTextColor(Color.rgb(255, 218, 145))
            gravity = Gravity.CENTER
            setPadding(0, 8, 0, 30)
        }
        page.addView(subtitle, matchWidth(0))

        val game = TextView(this).apply {
            text = "DRAGON BALL Z\nBUDOKAI 3"
            textSize = 25f
            setTextColor(Color.WHITE)
            typeface = Typeface.create("sans-serif-condensed", Typeface.BOLD)
            gravity = Gravity.CENTER
            setPadding(12, 22, 12, 22)
            background = rounded(Color.argb(45, 255, 255, 255), 22)
        }
        page.addView(game, matchWidth(150))

        val play = makeButton("تشغيل المحاكي")
        play.setOnClickListener { launchEmulator() }
        page.addView(play, buttonParams())

        val setup = makeButton("إعدادات المحاكي")
        setup.setOnClickListener { openEmulatorSettings() }
        page.addView(setup, buttonParams())

        val guide = makeButton("طريقة تجهيز اللعبة")
        guide.setOnClickListener { showGuide() }
        page.addView(guide, buttonParams())

        val note = TextView(this).apply {
            text = "هذا التطبيق واجهة تشغيل فقط. يلزم تثبيت محاكي PS2 وإضافة BIOS وملف اللعبة الذي تملكه."
            textSize = 12f
            setTextColor(Color.rgb(235, 226, 218))
            gravity = Gravity.CENTER
            setPadding(8, 28, 8, 0)
        }
        page.addView(note, matchWidth(0))

        setContentView(page)
    }

    private fun launchEmulator() {
        val launchIntent = packageManager.getLaunchIntentForPackage(emulatorPackage)
        if (launchIntent != null) {
            startActivity(launchIntent)
        } else {
            AlertDialog.Builder(this)
                .setTitle("المحاكي غير موجود")
                .setMessage("ثبّت NetherSX2 أولاً. إذا كان مثبتاً وما زال هذا التنبيه يظهر، فقد تختلف هوية الحزمة في نسختك.")
                .setPositiveButton("حسناً", null)
                .show()
        }
    }

    private fun openEmulatorSettings() {
        try {
            startActivity(Intent(android.provider.Settings.ACTION_APPLICATION_DETAILS_SETTINGS).apply {
                data = Uri.parse("package:$emulatorPackage")
            })
        } catch (_: Exception) {
            Toast.makeText(this, "ثبّت المحاكي أولاً", Toast.LENGTH_SHORT).show()
        }
    }

    private fun showGuide() {
        AlertDialog.Builder(this)
            .setTitle("تجهيز Budokai 3")
            .setMessage(
                "1) فك ضغط ملف اللعبة .7z باستخدام تطبيق موثوق مثل ZArchiver.\n" +
                "2) تأكد من استخراج ملف بصيغة ISO.\n" +
                "3) افتح NetherSX2 وأضف مجلد اللعبة.\n" +
                "4) أضف ملف BIOS مستخرجاً من جهاز PS2 تملكه.\n" +
                "5) شغّل اللعبة من داخل المحاكي.\n\n" +
                "DBZ CLOUD لا يحتوي على اللعبة أو BIOS ولا ينسخهما."
            )
            .setPositiveButton("فهمت", null)
            .show()
    }

    private fun makeButton(label: String): Button = Button(this).apply {
        text = label
        textSize = 16f
        isAllCaps = false
        setTextColor(Color.rgb(30, 24, 20))
        background = rounded(Color.rgb(255, 190, 35), 18)
    }

    private fun rounded(color: Int, radius: Int) = GradientDrawable().apply {
        setColor(color)
        cornerRadius = radius.toFloat()
    }

    private fun matchWidth(height: Int): LinearLayout.LayoutParams =
        LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, if (height == 0) ViewGroup.LayoutParams.WRAP_CONTENT else height)

    private fun buttonParams(): LinearLayout.LayoutParams =
        LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, 58).apply {
            topMargin = 12
        }
}
