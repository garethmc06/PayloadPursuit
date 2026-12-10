package app;


// Pre-determined Rules of variant A, improves consistency across the application
public class RuleConfig {
    private final int roundsPerMatch;
    private final int initialTarget;
    private final int overshootMultiplier;
    private final int perfectHitBonus;
    private final int undershootShift;
    private final int overshootShift;
    private final int simMinGuess;
    private final int simMaxGuess;
    private final int simSecondOffset;
    private final int maxGuess;
    private final String variantName;

    public RuleConfig(int roundsPerMatch, int initialTarget, int overshootMultiplier,
                      int perfectHitBonus, int undershootShift, int simMinGuess,
                      int overshootShift, int simMaxGuess, int simSecondOffset,
                      int maxGuess, String variantName) {
        this.roundsPerMatch = roundsPerMatch;
        this.initialTarget = initialTarget;
        this.overshootMultiplier = overshootMultiplier;
        this.perfectHitBonus = perfectHitBonus;
        this.undershootShift = undershootShift;
        this.simMinGuess = simMinGuess;
        this.overshootShift = overshootShift;
        this.simMaxGuess = simMaxGuess;
        this.simSecondOffset = simSecondOffset;
        this.maxGuess = maxGuess;
        this.variantName = variantName;
    }


    public int getRoundsPerMatch() {
        return roundsPerMatch;
    }

    public int getInitialTarget() {
        return initialTarget;
    }

    public int getOvershootMultiplier() {
        return overshootMultiplier;
    }

    public int getPerfectHitBonus() {
        return perfectHitBonus;
    }

    public int getUndershootShift() {
        return undershootShift;
    }

    public int getOvershootShift() {
        return overshootShift;
    }

    public int getSimMinGuess() {
        return simMinGuess;
    }

    public int getSimMaxGuess() {
        return simMaxGuess;
    }

    public int getSimSecondOffset() {
        return simSecondOffset;
    }

    public int getMaxGuess() {
        return maxGuess;
    }

    public String getVariantName() {
        return variantName;
    }

    public static RuleConfig variantA() {
        return new RuleConfig(5,// rounds per match
                38, // initial target
                3,// overshoot multiplier
                -4,// perfect hit bonus
                4,//undershoot shift
                2, //sim min guess
                -4,// overshoot shiftz
                6,//sim max guess
                1,//sim second offset
                26,//max guess
                "Variant A");

    }

}
