# Nearby

Nearby is a native macOS messenger built with Blood. It discovers people on your local network and sends messages directly between devices without a server or account.

![Nearby conversation view](docs/screenshots/chat.png)

## Download

Prebuilt optimized Apple Silicon builds (macOS 15+) are published on the [GitHub Releases](https://github.com/ryanm455/nearby/releases/latest) page.

1. Download and unzip `Nearby-<version>-macos-arm64.zip`.
2. Move `Nearby.app` to `/Applications` (or run it from anywhere).
3. Because release builds are ad-hoc signed, if macOS Gatekeeper blocks the first launch, clear the quarantine attribute and open it again:

```sh
xattr -dr com.apple.quarantine /path/to/Nearby.app
```

Allow **Local Network** access when prompted so Nearby can discover peers on your LAN.

## Discovery

When no peers are online yet, Nearby listens on your local network and updates automatically as soon as another copy appears.

![Waiting for nearby peers in Nearby](docs/screenshots/discovery.png)

## Build from source

Use [Blood 0.0.26](https://github.com/anomalyco/blood/releases/tag/v0.0.26) and the Xcode Command Line Tools on Apple Silicon. From the repository root, build the app and launch two copies to try it on one Mac:

```sh
./build-mac.sh --dev
open -n out/Nearby.app --args Alice
open -n out/Nearby.app --args Bob
```

Omit `--dev` to build an optimized release binary (`--release --opt 3 --lto full`):

```sh
./build-mac.sh
```

Opening `out/Nearby.app` without arguments uses your macOS username. Select a conversation and press Return or click the arrow to send. Each message can contain up to 4,096 UTF-8 bytes. **Delivered** means the recipient’s app acknowledged the message. **Unconfirmed** means no receipt arrived after three retries. Drafts and history are kept in memory until you quit.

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

## Releases

Pushing a version tag (for example `v0.1.0`) or triggering the **Release** workflow manually in GitHub Actions runs `blood check`, `blood lint`, and `blood test`, compiles an optimized macOS Apple Silicon binary (`--release --opt 3 --lto full`), packages `Nearby.app`, and publishes the zip archive and `SHA256SUMS.txt` to GitHub Releases.
