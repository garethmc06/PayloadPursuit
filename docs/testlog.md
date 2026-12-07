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


Screenshot: stack-test.png
Screenshot: deck-test1.png && deck-test2.png
Screenshot: linkedBag-test.png
Screenshot: hand-test.png