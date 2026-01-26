package basicmod.relics;

import basicmod.abstracts.AbstractBallOrb;
import basicmod.abstracts.AbstractBallRelic;
import basicmod.orbs.BleedBallOrb;
import basicmod.orbs.BurnBallOrb;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;

import static basicmod.BasicMod.makeID;

public class BurnBall extends AbstractBallRelic {
    private static final String NAME = BurnBall.class.getSimpleName();
    public static final String ID = makeID(NAME);
    private static final RelicTier RARITY = RelicTier.SPECIAL;
    private static final LandingSound SOUND = LandingSound.CLINK;

    public BurnBall() {
        super(ID, RARITY, SOUND);
    }

    @Override
    public String getUpdatedDescription() {
        return String.format(DESCRIPTIONS[0], this.level);
    }

    @Override
    public AbstractBallOrb getOrb(int level) {
        return new BurnBallOrb(level);
    }
}
