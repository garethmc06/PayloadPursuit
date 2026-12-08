# Payload Pursuit – Test Log (Variant A)

| Date | Test | Expected | Result | Bug / Fix |
| --- | --- | --- | --- | --- |
| 03/12 | RuleConfig values | Matches Variant A table | FAIL → PASS | simMinGuess / overshootShift swapped; reordered args, added comments |
| 03/12 | 52-card loop count | 52 | FAIL → PASS | Counter started at 1 (off-by-one); changed to 0 |
| 07/12 | ArrayStack push/peek/size | size 3, peek C | PASS | – |
| 07/12 | ArrayStack LIFO pop order | C, B, A | PASS | – |
| 07/12 | Pop on empty stack | IllegalStateException | PASS | – |
| 07/12 | Push past capacity | IllegalStateException | PASS | – |
| 07/12 | clear() | size 0 | PASS | – |
| 07/12 | Shuffle covers every position |Card in last slot moves |FAIL → PASS | Loop stopped at length -1, so A of spades was always drawn first; switched to the standard count-down Fisher-Yates|
| 07/12 | Shuffle moves every position | Last card (Ace of Spades) can move | FAIL → PASS | Loop stopped at length -2 so Ace if Spades was always drawn first; switched to count down Fisher-Yates |
| 07/12 | New deck size |52 cards | | |
| 07/12 | 52 draws, no duplicates | 52 unique cards| | |
| 07/12 | 53rd draw | IllegalStateException | | |
| 07/12 | reset() refills deck | 52 cards | | |
| 07/12 | Same seed → same order | Two Deck(42)s give identical first 5 cards | | |
| 07/12 | First card varies across seeds 1–10 | Not A♠ every time (regression check for shuffle bug) | | |
| 07/12 | LinkedBag new bag | size 0, isEmpty true | | |
| 07/12 | LinkedBag add 3 items | size 3, isEmpty false | | |
| 07/12 | remove("B") from middle of chain | true (regression test) | | remove(T) previously never advanced currentNode, so only the first node was checked; fixed with getNext() in the loop |
| 07/12 | remove() | returns an item, size drops by 1 | | |
| 07/12 | remove("D") not in bag | false, size unchanged | | |
| 07/12 | getFrequencyOf("A") | 2 | | |
| 07/12 | contains("A") / contains("Z") | true / false | | |
| 07/12 | toArray length | 2 | FAIL → PASS | ClassCastException: toArray returns Object[] cast to T[] (type erasure); now stored as Object[] |
| 07/12 | remove() on empty bag | null | | |
| 07/12 | clear() | size 0, isEmpty true | | |
| 07/12 | Hand card count (5♠ Q♥ 7♣ 4♦ A♠) | 5 | PASS | |
| 07/12 | Hand raw total, Ace = 11 | 37 | PASS | |
| 07/12 | Hand countAces | 1 | PASS | |
| 07/12 | Hand toString | all 5 cards shown | PASS | Prints in reverse order because LinkedBag adds to the front of the chain (expected) |
| 07/12 | Hand after clear() | count 0, total 0 | PASS | |
| 07/12 | Hand looping over cards | no exception | FAIL → PASS | for-each over toArray() threw ClassCastException (Object[] treated as Card[]); added private getCards() helper that casts each item |
| 07/12 | score() undershoot: total 30, target 38 | 8 | | |
| 07/12 | score() overshoot: total 41, target 38 | 9 (3 × 3 penalty) | | |
| 07/12 | score() perfect hit: total 38, target 38 | -4 | | |
| 07/12 | Ace stays 11 (spec Jo44 R1: 5, 10, Q, 3, A) | total 39, score 3 | | Reducing to 29 would score 9, so the Ace correctly stays 11 |
| 07/12 | Ace reduced (spec Sam89 R1: 6, 9, 7, A, 8, 2) | total 33, score 5 | | 43 scores 15, 33 scores 5, so the Ace correctly becomes 1 |
| 07/12 | Two Aces: A, A, K | total 32, score 6 | | Tries 32 / 22 / 12; 32 is best |
| 07/12 | Ace gives a perfect hit: 3, J, 8, K, A, target 32 | total 32, score -4 | | 42 would score 30; reducing gives the perfect bonus |
| 07/12 | No Aces: K, Q, 9 | total 29, score 9 | | Nothing to optimise |
| 07/12 | L1 round, guess 5 | cards, total and score correct | | |
| 07/12 | L1 guess boundaries 1 and 26 | both accepted | | |
| 07/12 | L1 invalid input: abc, blank, 0, 27 | re-prompt each time, no crash | | |
| 07/12 | L1 Ace reduction shown in play | "Ace reduced" line, score uses reduced total | | |
| 08/12 | Two names accepted | "Jo", "Sam" | Both accepted, game continues | | |
| 08/12 | Blank name rejected | (Enter) | "Name cannot be blank", re-prompts | | |
| 08/12 | Duplicate name rejected (case-insensitive) | "Jo", then "jo" | "Names must be different", re-prompts for player 2 | | |
| 08/12 | Random first player | Run 5 times | First player varies between runs | | |
| 08/12 | Both players draw from the same deck | Normal round | No card appears in both hands | | |
| 08/12 | Second player sees first result | Normal round | First player's cards, total and score shown before second guesses | | |
| 08/12 | Round winner = lower score | Normal round | Player with the lower score is declared the winner | | Winner was originally reversed (higher score won); swapped the names in the if/else if |
| 08/12 | Draw handled | Equal scores (rare) | "It's a draw!" | | |
| 08/12 | Invalid guess rejected | "abc", 0, 27 | Re-prompts each time, no crash | | |
| 08/12 | New queue is empty | isEmpty true | | |
| 08/12 | Enqueue a, b, c | size 3, front a | | |
| 08/12 | Dequeue order (FIFO) | a, then b, then c | | |
| 08/12 | Dequeue on empty queue | IllegalStateException | | |
| 08/12 | getFront on empty queue | IllegalStateException | | getFront originally printed a message then crashed with NullPointerException; changed to throw IllegalStateException |
| 08/12 | clear() empties queue | isEmpty true | | clear() originally didn't reset size, so isEmpty stayed false and the next enqueue crashed; added size = 0 |
| 08/12 | Enqueue after clear (regression) | size 1, front X | | |
| 08/12 | Turn-order alternation (dequeue then re-enqueue) | front goes a, b, a, b | | Proves the queue can alternate who goes first each round |
| 08/12 | adjustTarget both under (30, 35 vs 38) | 42 | | |
| 08/12 | adjustTarget both over (40, 45 vs 38) | 34 | | |
| 08/12 | adjustTarget split (30, 40) | 38 | | |
| 08/12 | adjustTarget perfect + under (38, 30) | 38: a perfect hit isn't an undershoot | | |
| 08/12 | adjustTarget both perfect | 38 | | |
| 08/12 | Full match: 5 rounds played | rounds 1–5 | | |
| 08/12 | Full match: turn order alternates | first player swaps each round | | |
| 08/12 | Full match: target shift shown in play | "Both undershot: 38 -> 42" / "Both overshot" | | |
| 08/12 | Full match: running totals | add up correctly each round | | |
| 08/12 | Full match: winner | lowest total wins | | Winner logic was reversed (higher won); swapped |
Screenshot: stack-test.png
Screenshot: deck-test1.png && deck-test2.png
Screenshot: linkedBag-test.png
Screenshot: hand-test.png
Screenshot: score-test.png
Screenshot: input-validation.png
Screenshot: linkedQueue-test.png