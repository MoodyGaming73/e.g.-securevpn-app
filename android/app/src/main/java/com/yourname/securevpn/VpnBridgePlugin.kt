package com.yourname.securevpn

import com.getcapacitor.Plugin
import com.getcapacitor.PluginCall
import com.getcapacitor.PluginMethod
import com.getcapacitor.annotation.CapacitorPlugin
import android.content.Intent
import android.net.VpnService

@CapacitorPlugin(name = "VpnBridge")
class VpnBridgePlugin : Plugin() {

    @PluginMethod
    fun connect(call: PluginCall) {
        val configString = call.getString("config") ?: return call.reject("No config provided")

        val intent = VpnService.prepare(context)
        if (intent != null) {
            call.reject("VPN permission required")
            return
        }

        val serviceIntent = Intent(context, WgVpnService::class.java)
        serviceIntent.putExtra("config", configString)
        context.startService(serviceIntent)
        call.resolve()
    }

    @PluginMethod
    fun disconnect(call: PluginCall) {
        context.stopService(Intent(context, WgVpnService::class.java))
        call.resolve()
    }
}
