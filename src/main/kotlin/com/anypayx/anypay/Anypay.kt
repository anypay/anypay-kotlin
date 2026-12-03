package com.anypayx.anypay

/** Constants and helpers shared by every part of the Anypay SDK. */
public object Anypay {
    /** The SDK version; `0.0.0` until the first release. */
    public const val VERSION: String = SDK_VERSION

    /** The production API. */
    public const val DEFAULT_BASE_URL: String = "https://api.anypayx.com"

    /** The prefix of every Anypay CloudEvents `type`. */
    public const val EVENT_TYPE_PREFIX: String = "com.anypayx."

    // Same pattern as anypay-spec's event linter, with the com.anypayx namespace.
    private val eventType = Regex("""^com\.anypayx(\.[a-z][a-z0-9]*){2,}\.v[1-9][0-9]*$""")

    /**
     * Reports whether [type] is a well-formed Anypay CloudEvents type,
     * `com.anypayx.<resource>.<action>.v<N>`, for example `com.anypayx.invoice.paid.v1`.
     */
    @JvmStatic
    public fun isEventType(type: String): Boolean = eventType.matches(type)
}
