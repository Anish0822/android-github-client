package com.example.githubapp.base

import android.content.Intent
import android.util.Log
import android.view.View
import android.view.WindowManager
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import com.example.githubapp.R
import com.example.githubapp.utils.MyProgressDialog

abstract class BaseActivity : AppCompatActivity() {

    companion object {
        val TAG = BaseActivity::class.java.simpleName
    }

    fun initToolBarTitle(title: String) {
        val toolbar = findViewById<Toolbar>(R.id.toolbar)
        if (toolbar != null) {
            val tvTitle = toolbar.findViewById<TextView>(R.id.tvTitle)
            tvTitle.text = title
            tvTitle.visibility = View.VISIBLE
        } else {
            Log.e(TAG, "Toolbar not found in layout")
        }
    }

    private var progressDialog: MyProgressDialog? = null

    open fun dismissProgressDialog() {
        hideLoading()
    }

    //  show progress dialog
    open fun showProgressDialog() {
        showLoading()
    }

    fun hideLoading() {
        if (!isFinishing) {
            if (progressDialog != null && progressDialog?.isShowing == true) {
                progressDialog?.dismiss()
            }
        }
    }

    fun showLoading() {
        if (!isFinishing) {
            if (progressDialog != null && progressDialog?.isShowing == true) {
                progressDialog?.dismiss()
            }
            progressDialog = MyProgressDialog(this)
            progressDialog!!.window?.setLayout(
                WindowManager.LayoutParams.MATCH_PARENT, WindowManager.LayoutParams.MATCH_PARENT
            )
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        if (progressDialog != null && progressDialog?.isShowing == true) {
            progressDialog?.dismiss()
        }
    }

    fun openScreenTransition() {
        try {
            overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left)
        } catch (ex: Exception) {
            ex.printStackTrace()
        }
    }

    fun closeScreenTransition() {
        try {
            overridePendingTransition(R.anim.slide_in_left, R.anim.slide_out_right)
        } catch (ex: Exception) {
            ex.printStackTrace()
        }
    }

    //Override this function in Activity if required
    open fun onSystemBackClickEvent() {
        finish()
        closeScreenTransition()
    }

    fun navigateToActivity(intent: Intent) {
        startActivity(intent)
        openScreenTransition()
    }
}