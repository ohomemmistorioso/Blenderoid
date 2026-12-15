#include <jni.h>

extern "C"
JNIEXPORT jstring JNICALL
Java_org_blenderoid_app_MainActivity_nativeEngineStatus(JNIEnv* env, jclass) {
    return env->NewStringUTF(
        "Base Android funcionando. Motor Blender 2.79b ainda não integrado."
    );
}
