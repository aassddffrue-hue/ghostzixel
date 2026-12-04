package com.ghostzixel.api;

import java.util.UUID;

public final class HitRecord {

    private final UUID attacker;
    private final UUID victim;
    private final long attackTimeMs;
    private final int attackerPingMs;
    private volatile HitStatus status;

    public HitRecord(UUID attacker, UUID victim, long attackTimeMs, int attackerPingMs) {
        this.attacker = attacker;
        this.victim = victim;
        this.attackTimeMs = attackTimeMs;
        this.attackerPingMs = attackerPingMs;
        this.status = HitStatus.PENDING;
    }

    public UUID getAttacker()         { return attacker; }
    public UUID getVictim()           { return victim; }
    public long getAttackTimeMs()     { return attackTimeMs; }
    public int  getAttackerPingMs()   { return attackerPingMs; }
    public HitStatus getStatus()      { return status; }
    public void setStatus(HitStatus s){ this.status = s; }

    public long getExpiryWindowMs() {
        return Math.min(1000L, 200L + (attackerPingMs * 2L));
    }
}
