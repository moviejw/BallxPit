package basicmod.relics;

import basemod.abstracts.CustomSavable;
import basicmod.abstracts.AbstractBallOrb;
import basicmod.abstracts.AbstractBallRelic;
import basicmod.orbs.BleedBallOrb;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.helpers.PowerTip;
import com.megacrit.cardcrawl.orbs.Dark;
import com.megacrit.cardcrawl.orbs.Plasma;

import static basicmod.BasicMod.logger;
import static basicmod.BasicMod.makeID;

public class BleedBall extends AbstractBallRelic {
    private static final String NAME = BleedBall.class.getSimpleName();
    public static final String ID = makeID(NAME);
    private static final RelicTier RARITY = RelicTier.SPECIAL;
    private static final LandingSound SOUND = LandingSound.CLINK;

    public BleedBall() {
        super(ID, RARITY, SOUND);
    }

    @Override
    public void atPreBattle() {
        AbstractDungeon.player.channelOrb(new BleedBallOrb(this.level));
    }

    @Override
    public String getUpdatedDescription() {
        return String.format(DESCRIPTIONS[0], this.level);
    }
}
