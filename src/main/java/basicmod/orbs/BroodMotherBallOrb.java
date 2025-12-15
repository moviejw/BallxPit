package basicmod.orbs;


import basicmod.abstracts.AbstractBallOrb;
import basicmod.powers.BleedPower;
import basicmod.util.Wiz;
import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.actions.common.MakeTempCardInHandAction;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.cards.tempCards.Shiv;
import com.megacrit.cardcrawl.core.AbstractCreature;
import com.megacrit.cardcrawl.core.CardCrawlGame;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.localization.OrbStrings;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import com.megacrit.cardcrawl.orbs.AbstractOrb;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import static basicmod.BasicMod.makeID;
import static basicmod.util.Wiz.atb;
import static com.megacrit.cardcrawl.dungeons.AbstractDungeon.miscRng;

public class BroodMotherBallOrb extends AbstractBallOrb {
    public static final String ORB_ID = makeID(BroodMotherBallOrb.class.getSimpleName());
    private static final OrbStrings orbString = CardCrawlGame.languagePack.getOrbString(ORB_ID);
    private static final Logger log = LoggerFactory.getLogger(BroodMotherBallOrb.class);

    LevelScaling<Integer> shivChanceScaling = lvl -> 10 + lvl * 10;
    LevelScaling<Integer> shivScaling = lvl -> 1;

    public BroodMotherBallOrb(int level) {
        super(orbString.NAME, level, ORB_ID, "broodmother");
        this.updateDescription();
    }

    @Override
    public void onUseCard(AbstractCard card, AbstractCreature target) {
        if (card.type != AbstractCard.CardType.ATTACK) return;
        if (miscRng.random(1, 100) <= shivChanceScaling.valueAt(evokeAmount)) atb(new MakeTempCardInHandAction(new Shiv(), shivScaling.valueAt(evokeAmount)));
    }

    @Override
    public void applyFocus() {

    }

    @Override
    public void onEvoke() {

    }

    @Override
    public void playChannelSFX() {

    }

    @Override
    public void updateDescription() {
        this.description = orbString.DESCRIPTION[0] + shivChanceScaling.valueAt(evokeAmount) + orbString.DESCRIPTION[1] + shivScaling.valueAt(evokeAmount) + orbString.DESCRIPTION[2];
    }

    @Override
    public AbstractOrb makeCopy() {
        return new BroodMotherBallOrb(evokeAmount);
    }
}
