# Orchid Billing – APK via GitHub

1. Create a new **private** repository on github.com.
2. Upload everything in this folder, keeping the structure (including the hidden `.github` folder).
3. Open the **Actions** tab → **Build APK** → **Run workflow** (it also runs on every push to `main`).
4. After about 5 minutes, open the finished run and download **Orchid-Billing-APK** under Artifacts. Unzip it and install `app-debug.apk` on your phone (allow "install unknown apps").

Notes
- To change the app, edit `www/index.html` and push.
- `debug.keystore` keeps the signing key the same for every build, so new versions install over the old one and saved bills are kept. Keep the repo private.
- Download PDF opens Android's print dialog: choose **Save as PDF**.
