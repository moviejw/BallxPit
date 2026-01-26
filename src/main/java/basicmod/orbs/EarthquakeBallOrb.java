package basicmod.orbs;


import basicmod.abstracts.AbstractBallOrb;
import basicmod.util.Wiz;
import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.common.DamageAllEnemiesAction;
import com.megacrit.cardcrawl.actions.common.MakeTempCardInHandAction;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.cards.tempCards.Shiv;
import com.megacrit.cardcrawl.core.AbstractCreature;
import com.megacrit.cardcrawl.core.CardCrawlGame;
import com.megacrit.cardcrawl.localization.OrbStrings;
import com.megacrit.cardcrawl.orbs.AbstractOrb;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import static basicmod.BasicMod.makeID;
import static basicmod.util.Wiz.atb;
import static com.megacrit.cardcrawl.dungeons.AbstractDungeon.miscRng;

public class EarthquakeBallOrb extends AbstractBallOrb {
    public static final String ORB_ID = makeID(EarthquakeBallOrb.class.getSimpleName());
    private static final OrbStrings orbString = CardCrawlGame.languagePack.getOrbString(ORB_ID);
    private static final Logger log = LoggerFactory.getLogger(EarthquakeBallOrb.class);

    LevelScaling<Integer> aoeDamageScaling = lvl -> lvl;

    public EarthquakeBallOrb(int level) {
        super(orbString.NAME, level, ORB_ID, "earthquake");
        this.updateDescription();
    }

    @Override
    public void applyFocus() {

    }

    @Override
    public void onEvoke() {

    }

    @Override
    public void onEndOfTurn() {
        atb(new DamageAllEnemiesAction(Wiz.p(), DamageInfo.createDamageMatrix(aoeDamageScaling.valueAt(evokeAmount), true), DamageInfo.DamageType.THORNS, AbstractGameAction.AttackEffect.NONE));
    }

    @Override
    public void playChannelSFX() {

    }

    @Override
    public void updateDescription() {
        this.description = orbString.DESCRIPTION[0] + aoeDamageScaling.valueAt(evokeAmount) + orbString.DESCRIPTION[1];
    }

    @Override
    public AbstractOrb makeCopy() {
        return new EarthquakeBallOrb(evokeAmount);
    }
}
