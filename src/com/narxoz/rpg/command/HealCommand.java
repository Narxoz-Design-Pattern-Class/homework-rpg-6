package com.narxoz.rpg.command;

import com.narxoz.rpg.arena.ArenaFighter;

public class HealCommand implements ActionCommand {
    private final ArenaFighter target;
    private final int healAmount;
    private int actualHealApplied;

    public HealCommand(ArenaFighter target, int healAmount) {
        this.target = target;
        this.healAmount = healAmount;
    }

    @Override
    public void execute() {
        // TODO: Check whether the target has heal potions remaining before healing.
        // TODO: Heal the target by healAmount using target.heal(int).
        // TODO: Store how much was actually applied in actualHealApplied (for undo).
        // Hint: actual heal may be less than healAmount if target is near max health.
        if(target.getHealPotions() <=0){
            System.out.printf(" [Heal] %s has no potions left!%n",  target.getName());
            actualHealApplied = 0;
            return;
        }
        int hpBefore = target.getHealth();
        target.heal(healAmount);
        actualHealApplied = target.getHealth() - hpBefore;
        System.out.printf(" [Heal] %s healed for %d HP. HP now: %d%n", target.getName(), actualHealApplied, target.getHealth());
    }

    @Override
    public void undo() {
        // TODO: Remove the heal that was applied.
        // Note: Use actualHealApplied (what was actually gained), not healAmount.
        // Hint: call target.takeDamage(actualHealApplied) to reverse the heal.
        target.takeDamage(actualHealApplied);
        System.out.printf(" [Undo Heal] Removed %d HP from %s.%n", actualHealApplied, target.getName());
    }

    @Override
    public String getDescription() {
        // TODO: Return a readable summary, e.g. "Heal for 20 HP".
        return "Heal " + target.getName() + " for " + healAmount + " HP";
    }
}
