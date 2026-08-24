package com.babymomo.voice.ai

import kotlinx.coroutines.flow.Flow

/**
 * Options for local LLM generation.
 */
data class GenerationOptions(
    val temperature: Float = 0.3f,
    val maxTokens: Int = 512,
    val topP: Float = 0.9f,
    val systemPrompt: String = ""
)

/**
 * Result of a local LLM generation.
 */
data class GenerationResult(
    val text: String,
    val tokensPerSecond: Float = 0f,
    val ttftMs: Long = 0,
    val totalMs: Long = 0
)

/**
 * Streaming token update from the LLM.
 */
sealed class TokenUpdate {
    data class Token(val text: String) : TokenUpdate()
    data class Complete(val result: GenerationResult) : TokenUpdate()
    data class Error(val message: String) : TokenUpdate()
}

/**
 * Abstract local LLM interface.
 *
 * Potential runtimes: llama.cpp, LiteRT, ExecuTorch.
 * The final runtime must be selected by benchmarking actual Android models.
 */
interface LocalLanguageModel {

    /**
     * Generate text from a prompt.
     */
    suspend fun generate(
        prompt: String,
        options: GenerationOptions
    ): GenerationResult

    /**
     * Stream generated tokens.
     */
    fun generateStreaming(
        prompt: String,
        options: GenerationOptions
    ): Flow<TokenUpdate>

    /**
     * Cancel in-progress generation.
     */
    fun cancel()

    /**
     * Unload the model and free memory.
     */
    fun unload()

    /**
     * Check if the model is currently loaded.
     */
    fun isLoaded(): Boolean
}