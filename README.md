# Thomson WiFi Mouse

Android phone remote + Android TV receiver for Thomson televisions.

## Planned architecture
- `phone`: remote control, touchpad, keyboard and directional navigation.
- `tvreceiver`: local Wi-Fi command receiver and optional mouse-pointer overlay.

Both devices must be on the same trusted Wi-Fi network. The TV receiver must be installed and granted the required overlay permission before a pointer can appear.

## Compatibility
Target: Android TV / Google TV. Thomson model and Android version still need confirmation. TV manufacturers and firmware versions may restrict overlay windows and input injection; a visible pointer is not guaranteed on every model.

## Build
GitHub Actions builds debug APKs for both modules and uploads them as an artifact.
