package basicmod.abstracts;

import basemod.abstracts.CustomReward;
import basicmod.cards.BallChoiceCard;
import basicmod.rewards.BallResults;
import com.badlogic.gdx.graphics.Texture;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.localization.UIStrings;

import java.util.ArrayList;


public abstract class AbstractBallReward extends CustomReward {
    protected ArrayList<BallChoiceCard> fakeCards;
    protected ArrayList<BallResults> results;
    public final UIStrings strings;

    public AbstractBallReward(Texture icon, RewardType type, UIStrings strings) {
        super(icon, strings.TEXT[0], type);
        this.strings = strings;
    }

    @Override
    public boolean claimReward() {
        AbstractDungeon.cardRewardScreen.customCombatOpen(
                new ArrayList<>(fakeCards),
                this.strings.TEXT[1],
                true
        );
        AbstractDungeon.cardRewardScreen.rItem = this;
        AbstractDungeon.previousScreen = AbstractDungeon.CurrentScreen.COMBAT_REWARD;
        return false;
    }

    public void takeReward() {
        AbstractCard selected = AbstractDungeon.cardRewardScreen.discoveryCard;
        int idx = fakeCards.indexOf(selected);
        if (idx < 0) return;

        results.get(idx).execute();
    }
}
