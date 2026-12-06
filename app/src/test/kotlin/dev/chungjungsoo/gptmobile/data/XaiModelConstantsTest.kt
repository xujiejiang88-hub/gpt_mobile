package dev.chungjungsoo.gptmobile.data

import dev.chungjungsoo.gptmobile.data.model.ClientType
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class XaiModelConstantsTest {
    @Test
    fun `grok defaults match the documented xai chat api`() {
        assertEquals("Grok", ModelConstants.defaultPlatformName(ClientType.XAI))
        assertEquals("https://api.x.ai/v1/", ModelConstants.defaultApiUrl(ClientType.XAI))
        assertEquals("grok-4.7", ModelConstants.defaultModel(ClientType.XAI))
        assertTrue(ModelConstants.xaiModels.contains(ModelConstants.XAI_DEFAULT_MODEL))
        assertTrue(ModelConstants.xaiModels.contains("grok-4.6"))
        assertTrue(ModelConstants.xaiModels.contains("grok-4.3"))
    }
}
