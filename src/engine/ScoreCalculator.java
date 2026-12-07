package engine;
import app.RuleConfig;
import model.Hand;

public class ScoreCalculator {
    private final RuleConfig config;

    public ScoreCalculator(RuleConfig config){
        this.config = config;
    }

    //Points for a round total against the target, it works out three cases
    // under, over (with the penalty multiplier) and the exact which gives a bonus.
    // The values come from RuleConfig and are not hard coded.
    public int score(int total, int target){
        if(total < target){
            return target - total;
        }else if (total > target){
            return config.getOvershootMultiplier() * (total - target);
        }else{
            return config.getPerfectHitBonus();
        }

    }

    //Decides whether any aces should count as 1 instead of 11.
    // It tries each option and keeps the one with the lowest score.
    // The tie rule means the ace stays at 11 unless it actually improves the score.
    // Compares score rather than distance.
    public int optimiseTotal(Hand hand, int target){
        int rawTotal = hand.getRawTotal();
        int aces = hand.countAces();
        int bestTotal = rawTotal;
        int bestScore = score(bestTotal, target);
        for(int i = 1; i <= aces; i++){
            int candidate = rawTotal - 10 * i;
            int candidateScore = score(candidate,target);
            if(candidateScore < bestScore){
                bestTotal = candidate;
                bestScore = candidateScore;
            }
        }
        return bestTotal;

    }

}
