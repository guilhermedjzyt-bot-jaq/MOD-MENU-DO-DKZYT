#include <jni.h>
#include <string>

extern "C" JNIEXPORT jstring JNICALL
Java_com_dkzyt_external_NativeBridge_status(JNIEnv* env, jclass) {
    const std::string message = "NATIVE ONLINE • JNI/C++17";
    return env->NewStringUTF(message.c_str());
}

extern "C" JNIEXPORT jint JNICALL
Java_com_dkzyt_external_NativeBridge_versionCode(JNIEnv*, jclass) {
    return 1;
}
