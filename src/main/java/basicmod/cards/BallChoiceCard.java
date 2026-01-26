package basicmod.cards;

import basicmod.abstracts.AbstractBallOrb;
import basicmod.abstracts.AbstractBallRelic;
import basicmod.util.CardStats;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;

import static basicmod.BasicMod.relicPath;

public class BallChoiceCard extends BaseCard {
    public final AbstractBallRelic ball;
    public final int level;
    public static final String ID = makeID(BallChoiceCard.class.getSimpleName());
    private static final CardStats info = new CardStats(
            CardColor.COLORLESS,
            CardType.SKILL,
            CardRarity.SPECIAL,
            CardTarget.NONE,
            -2
    );

    public BallChoiceCard(AbstractBallRelic ball, int level) {
        super(ID, info, relicPath("large/"+ball.getClass().getSimpleName() + ".png"));
        this.ball = ball;
        this.level = level;
        this.originalName = this.name = ball.name;
        AbstractBallOrb orb = ball.getOrb(level);
        orb.updateDescription();
        String desc = orb.description;
        desc = desc.replace("#b", "");
        desc = desc.replace("#y", "*");
        this.rawDescription = desc;
        initializeTitle();
        initializeDescription();
    }

    @Override
    public void use(AbstractPlayer abstractPlayer, AbstractMonster abstractMonster) {

    }

    @Override
    public AbstractCard makeCopy() {
        return new BallChoiceCard(this.ball, this.level);
    }
}
