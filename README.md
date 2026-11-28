# AHIYA SEO PRO — Android Starter v1.0

A phone-first Android app with a premium dark interface and zero paid API dependencies.

## Included in v1.0
- Technical page audit: HTTP status, title, meta description, H1 count, canonical, viewport, image alt attributes, links and rough word count.
- Offline keyword topic ideas (not search-volume data).
- On-page content checks.
- Offline rule-based SEO assistant (not a hosted LLM).
- Manual rank-position snapshots saved locally.
- Public web mention search shortcut for backlink discovery.

## Important limitations
This is an independent Android companion/starter, not a bundled Android port of every OpenSEO server feature. The upstream OpenSEO project documents keyword research, rank tracking, competitor insights, backlinks, site audits and AI visibility, but its full SEO data workflows require a DataForSEO API key. This project deliberately uses no paid API, so it cannot provide a proprietary global backlink index, verified keyword volumes/difficulty, automated Google rank tracking, Search Console account data, or multi-model AI visibility metrics. It does not fabricate those values.

## Build on Android using GitHub Actions
1. Create a GitHub repository named `AHIYA-SEO-PRO`.
2. Upload all files from this folder, keeping the same folder structure.
3. Open the **Actions** tab and enable GitHub Actions if prompted.
4. Run **Build AHIYA SEO PRO APK**.
5. Open the completed workflow run → Artifacts → download `AHIYA-SEO-PRO-debug-apk`.
6. Extract the ZIP and install `app-debug.apk` on Android. If prompted, allow installation from that source.

## Local build
Requires JDK 17, Android SDK platform 35 and Gradle 8.9:
`gradle assembleDebug`

APK output:
`app/build/outputs/apk/debug/app-debug.apk`

## Privacy
Audited page HTML is fetched by the Android app and analyzed locally in the WebView. No analytics SDK or remote AI endpoint is included. Use only on websites you are authorized to test; respect robots.txt, rate limits and site terms. This initial audit is a single-page check, not a full-site crawler.
