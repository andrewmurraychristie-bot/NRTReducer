package com.example.nrtreplacer.domain

import com.example.nrtreplacer.data.EventLog
import com.example.nrtreplacer.data.EventType
import com.example.nrtreplacer.data.ParadoxReason
import com.example.nrtreplacer.data.UserBioProfile
import javax.inject.Inject

class ParadoxInterceptor @Inject constructor() {

    /**
     * Checks if an event is a Paradox.
     * IF Event.SMOKE logged AND Current_Cp > C_tox: Flag as Paradox.
     */
    fun checkParadox(
        event: EventLog,
        currentCp: Double,
        profile: UserBioProfile,
        isRapidFire: Boolean = false
    ): ParadoxReason {
        if (isRapidFire) {
            return ParadoxReason.RUSH
        }
        
        if (event.type == EventType.SMOKE && currentCp > (profile.cToxCeiling ?: 25.0)) {
            // Heuristic to guess reason (could be refined with sensors)
            return ParadoxReason.HABIT // Default assumption
        }
        return ParadoxReason.NONE
    }
}

