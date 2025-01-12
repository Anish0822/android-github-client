package com.example.githubapp.utils

import android.app.Dialog
import android.content.Context
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.view.ViewGroup
import android.view.Window
import com.example.githubapp.R
import java.lang.Exception

/**
 * MyProgressDialog class is used to show progress bar with transparent
 * background using custom theme
 *
 */
class MyProgressDialog(context: Context?) : Dialog(
    context!!, R.style.AppTheme_ProgressBarDialog
) {
    init {
        init()
    }

    // initialize progress dialog
    private fun init() {
        try {
            if (super.isShowing()) {
                super.dismiss()
            }
            super.requestWindowFeature(Window.FEATURE_NO_TITLE)
            window?.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
            val mProgressView = layoutInflater.inflate(R.layout.dialog_progressbar, null)
            super.addContentView(
                mProgressView,
                ViewGroup.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT,
                    ViewGroup.LayoutParams.MATCH_PARENT
                )
            )
            super.setCancelable(false)
            super.show()
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    // dismiss progress dialog
    override fun dismiss() {
        try {
            if (this.isShowing) {
                super.dismiss()
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }
}