package basicmod.util;

import basicmod.abstracts.AbstractBallRelic;
import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.relics.AbstractRelic;

import java.util.ArrayList;
import java.util.List;

public class Wiz {
    public static void atb(AbstractGameAction action) {
        AbstractDungeon.actionManager.addToBottom(action);
    }

    public static AbstractPlayer p() {
        return AbstractDungeon.player;
    }

    public static List<AbstractBallRelic> getBallRelics() {
        List<AbstractBallRelic> list = new ArrayList<>();
        for (AbstractRelic r : AbstractDungeon.player.relics) {
            if (r instanceof AbstractBallRelic)
                list.add((AbstractBallRelic) r);
        }
        return list;
    }
}
