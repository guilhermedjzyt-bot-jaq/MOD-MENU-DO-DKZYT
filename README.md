# DKZYT MOD EXTERNAL PRO

Projeto-base Android Studio: Java + C++17 + JNI + NDK.

## O que está implementado
- Aplicativo Android com package `com.dkzyt.external`.
- Solicitação de permissão de sobreposição (`SYSTEM_ALERT_WINDOW`).
- Menu flutuante com abrir/fechar, configurações e encerramento.
- Configuração de cor HEX persistida em SharedPreferences.
- Biblioteca nativa C++ carregada por JNI.
- Tela de demonstração gráfica com alvo fictício, desenhada em Canvas.

## Limite funcional
O projeto não injeta código em jogos ou processos de terceiros, não lê memória de jogos e não implementa aimbot/ESP contra jogadores. O desenho de demonstração usa coordenadas locais fixas.

## Requisitos
- Android Studio recente
- JDK 17
- Android SDK Platform 35
- Android NDK e CMake 3.22.1

## Compilar
1. Extraia o ZIP.
2. Abra a pasta `DKZYT_MOD_EXTERNAL_PRO` no Android Studio.
3. Aguarde a sincronização do Gradle.
4. Instale os componentes NDK e CMake se o Android Studio solicitar.
5. Execute `app` em um dispositivo Android 6.0+.
6. Para gerar APK: Build > Build Bundle(s) / APK(s) > Build APK(s).

Também é possível executar `./build.sh` em um ambiente com Gradle configurado.

## Ativar o overlay
1. Abra o aplicativo.
2. Toque em “ATIVAR MENU FLUTUANTE”.
3. Conceda a permissão “Exibir sobre outros apps”.
4. Volte ao aplicativo e ative o menu.

## Estrutura nativa
- `NativeBridge.java`: declara os métodos JNI.
- `jni_bridge.cpp`: implementação C++17.
- `CMakeLists.txt`: configuração da biblioteca `libdkzyt_native.so`.

## Segurança
O serviço de overlay é `exported=false`. A permissão de sobreposição é especial e precisa ser concedida pelo usuário nas configurações do Android.
