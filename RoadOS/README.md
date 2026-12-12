# RoadOS

Eski Android araç multimedya cihazları için hafif, yatay ekran odaklı yerel Android ana ekranı.

## Özellikler
- Android 5.0 (API 21) ve üzerini hedefleyen temel proje ayarı
- Harici UI kütüphanesi yok; Android'in yerel bileşenleri kullanılır
- Bluetooth ayarlarına, müzik uygulamasına, haritalara ve cihaz ayarlarına kısayollar
- Yatay ekrana göre düzenlenmiş koyu arayüz

## Derleme
1. Android Studio'da bu klasörü açın.
2. Android SDK Platform 35 ve Android Gradle Plugin 8.7.3 için gerekli Gradle dağıtımını kurun.
3. Gradle senkronizasyonunu tamamlayın.
4. Build > Build Bundle(s) / APK(s) > Build APK(s) seçin.

APK yolu: `app/build/outputs/apk/debug/app-debug.apk`

## Önemli sınırlar
Bu uygulama CarPlay veya Android Auto protokolünü uygulamaz. Telefona ek yazılım yüklemeden Bluetooth eşleştirme ve desteklenen sistem uygulamalarını açma amaçlı bir araç ana ekranıdır. Bluetooth ses bağlantısını Android multimedya cihazının kendi Bluetooth yığını yönetir. Gerçek CarPlay/Android Auto ekran yansıtma, sesli asistan entegrasyonu ve uygulama aktarımı bu APK tarafından sağlanmaz.

Cihazın Android sürümü ve ekran çözünürlüğü bilinmediği için gerçek donanım uyumluluğu henüz test edilmemiştir.
