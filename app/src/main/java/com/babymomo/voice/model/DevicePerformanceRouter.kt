package com.babymomo.voice.model

/**
 * Recommended processing tier based on device capabilities.
 */
enum class DeviceTier {
    WHISPER_ONLY,
    FAST_LLM,
    ADVANCED_LLM
}

/**
 * Uses RAM, CPU architecture, model availability, Android version,
 * storage, and thermal state to recommend the appropriate AI tier.
 * Never blocks Instant Mode because an LLM is unavailable.
 */
interface DevicePerformanceRouter {

    /** Detect the device capability tier */
    fun detectTier(): DeviceTier

    /** Get device RAM in MB */
    fun getDeviceRamMb(): Int

    /** Get CPU architecture */
    fun getCpuArchitecture(): String

    /** Get Android version */
    fun getAndroidVersion(): Int

    /** Check if thermal state allows inference */
    fun isThermalStateAcceptable(): Boolean

    /** Get available storage in bytes */
    fun getAvailableStorageBytes(): Long
}
