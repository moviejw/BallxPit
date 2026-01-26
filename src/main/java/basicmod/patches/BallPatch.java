package basicmod.patches;

import basicmod.abstracts.AbstractBallOrb;
import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePrefixPatch;
import com.megacrit.cardcrawl.actions.utility.UseCardAction;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.characters.Ironclad;
import com.megacrit.cardcrawl.core.AbstractCreature;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.orbs.AbstractOrb;

public class BallPatch {
    @SpirePatch(
            clz = UseCardAction.class,
            method = SpirePatch.CONSTRUCTOR,
            paramtypez = {
                    AbstractCard.class,
                    AbstractCreature.class
            }
    )
    public static class UseCardActionPatch {
        @SpirePrefixPatch
        public static void patch(UseCardAction __instance,
                                 AbstractCard card, AbstractCreature target) {
            if (card.dontTriggerOnUseCard) {
                return;
            }
            for (AbstractOrb orb : AbstractDungeon.player.orbs) {
                if (orb instanceof AbstractBallOrb) {
                    ((AbstractBallOrb) orb).onUseCard(card, target);
                }
            }
        }
    }
}
