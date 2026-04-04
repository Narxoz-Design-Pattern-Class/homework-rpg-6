package com.narxoz.rpg.chain;

import com.narxoz.rpg.arena.ArenaFighter;

public class BlockHandler extends DefenseHandler {
    private final double blockPercent;

    public BlockHandler(double blockPercent) {
        this.blockPercent = blockPercent;
    }

    @Override
    public void handle(int incomingDamage, ArenaFighter target) {
        // TODO: Calculate how much damage is blocked: (int)(incomingDamage * blockPercent).
        int blocked = (int)(incomingDamage * blockPercent);
        // TODO: Subtract the blocked amount from incomingDamage to get the remainder.
        int remainder = (int)(incomingDamage - blocked);
        // TODO: Print a block message showing how much was blocked.
        System.out.printf("[Block] Blocked %d damage (%.0f%%). %d damage passes through.%n", blocked,(double) blockPercent * 100.0, remainder);
        // TODO: Always pass the remainder to the next handler (block reduces but never stops the chain).
        passToNext(remainder, target);
        // Design question: what should happen if the remainder reaches 0 or below?
    }
}
