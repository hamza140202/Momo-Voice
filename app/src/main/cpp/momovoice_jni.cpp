/**
 * Momo Voice JNI Bridge
 * Connects Kotlin to Whisper.cpp native layer.
 *
 * Required native operations:
 * - initializeModel(modelPath)
 * - releaseModel()
 * - transcribe(audioData, sampleRate, language)
 * - transcribeStreaming(audioChunk, sampleRate, language)
 * - cancel()
 * - getModelInfo()
 */

#include <jni.h>
#include <string>

extern "C" JNIEXPORT void JNICALL
Java_com_babymomo_voice_transcription_WhisperNative_initializeModel(
    JNIEnv* env,
    jobject /* this */,
    jstring model_path) {
    // TODO: Initialize Whisper.cpp model
}

extern "C" JNIEXPORT void JNICALL
Java_com_babymomo_voice_transcription_WhisperNative_releaseModel(
    JNIEnv* env,
    jobject /* this */) {
    // TODO: Release Whisper.cpp model and free memory
}

extern "C" JNIEXPORT jstring JNICALL
Java_com_babymomo_voice_transcription_WhisperNative_transcribe(
    JNIEnv* env,
    jobject /* this */,
    jbyteArray audio_data,
    jint sample_rate,
    jstring language) {
    // TODO: Run Whisper transcription
    return env->NewStringUTF("");
}

extern "C" JNIEXPORT void JNICALL
Java_com_babymomo_voice_transcription_WhisperNative_cancel(
    JNIEnv* env,
    jobject /* this */) {
    // TODO: Cancel in-progress transcription
}

extern "C" JNIEXPORT jstring JNICALL
Java_com_babymomo_voice_transcription_WhisperNative_getModelInfo(
    JNIEnv* env,
    jobject /* this */) {
    // TODO: Return model info as JSON
    return env->NewStringUTF("{}");
}
