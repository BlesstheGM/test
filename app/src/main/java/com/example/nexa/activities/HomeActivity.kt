package com.example.nexa.activities

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.net.wifi.p2p.WifiP2pDevice
import android.net.wifi.p2p.WifiP2pManager
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.nexa.R
import com.example.nexa.databinding.ActivityHomeBinding
import com.example.nexa.models.Peer
import com.example.nexa.networking.PeerAdapter
import com.example.nexa.networking.PeerDiscoveryManager
import com.example.nexa.profile.ProfileManager

class HomeActivity : AppCompatActivity() {
    private lateinit var binding: ActivityHomeBinding
    private lateinit var peerDiscoveryManager: PeerDiscoveryManager
    private lateinit var peerAdapter: PeerAdapter
    private val discoveredPeers = mutableListOf<Peer>()

    private val p2pReceiver = object : BroadcastReceiver() {
        override fun onReceive(context: Context?, intent: Intent?) {
            when (intent?.action) {
                WifiP2pManager.WIFI_P2P_PEERS_CHANGED_ACTION -> {
                    peerDiscoveryManager.requestPeers { devices ->
                        populatePeers(devices)
                    }
                }
            }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityHomeBinding.inflate(layoutInflater)
        setContentView(binding.root)

        peerDiscoveryManager = PeerDiscoveryManager(this)

        binding.peerList.layoutManager = LinearLayoutManager(this)
        peerAdapter = PeerAdapter(discoveredPeers) { peer ->
            Toast.makeText(this, "Connecting to ${peer.name}", Toast.LENGTH_SHORT).show()
            peerDiscoveryManager.connectToPeer(peer.address, onConnected = {
                startActivity(Intent(this, ChatActivity::class.java).apply {
                    putExtra("PEER_NAME", peer.name)
                    putExtra("PEER_ADDRESS", peer.address)
                })
            }, onFailure = {
                Toast.makeText(this, "Connection failed", Toast.LENGTH_SHORT).show()
            })
        }
        binding.peerList.adapter = peerAdapter

        binding.refreshButton.setOnClickListener {
            peerDiscoveryManager.discoverPeers()
        }

        val filter = IntentFilter().apply {
            addAction(WifiP2pManager.WIFI_P2P_PEERS_CHANGED_ACTION)
        }
        registerReceiver(p2pReceiver, filter)

        peerDiscoveryManager.discoverPeers()
    }

    private fun populatePeers(devices: List<WifiP2pDevice>) {
        discoveredPeers.clear()
        devices.forEach { d ->
            discoveredPeers.add(Peer(d.deviceName, d.deviceAddress, true))
        }
        peerAdapter.notifyDataSetChanged()
    }

    override fun onDestroy() {
        super.onDestroy()
        unregisterReceiver(p2pReceiver)
    }
}
