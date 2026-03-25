package com.fluxds.assets.strings

import android.content.Context
import com.fluxds.assets.R

/**
 * Type-safe structured accessor for all localized strings.
 */
class FluxStrings(private val context: Context) {

    val common = Common()
    val auth = Auth()
    val dashboard = Dashboard()
    val payment = Payment()

    inner class Common {
        val ok: String get() = context.getString(R.string.common_ok)
        val cancel: String get() = context.getString(R.string.common_cancel)
        val done: String get() = context.getString(R.string.common_done)
        val save: String get() = context.getString(R.string.common_save)
        val delete: String get() = context.getString(R.string.common_delete)
        val edit: String get() = context.getString(R.string.common_edit)
        val close: String get() = context.getString(R.string.common_close)
        val retry: String get() = context.getString(R.string.common_retry)
        val loading: String get() = context.getString(R.string.common_loading)
        val error: String get() = context.getString(R.string.common_error)
        val success: String get() = context.getString(R.string.common_success)
    }

    inner class Auth {
        val login: String get() = context.getString(R.string.auth_login)
        val logout: String get() = context.getString(R.string.auth_logout)
        val signUp: String get() = context.getString(R.string.auth_sign_up)
        val email: String get() = context.getString(R.string.auth_email)
        val password: String get() = context.getString(R.string.auth_password)
        val forgotPassword: String get() = context.getString(R.string.auth_forgot_password)
    }

    inner class Dashboard {
        val title: String get() = context.getString(R.string.dashboard_title)
        val welcome: String get() = context.getString(R.string.dashboard_welcome)
    }

    inner class Payment {
        val title: String get() = context.getString(R.string.payment_title)
        val amount: String get() = context.getString(R.string.payment_amount)
        val pay: String get() = context.getString(R.string.payment_pay)
        val confirmPayment: String get() = context.getString(R.string.payment_confirm)
    }

    companion object {
        fun from(context: Context) = FluxStrings(context)
    }
}
