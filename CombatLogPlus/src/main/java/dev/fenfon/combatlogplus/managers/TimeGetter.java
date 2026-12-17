package dev.fenfon.combatlogplus.managers;

import java.util.UUID;

public class TimeGetter {

    private final CombatManager combatManager;

    public TimeGetter(CombatManager combatManager) {

        this.combatManager = combatManager;

    }



    public int getTime(UUID uuid) {

        long time = combatManager.getRemainingTime(uuid);

        long format = time / 1000;

        return Math.toIntExact(format);

    }


}
