package basicmod.relics;

import basicmod.abstracts.AbstractBallRelic;
import basicmod.orbs.BleedBallOrb;
import basicmod.orbs.BroodMotherBallOrb;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;

import static basicmod.BasicMod.makeID;

public class BroodMotherBall extends AbstractBallRelic {
    private static final String NAME = BroodMotherBall.class.getSimpleName();
    public static final String ID = makeID(NAME);
    private static final RelicTier RARITY = RelicTier.SPECIAL;
    private static final LandingSound SOUND = LandingSound.CLINK;

    public BroodMotherBall() {
        super(ID, RARITY, SOUND);
    }

    @Override
    public void atPreBattle() {
        AbstractDungeon.player.channelOrb(new BroodMotherBallOrb(this.level));
    }

    @Override
    public String getUpdatedDescription() {
        return String.format(DESCRIPTIONS[0], this.level);
    }
}
