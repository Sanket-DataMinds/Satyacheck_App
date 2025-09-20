package com.satyacheck.android.domain.model

enum class Verdict {
    CREDIBLE,
    POTENTIALLY_MISLEADING,
    HIGH_MISINFORMATION_RISK,
    SCAM_ALERT,
    UNKNOWN;
    
    fun toDisplayString(): String {
        return when (this) {
            CREDIBLE -> "Credible"
            POTENTIALLY_MISLEADING -> "Potentially Misleading"
            HIGH_MISINFORMATION_RISK -> "High Misinformation Risk"
            SCAM_ALERT -> "Scam Alert"
            UNKNOWN -> "Unknown"
        }
    }
    
    companion object {
        fun fromString(value: String): Verdict {
            return when (value) {
                "Credible" -> CREDIBLE
                "Potentially Misleading" -> POTENTIALLY_MISLEADING
                "High Misinformation Risk" -> HIGH_MISINFORMATION_RISK
                "Scam Alert" -> SCAM_ALERT
                "Unknown" -> UNKNOWN
                else -> UNKNOWN
            }
        }
    }
}
