package basicmod.powers;

import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.unique.PoisonLoseHpAction;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.core.AbstractCreature;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.rooms.AbstractRoom;

import static basicmod.BasicMod.makeID;

public class BurnPower extends BasePower {
    public static final String POWER_ID = makeID(BurnPower.class.getSimpleName());
    private static final PowerType TYPE = PowerType.DEBUFF;
    private static final boolean TURN_BASED = false;

    public BurnPower(AbstractCreature owner, int amount) {
        super(POWER_ID, TYPE, TURN_BASED, owner, Math.min(amount, 10));
    }

    @Override
    public void stackPower(int amount) {
        this.amount = Math.min(this.amount + amount, 10);
    }

    @Override
    public void atStartOfTurn() {
        if (AbstractDungeon.getCurrRoom().phase == AbstractRoom.RoomPhase.COMBAT && !AbstractDungeon.getMonsters().areMonstersBasicallyDead()) {
            this.flashWithoutSound();
            this.addToBot(new PoisonLoseHpAction(this.owner, this.source, (int)Math.floor((double) this.amount / 2), AbstractGameAction.AttackEffect.POISON));
        }
    }

    @Override
    public void updateDescription() {
        this.description = DESCRIPTIONS[0] + (int)Math.floor((double) this.amount / 2) + DESCRIPTIONS[1];
    }
}
