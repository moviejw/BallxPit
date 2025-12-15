package basicmod.abstracts;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.MathUtils;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.core.AbstractCreature;
import com.megacrit.cardcrawl.core.Settings;
import com.megacrit.cardcrawl.orbs.AbstractOrb;

import static basicmod.BasicMod.ballPath;
import static basicmod.util.TextureLoader.getTexture;

public abstract class AbstractBallOrb extends AbstractOrb {
    public static Color mainColor;
    public static Color subColor;
    public static Texture mainImg;
    public static Texture subImg;
    public static int mixOrder; //0=none, 1=high color, 2=color, 3=med, 4=img, 5=high img

    public AbstractBallOrb(String name, int level, String orbID, String orbPath) {
        this.ID = orbID;
        img = getTexture(ballPath(orbPath));
        mainImg = getTexture(ballPath(orbPath + "/mainC.png"));
        subImg = getTexture(ballPath(orbPath + "/subC.png"));
        this.name = name;
        baseEvokeAmount = 1;
        basePassiveAmount = 1;
        evokeAmount = level;
    }

    public interface LevelScaling<T> {
        T valueAt(int level);
    }

    @Override
    public void render(SpriteBatch sb) {
        this.shineColor.a = this.c.a / 2.0f;
        sb.setColor(this.shineColor);
        sb.draw(mainImg, this.cX - 48.0f, this.cY - 48.0f + this.bobEffect.y, 48.0f, 48.0f, 96.0f, 96.0f, this.scale + MathUtils.sin(this.angle / ((float)Math.PI * 4)) * 0.04f * Settings.scale, this.scale, this.angle, 0, 0, 96, 96, false, false);
        sb.draw(subImg, this.cX - 48.0f, this.cY - 48.0f + this.bobEffect.y, 48.0f, 48.0f, 96.0f, 96.0f, this.scale + MathUtils.sin(this.angle / ((float)Math.PI * 4)) * 0.04f * Settings.scale, this.scale, this.angle, 0, 0, 96, 96, false, false);
        sb.setBlendFunction(770, 1);
        sb.draw(mainImg, this.cX - 48.0f, this.cY - 48.0f + this.bobEffect.y, 48.0f, 48.0f, 96.0f, 96.0f, this.scale, this.scale + MathUtils.sin(this.angle / ((float)Math.PI * 4)) * 0.04f * Settings.scale, -this.angle, 0, 0, 96, 96, false, false);
        sb.draw(subImg, this.cX - 48.0f, this.cY - 48.0f + this.bobEffect.y, 48.0f, 48.0f, 96.0f, 96.0f, this.scale, this.scale + MathUtils.sin(this.angle / ((float)Math.PI * 4)) * 0.04f * Settings.scale, -this.angle, 0, 0, 96, 96, false, false);
        sb.setBlendFunction(770, 771);
        this.hb.render(sb);
    }

    public void onUseCard(AbstractCard card, AbstractCreature target) {

    };
}
