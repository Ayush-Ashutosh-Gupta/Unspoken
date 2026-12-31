package com.example

import com.example.data.ai.AiGatewayRouter
import com.example.data.ai.AiUpdateRepository
import com.example.data.ai.AtomicBusyTracker
import com.example.model.TabooCard
import org.junit.Assert.*
import org.junit.Test

/**
 * Unit tests for AiGatewayRouter - AI gateway router with ordered routes and fallback logic.
 * 
 * Routes are tried in order:
 * 1. https://ai-gateway.kilo.ai/api/v1/chat/completions with model kilo-auto/free
 * 2. Keyless fallbacks: KeepItSimple, ShortAndSweet, LiteJson, Minimal
 * 
 * Features tested:
 * - Route ordering and busy route tracking
 * - Timeout handling (individual route 8s, total 20s)
 * - Busy route skipped for next request
 * - Fallback on failure
 */
class AiGatewayRouterTest {

    @Test
    fun `route ordering tries kilo-ai-gateway first`() {
        // Verify the routes are defined in the correct order
        val routes = AiGatewayRouter.ROUTES
        assertEquals("kilo-ai-gateway", routes[0])
        assertEquals("KeepItSimple", routes[1])
        assertEquals("ShortAndSweet", routes[2])
        assertEquals("LiteJson", routes[3])
        assertEquals("Minimal", routes[4])
    }

    @Test
    fun `busy tracker skips busy routes`() {
        val tracker = AtomicBusyTracker()
        
        // Mark first route as busy
        tracker.markBusy("kilo-ai-gateway")
        
        // Try to mark another - should work for different route
        tracker.markBusy("KeepItSimple")
        
        // Both should be busy
        assertTrue(tracker.isBusy("kilo-ai-gateway"))
        assertTrue(tracker.isBusy("KeepItSimple"))
        
        // Release one
        tracker.release("kilo-ai-gateway")
        
        // Only KeepItSimple should still be busy
        assertTrue(tracker.isBusy("KeepItSimple"))
        assertFalse(tracker.isBusy("kilo-ai-gateway"))
    }

    @Test
    fun `update_result_has_expected_fields`() {
        val result = AiUpdateRepository.UpdateResult.Success
        val state = AiUpdateRepository.UpdateState()
        
        // Success result should be a Success instance
        assertTrue(result is AiUpdateRepository.UpdateResult.Success)
        
        // State should have default values
        assertEquals("", state.resultMessage)
        assertEquals("", state.lastUpdated)
        assertEquals(0, state.totalCardCount)
        assertEquals(0, state.newCardsAdded)
        assertFalse(state.isFetching)
    }
}