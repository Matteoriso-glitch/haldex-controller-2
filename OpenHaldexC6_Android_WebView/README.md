# OpenHaldex C6 Android APK wrapper

Questa è una piccola app Android in Java che apre in WebView l'interfaccia Wi‑Fi del controller OpenHaldex C6.

## URL predefinito

- `http://192.168.1.1/` per OpenHaldex-C6.
- È lasciato anche permesso cleartext per `192.168.4.1` come fallback/compatibilità.

## Uso

1. Accendi il controller OpenHaldex C6.
2. Dal telefono Android connettiti alla rete Wi‑Fi/hotspot del controller.
3. Apri l'app e premi **Ricarica**.

## Come generare l'APK

### Android Studio
1. Apri questa cartella con Android Studio.
2. Attendi il sync Gradle.
3. Build > Build APK(s).

### GitHub Actions
1. Crea un repository GitHub e carica questa cartella.
2. Vai in Actions > Build APK > Run workflow.
3. Scarica l'artifact `OpenHaldexC6-debug-apk`.

> Nota: l'APK generato in debug è per uso personale/test. Per distribuire l'app occorre firmarla con una chiave release.
