package basicmod.rewards;

import basicmod.BasicMod;
import basicmod.abstracts.AbstractBallRelic;
import basicmod.abstracts.AbstractBallReward;
import basicmod.cards.BallChoiceCard;
import basicmod.util.BallLibrary;
import basicmod.util.Wiz;
import com.badlogic.gdx.graphics.Texture;
import com.megacrit.cardcrawl.core.CardCrawlGame;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.localization.UIStrings;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.function.Supplier;

import static basicmod.BasicMod.imagePath;
import static basicmod.BasicMod.makeID;
import static basicmod.util.TextureLoader.getTexture;

public class RandomBallReward extends AbstractBallReward {
    public static final RewardType TYPE = BallRewardType.BALL;
    private static final Texture ICON = getTexture(imagePath("ballReward.png"));
    private static final UIStrings uiStrings = CardCrawlGame.languagePack.getUIString(makeID(RandomBallReward.class.getSimpleName()));

    public RandomBallReward() {
        super(ICON, TYPE, uiStrings);
        List<AbstractBallRelic> pool = getAvailableBalls();
        if (pool.isEmpty()) return;
        Collections.shuffle(pool, AbstractDungeon.cardRng.random);
        List<AbstractBallRelic> choices = pool.subList(0, Math.min(3, pool.size()));

        fakeCards = new ArrayList<>();
        results = new ArrayList<>();
        for (AbstractBallRelic ball : choices) {
            fakeCards.add(new BallChoiceCard(ball, 1));

            results.add(new BallResults() {
                @Override
                public String getDescription() {
                    return ball.name;
                }

                @Override
                public void execute() {
                    obtainOrLevelUp(ball);
                }
            });
        }
    }

    private static List<AbstractBallRelic> getAvailableBalls() {
        List<AbstractBallRelic> ownedBalls = Wiz.getBallRelics();
        List<AbstractBallRelic> result = new ArrayList<>();
        for (Supplier<AbstractBallRelic> supplier : BallLibrary.BALLS) {
            AbstractBallRelic candidate = supplier.get();
            boolean maxed = false;
            for (AbstractBallRelic owned : ownedBalls) {
                if (owned.relicId.equals(candidate.relicId)
                        && owned.level >= 3) {
                    maxed = true;
                    break;
                }
            }
            if (!maxed) {
                result.add(candidate);
            }
        }

        return result;
    }

    private static void obtainOrLevelUp(AbstractBallRelic ball) {
        for (AbstractBallRelic owned : Wiz.getBallRelics()) {
            if (owned.relicId.equals(ball.relicId)) {
                owned.levelUp(1);
                owned.flash();
                return;
            }
        }
        ball.instantObtain();
    }
}
