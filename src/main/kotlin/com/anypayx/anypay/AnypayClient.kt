package com.anypayx.anypay

/**
 * Settings for an [AnypayClient].
 *
 * [toString] is safe to log: the access token is redacted.
 */
public data class AnypayConfiguration
    @JvmOverloads
    constructor(
        /** Where requests go. */
        val baseUrl: String = Anypay.DEFAULT_BASE_URL,
        /** The merchant access token, if any. */
        val accessToken: String? = null,
        /** The `User-Agent` header sent with every request. */
        val userAgent: String = "anypay-kotlin/${Anypay.VERSION}",
    ) {
        override fun toString(): String {
            val token = if (accessToken == null) "null" else "<redacted>"
            return "AnypayConfiguration(baseUrl=$baseUrl, accessToken=$token, userAgent=$userAgent)"
        }
    }

/**
 * The Anypay API client.
 *
 * This is a placeholder: it holds configuration only. Operations (invoices, payment requests,
 * accounts, webhooks, events) will be generated from anypay-spec.
 */
public class AnypayClient(
    public val configuration: AnypayConfiguration,
) {
    /** Creates a client for the production API with an optional access token. */
    @JvmOverloads
    public constructor(
        accessToken: String? = null,
        baseUrl: String = Anypay.DEFAULT_BASE_URL,
    ) : this(AnypayConfiguration(baseUrl = baseUrl, accessToken = accessToken))

    override fun toString(): String = "AnypayClient($configuration)"
}
