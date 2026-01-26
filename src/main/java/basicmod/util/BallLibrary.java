package basicmod.util;

import basicmod.abstracts.AbstractBallRelic;
import basicmod.relics.*;

import java.util.Arrays;
import java.util.List;
import java.util.function.Supplier;

public class BallLibrary {
    public static final List<Supplier<AbstractBallRelic>> BALLS = Arrays.asList(
            BleedBall::new,
            BurnBall::new,
            BroodMotherBall::new,
            EarthquakeBall::new,
            EggSacBall::new
    );
}
