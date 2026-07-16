import { registerPlugin } from '@capacitor/core';
const VpnBridge = registerPlugin('VpnBridge');

document.getElementById('connectBtn').addEventListener('click', async () => {
  const status = document.getElementById('status');
  status.innerText = "Connecting...";

  const wgConfig = `
[Interface]
PrivateKey = CLIENT_PRIVATE_KEY_HERE
Address = 10.0.0.2/32
DNS = 1.1.1.1

[Peer]
PublicKey = SERVER_PUBLIC_KEY_HERE
Endpoint = YOUR_SERVER_IP:51820
AllowedIPs = 0.0.0.0/0
  `;

  try {
    await VpnBridge.connect({ config: wgConfig });
    status.innerText = "Connected";
  } catch (e) {
    status.innerText = "Error: " + e.message;
  }
});
