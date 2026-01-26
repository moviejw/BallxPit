package basicmod.orbs;


import basicmod.abstracts.AbstractBallOrb;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.megacrit.cardcrawl.actions.common.MakeTempCardInHandAction;
import com.megacrit.cardcrawl.cards.AbstractCard;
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

public class EggSacBallOrb extends AbstractBallOrb {
    public static final String ORB_ID = makeID(EggSacBallOrb.class.getSimpleName());
    private static final OrbStrings orbString = CardCrawlGame.languagePack.getOrbString(ORB_ID);
    private static final Logger log = LoggerFactory.getLogger(EggSacBallOrb.class);

    LevelScaling<Integer> coolDownScaling = lvl -> 3;
    LevelScaling<Integer> shivScaling = lvl -> lvl + 1;

    public EggSacBallOrb(int level) {
        super(orbString.NAME, level, ORB_ID, "eggsac");
        this.passiveAmount = 0;
        this.updateDescription();
    }

    @Override
    public void onUseCard(AbstractCard card, AbstractCreature target) {
        if (card.type != AbstractCard.CardType.ATTACK || this.passiveAmount > 0) return;
        atb(new MakeTempCardInHandAction(new Shiv(), shivScaling.valueAt(evokeAmount)));
        this.passiveAmount = 3;
    }

    @Override
    public void onEndOfTurn() {
        if (this.passiveAmount > 0) {
            this.passiveAmount -= 1;
            this.updateDescription();
        }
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
        this.description = orbString.DESCRIPTION[0] + shivScaling.valueAt(evokeAmount) + orbString.DESCRIPTION[1] + this.passiveAmount + orbString.DESCRIPTION[2] + coolDownScaling.valueAt(evokeAmount) + orbString.DESCRIPTION[3];
    }

    @Override
    public void render(SpriteBatch sb) {
        super.render(sb);
        sb.setColor(this.c);
        this.renderText(sb);
    }

    @Override
    public AbstractOrb makeCopy() {
        return new EggSacBallOrb(evokeAmount);
    }
}
