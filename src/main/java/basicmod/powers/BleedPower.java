package basicmod.powers;

import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.core.AbstractCreature;
import com.megacrit.cardcrawl.powers.AbstractPower;

import static basicmod.BasicMod.makeID;
import static basicmod.util.Wiz.atb;

public class BleedPower extends BasePower {
    public static final String POWER_ID = makeID(BleedPower.class.getSimpleName());
    private static final AbstractPower.PowerType TYPE = PowerType.DEBUFF;
    private static final boolean TURN_BASED = false;

    public BleedPower(AbstractCreature owner, int amount) {
        super(POWER_ID, TYPE, TURN_BASED, owner, Math.min(amount, 10));
    }

    @Override
    public void stackPower(int amount) {
        this.amount = Math.min(this.amount + amount, 10);
    }

    @Override
    public float atDamageReceive(float damage, DamageInfo.DamageType type) {
        if (type == DamageInfo.DamageType.NORMAL) {
            float multiple = 1f + 0.02f * this.amount;
            return damage * multiple;
        }
        return damage;
    }

    @Override
    public void updateDescription() {
        this.description = DESCRIPTIONS[0] + amount * 2 + DESCRIPTIONS[1];
    }
}
