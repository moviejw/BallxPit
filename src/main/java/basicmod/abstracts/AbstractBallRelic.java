package basicmod.abstracts;

import basemod.abstracts.CustomSavable;
import basicmod.relics.BaseRelic;
import com.megacrit.cardcrawl.helpers.PowerTip;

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
}
