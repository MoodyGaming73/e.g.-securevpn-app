package com.yourname.securevpn

import android.net.VpnService
import android.content.Intent
import android.os.ParcelFileDescriptor
import com.wireguard.android.backend.GoBackend
import com.wireguard.config.Config
import java.io.StringReader

class WgVpnService : VpnService() {

    private var tunFd: ParcelFileDescriptor? = null
    private lateinit var backend: GoBackend

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        val configString = intent?.getStringExtra("config") ?: return START_NOT_STICKY
        val config = Config.parse(StringReader(configString))

        backend = GoBackend(this)
        backend.setState(
            com.wireguard.android.backend.Tunnel { "securevpn" },
            com.wireguard.android.backend.Tunnel.State.UP,
            config
        )

        return START_STICKY
    }

    override fun onDestroy() {
        super.onDestroy()
    }
}
