package basicmod.abstracts;

import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.core.AbstractCreature;
import com.megacrit.cardcrawl.orbs.AbstractOrb;

public abstract class AbstractBallOrb extends AbstractOrb {
    public interface LevelScaling<T> {
        T valueAt(int level);
    }

    public void onUseCard(AbstractCard card, AbstractCreature target) {

    };
}
