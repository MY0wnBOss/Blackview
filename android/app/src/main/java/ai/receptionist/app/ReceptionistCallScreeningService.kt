package ai.receptionist.app

import android.telecom.Call
import android.telecom.CallScreeningService

/**
 * Minimal Android call-screening integration.
 * This service can allow, silence, or reject a call; it does NOT answer the call
 * or provide unrestricted access to cellular audio.
 */
class ReceptionistCallScreeningService : CallScreeningService() {
    override fun onScreenCall(details: Call.Details) {
        val response = CallResponse.Builder()
            .setDisallowCall(false)
            .setRejectCall(false)
            .setSilenceCall(false)
            .setSkipCallLog(false)
            .setSkipNotification(false)
            .build()
        respondToCall(details, response)
        // Next production step: apply user-configured caller rules and notify the app.
        // Do not auto-call back here; require consent and a telephony adapter.
    }
}
