package dev.fenfon.combatlogplus.managers;

import java.util.UUID;

public class Data {

    private final UUID attacker;
    private final long time;


    public Data(UUID attacker, long time) {
        this.attacker = attacker;
        this.time = time;
    }


    public long getTime() {

        return time;
    }


    public UUID getAttacker() {

        return attacker;
    }
}
