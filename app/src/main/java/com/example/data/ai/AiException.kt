package com.example.data.ai

open class AiException(
    override val message: String? = null,
    open val routeName: String? = null
) : RuntimeException(message)

class AiExceptionWithCause(
    override val message: String? = null,
    override val routeName: String? = null,
    override val cause: Throwable? = null
) : AiException(message, routeName)