package basicmod.abstracts;

import basemod.abstracts.CustomSavable;
import basicmod.relics.BaseRelic;
import com.google.gson.reflect.TypeToken;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.helpers.PowerTip;

import java.lang.reflect.Type;

import static basicmod.BasicMod.*;

public abstract class AbstractBallRelic extends BaseRelic implements CustomSavable<Integer> {
    public int level = 1;
    public AbstractBallRelic(String id, RelicTier tier, LandingSound sfx) {
        super(id, tier, sfx);
        this.description = getUpdatedDescription();
        this.tips.clear();
        this.tips.add(new PowerTip(this.name, this.description));
        this.initializeTips();
    }

    public Integer onSave() {
        return level;
    }

    public void onLoad(Integer level) {
        if (level != null) this.level = level;
    }

    @Override
    public Type savedType()
    {
        return new TypeToken<Integer>(){}.getType();
    }

    @Override
    public void atPreBattle() {
        AbstractDungeon.player.channelOrb(getOrb(this.level));
    }

    public abstract AbstractBallOrb getOrb(int level);

    public void levelUp(int amount) {
        this.level = Math.min(3, this.level + amount);
        this.description = getUpdatedDescription();
        this.tips.clear();
        this.tips.add(new PowerTip(this.name, this.description));
        this.initializeTips();
    }
}
