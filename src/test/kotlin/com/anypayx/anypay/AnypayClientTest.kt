package com.anypayx.anypay

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertNull
import kotlin.test.assertTrue

class AnypayClientTest {
    @Test
    fun defaultsPointAtProduction() {
        val config = AnypayClient().configuration
        assertEquals("https://api.anypayx.com", config.baseUrl)
        assertNull(config.accessToken)
        assertEquals("anypay-kotlin/${Anypay.VERSION}", config.userAgent)
        assertEquals("0.0.0", Anypay.VERSION)
    }

    @Test
    fun acceptsTokenAndBaseUrl() {
        val client = AnypayClient(accessToken = "test-token", baseUrl = "http://localhost:8000")
        assertEquals("test-token", client.configuration.accessToken)
        assertEquals("http://localhost:8000", client.configuration.baseUrl)
    }

    @Test
    fun toStringRedactsTheToken() {
        val client = AnypayClient(accessToken = "super-secret-token")
        for (text in listOf(client.configuration.toString(), client.toString(), "$client")) {
            assertFalse(text.contains("super-secret-token"), text)
            assertTrue(text.contains("<redacted>"), text)
        }
    }
}

class EventTypeTest {
    @Test
    fun acceptsWellFormedTypes() {
        listOf(
            "com.anypayx.invoice.paid.v1",
            "com.anypayx.invoice.created.v1",
            "com.anypayx.payment.confirmed.v12",
            "com.anypayx.invoice.payment2.received.v1",
        ).forEach { assertTrue(Anypay.isEventType(it), it) }
    }

    @Test
    fun rejectsMalformedTypes() {
        listOf(
            "",
            "com.anypay.invoice.paid.v1",
            "anypay.invoice.paid.v1",
            "com.anypayx.invoice.v1",
            "com.anypayx.invoice.paid",
            "com.anypayx.invoice.paid.v0",
            "com.anypayx.invoice.paid.v01",
            "com.anypayx.Invoice.paid.v1",
            "com.anypayx.invoice_x.paid.v1",
            "com.anypayx.invoice..paid.v1",
            "com.anypayx.1invoice.paid.v1",
            "com.anypayx.invoice.paid.v1.",
            "com.anypayx.invoice.paid.vx",
            "com.anypayx.invoice.paid.v1\n",
        ).forEach { assertFalse(Anypay.isEventType(it), it) }
    }
}
