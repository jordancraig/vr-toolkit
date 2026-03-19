![VR Logo](http://www.villainrom.co.uk/forum/styles/drift/light/xenforo/vr_forum_logo.png)


Villain Toolkit
==========

Villain Toolkit is an open source Android application that ROM developers can use to notify their users of ROM and kernel updates over the air. It also allows the developer to present a list of tweaks or options that the user can flash separately.

## Overview

Villain Toolkit provides a tabbed interface for Android custom ROM users to:

- **ROM Updates** — Check for and download the latest ROM builds over the air, with progress tracking and download management
- **Kernel Updates** — View the current kernel version and fetch available kernel updates from a remote source
- **Bug Reports** — Browse a live list of known bugs fetched from a remote JSON endpoint
- **About** — View information about the ROM and app

Update data is served from remote JSON files (e.g. hosted on Dropbox), making it easy for ROM developers to push notifications without updating the app itself. The app also includes an anonymous statistics reporting service that runs in the background.

## Technical Details

- **Language:** Java
- **Platform:** Android (minimum SDK 15 / Android 4.0.3)
- **UI:** ActionBar with swipeable tabs using `ViewPager` and `Fragment`-based content
- **Networking:** `AsyncTask`-based HTTP requests using Apache HttpClient; JSON parsing via `org.json`
- **Downloads:** Files saved to `/VillainToolKit/ROMs/` on external storage
- **Background Services:** `ReportingService` with a `BroadcastReceiver` for boot and connectivity events

## How to Build

      git clone git@github.com:JieeHD/vr-toolkit.git

      Add to Eclipse, make your changes and export as an Android application! :D
