package test;
import app.RuleConfig;
import engine.Match;
import model.Player;
import ui.InputHelper;

public class MatchTest {
    public static void main(String[] args) {
        Match match = new Match (new Player("A"), new Player("B"), RuleConfig.variantA(), new InputHelper());
        System.out.println("Both under  (expect 42): " + match.adjustTarget(38, 30, 35));
        System.out.println("Both over  (expect 34): " + match.adjustTarget(38, 40, 45));
        System.out.println("Split  (expect 38): " + match.adjustTarget(38, 30, 40));
        System.out.println("Perfect + Under  (expect 38): " + match.adjustTarget(38, 38, 30));
        System.out.println("Both Perfect (expect 38): " + match.adjustTarget(38, 38, 38));

    }
}



