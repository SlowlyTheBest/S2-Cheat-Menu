package com.example.s2cheatmenu

import android.animation.ArgbEvaluator
import android.animation.ObjectAnimator
import android.app.Activity
import android.app.AlertDialog
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.os.Bundle
import android.view.Gravity
import android.view.View
import android.view.animation.DecelerateInterpolator
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView
import android.widget.Switch
import android.widget.ProgressBar

class MainActivity : Activity() {
    private val bg = Color.rgb(13, 12, 18)
    private val panel = Color.rgb(25, 22, 34)
    private val purple = Color.rgb(174, 99, 255)
    private val muted = Color.rgb(155, 148, 169)
    private val white = Color.rgb(245, 241, 250)
    private var exploitRunning = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = bg
        window.navigationBarColor = bg

        val scroll = ScrollView(this).apply {
            setBackgroundColor(bg)
            isFillViewport = true
        }
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(22), dp(24), dp(22), dp(28))
        }
        scroll.addView(root)
        setContentView(scroll)

        val header = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER_VERTICAL
        }
        header.addView(text("S2 CHEAT MENU", 23, purple, true),
            LinearLayout.LayoutParams(0, -2, 1f))
        header.addView(text("● ONLINE", 11, Color.rgb(93, 225, 151), true))
        root.addView(header)
        root.addView(text("EXTERNAL PANEL  •  VERSION 9.2.0", 10, muted, true).apply {
            setPadding(0, dp(7), 0, dp(22))
        })

        val statusCard = card().apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(16), dp(14), dp(16), dp(14))
            addView(text("CONTROL CENTER", 12, muted, true))
            addView(text("Налаштуй своє «меню читів»", 16, white, true).apply {
                setPadding(0, dp(5), 0, 0)
            })
        }
        root.addView(statusCard, marginParams(bottom = 18))
        root.addView(text("FEATURES", 12, purple, true).apply {
            setPadding(dp(2), 0, 0, dp(8))
        })

        val features = listOf(
            "AIMBOT" to "Автонаведення",
            "WALLHACK" to "Бачити крізь стіни",
            "NO RECOIL" to "Без віддачі",
            "ESP" to "Інформація про гравців",
            "SKIN CHANGER" to "Зміна скінів"
        )
        features.forEach { item ->
            val row = LinearLayout(this).apply {
                orientation = LinearLayout.HORIZONTAL
                gravity = Gravity.CENTER_VERTICAL
                setPadding(dp(15), dp(12), dp(12), dp(12))
                background = rounded(panel, 16)
                alpha = 0f
                translationY = dp(10).toFloat()
            }
            val labels = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL }
            labels.addView(text(item.first, 14, white, true))
            labels.addView(text(item.second, 11, muted, false).apply {
                setPadding(0, dp(3), 0, 0)
            })
            row.addView(labels, LinearLayout.LayoutParams(0, -2, 1f))

            val toggle = Switch(this).apply {
                text = ""
                isChecked = false
                setOnCheckedChangeListener { button, checked ->
                    button.animate().scaleX(1.12f).scaleY(1.12f).setDuration(90)
                        .withEndAction {
                            button.animate().scaleX(1f).scaleY(1f).setDuration(110).start()
                        }.start()
                    val from = if (checked) Color.rgb(92, 78, 110) else purple
                    val to = if (checked) purple else Color.rgb(92, 78, 110)
                    ObjectAnimator.ofObject(button, "buttonTintList",
                        android.animation.ArgbEvaluator(), from, to).apply {
                        duration = 180
                    }.start()
                }
            }
            row.addView(toggle)
            root.addView(row, marginParams(bottom = 9))
            row.animate().alpha(1f).translationY(0f).setStartDelay((features.indexOf(item) * 55).toLong())
                .setDuration(260).setInterpolator(DecelerateInterpolator()).start()
        }

        val exploit = TextView(this).apply {
            text = "⚡  EXPLOIT"
            textSize = 15f
            typeface = Typeface.DEFAULT_BOLD
            gravity = Gravity.CENTER
            setTextColor(Color.WHITE)
            background = rounded(purple, 16)
            setPadding(dp(16), dp(17), dp(16), dp(17))
            isClickable = true
            isFocusable = true
            setOnClickListener { runFakeExploit(this) }
        }
        root.addView(exploit, marginParams(top = 13, bottom = 13))
        root.addView(text("INJECTOR: IDLE     •     GAME: NOT CONNECTED", 10, muted, true).apply {
            gravity = Gravity.CENTER
            setPadding(0, dp(5), 0, 0)
        })
        root.addView(text("Жартівливий макет. Перемикачі лише змінюють свій стан.", 10, muted, false).apply {
            gravity = Gravity.CENTER
            setPadding(0, dp(16), 0, 0)
        })
    }

    private fun runFakeExploit(button: TextView) {
        if (exploitRunning) return
        exploitRunning = true
        button.isEnabled = false
        button.text = "⏳  INJECTING..."
        button.alpha = 0.75f
        button.postDelayed({
            button.text = "⚡  EXPLOIT"
            button.alpha = 1f
            button.isEnabled = true
            exploitRunning = false
            AlertDialog.Builder(this)
                .setTitle("💀  ERROR 404")
                .setMessage("А ШЕ ШО ТОБІ ЯКІ ЧІТИ?\n\nEXPLOIT FAILED.\nSKILL NOT FOUND.")
                .setPositiveButton("ЯСНО 😭") { dialog, _ -> dialog.dismiss() }
                .setCancelable(true)
                .show()
        }, 1500)
    }

    private fun text(value: String, size: Int, color: Int, bold: Boolean): TextView =
        TextView(this).apply {
            text = value
            textSize = size.toFloat()
            setTextColor(color)
            if (bold) typeface = Typeface.DEFAULT_BOLD
        }

    private fun card() = LinearLayout(this).apply { background = rounded(panel, 16) }

    private fun rounded(color: Int, radius: Int): GradientDrawable =
        GradientDrawable().apply { setColor(color); cornerRadius = dp(radius).toFloat() }

    private fun marginParams(top: Int = 0, bottom: Int = 0) =
        LinearLayout.LayoutParams(-1, -2).apply {
            topMargin = dp(top); bottomMargin = dp(bottom)
        }

    private fun dp(value: Int): Int = (value * resources.displayMetrics.density).toInt()
}
