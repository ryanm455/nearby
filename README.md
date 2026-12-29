# Nearby

Nearby is a native macOS messenger built with Blood. It discovers people on your local network and sends messages directly between devices without a server or account.

## Build and run

Use [Blood 0.0.26](https://github.com/anomalyco/blood/releases/tag/v0.0.26) and the Xcode Command Line Tools on Apple Silicon. From the repository root, build the app and launch two copies to try it on one Mac.

```sh
./build-mac.sh --dev
open -n out/Nearby.app --args Alice
open -n out/Nearby.app --args Bob
```

For a release build, omit `--dev`. Opening `out/Nearby.app` without arguments uses your macOS username. Allow local network access when prompted.

Select a conversation and press Return or click the arrow to send. Each message can contain up to 4,096 UTF-8 bytes. **Delivered** means the recipient’s app acknowledged the message. **Unconfirmed** means no receipt arrived after three retries. Drafts and history are kept in memory until you quit.

## Networking and privacy

Use a trusted network. Names are self-reported and messages are unencrypted.

Nearby announces its name over IPv4 multicast on `239.255.42.72:42711`. Copies on the same Mac also discover one another over loopback on UDP ports 42712–42727. Messages and receipts use direct UDP. If only local copies appear, check macOS Local Network permissions, firewall settings and Wi-Fi client isolation.

## Checks

```sh
blood check
blood lint
blood test
```

The integration test uses two local UDP sockets to verify discovery, two-way messaging, receipts and duplicate suppression.
