package basicmod.orbs;


import basicmod.abstracts.AbstractBallOrb;
import basicmod.powers.BleedPower;
import basicmod.util.Wiz;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.MathUtils;
import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.core.AbstractCreature;
import com.megacrit.cardcrawl.core.CardCrawlGame;
import com.megacrit.cardcrawl.core.Settings;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.localization.OrbStrings;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import com.megacrit.cardcrawl.orbs.AbstractOrb;
import com.megacrit.cardcrawl.powers.VulnerablePower;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import static basicmod.BasicMod.*;
import static basicmod.util.TextureLoader.getTexture;
import static basicmod.util.Wiz.atb;

public class BleedBallOrb extends AbstractBallOrb {
    public static final String ORB_ID = makeID(BleedBallOrb.class.getSimpleName());
    private static final OrbStrings orbString = CardCrawlGame.languagePack.getOrbString(ORB_ID);
    private static final Logger log = LoggerFactory.getLogger(BleedBallOrb.class);

    LevelScaling<Integer> bleedScaling = lvl -> lvl;
    LevelScaling<Integer> maxBleedScaling = lvl -> 10;

    public BleedBallOrb(int level) {
        super(orbString.NAME, level, ORB_ID, "bleed");
        this.updateDescription();
    }

    @Override
    public void onUseCard(AbstractCard card, AbstractCreature target) {
        if (card.type != AbstractCard.CardType.ATTACK) return;
        if (card.target == AbstractCard.CardTarget.ENEMY || card.target == AbstractCard.CardTarget.SELF_AND_ENEMY) {
            atb(new ApplyPowerAction(target, Wiz.p(), new BleedPower(target, 1)));
        }
        else if (card.target == AbstractCard.CardTarget.ALL_ENEMY) {
            AbstractMonster m = AbstractDungeon.getRandomMonster();
            atb(new ApplyPowerAction(m, Wiz.p(), new BleedPower(m, 1)));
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
        this.description = orbString.DESCRIPTION[0] + bleedScaling.valueAt(evokeAmount) + orbString.DESCRIPTION[1] + maxBleedScaling.valueAt(evokeAmount) + orbString.DESCRIPTION[2];
    }

    @Override
    public AbstractOrb makeCopy() {
        return new BleedBallOrb(evokeAmount);
    }
}
