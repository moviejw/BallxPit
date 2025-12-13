package basicmod.abstracts;

import basicmod.relics.BaseRelic;

public abstract class AbstractBallRelic extends BaseRelic {
    public AbstractBallRelic(String id, RelicTier tier, LandingSound sfx) {
        super(id, tier, sfx);
    }
}
