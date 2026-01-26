package basicmod.rewards;

import basemod.abstracts.CustomReward;
import basicmod.abstracts.AbstractBallRelic;
import basicmod.cards.EvolutionChoiceCard;
import basicmod.cards.FissionChoiceCard;
import basicmod.cards.FusionChoiceCard;
import basicmod.util.Wiz;
import com.badlogic.gdx.graphics.Texture;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.core.CardCrawlGame;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.localization.UIStrings;
import com.megacrit.cardcrawl.vfx.RainingGoldEffect;

import java.util.ArrayList;

import static basicmod.BasicMod.imagePath;
import static basicmod.BasicMod.makeID;
import static basicmod.util.TextureLoader.getTexture;
import static com.megacrit.cardcrawl.dungeons.AbstractDungeon.cardRng;

public class FusionReactorReward extends CustomReward {
    public static final RewardType TYPE = BallRewardType.REACTOR;
    private static final Texture ICON = getTexture(imagePath("ballReward.png"));
    private static final UIStrings uiStrings = CardCrawlGame.languagePack.getUIString(makeID(FusionReactorReward.class.getSimpleName()));

    protected ArrayList<AbstractCard> fakeCards;
    protected ArrayList<ReactorResults> results;

    public FusionReactorReward() {
        super(ICON, uiStrings.TEXT[0], TYPE);
        fakeCards = new ArrayList<>();
        results = new ArrayList<>();
        fakeCards.add(new FissionChoiceCard());
        fakeCards.add(new FusionChoiceCard());
        fakeCards.add(new EvolutionChoiceCard());
        results.add(new ReactorResults() {
            @Override
            public void execute() {
                ArrayList<AbstractBallRelic> balls = new ArrayList<>(Wiz.getBallRelics());
                int upgrades = 0;
                for (int i = 0; i < 3; i++) {
                    ArrayList<AbstractBallRelic> candidates = new ArrayList<>();
                    for (AbstractBallRelic b : balls) {
                        if (b.level < 3) {
                            candidates.add(b);
                        }
                    }
                    if (candidates.isEmpty()) {
                        break;
                    }
                    AbstractBallRelic chosen = candidates.get(cardRng.random(candidates.size()-1));
                    chosen.levelUp(1);
                    chosen.flash();
                    upgrades++;
                }
                if (upgrades == 0) {
                    AbstractDungeon.effectList.add(new RainingGoldEffect(75));
                    AbstractDungeon.player.gainGold(75);
                }
            }
        });
        results.add(new ReactorResults() {
            @Override
            public void execute() {
                //구현 예정
            }
        });
        results.add(new ReactorResults() {
            @Override
            public void execute() {
                //구현 예정
            }
        });
    }


    @Override
    public boolean claimReward() {
        AbstractDungeon.cardRewardScreen.customCombatOpen(
                new ArrayList<>(fakeCards),
                uiStrings.TEXT[1],
                true
        );
        AbstractDungeon.cardRewardScreen.rItem = this;
        AbstractDungeon.previousScreen = AbstractDungeon.CurrentScreen.COMBAT_REWARD;
        return true;
    }

    public void takeReward() {
        AbstractCard selected = AbstractDungeon.cardRewardScreen.discoveryCard;
        int idx = fakeCards.indexOf(selected);
        if (idx < 0) return;

        results.get(idx).execute();
    }
}
