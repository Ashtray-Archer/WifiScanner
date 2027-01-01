# Charcoal WiFi Scanner

Seven canonical resource files come from android-NDK
`38d6899706d855201239d86e1629e2620c0e8821` and are checked by the shared
canonical Grease copy guard. Existing Material3 controls, toolbar and popup
styles use the fixed neutral surface/text/border roles. Both resource modes
resolve to charcoal; the framework parent is explicitly dark and the initial
mode preference defaults to dark. Existing stored mode/accent choices remain
stored, and the optional green highlight is retained. No Java/Kotlin framework,
Gradle plugin or replacement interface is introduced.

Three bars use pale blue and four bars use the shared success green. The
adapter binds both the signal label and the icon tint. SignalRowTest binds
adjacent rows at the -56/-55 dBm boundary and recycles the stronger row under
both resource modes and both themes on Robolectric API 29 and 34. The pale error badge uses dark foreground for
legibility. Lists, scans, location permissions, favorites, sorting, copying,
export, stored scan data and package/version are unchanged.

The added CI uses the existing Gradle project to compile, test and lint a debug
fixture. The release private key and historical debug identity are unavailable;
that fixture is not an approved signed C67 upgrade. No identity is borrowed or
replaced. API29/API34 both-mode screenshots, dialogs, scan-state and lifecycle
acceptance and all physical C67 checks are NOT_RUN. Build/copy checks alone do
not establish them. No release, merge or installed-app replacement is performed.

The shared and Material3-specific window attributes now use actual API27/29/31
resource inheritance, preserving the API26 floor and full lint checks. The
seven canonical files are required by the updated copy guard; absent version
files are rejected. Current APK/test/lint qualification must rerun on this head.

The versioned shared and app-specific resources remove all seven NewApi errors.
The remaining inherited lint failure is the Android12 fine/coarse request pair.
Declare and request COARSE alongside the already-required FINE permission;
retain the existing precise-permission gate for Wi-Fi scan-result access and the
existing denied/approximate-only UI. No location API is added or called.
Lint remains enabled. Reference:
https://developer.android.com/develop/sensors-and-location/location/permissions/runtime.
