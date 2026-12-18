# صقر · Saqr

**صقر** تطبيق أندرويد يخلّي Claude يتحكم في جوالك من الجوال نفسه، بدون كمبيوتر: تكتب أو تقول طلبك في فقاعة عائمة، وهو يقرأ الشاشة ويضغط ويكتب لين يخلّص المهمة، ويستأذنك قبل أي إرسال أو شراء أو حذف. يشتغل بـ Claude Code وباشتراك Claude حقك.

**Saqr** is an Android app that lets Claude operate your phone from the phone itself, no computer needed: ask in a floating bubble, and it reads the screen, taps and types until the task is done, asking before anything is sent, bought or deleted. It runs Claude Code on your own Claude plan.

## التثبيت · Install

1. من جوالك افتح صفحة [آخر إصدار](../../releases/latest) ونزّل **saqr.apk**. · On your phone, open the [latest release](../../releases/latest) and download **saqr.apk**.
2. افتح الملف واسمح بالتثبيت من المتصفح إذا سألك. · Open it and allow installs from your browser if asked.
3. افتح صقر واتبع خطوات الإعداد: اختر **Claude Code** وسجّل دخول بحساب Claude، وفعّل خدمة الوصول (Accessibility) لما يطلبها. · Open Saqr and follow the setup: pick **Claude Code**, sign in with your Claude account, and turn on its accessibility service when asked.

إذا رفض الجوال تفعيل خدمة الوصول: معلومات التطبيق ← ⋮ ← **السماح بالإعدادات المقيدة**. · If Android won't let you turn the accessibility service on: App info → ⋮ → **Allow restricted settings**.

يحتاج أندرويد 11 أو أحدث (arm64). · Needs Android 11 or newer (arm64).

## البناء · Building

كل دفعة إلى `main` تبني التطبيق على GitHub Actions. ومع مفتاح التوقيع ينشر `saqr.apk` موقّعاً كإصدار، والتطبيق يحدّث نفسه من إصدارات هذا المستودع. التوقيع يحتاج السر `SAQR_SIGNING_KEY` في إعدادات المستودع.

Every push to `main` builds the app on GitHub Actions; with the signing key set, it also publishes the signed `saqr.apk` as the release `v<version>`, which the app updates itself from. Signing needs the `SAQR_SIGNING_KEY` repository secret (`password:keystore-in-base64`).

## المصدر والرخصة · Origin and license

صقر نسخة معدّلة من **[Buddy](https://github.com/ghorbelhamdi/buddy-android)** للمطوّر Hamdi Ghorbel، الإصدار 2.9.0، بموجب رخصة Apache 2.0 (انظر [LICENSE](LICENSE)). وصقر غير تابع لـ Buddy ولا لـ Anthropic.

Saqr is a modified version of **[Buddy](https://github.com/ghorbelhamdi/buddy-android)** by Hamdi Ghorbel (v2.9.0), under the Apache License 2.0 ([LICENSE](LICENSE)). It is not made by or affiliated with Buddy's author or Anthropic. Changes from Buddy:

- Name (Saqr / صقر), launcher icon and package id (`ae.saqr.assistant`), so it installs alongside Buddy.
- The app's own text, and the instructions its agent reads, call it Saqr.
- Updates come from this repository's releases (`saqr.apk`).
- The build workflow (`.github/workflows/build.yml`) builds only the GitHub APK and saves its logs on the `build-logs` branch.

Buddy's own README is kept at [docs/BUDDY-README.md](docs/BUDDY-README.md). Third-party components keep their licenses in [third_party](third_party).
