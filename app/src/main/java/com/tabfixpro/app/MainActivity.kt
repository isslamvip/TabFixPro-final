package com.tabfixpro.app

import android.app.Activity
import android.os.Bundle
import android.view.Gravity
import android.view.ViewGroup
import android.widget.*

class MainActivity : Activity() {
    private lateinit var policy: DevicePolicyController
    private lateinit var status: TextView
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        policy = DevicePolicyController(this)
        if (!policy.isSamsung()) { setContentView(message("TabFix Pro is designed for Samsung devices. Detected: ${android.os.Build.MANUFACTURER}")); return }
        val root = LinearLayout(this).apply { orientation=LinearLayout.VERTICAL; gravity=Gravity.CENTER_HORIZONTAL; setPadding(26,22,26,22); setBackgroundColor(getColor(R.color.eggplant)) }
        val scroll = ScrollView(this)
        val body = LinearLayout(this).apply { orientation=LinearLayout.VERTICAL; gravity=Gravity.CENTER_HORIZONTAL }
        body.addView(ImageView(this).apply { setImageResource(R.drawable.tabfixpro_logo); adjustViewBounds=true }, LinearLayout.LayoutParams(220,150))
        body.addView(TextView(this).apply { text="TabFix Pro\nSAMSUNG SERVICE TOOL"; gravity=Gravity.CENTER; textSize=22f; setTextColor(getColor(R.color.silver)); setPadding(0,8,0,20) })
        status = TextView(this).apply { textSize=14f; setTextColor(getColor(R.color.purple_light)); setPadding(16,16,16,16); setBackgroundColor(getColor(R.color.eggplant_card)) }
        body.addView(status, matchWidth())
        addButton(body,"Enable ADB") { runPolicy { policy.setAdbEnabled(true) } }
        addButton(body,"Disable ADB") { runPolicy { policy.setAdbEnabled(false) } }
        addButton(body,"Enable Factory Reset Restriction") { runPolicy { policy.setFactoryResetRestricted(true) } }
        addButton(body,"Disable Factory Reset Restriction") { runPolicy { policy.setFactoryResetRestricted(false) } }
        addButton(body,"Refresh Diagnostics") { refresh() }
        body.addView(TextView(this).apply { text="Administrative operations require legitimate Device Owner enrollment. The app cannot grant itself Device Owner privileges."; textSize=12f; setTextColor(getColor(R.color.muted)); setPadding(8,18,8,8) },matchWidth())
        scroll.addView(body); root.addView(scroll,ViewGroup.LayoutParams(-1,-1)); setContentView(root); refresh()
    }
    private fun addButton(parent: LinearLayout, label: String, action: () -> Unit) {
        parent.addView(Button(this).apply { text=label; isAllCaps=false; setTextColor(getColor(R.color.silver)); setBackgroundColor(getColor(R.color.purple)); setOnClickListener { action() } }, LinearLayout.LayoutParams(-1,ViewGroup.LayoutParams.WRAP_CONTENT).apply { topMargin=9 })
    }
    private fun matchWidth() = LinearLayout.LayoutParams(-1,ViewGroup.LayoutParams.WRAP_CONTENT)
    private fun runPolicy(action: () -> Unit) { try { action(); Toast.makeText(this,"Operation completed",Toast.LENGTH_SHORT).show(); refresh() } catch(e:Exception) { Toast.makeText(this,e.message ?: "Operation unavailable",Toast.LENGTH_LONG).show() } }
    private fun refresh() { status.text="Device: ${android.os.Build.MANUFACTURER} ${android.os.Build.MODEL}\nAdmin active: ${policy.isAdminActive()}\nDevice Owner: ${policy.isDeviceOwner()}\nADB: ${if(policy.isAdbEnabled()) "Enabled" else "Disabled"}\nFactory reset restriction: ${if(policy.isFactoryResetRestricted()) "Enabled" else "Disabled"}" }
    private fun message(s:String)=TextView(this).apply { text=s; textSize=18f; setPadding(30,48,30,30); setTextColor(getColor(R.color.silver)); setBackgroundColor(getColor(R.color.eggplant)) }
}
