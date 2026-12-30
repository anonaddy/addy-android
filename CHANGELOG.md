# Changelog

## [v6.6.5] - 2026-12-30

### addy.io

##### Added

- Added "Notify me about offers" toggle (off by default) in Account Notifications settings to opt in or out of `Offer` category notifications
- Added Material 3 Expressive check/cross thumb icons to switches (#101)

##### Fixed/Improved

- Fixed startup crash (`NetworkOnMainThreadException` / null `UiState`) when reading large API responses by moving response body reads to the IO dispatcher and guarding null parses (#100)
- Made description edit bottom sheets scrollable with a visible scrollbar and auto-sizing up to 12 lines (#106)
- Removed dead `maven.pkg.jetbrains.space` repository from Gradle configuration

## [v6.6.4] - 2026-12-19

### addy.io

##### Added

- Added a "Confirm alias deactivation" setting in App Settings to prevent accidental alias deactivation (#47)
- Added a "Show description instead of alias" option for Watch Alias notifications (#98)
- Added `contains word` and `does not contain word` string match options for rules
- Added `custom_alias_random_characters`, `custom_alias_random_length`, `custom_alias_random_charset` to `UserResource`, and `aliases` to `Domains`

##### Fixed/Improved

- Included deleted aliases when filtering/searching by "All" to match the web app (#96)
- Kept the alias list in a single column on phones in landscape and allowed 2-line alias title wrapping so long aliases stay readable (anonaddy/anonaddy#974)
- Fixed the alias card donut chart clipping in wide landscape rows
- Updated minimum supported addy.io instance version to 1.7.5
- Updated minimum Android SDK to Android 7.0 (API 24) to support updated AndroidX dependencies

## [v6.6.3] - 2026-11-27

### addy.io

##### Fixed/Improved

- Fixed setup falsely reporting invalid API key when network or DNS connection errors occur
- Added clear diagnostic error message for hostname resolution and network permission issues
- Prevented QR scanner from repeatedly triggering duplicate verification requests
- General networking stability improvements

### addy.io for Android wearables _(v1.7.1)_

##### Fixed/Improved

- Improved networking stability and error handling
- Performance improvements and other things to make the app even smoother

## [v6.6.2] - 2026-10-27

### addy.io

##### Added

- Added webhook rule action support to trigger external webhooks on matching emails
- Option to limit sends and replies on new aliases for custom domains
- Email verification screen with prohibited actions before completing registration
- Connection failure diagnostics via status.addy.io on splash screen

##### Fixed/Improved

- Updated minimum supported addy.io instance version to 1.7.4
- Performance enhancements and other improvements for a smoother experience

## [v6.6.1] - 2026-10-08

### addy.io

##### Fixed/Improved

- Fixed a crash on app launch for certain device languages

## [v6.6.0] - 2026-10-03

### addy.io

##### Highlights

- **Lightning-Fast Networking**: Migrated the entire networking layer from Fuel to OkHttp with R8 minification for faster response times and improved battery efficiency.
- **Android System Search (AppSearch)**: Search and access your aliases directly from your launcher or device search bar.
- **Quick Settings Tiles**: Instantly generate & copy a random alias to your clipboard or open the alias creator directly from your Quick Settings panel.
- **Foldable & Tablet Polish**: Optimized for large screens and foldables with responsive grid layouts, dynamic column sizing, and seamless state preservation across folds.
- **Digital Assistant & Shortcuts**: Create aliases quickly with Google Assistant commands and app launcher shortcuts.
- **Bulk Alias Management**: Multi-select aliases by long-pressing is now enabled by default, complete with smooth pagination and loading indicators.
- **Domain Sending Verification**: Check your custom domain DNS and mail delivery configuration directly within domain settings.

##### Added

- Deep link support to block senders and domains directly in Blocklist (`addy://blocklist?sender=...` or `?domain=...`)
- Block senders or domains directly from failed delivery details
- Quarantine action for custom rules
- Newsletter signup checkbox on registration form
- Preferred email client setting with mailto intent handling

##### Fixed/Improved

- Bumped minimum instance version to 1.7.3
- Display alias description in failed delivery details
- Redesigned responsive AppWidgets with improved scaling and dynamic theming
- Reordering rules is now smoother and only syncs to the server upon release
- Fixed UI padding and button clipping issues across several screens
- General stability, lifecycle, and memory improvements

### addy.io for Android wearables _(v1.7.0)_

##### Highlights

- Complete rewrite with modern MVVM architecture and Compose UI
- Redesigned Wear OS tile integration for quick alias generation

##### Fixed/Improved

- Fixed activity navigation loops and improved sync reliability with the phone app
- Performance improvements and other things to make the app even smoother

## [v6.5.0] - 2026-08-16

### addy.io

##### Added

- Support for Family Plans: You can now share custom domains with family plan members directly from domain settings
- Added new rule conditions (display from, header, alias catch-all status, attachment presence, spam status, DMARC validation, email size, and forwarded email counts)
- Added new rule actions (add/remove labels, set alias description, deactivate alias, and delete alias)

##### Fixed/Improved

- Bumped minimum instance version to 1.7.2
- Performance improvements and other things to make the app even smoother

### addy.io for Android wearables _(v1.6.7)_

##### Fixed/Improved

- Performance improvements and other things to make the app even smoother

## [v6.4.1] - 2026-08-08

### addy.io

##### Fixed/Improved

- Fixed an issue with the new ACCESS_LOCAL_NETWORK permission missing on self-hosted instances

### addy.io for Android wearables _(v1.6.7)_

##### Fixed/Improved

- Fixed an issue with the new ACCESS_LOCAL_NETWORK permission missing on self-hosted instances

## [v6.4.0] - 2026-07-30

### addy.io

##### Added

- Updated NATO view! Simply rotate your phone to landscape when viewing an alias to show it clearly to the cashier.
- Add the sender's email or domain to the blocklist on your account straight from a rule-action

##### Fixed/Improved

- Performance improvements and other things to make the app even smoother

### addy.io for Android wearables _(v1.6.6)_

##### Fixed/Improved

- Updated for WearOS 7
- Performance improvements and other things to make the app even smoother

## [v6.3.0] - 2026-07-15

### addy.io

##### Added

- Support for Android 17
- Support for labels, allowing you to organize and color-code your aliases
- You can now activate and deactivate recipients directly within the app

##### Fixed/Improved

- Performance improvements and other things to make the app even smoother

### addy.io for Android wearables _(v1.6.5)_

##### Fixed/Improved

- Performance improvements and other things to make the app even smoother

## [v6.2.7] - 2026-06-05

### addy.io

##### Added

- Support for adding and changing the description on recipients

## [v6.2.6] - 2026-05-25

### addy.io

##### Fixed/Improved

- Minor UI changes and fixes

## [v6.2.5] - 2026-05-24

### addy.io

##### Fixed/Improved

- Fixed a crash on tablet and foldable devices

## [v6.2.4] - 2026-05-24

### addy.io

##### Fixed/Improved

- Improved searching experience
- Moved multiple views to Material 3 Expressive language for a more playful UI
- Minor other UI improvements
- Performance enhancements and other improvements for a smoother experience

### addy.io for Android wearables _(v1.6.4)_

##### Fixed/Improved

- Minor other UI improvements
- Performance improvements and other things to make the app even smoother

## [v6.2.3] - 2026-05-07

### addy.io

##### Fixed/Improved

- Added support for blocklist pagination
- Added support for blocklist filtering
- Added support for searching through blocklist items
- Added support for filtering failed deliveries for inbound quarantined
- Reworked logic for counting failed deliveries
- Redesigned searchbar for aliases
- Redesigned tablet and foldable UI
- Performance enhancements and other improvements for a smoother experience

##### Removed

- Removed Global Search in favor of new searchbars

### addy.io for Android wearables _(v1.6.3)_

##### Fixed/Improved

- Performance improvements and other things to make the app even smoother

## [v6.2.1] - 2026-04-10

### addy.io

##### Fixed/Improved

- Fixed a crashing issue on foldables and tablets
- Redesigned the navigation rail for foldables and tablets
- Performance enhancements and other improvements for a smoother experience

## [v6.2.0] - 2026-04-10

### addy.io

##### Added

- Support for the new ‘inbound rejection’ feature

##### Fixed/Improved

- Completely redesigned the failed delivery view
- Added a new quick filter bar
- Redesigned blocklist UI
- Added the option to only be notified for inbound or outbound failed deliveries
- Performance enhancements and other improvements for a smoother experience

### addy.io for Android wearables _(v1.6.1)_

##### Fixed/Improved

- Performance improvements and other things to make the app even smoother

## [v6.1.0] - 2026-03-23

### addy.io

##### Added

- Support for pinning and unpinning aliases

##### Fixed/Improved

- Performance improvements and other things to make the app even smoother

### addy.io for Android wearables _(v1.6.0)_

##### Added

- Support for pinning and unpinning aliases

##### Fixed/Improved

- Performance improvements and other things to make the app even smoother

## [v6.0.1] - 2026-03-09

### addy.io

##### Added

- Support for the new blocklist feature

##### Fixed/Improved

- Improved use on foldables and tablets
- Minor UI changes to match Material 3 Expressive language
- Performance improvements and other things to make the app even smoother

### addy.io for Android wearables _(v1.5.8)_

##### Fixed/Improved

- Performance improvements and other things to make the app even smoother

## [v5.9.2] - 2026-02-14

### addy.io

##### Added

- Support for new alias formats

##### Fixed/Improved

- New subject placeholder hints when adding a new action
- Performance improvements and other things to make the app even smoother

### addy.io for Android wearables _(v1.5.7)_

##### Fixed/Improved

- When editing an alias, the actual email address is not being shown below the donut graph
- Updated gradle, kotlin version and more
- Performance improvements and other things to make the app even smoother

## [v5.9.1] - 2026-01-21

### addy.io

##### Added

- Added support for new 'Remove PGP Keys for a Specific Recipient' and 'Remove PGP Signatures for a Specific Recipient' features

##### Fixed/Improved

- Performance improvements and other things to make the app even smoother

## [v5.9.0] - 2026-01-08

### addy.io

##### Added

- Added option to show alias in phonetic alphabet style by tapping on the email-address when viewing an alias' details
- Added count of aliases in the aliases tab

##### Fixed/Improved

- Fixed an issue where the app would crash after opening it from the background
- Updated gradle, kotlin version and more
- Performance improvements and other things to make the app even smoother

### addy.io for Android wearables _(v1.5.6)_

##### Fixed/Improved

- Updated gradle, kotlin version and more
- Performance improvements and other things to make the app even smoother

## [v5.8.0] - 2025-12-13

### addy.io

##### Fixed/Improved

- Updated gradle, kotlin version and more
- Performance improvements and other things to make the app even smoother

### addy.io for Android wearables _(v1.5.5)_

##### Fixed/Improved

- Updated gradle, kotlin version and more
- Performance improvements and other things to make the app even smoother

# [v5.7.2] - 2025-07-25

### addy.io

##### Added

- Added the ability to resend failed deliveries
- Added the ability to create aliases with the "custom" domain format on shares aliases

##### Fixed/Improved

- Updated gradle, kotlin version and more
- Performance improvements and other things to make the app even smoother

### addy.io for Android wearables _(v1.5.4)_

##### Fixed/Improved

- Added support for WearOS 6

## [v5.7.1] - 2025-06-01

### addy.io

##### Fixed/Improved

- Updated dependencies
- Performance improvements and other things to make the app even smoother

## [v5.7.0] - 2025-04-10

### addy.io

##### Added

- Added support for the new "Restrict replies/sends to attached recipients" feature

##### Fixed/Improved

- Added support for Android 16
- Updated dependencies
- Deleted aliases will now display their deletion time in the aliases overview, distinguishing them from inactive aliases
- Performance improvements and other things to make the app even smoother

### addy.io for Android wearables _(v1.5.3)_

##### Fixed/Improved

- Performance improvements and other things to make the app even smoother

## [v5.6.1] - 2025-03-24

### addy.io

##### Fixed/Improved

- Updated dependencies
- Fixed a minor string issue in the username sheet
- Performance improvements and other things to make the app even smoother

### addy.io for Android wearables _(v1.5.2)_

##### Fixed/Improved

- Performance improvements and other things to make the app even smoother

## [v5.6.0] - 2025-02-18

### addy.io

##### Added

- Added mTLS support, after installing certificates to the Android keystore, these can now be selected in the setup process
- Added certificate expiration reminders when using mTLS
- Added the ability to enable and open logmanager from the setup screen by tapping the addy.io logo multiple times
- Added the ability to only copy the email addresses when sending mail from the app

##### Fixed/Improved

- Updated dependencies
- Fixed a crash when entering an invalid URL in the setup process
- Performance improvements and other things to make the app even smoother

### addy.io for Android wearables _(v1.5.1)_

##### Fixed/Improved

- Performance improvements and other things to make the app even smoother

## [v5.5.0] - 2025-02-01

### addy.io

##### Added

- Added the ability to change the default tab to open on app launch
- Added the ability to download failed deliveries (if enabled)

##### Fixed/Improved

- Improve wording of dates in alias list
- Renamed Dashboard to Home to keep consistency with the iOS app
- Updated dependencies

### addy.io for Android wearables _(v1.5.0)_

##### Fixed/Improved

- Performance improvements and other things to make the app even smoother

##### Removed

- Due to the need for watchfaces to comply with the new WFF format and the low usage of the original watchface, it has been discontinued. However, it is now available as a standalone app on Google Play under the name "Tokens watchface"

## [v5.4.3] - 2025-01-06

### addy.io

##### Fixed/Improved

- Fixed users not being able to create rules in some cases

### addy.io for Android wearables _(v1.4.9)_

##### Fixed/Improved

- Performance improvements and other things to make the app even smoother

## [v5.4.2] - 2024-11-17

### addy.io

##### Fixed/Improved

- Fixed crash when logging in using QR code

## [v5.4.1] - 2024-11-12

### addy.io

##### Fixed/Improved

- Fixed margin error
- Fixed a crash when editing a rule containing a deleted recipient
- Allow for refreshing every page in the app
- Optimized refresh token flow by locking in the username
- Check if the new token belongs to the same account

### addy.io for Android wearables _(v1.4.8)_

##### Fixed/Improved

- Performance improvements and other things to make the app even smoother

## [v5.4.0] - 2024-11-03

### addy.io

##### Added

- Users can now log in using their username and password, alongside the existing API key method
- New users can sign up for a hosted addy.io account directly within the app
- Users have the ability to subscribe to the hosted addy.io service from within the application

##### Fixed/Improved

- Dependencies and packages have been updated for better performance and security
- A new option has been added allowing users to review the app directly from the settings menu
- Various other enhancements have been made to improve overall usability and interaction

### addy.io for Android wearables _(v1.4.7)_

##### Fixed/Improved

- Performance improvements and other things to make the app even smoother

## [v5.3.2] - 2024-09-15

### addy.io

##### Fixed/Improved

- Changed the links to Github as the source code moved
- Changed the widget text when app is not set-up
- Minor changes in the app behaviour (such as automatically refreshing data when coming back from background after a while)

## [v5.3.1] - 2024-08-26

### addy.io

##### Fixed/Improved

- Made the links in account notification endpoint nullable
- Disabled the account notification feature for self hosted instances

## [v5.3.0] - 2024-08-24

### addy.io

##### Added

- Added the new last_used sorting option
- Added account notifications
- Added account notifications, notification feature

##### Fixed/Improved

- Made the app ready for Android 15
- Optimized animations
- Optimized network calls
- Performance improvements and other things to make the app even smoother

### addy.io for Android wearables _(v1.4.6)_

##### Fixed/Improved

- Performance improvements and other things to make the app even smoother

## [v5.2.9] - 2024-08-01

### addy.io

##### Added

- Added new regex options for domains and usernames
- Added new regex rule conditions

##### Fixed/Improved

- Performance improvements and other things to make the app even smoother

### addy.io for Android wearables _(v1.4.5)_

##### Fixed/Improved

- Performance improvements and other things to make the app even smoother

## [v5.2.8] - 2024-07-19

### addy.io

##### Fixed/Improved

- Moved back to targetSDK 34 after seeing some artifacts on some devices, will move back to targetSDK 35 soon.

## [v5.2.7] - 2024-07-19

### addy.io

##### Fixed/Improved

- Fixed an issue where the custom alias format was not available on self-hosted instances
- Targeting Android 15 now

### addy.io for Android wearables _(v1.4.4)_

##### Fixed/Improved

- Targeting WearOS 5 now

## [v5.2.6] - 2024-06-28

### addy.io

##### Fixed/Improved

- Fixed a crash when creating new rule action

## [v5.2.5] - 2024-06-28

### addy.io

##### Fixed/Improved

- Recipients in the rule editor actionsheet are now obtained instantly reducing the amount of calls
- Performance improvements and other things to make the app even smoother

### addy.io for Android wearables _(v1.4.3)_

##### Fixed/Improved

- Performance improvements and other things to make the app even smoother

## [v5.2.4] - 2024-06-26

### addy.io

##### Added

- Added new rule-conditions and actions for addy.io 1.2.1

##### Fixed/Improved

- Shared domains are now retrieved from the API instead of being hardcoded
- Performance improvements and other things to make the app even smoother, including but not limited to some string changes

### addy.io for Android wearables _(v1.4.2)_

##### Fixed/Improved

- Performance improvements and other things to make the app even smoother

## [v5.2.3] - 2024-04-08

### addy.io

##### Fixed/Improved

- Fixed crashes when opening the app from intents in some cases

### addy.io for Android wearables _(v1.4.1)_

##### Fixed/Improved

- Performance improvements and other things to make the app even smoother

## [v5.2.2] - 2024-04-06

### addy.io

##### Fixed/Improved

- Fixed crashes on self-hosted instances where the bandwidth was larger than an integer
- Implemented a custom User-Agent for better logging on addy.io instances

### addy.io for Android wearables _(v1.4.0)_

##### Fixed/Improved

- Performance improvements and other things to make the app even smoother

## [v5.2.1] - 2024-03-28

### addy.io

##### Fixed/Improved

- Fixed the last_used properties not being displayed in the local time format

### addy.io for Android wearables _(v1.3.9)_

##### Fixed/Improved

- Performance improvements and other things to make the app even smoother

## [v5.2.0] - 2024-03-25

### addy.io

##### Added

- View the last forwarded, last replied, last sent and last blocked moment of aliases
- Sort aliases by the last forwarded, last replied, last sent and last blocked moment

##### Fixed/Improved

- Performance improvements and other things to make the app even smoother

### addy.io for Android wearables _(v1.3.8)_

##### Fixed/Improved

- Performance improvements and other things to make the app even smoother

## [v5.1.0] - 2024-03-04

### addy.io

##### Added

- Receive a notification when one of your domains has a configuration error

##### Fixed/Improved

- API changes to make the app compatible with the new version of addy.io
- Performance improvements and other things to make the app even smoother

### addy.io for Android wearables _(v1.3.7)_

##### Fixed/Improved

- Performance improvements and other things to make the app even smoother

## [v5.0.2] - 2024-02-07

### addy.io

##### Fixed/Improved

- Fixed a crash on some tablets

### addy.io for Android wearables _(v1.3.4)_

##### Fixed/Improved

- ✨ Performance improvements and other things to make the app even smoother

## [v5.0.1] - 2024-01-23

### addy.io

##### Fixed/Improved

- Fixed the limit count for bandwidth and usernames on self-hosted instances

### addy.io for Android wearables _(v1.3.3)_

##### Fixed/Improved

- ✨ Performance improvements and other things to make the app even smoother

## [v5.0.0] - 2024-01-13

### addy.io

##### Added

- A brand new tablet UI, with embedded activities for the best big screen experience
- Home has now been renamed to Dashboard and shows more information
- Added support for the new "from-name" feature
- Added support for the new "can-login" feature

##### Fixed/Improved

- Some navigation icons have been changed to match the addy.io dashboard
- Forgotten aliases that are on the watchlist will now be removed automatically
- Disable the automatic update check by default to comply with F-Droid's "anti-feature" list
- Reduced API calls for a faster and smoother experience
- Increased the alias watcher and multiple alias management from 15 to 25 aliases
- Show a snackbar when alias has been disabled through the link in the email banner
- Fixed a bug where on self-hosted instances the app would show a limit of 0
- Performance improvements and other things to make the app even smoother

### addy.io for Android wearables _(v1.3.2)_

##### Fixed/Improved

- ✨ Performance improvements and other things to make the app even smoother

## [v4.8.1] - 2023-08-23

### addy.io

##### Fixed/Improved

- ✨ Performance improvements and other things I might have forgot to make the app even smoother

### addy.io for Android wearables _(v1.3.1)_

##### Fixed/Improved

- ✨ Optimized support for new wearables
- ✨ Performance improvements and other things to make the app even smoother

## [v4.8.0] - 2023-08-09

### addy.io

##### Fixed/Improved

- ✨ Updated the name from AnonAddy for Android to addy.io
- ✨ Updated the icons to reflect the new brand
- ✨ Performance improvements and other things I might have forgot to make the app even smoother

### addy.io for Android wearables _(v1.3.0)_

##### Fixed/Improved

- ✨ Updated the name from AnonAddy for Android to addy.io
- ✨ Updated the icons to reflect the new brand
- ✨ Performance improvements and other things to make the app even smoother

## [v4.7.0] - 2023-06-26

### AnonAddy for Android

##### Added

- ✉ Added the option to show suggestions when creating aliases by tapping a MAILTO: link

##### Fixed/Improved

- ✨ Support for Android 14
- ✨ Performance improvements and other things I might have forgot to make the app even smoother

### AnonAddy for Android Wearables _(v1.2.0)_

##### Fixed/Improved

- ✨ Support for Android 14
- ✨ Performance improvements and other things to make the app even smoother

## [v4.6.4] - 2023-05-29

### AnonAddy for Android

##### Fixed/Improved

- ✨ Performance improvements and other things I might have forgot to make the app even smoother

### AnonAddy for Android Wearables _(v1.1.7)_

##### Fixed/Improved

- ✨ Performance improvements and other things to make the app even smoother

## [v4.6.3] - 2023-04-29

### AnonAddy for Android

##### Fixed/Improved

- ✨ Added support for the SEND-intent filter allowing users to "share"-text to AnonAddy for Android for composing emails
- ✨ Performance improvements and other things I might have forgot to make the app even smoother

### AnonAddy for Android Wearables _(v1.1.6)_

##### Fixed/Improved

- ✨ Performance improvements and other things to make the app even smoother

## [v4.6.2] - 2023-04-10

### AnonAddy for Android

##### Fixed/Improved

- ✨ Added support for extra bundles for mailto links
- ✨ Performance improvements and other things I might have forgot to make the app even smoother

## [v4.6.1] - 2023-04-02

### AnonAddy for Android

##### Added

- 🎨 Added a new "Inverse Gradient" icon

##### Fixed/Improved

- ✨ Fixed an issue with appending CC/BCC addresses when tapping mailto links that do not contains such addresses
- ✨ Added support for 2 special characters in validation checks for mailto links
- ✨ Performance improvements and other things I might have forgot to make the app even smoother

### AnonAddy for Android Wearables _(v1.1.5)_

##### Added

- 🎨 Added a new "Inverse Gradient" icon

##### Fixed/Improved

- ✨ Performance improvements and other things to make the app even smoother

## [v4.6.0] - 2023-03-12

### AnonAddy for Android

##### Added

- 💳 Get notified when your subscription is about to expire thanks to the new "Subscription expiry notification"-feature which can be enabled under **App settings->Features and integrations**

##### Fixed/Improved

- ✨ Fixed profile sheet not showing an alert when an update is available
- ✨ Limit the amount of expiry notifications to 1 every day
- ✨ Performance improvements and other things I might have forgot to make the app even smoother

### AnonAddy for Android Wearables _(v1.1.4)_

##### Fixed/Improved

- ✨ Performance improvements and other things to make the app even smoother

## [v4.5.3] - 2023-02-25

### AnonAddy for Android

##### Fixed/Improved

- 🐛 Fix crash when dynamic shortcuts exceed the rate limit

## [v4.5.2] - 2023-02-19

### AnonAddy for Android

##### Fixed/Improved

- ✨ Added support for parameters in mailto: links (subject, cc, bcc and body)
- ✨ Performance improvements and other things I might have forgot to make the app even smoother

### AnonAddy for Android Wearables _(v1.1.3)_

##### Fixed/Improved

- ✨ Performance improvements and other things to make the app even smoother

## [v4.5.1] - 2023-01-30

### AnonAddy for Android

##### Fixed/Improved

- ✨ Performance improvements and other things I might have forgot to make the app even smoother

### AnonAddy for Android Wearables _(v1.1.2)_

##### Fixed/Improved

- ✨ Performance improvements and other things to make the app even smoother

## [v4.5.0] - 2023-01-14

### AnonAddy for Android

##### Added

- 🔄 Manual refresh data and check for updates by swiping down on the home screen
    - This prevents a lot of API calls from being made when switching between the pages
    - Data in separate activities will still automatically refresh

##### Fixed/Improved

- ✨ Performance improvements and other things I might have forgot to make the app even smoother

### AnonAddy for Android Wearables _(v1.1.1)_

##### Fixed/Improved

- ✨ Performance improvements and other things to make the app even smoother

## [v4.4.0] - 2022-12-05

### AnonAddy for Android

##### Added

- 📌 Shortcuts have been added, long press the app icon to quickly create a new alias or hop back to the latest alias you were managing
- 🫣 A new privacy has been added and can be used to hide aliases in notifications, widgets and shortcuts

##### Fixed/Improved

- ✨ Some UI elements were updated to reflect the new M3 design, such as switches and widgets
- ✨ Performance improvements and other things I might have forgot to make the app even smoother

### AnonAddy for Android Wearables

##### Fixed/Improved

- ✨ Improved support for devices with a digital crown like the Google Pixel Watch
- ✨ Performance improvements and other things to make the app even smoother

## [v4.3.2] - 2022-10-19

### AnonAddy for Android

##### Fixed/Improved

- ✨ Fixed an issue where an unstable or loss of internet connection could reset the "Alias Watcher"-cache resulting in the notifications to re-appear.
- ✨ Performance improvements and other things I might have forgot to make the app even smoother

### AnonAddy for Android Wearables

##### Fixed/Improved

- ✨ Performance improvements and other things to make the app even smoother

## [v4.3.1] - 2022-09-29

### AnonAddy for Android

##### Fixed/Improved

- ✨ The progressbars on the home page will now shimmer when there is no limit
- ✨ Fixed the domain_mx_validated_at value not showing the actual datetime
- ✨ Fixed a crash on certain devices running MIUI
- ✨ Performance improvements and other things I might have forgot to make the app even smoother

### AnonAddy for Android Wearables

##### Fixed/Improved

- ✨ Optimized the process of sending aliases from your wearable to your device on Android 13 devices

## [v4.3.0] - 2022-09-03

### AnonAddy for Android

##### Added

- 🎨 Added the option to change the app icon, adding 2 extra icons to choose from in addition to the Material You icon

##### Fixed/Improved

- ✨ The app will now focus on the search bar after entering an invalid search result
- ✨ Fixed a crash when Gitlab is having maintenance
- ✨ Performance improvements and other things I might have forgot to make the app even smoother

### AnonAddy for Android Wearables

##### Added

- 🎨 The ability to choose the app icon extends to your wrist. If you choose a new icon in the main app while your wearable is connected, the icon
  will change there too.

##### Fixed/Improved

- ✨ Performance improvements and other things I might have forgot to make the app even smoother

## [v4.2.1] - 2022-08-22

### AnonAddy for Android

##### Fixed/Improved

- ✨ Fixed a crash when using app security

## [v4.2.0] - 2022-08-18

### AnonAddy for Android

##### Added

- 🔠 Added API expiry check, receive a notification and get insight on when your API key will expire
- 📷 Set up AnonAddy for Android using the QR code displayed on the AnonAddy instance when creating an API key

##### Fixed/Improved

- ✨ Performance improvements and other things I might have forgot to make the app even smoother
- ⌚ Fixed issues with sending aliases from your wearable to your device on Android 13 devices

### AnonAddy for Android Wearables

##### Fixed/Improved

- ✨ Performance improvements and other things I might have forgot to make the app even smoother
- ⌚ Fixed issues with sending aliases from your wearable to your device on Android 13 devices

## [v4.1.0] - 2022-08-13

### Added

- 🔑 Added the option for enabling/disabling inline encryption
- 👁 Added the option for enabling/disabling protected headers

### Fixed/Improved

- ✨ Performance improvements and other things I might have forgot to make the app even smoother

## [v4.0.2] - 2022-07-07

### Fixed/Improved

- As of this version, the version with and version without Google Play services are separated to ensure user privacy. The version with Google Play
  Services will only be offered via Google Play and has the necessary APIs to use "AnonAddy for Android Wearables". The variant without Google Play
  Services will be served to F-Droid and Gitlab (APK) users.

## [v4.0.1] - 2022-07-04

### Fixed/Improved

- Changed wearOS standalone to false as it requires the app to setup

## [v4.0.0] - 2022-07-01

### Added

- ⌚ What time is it? Time for another alias! Introducing AnonAddy for Android Wearables!
  - View your last 15 aliases with activity
  - In addition to the 15 aliases, favorite 3 aliases that will always appear on top of the list
  - Activate/deactivate aliases
  - Create new aliases from your wrist
  - Enjoy a unique watch face
  - To learn more visit [this blogpost I made](https://stjin.host/?p=14530)
  - **Changelogs for future AnonAddy for Android Wearable updates will be shown within the main app**
- 📲 AnonAddy for Android Wearables integration
  - Send aliases from your device to your wearable
  - Open aliases from your wearable on your phone
- 👆🏼 Manage multiple aliases at once
  - To learn more, go to Settings->Features and integrations
- 👆🏼 Long press sections/cards to show all of the description text
- 📳 Added subtle haptic on some elements
- 🤖 Android 13 support, *beep boop*
  - New monochrome icons
  - Predictive back-gesture support
  - Boring API updates
- ✨ Brand new, gorgeous animations and loading indicators throughout the app
- 👤 Added catch-all for usernames
- 🌐 Added domain MX verified status

### Fixed/Improved

- ✨ Performance improvements and other things I might have forgot to make the app even smoother

## [v3.3.6] - 2022-02-18

### Fixed/Improved

- Fixed a bug where self-hosted instances with version 0.10.0 or higher would be marked as incompatible

## [v3.3.5] - 2022-02-02

> **_NOTE:_**  3.3.0-3.3.4 Never released because Google refused the new updates multiple times.

### Added

- 📧 You can now filter and sort aliases in the aliases tab for a clearer view
- ➕ Thanks to a new floating action button you can now create aliases while scrolling

### Fixed/Improved

- 🎨 Moved to MD3 design
  - The app got a slightly different but more vibrant color palette
  - Enable "use dynamic colors" in the appearance settings of the app to let it blend in with your system theme (Android 12 or higher required). This
    eliminates the need for the "Material You" builds
  - You can now tap the appbar to scroll up the page
  - The (new) bottomnavigation now has animated icons
  - The big widget-style has been redesigned
- 📃 Added the "Run rule on" options for creating rules
- 🕷 Fixed a bug where folding/unfolding your foldable while creating a rule would reset the screen
- 🕷 Fixed a bug where the app would crash when coming back to it after having it idle for a certain amount of time
- ✨ The number of API requests that are made is now reduced.
- ✨ Performance improvements and other things I might have forgot to make the app even smoother

## [v3.2.1] - 2021-10-17

### Added

- 🗃️ Introducing AnonAddy Backup, securely backup app configuration for the move to another device or re-installation of the app.
  - Choose the location where the backups are stored on your device
  - Encrypt the backup with your own password
  - Make periodic backups without worry
  - Use the backup log to view the status of previous backup jobs
  - Get notified when a periodic backup fails
- Added the ability to restore backups from the setup screen

### Fixed/Improved

- Re-designed the logmanager
- Re-designed the setup screen
- Performance improvements and other things I might have forgot to make the app even smoother

## [v3.1.3] - 2021-10-02

### Fixed/Improved

- Fixed some string issues
- Changed the return key into a search key on the keyboard when using the global search option
- Performance improvements and other things I might have forgot to make the app even smoother

## [v3.1.2] - 2021-09-11

### Fixed/Improved

- Fixed the web intent resolution not working on some devices
- Created a separate integration section for web intent resolution under features/integrations settings
- Performance improvements and other things I might have forgot to make the app even smoother

## [v3.1.1] - 2021-08-21

### Fixed/Improved

- Fixed the alias integration not working on some devices
- Performance improvements and other things I might have forgot to make the app even smoother

## [v3.1.0] - 2021-08-15

### Added

- View and manage your failed deliveries! Optionally, you can also receive a notification in case of failed deliveries

### Fixed/Improved

- More UI changes that make the app look better
  - The iconography has changed from Material to Tabler for a unique experience
  - More animations

- Performance improvements and other things I might have forgot to make the app even smoother

## [v3.0.0] - 2021-07-31

### Added

- Added a brand new statistic widget for flexing with your AnonAddy stats, resize the widget to show and rearrange the stats
- It's now possible to "forget" your alias from the app
- Introducing "Email action integration", create aliases and send emails from aliases from... anywhere! Without opening the app! Open the new "
  Features and integrations" section in the app settings to learn more
- Keep the app up-to-date with the new "AnonAddy updater", allowing your to check for updates and get notified when new updates are available

### Fixed/Improved

- 🎨 Massive UI redesign with Android 12 and simplicity in mind
  - One-handed interface, simply swipe down from any screen to move content down for better accessibility
  - Cards and raises are now used for a clean-looking, easier-to-understand design
  - The initials of your AnonAddy username are now used instead of the user icon, along with your system accent color
  - A new app icon, that changes according to your system accent (Android 12 only)
  - Softer colors
  - Bigger, clearer buttons with more space between elements
  - Animations! Most progressbars are now replaced with morphing buttons
  - Improved shimmers
  - Improved tablet layout

- Updated shared domains list
- Select the recipients for an alias when creating a new alias
- Performance improvements and other things I might have forgot to make the app even smoother

## [v2.1.0] - 2021-05-16

### Fixed/Improved

- [IMPROVED] Support for Android 12
- [IMPROVED] Added keyboard animations
- [IMPROVED] Move content from bottomdialogs above keyboard if there is space
- [IMPROVED] Overall app improvements

## [v2.0.3] - 2021-04-19

### Fixed/Improved

- [IMPROVED] Updated libraries
- [IMPROVED] Added "Use Reply-To Header For Replying" to AnonAddy settings
- [IMPROVED] Overall app improvements

## [v2.0.2] - 2021-02-08

### Fixed/Improved

- [IMPROVED] Updated shared domains

## [v2.0.1] - 2021-01-18

### Added

- 📋 [NEW] Sending an email from an alias will now also copy the recipients to the clipboard

## [v2.0.0] - 2021-01-11

### Added

- 🌐 [NEW] Get full control over how often background data such as widgets are refreshed
- 👁️ [NEW] [APP EXCLUSIVE] Watch your aliases to get notified when it forwards a new email
- ✉  [NEW] Quickly send emails from an alias
- 🔤  [NEW] Added random characters alias format
- 💳 [NEW] View the subscription end date

### Fixed/Improved

- 🖌️ [IMPROVED] There are some major and minor UI improvements making the app look even better on phones, tablets and foldables
- 🔐 [IMPROVED] The app just got even more secure as it now also requires authentication for actions being executed from the widget or intents
- 🧈 [IMPROVED] Lot's of love and butter has gone into this release to make the app smoother and more lightweight than ever before. Especially the widget got a big improvement
- 🦋 [IMPROVED] Minor bugs have been fixed

## [v1.1.3] - 2020-12-08

### Fixed/Improved

- 🐛 [BUG FIX] Deleted alias section is not collapsed by default
- 🙋 [FEATURE REQUEST] Switch between panels by swiping left/right

## [v1.1.2] - 2020-11-21

### Fixed/Improved

- 🖥️ Optimized UI for big screens
- 🐛 [BUG FIX] Improved responsiveness when switching fragments
- 🙋 [FEATURE REQUEST] Added link to gitlab page
- 🙋 [FEATURE REQUEST] Separated deleted aliases into a different section

## [v1.1.1] - 2020-10-24

### Fixed/Improved

- Added the forgotten piece of the custom alias format >.<
- Fixed crash at double Biometrics authentication prompt when dark mode was enabled

## [v1.1.0] - 2020-10-24

### Added

- 📋 Added new rule-editor (beta)
- The feature is still in beta, and might not be available on the hosted instance - For self-hosted instanced, enable the rule feature in order to use
  this editor
- 🔤 Added catch-all switch for AnonAddy v0.4.0>
- ⌨ Added custom alias format option
- 💸 Added subscription check for random words alias format
- 💌 Show changelog on update
- 🛠️ Added version check (for self hosted instances)

### Fixed/Improved

- 🔎 Improved the search function
- 🌟 UI improvements
