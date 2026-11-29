PRUEBA ANDROID
==========================================

Autor: Sergio Pérez
Repositorio: https://github.com/Seryova/prueba_Tecnica.git

REQUISITOS
- Android Studio Koala Feature Drop (2024.1.2) o más reciente
- JDK 17 (incluido en Android Studio)
- Android SDK Platform 34 (Android 14) instalado
  (Tools > SDK Manager > SDK Platforms > Android 14.0)
- Emulador o dispositivo con Android 7.0 (API 24) o superior
- Conexión a Internet (la lista se descarga de un endpoint)

VERSIONES DEL PROYECTO
- Android Gradle Plugin: 8.6.0
- compileSdk / targetSdk: 34
- minSdk: 24
- Kotlin
- Dependencias principales:
    androidx.core:core-ktx                     1.13.1
    androidx.appcompat:appcompat               1.7.0
    com.google.android.material:material       1.12.0
    androidx.activity:activity                 1.9.3
    androidx.constraintlayout:constraintlayout 2.1.4
    androidx.fragment:fragment-ktx             1.6.2
    androidx.recyclerview:recyclerview         1.3.2
    androidx.lifecycle:lifecycle-runtime-ktx   2.6.2
    org.jetbrains.kotlinx:kotlinx-coroutines-android 1.7.3
    com.squareup.retrofit2:retrofit            2.9.0
    com.squareup.retrofit2:converter-gson      2.9.0

IMPORTANTE: no actualizar las dependencias aunque Android Studio
lo sugiera. Las versiones más recientes de core-ktx y activity
requieren compileSdk 36/37 y un Gradle Plugin más nuevo, y el
proyecto dejaría de compilar.

CÓMO EJECUTAR
1. Clonar el repositorio:
   git clone https://github.com/Seryova/prueba_Tecnica.git
2. En Android Studio: File > Open > seleccionar la carpeta "prueba".
3. Esperar a que termine la sincronización de Gradle.
4. Elegir un emulador o dispositivo y pulsar Run 'app' (Shift+F10).

CÓMO PROBAR
- Usuario y contraseña son ficticios: sirve cualquier valor que cumpla las reglas.
- Usuario: mínimo 8 caracteres. Contraseña: mínimo 6 caracteres.
- Ejemplo válido: usuario rmendez123 / contraseña 1234567 como en las instrucciones del documento.
- Si un campo está vacío o es demasiado corto, se muestra una alerta.
- En Detalle de cuenta, el ícono de logout y el botón Confirmar
  cierran la pantalla y regresan al Login.

ESTRUCTURA
- LoginActivity: formulario y validaciones.
- StatementActivity: Toolbar (título y logout), FragmentStatement y botón Confirmar.
- FragmentStatement: RecyclerView con los movimientos.
- StatementAdapter: dibuja cada movimiento (débito en rojo, crédito en verde).
- ApiService / Models: consumo del endpoint con Retrofit.

TECNOLOGÍAS
- Kotlin, View Binding, AppCompat, Material Components
- Retrofit 2 + Gson (GET sin headers ni parámetros)
- Corrutinas (lifecycleScope)

ENDPOINT brindado en el documento.
GET https://91f7b927-de7a-401b-8a73-f0fd9b35764d.mock.pstmn.io/user/statements