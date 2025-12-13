package basicmod.orbs;


import basicmod.abstracts.AbstractBallOrb;
import basicmod.util.Wiz;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.MathUtils;
import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.core.AbstractCreature;
import com.megacrit.cardcrawl.core.CardCrawlGame;
import com.megacrit.cardcrawl.core.Settings;
import com.megacrit.cardcrawl.localization.OrbStrings;
import com.megacrit.cardcrawl.orbs.AbstractOrb;
import com.megacrit.cardcrawl.powers.VulnerablePower;

import static basicmod.BasicMod.makeID;
import static basicmod.BasicMod.orbPath;
import static basicmod.util.TextureLoader.getTexture;
import static basicmod.util.Wiz.atb;

public class BleedBallOrb extends AbstractBallOrb {
    public static final String ORB_ID = makeID(BleedBallOrb.class.getSimpleName());
    private static final OrbStrings orbString = CardCrawlGame.languagePack.getOrbString(ORB_ID);

    LevelScaling<Integer> bleedScaling = lvl -> lvl;
    LevelScaling<Integer> maxBleedScaling = lvl -> 10;

    public BleedBallOrb(int level) {
        this.ID = ORB_ID;
        img = getTexture(orbPath("bleed.png"));
        this.name = orbString.NAME;
        baseEvokeAmount = 1;
        basePassiveAmount = 1;
        evokeAmount = level;
        this.updateDescription();
    }

    @Override
    public void onUseCard(AbstractCard card, AbstractCreature target) {
        atb(new ApplyPowerAction(target, Wiz.p(), new VulnerablePower(target, 1, false)));
    }

    @Override
    public void applyFocus() {

    }

    @Override
    public void onEvoke() {

    }

    @Override
    public void render(SpriteBatch sb) {
        this.shineColor.a = this.c.a / 2.0f;
        sb.setColor(this.shineColor);
        sb.draw(this.img, this.cX - 48.0f, this.cY - 48.0f + this.bobEffect.y, 48.0f, 48.0f, 96.0f, 96.0f, this.scale + MathUtils.sin(this.angle / ((float)Math.PI * 4)) * 0.04f * Settings.scale, this.scale, this.angle, 0, 0, 96, 96, false, false);
        sb.setBlendFunction(770, 1);
        sb.draw(this.img, this.cX - 48.0f, this.cY - 48.0f + this.bobEffect.y, 48.0f, 48.0f, 96.0f, 96.0f, this.scale, this.scale + MathUtils.sin(this.angle / ((float)Math.PI * 4)) * 0.04f * Settings.scale, -this.angle, 0, 0, 96, 96, false, false);
        sb.setBlendFunction(770, 771);
        this.hb.render(sb);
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
