package basicmod.patches;

import basemod.ReflectionHacks;
import basemod.abstracts.CustomReward;
import basicmod.abstracts.AbstractBallReward;
import basicmod.rewards.FusionReactorReward;
import basicmod.rewards.RandomBallReward;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.evacipated.cardcrawl.modthespire.lib.*;
import com.megacrit.cardcrawl.core.CardCrawlGame;
import com.megacrit.cardcrawl.core.Settings;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.helpers.FontHelper;
import com.megacrit.cardcrawl.helpers.TipHelper;
import com.megacrit.cardcrawl.helpers.input.InputHelper;
import com.megacrit.cardcrawl.rewards.RewardItem;
import com.megacrit.cardcrawl.rooms.AbstractRoom;
import com.megacrit.cardcrawl.rooms.MonsterRoomElite;
import com.megacrit.cardcrawl.screens.CardRewardScreen;
import com.megacrit.cardcrawl.screens.CombatRewardScreen;
import com.megacrit.cardcrawl.ui.buttons.ProceedButton;
import com.megacrit.cardcrawl.ui.buttons.SingingBowlButton;
import javassist.CtBehavior;

import static basicmod.BasicMod.makeID;

public class RewardPatch {
    @SpirePatch2(clz = CardRewardScreen.class, method = "takeReward")
    public static class FakeBallCardRewardPatch {
        @SpirePostfixPatch
        public static void Postfix(CardRewardScreen __instance) {
            if (__instance.rItem instanceof AbstractBallReward) {
                ((AbstractBallReward)__instance.rItem).takeReward();
            }
            if (__instance.rItem instanceof FusionReactorReward) {
                ((FusionReactorReward) __instance.rItem).takeReward();
            }
        }
    }

    @SpirePatch(clz = MonsterRoomElite.class, method = "dropReward")
    public static class EliteReward {
        @SpirePostfixPatch
        public static void patch(MonsterRoomElite __instance) {
            __instance.rewards.add(new FusionReactorReward());
        }
    }

    @SpirePatch2(clz = CombatRewardScreen.class, method = "setupItemReward")
    public static class InsertBallReward {

        @SpireInsertPatch(locator = Locator.class)
        public static void Insert(CombatRewardScreen __instance) {

            AbstractRoom room = AbstractDungeon.getCurrRoom();
            if (room == null) return;
            if (!isAfterCombat(room)) return;

            RewardItem lastCardReward = null;
            if (!__instance.rewards.isEmpty()) {
                RewardItem r = __instance.rewards.get(__instance.rewards.size() - 1);
                if (r.type == RewardItem.RewardType.CARD
                        && r.cards != null
                        && !r.cards.isEmpty()) {
                    lastCardReward = r;
                }
            }

            RandomBallReward reward = new RandomBallReward();

            __instance.rewards.add(reward);

            if (lastCardReward != null) {
                setRewardLink(reward, lastCardReward);
            }
        }


        private static boolean isAfterCombat(AbstractRoom room) {
            return room.phase == AbstractRoom.RoomPhase.COMPLETE;
        }

        private static class Locator extends SpireInsertLocator {
            @Override
            public int[] Locate(CtBehavior ctMethodToPatch) throws Exception {
                Matcher matcher = new Matcher.MethodCallMatcher(
                        ProceedButton.class, "show"
                );
                return LineFinder.findInOrder(ctMethodToPatch, matcher);
            }
        }
    }

    public static final String[] TEXT = CardCrawlGame.languagePack
            .getUIString(makeID("BallRewardLink")).TEXT;

    /* ===============================
     *  Link Field
     * =============================== */
    @SpirePatch(clz = RewardItem.class, method = SpirePatch.CLASS)
    public static class RewardLink {
        public static SpireField<RewardItem> link =
                new SpireField<>(() -> null);
    }

    public static void setRewardLink(RewardItem a, RewardItem b) {
        if (a == null || b == null) return;
        RewardLink.link.set(a, b);
        RewardLink.link.set(b, a);
    }

    /* ===============================
     *  Hover Sync
     * =============================== */
    @SpirePatch2(clz = RewardItem.class, method = "update")
    public static class UpdatePatch {
        @SpireInsertPatch(locator = Locator.class)
        public static void Insert(RewardItem __instance) {
            RewardItem linked = RewardLink.link.get(__instance);
            if (linked == null) return;

            if (!AbstractDungeon.combatRewardScreen.rewards.contains(linked)) {
                RewardLink.link.set(__instance, null);
            } else {
                linked.redText = __instance.hb.hovered;
            }
        }

        private static class Locator extends SpireInsertLocator {
            @Override
            public int[] Locate(CtBehavior ctMethodToPatch) throws Exception {
                Matcher matcher =
                        new Matcher.FieldAccessMatcher(RewardItem.class, "relicLink");
                return LineFinder.findInOrder(ctMethodToPatch, matcher);
            }
        }
    }

    /* ===============================
     *  Tooltip on Card Reward
     * =============================== */
    @SpirePatch2(clz = RewardItem.class, method = "render")
    public static class RenderCardRewardTipPatch {
        @SpireInsertPatch(locator = LocatorCard.class)
        public static void Insert(RewardItem __instance) {
            if (__instance.type != RewardItem.RewardType.CARD
                    || !__instance.hb.hovered
                    || RewardLink.link.get(__instance) == null)
                return;

            TipHelper.renderGenericTip(
                    360.0F * Settings.scale,
                    InputHelper.mY + 50.0F * Settings.scale,
                    TEXT[0],
                    TEXT[1] + FontHelper.colorString(TEXT[2], "y") + TEXT[3]
            );
        }

        private static class LocatorCard extends SpireInsertLocator {
            @Override
            public int[] Locate(CtBehavior ctMethodToPatch) throws Exception {
                Matcher matcher =
                        new Matcher.FieldAccessMatcher(RewardItem.class, "isBoss");
                return LineFinder.findInOrder(ctMethodToPatch, matcher);
            }
        }
    }

    /* ===============================
     *  Tooltip on Ball Reward
     * =============================== */
    @SpirePatch2(clz = CustomReward.class, method = "render")
    public static class RenderBallRewardTipPatch {
        @SpirePostfixPatch
        public static void Postfix(RewardItem __instance, SpriteBatch sb) {
            if (!(__instance instanceof AbstractBallReward)) return;
            if (RewardLink.link.get(__instance) == null) return;

            if (__instance.hb.hovered) {
                TipHelper.renderGenericTip(
                        360.0F * Settings.scale,
                        InputHelper.mY + 50.0F * Settings.scale,
                        TEXT[0],
                        TEXT[1] + FontHelper.colorString(TEXT[4], "y") + TEXT[3]
                );
            }

            // 체인 아이콘 렌더
            ReflectionHacks
                    .privateMethod(RewardItem.class, "renderRelicLink", SpriteBatch.class)
                    .invoke(__instance, sb);
        }
    }

    /* ===============================
     *  Remove Linked Reward on Take
     * =============================== */
    @SpirePatch2(clz = CardRewardScreen.class, method = "takeReward")
    public static class AcquireCardPatch {
        @SpirePrefixPatch
        public static void Prefix(CardRewardScreen __instance) {
            RewardItem r = __instance.rItem;
            if (r == null) return;

            RewardItem linked = RewardLink.link.get(r);
            if (linked == null) return;

            AbstractDungeon.combatRewardScreen.rewards.remove(linked);
        }
    }

    @SpirePatch2(clz = SingingBowlButton.class, method = "onClick")
    public static class SingingBowlPatch {
        @SpirePostfixPatch
        public static void Postfix(SingingBowlButton __instance, RewardItem ___rItem) {
            if (___rItem == null) return;

            RewardItem linked = RewardLink.link.get(___rItem);
            if (linked != null) {
                AbstractDungeon.combatRewardScreen.rewards.remove(linked);
            }
        }
    }
}
