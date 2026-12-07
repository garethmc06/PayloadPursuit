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

Screenshot: stack-test.png
Screenshot: deck-test.png