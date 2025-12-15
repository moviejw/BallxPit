package basicmod.orbs;


import basicmod.abstracts.AbstractBallOrb;
import basicmod.powers.BleedPower;
import basicmod.powers.BurnPower;
import basicmod.util.Wiz;
import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.cards.AbstractCard;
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

public class BurnBallOrb extends AbstractBallOrb {
    public static final String ORB_ID = makeID(BurnBallOrb.class.getSimpleName());
    private static final OrbStrings orbString = CardCrawlGame.languagePack.getOrbString(ORB_ID);
    private static final Logger log = LoggerFactory.getLogger(BurnBallOrb.class);

    LevelScaling<Integer> burnScaling = lvl -> lvl;
    LevelScaling<Integer> maxBurnScaling = lvl -> 10;

    public BurnBallOrb(int level) {
        super(orbString.NAME, level, ORB_ID, "burn");
        this.updateDescription();
    }

    @Override
    public void onUseCard(AbstractCard card, AbstractCreature target) {
        if (card.type != AbstractCard.CardType.ATTACK) return;
        AbstractMonster m = AbstractDungeon.getRandomMonster();
        atb(new ApplyPowerAction(m, Wiz.p(), new BurnPower(m, 1)));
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
        this.description = orbString.DESCRIPTION[0] + burnScaling.valueAt(evokeAmount) + orbString.DESCRIPTION[1] + maxBurnScaling.valueAt(evokeAmount) + orbString.DESCRIPTION[2];
    }

    @Override
    public AbstractOrb makeCopy() {
        return new BurnBallOrb(evokeAmount);
    }
}
