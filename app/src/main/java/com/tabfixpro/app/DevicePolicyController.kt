package com.tabfixpro.app

import android.app.admin.DevicePolicyManager
import android.content.ComponentName
import android.content.Context
import android.os.Build
import android.os.UserManager
import android.provider.Settings

/** Device-owner operations; unavailable to an ordinary device-admin app. */
class DevicePolicyController(private val context: Context) {
    private val dpm = context.getSystemService(DevicePolicyManager::class.java)
    private val admin = ComponentName(context, TabFixAdminReceiver::class.java)
    fun isSamsung() = Build.MANUFACTURER.equals("samsung", ignoreCase = true)
    fun isAdminActive() = dpm.isAdminActive(admin)
    fun isDeviceOwner() = dpm.isDeviceOwnerApp(context.packageName)
    fun isAdbEnabled() = try { Settings.Global.getInt(context.contentResolver, Settings.Global.ADB_ENABLED, 0) == 1 } catch (_: Exception) { false }
    fun setAdbEnabled(enabled: Boolean) {
        check(isDeviceOwner()) { "Device Owner enrollment is required." }
        check(Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) { "Android 8.0 or later is required." }
        dpm.setGlobalSetting(admin, Settings.Global.ADB_ENABLED, if (enabled) "1" else "0")
    }
    fun setFactoryResetRestricted(restricted: Boolean) {
        check(isDeviceOwner()) { "Device Owner enrollment is required." }
        if (restricted) dpm.addUserRestriction(admin, UserManager.DISALLOW_FACTORY_RESET)
        else dpm.clearUserRestriction(admin, UserManager.DISALLOW_FACTORY_RESET)
    }
    fun isFactoryResetRestricted() = try { dpm.getUserRestrictions(admin).getBoolean(UserManager.DISALLOW_FACTORY_RESET, false) } catch (_: Exception) { false }
}
