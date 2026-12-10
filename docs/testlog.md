# Payload Pursuit – Test Log (Variant A)

**Approach.** Automated test classes in `src/test` print each result next to its expected value. Console-based features are tested manually, by playing through the menu. Seeded decks (`new Deck(seed)`) make the shuffle-based tests repeatable. Regression tests are kept after each bug fix, so a bug that comes back is caught straight away.

Results are only marked PASS where a screenshot shows it. "Fixed before testing (code review)" marks bugs caught by reading the code, before they were ever run.

---

## RuleConfig & Card

| Date | Test | Expected | Result | Bug / Fix |
| --- | --- | --- | --- | --- |
| 03/12 | RuleConfig values | Match the Variant A table | FAIL → PASS | simMinGuess and overshootShift were passed in swapped order; reordered the arguments and labelled each one |
| 03/12 | 52-card loop count | 52 | FAIL → PASS | Counter started at 1 (off-by-one); changed to 0 |

## ArrayStack

| Date | Test | Expected | Result | Bug / Fix |
| --- | --- | --- | --- | --- |
| 07/12 | New stack is empty | isEmpty true | PASS | |
| 07/12 | Push A, B, C – peek and size | peek C, size 3 | PASS | |
| 07/12 | LIFO pop order | C, B, A | PASS | |
| 07/12 | Pop on empty stack | IllegalStateException ("Stack is empty") | PASS | |
| 07/12 | Push past capacity | IllegalStateException ("Stack is full") | PASS | |
| 07/12 | clear() | size 0 | PASS | |

![ArrayStack test](stack-test.png)

## Deck

| Date | Test | Expected | Result | Bug / Fix |
| --- | --- | --- | --- | --- |
| 07/12 | Shuffle moves every position | Last card (A♠) can move | FAIL → PASS | Loop stopped at length − 2, so A♠ was always drawn first; switched to the standard count-down Fisher–Yates |
| 07/12 | New deck size | 52 | PASS | |
| 07/12 | draw() removes a card | 51 remaining | PASS | |
| 07/12 | reset() refills the deck | 52 | PASS | |
| 07/12 | 52 draws, no duplicates | "No duplicates: PASS" | PASS | |
| 07/12 | 53rd draw | IllegalStateException | PASS | Thrown by ArrayStack.pop(), so Deck needs no extra check |
| 07/12 | Same seed → same order | Two Deck(42)s give identical first 5 cards | PASS | |
| 07/12 | First card varies across seeds 1–10 | Not A♠ every time (regression for the shuffle bug) | PASS | |

![Deck test part 1](deck-test1.png)
![Deck test part 2](deck-test2.png)

## LinkedBag

| Date | Test | Expected | Result | Bug / Fix |
| --- | --- | --- | --- | --- |
| 07/12 | New bag | size 0, isEmpty true | PASS | |
| 07/12 | Add A, B, C | size 3, isEmpty false | PASS | |
| 07/12 | remove("B") from the middle of the chain | true (regression test) | PASS | remove(T) never advanced currentNode, so only the first node was checked; added getNext() in the loop |
| 07/12 | remove() | returns C, size 1 | PASS | remove("B") copies C's data into B's node, so remove() then returns C |
| 07/12 | remove("D") not in bag | false, size unchanged | PASS | |
| 07/12 | getFrequencyOf("A") | 2 | PASS | |
| 07/12 | contains("A") / contains("Z") | true / false | PASS | |
| 07/12 | toArray length | 2 | FAIL → PASS | ClassCastException: toArray returns an Object[] cast to T[] (type erasure); the result is now stored as Object[] |
| 07/12 | remove() on an empty bag | null | PASS | |
| 07/12 | clear() | size 0, isEmpty true | PASS | |

![LinkedBag test](linkedBag-test.png)

## Hand

| Date | Test | Expected | Result | Bug / Fix |
| --- | --- | --- | --- | --- |
| 07/12 | Card count (5♠ Q♥ 7♣ 4♦ A♠) | 5 | PASS | |
| 07/12 | Raw total, Ace = 11 | 37 | PASS | |
| 07/12 | countAces | 1 | PASS | |
| 07/12 | toString | all 5 cards | PASS | Prints in reverse order because LinkedBag adds to the front (expected) |
| 07/12 | After clear() | count 0, total 0 | PASS | |
| 07/12 | Looping over cards | no exception | FAIL → PASS | A for-each over toArray() threw ClassCastException; added a private getCards() helper that casts each item |

![Hand test](hand-test.png)

## ScoreCalculator & Ace optimisation

| Date | Test | Expected | Result | Bug / Fix |
| --- | --- | --- | --- | --- |
| 07/12 | score(): total 30, target 38 | 8 | PASS | |
| 07/12 | score(): total 41, target 38 | 9 (3 × 3 penalty) | PASS | |
| 07/12 | score(): total 38, target 38 | −4 | PASS | |
| 07/12 | Ace stays 11 (spec Jo44 R1: 5, 10, Q, 3, A) | total 39, score 3 | PASS | Reducing to 29 would score 9 |
| 07/12 | Ace reduced (spec Sam89 R1: 6, 9, 7, A, 8, 2) | total 33, score 5 | PASS | 43 scores 15 and 33 scores 5, both 5 from the target, so the scores decide |
| 07/12 | Two Aces: A, A, K | total 32, score 6 | PASS | Tries 32 / 22 / 12 |
| 07/12 | Ace gives a perfect hit: 3, J, 8, K, A, target 32 | total 32, score −4 | PASS | 42 would score 30 |
| 07/12 | No Aces: K, Q, 9 | total 29, score 9 | PASS | |

![ScoreCalculator test](score-test.png)

## Level 1 – Single-player round (manual)

| Date | Test | Input | Expected | Result | Bug / Fix |
| --- | --- | --- | --- | --- | --- |
| 07/12 | Normal round | 5 | J♦ 2♥ 4♦ K♦ 8♣ = 34, score 4 | PASS | |
| 07/12 | Ace kept at 11 in play | 5 | A♠ A♥ 3♥ 4♠ 8♣ = 37, score 1 (reducing gives 27, score 11) | PASS | No "Ace reduced" line, correctly |
| 07/12 | Guess boundaries | 1, then 26 | Both accepted | PASS (26 shown in bot-clamp-fix.png; 1 not screenshotted) | |
| 10/12 | Invalid number input (InputHelper.readInt) | abc, blank, 0, 27 | "Please enter a whole number" for abc/blank; "Enter a number between 1 and 2" for 0/27; no crash | PASS | Tested at the match-mode prompt; every number prompt (cards, menu, bots) uses the same readInt |

![Level 1 round](input-validation.png)
![Invalid input re-prompts](input-validation-reprompts.png)
![Level 1 – Ace kept at 11](ace-reduction.png)

## Level 2 – Two-player round (manual)

| Date | Test | Input | Expected | Result | Bug / Fix |
| --- | --- | --- | --- | --- | --- |
| 08/12 | Two names accepted | "G", "A" | Both accepted | PASS | |
| 08/12 | Random first player announced | Run several times | "A goes first!" shown; varies between runs | PASS (single run shown) | |
| 08/12 | Both players draw from the same deck | Normal round | No card in both hands | PASS | |
| 08/12 | Second player sees the first result | Normal round | First player's cards and score shown first | PASS | |
| 08/12 | Round winner = lower score | A 30 (score 8) vs G 42 (score 12) | A wins | PASS | Winner was originally reversed (higher score won); swapped |
| 08/12 | Blank name rejected | (Enter) | "Name cannot be blank" | PASS | |
| 08/12 | Duplicate name rejected (case-insensitive) | "Jo", then "jo" | "Names must be different" | PASS | |
| 08/12 | Draw handled | Equal scores | "Round drawn" / "It's a draw" | Not observed – logic checked in code review | |

![Level 2 round](payloadPursuit-test.png)
![Blank and duplicate name rejected](name-validation.png)

## LinkedQueue

| Date | Test | Expected | Result | Bug / Fix |
| --- | --- | --- | --- | --- |
| 08/12 | New queue is empty | isEmpty true | PASS | |
| 08/12 | Enqueue a, b, c | size 3, front a | PASS | |
| 08/12 | Dequeue order (FIFO) | a, b, c | PASS | |
| 08/12 | Dequeue on an empty queue | IllegalStateException | PASS | |
| 08/12 | getFront on an empty queue | IllegalStateException | PASS | Fixed in code review before testing: it printed a message and would then have crashed with a NullPointerException |
| 08/12 | clear() empties the queue | isEmpty true | PASS | Fixed in code review before testing: size wasn't reset, so the next enqueue would have crashed |
| 08/12 | Enqueue after clear (regression) | size 1, front X | PASS | |
| 08/12 | Turn-order alternation (dequeue, then re-enqueue) | a, b, a, b | PASS | The mechanism Match uses to alternate who goes first |

![LinkedQueue test](linkedQueue-test.png)


## Level 3 – Match

| Date | Test | Expected | Result | Bug / Fix |
| --- | --- | --- | --- | --- |
| 08/12 | adjustTarget: both under (30, 35 vs 38) | 42 | PASS | |
| 08/12 | adjustTarget: both over (40, 45 vs 38) | 34 | PASS | |
| 08/12 | adjustTarget: split (30, 40) | 38 | PASS | |
| 08/12 | adjustTarget: perfect + under (38, 30) | 38 – a perfect hit isn't an undershoot | PASS | |
| 08/12 | adjustTarget: both perfect | 38 | PASS | |
| 08/12 | Target rises in play – both undershoot | Both guess 2 → "Both undershot: target 38 -> 42" | PASS | |
| 08/12 | Target falls in play – both overshoot | Both guess 10 → "Both overshot: target 42 -> 38" | PASS | |
| 08/12 | Ace reduction in play | 79 → 69 and 81 → 71 shown | PASS | |
| 08/12 | Turn order alternates | joe (R1), john (R2), joe (R3) | PASS | |
| 08/12 | Running totals | R1: joe 33, john 20; R2: joe 120, john 101 | PASS | |
| 10/12 | Round winner + match winner (lowest total wins) | Gareth 423 vs bot 441 → "Gareth wins the round"; final 2073 vs 1327 → "BotPlayer1 WINS THE MATCH" | PASS | Winner logic was originally reversed in Match; fixed |
| 09/12 | MatchTest after the Player refactor | Compiles and runs | PASS | The test broke when Match changed from Strings to Player objects; updated |

![MatchTest – adjustTarget](match-test.png)
![Both undershoot – target rises](payloadPursuit-overshootTest.png)
![Both overshoot – target falls](payloadPursuit-undershootTest.png)

## Level 4 – Leaderboard, registry & history

| Date | Test | Expected | Result | Bug / Fix |
| --- | --- | --- | --- | --- |
| 09/12 | Empty leaderboard | "No players yet" message | PASS | |
| 09/12 | Sort by wins (insertion sort) | Amy (3) first | PASS | |
| 09/12 | Tie-break on win % | Ben (1 win, 50%) above Cal (1 win, 33.3%) | PASS | |
| 09/12 | Player with no matches | Dan last, 0.0%, no divide-by-zero | PASS | |
| 09/12 | Case-insensitive lookup returns the same player | getOrCreate("amy") == Amy → true | PASS | |
| 09/12 | No duplicate player created | Registry size stays 4 | PASS | |
| 09/12 | Unknown name lookup | findPlayer("Nobody") → null | PASS | |
| 09/12 | Leaderboard after simulation | Bots ranked by wins, then win % | PASS | |
| 09/12 | History carries forward | BotPlayer1: 3 matches incl. vs Jo, wins/losses correct | PASS | |
| 09/12 | Search for an unknown name | "No player called … found." | PASS | |

![LeaderboardTest – sort, tie-breaks, registry](leaderboard-test.png)
![Leaderboard after simulation](bot-leaderboard.png)
![BotPlayer1 history](bot-history.png)

## Level 5 – Compare & filter

| Date | Test | Expected | Result | Bug / Fix |
| --- | --- | --- | --- | --- |
| 09/12 | Compare Jo and Alex | Matches, wins, win % side by side (Jo 2/1/50%, Alex 1/0/0%) | PASS | |
| 09/12 | Compare with an unknown name | "No player called a found." | PASS | |
| 09/12 | Filter > 0 wins | Only players with at least 1 win (Sam, Jo) | PASS | |
| 09/12 | Filter > 100 wins | "No players have more than 100 wins." | PASS | |

![Compare players](compare-test.png)
![Filter by wins](filter-test.png)

## Level 6 – Simulation & human vs bot

| Date | Test | Expected | Result | Bug / Fix |
| --- | --- | --- | --- | --- |
| 10/12 | Simulation plays matches | Full rounds shown for each match | FAIL → PASS | run() printed headers but never called play(); added it |
| 10/12 | Bot names | BotPlayer1–10, no space | Fixed before testing (code review) | "BotPlayer " + n had a space, which would have split one bot into two records; removed it |
| 10/12 | First bot's guess within range | 2–6 (BotPlayer4 drew 6) | PASS | |
| 10/12 | Second bot's guess = first + offset | 6 + 1 = 7 (BotPlayer1) | PASS | |
| 10/12 | Three Aces reduced in one hand | 197 → 167 (all three Aces to 1), score (167 − 26) × 3 = 423 | PASS | |
| 10/12 | Rules apply to bots too | Ace 45 → 35; 44 overshoots by 2 → 6; split keeps target 42 | PASS | |
| 10/12 | Human vs bot | The bot guesses automatically; the human is prompted | PASS | |
| 10/12 | Reserved name for humans | "BotPlayer1" rejected | PASS | |
| 10/12 | Human guesses 26 first vs a bot (regression) | No crash; bot's guess capped at 26 | FAIL → PASS | Found during AI-assisted code review, then reproduced: the bot guessed 27 → deck empty → crash. Fix: cap the bot's guess at maxGuess with Math.min |

![Simulation – offset rule](simulation.png)
![Human vs bot](human-vs-bot.png)
![Reserved bot names](reserved-name-check.png)
![Bot guess capped at 26 – no crash](bot-clamp-fix.png)

## Level 7 – Payload Advisor

| Date | Test | Expected | Result | Bug / Fix |
| --- | --- | --- | --- | --- |
| 10/12 | Full-deck average | 7.3 (380 ÷ 52) | PASS | |
| 10/12 | Suggestion, target 38 | 5 | PASS | |
| 10/12 | Suggestion for a huge target is clamped | 26 | PASS | |
| 10/12 | Drawn + remaining value | 380 | PASS | Fixed before testing (code review): remainingValue was never updated, so the average would have stayed 0 |
| 10/12 | Empty-deck average | 0.0, no divide-by-zero | PASS | |
| 10/12 | Suggestion with an empty deck | 1 | PASS | |
| 10/12 | Advisor updates for the second player | Gareth drew 33, so 347 ÷ 47 = 7.4 shown to John (vs 7.3 for Gareth) | PASS | Shows the second player's information advantage |
| 10/12 | Advisor follows the target | Target 38 → suggests 5; target 42 → suggests 6 | PASS | |
| 10/12 | Advisor hidden from bots | No advisor line on bot turns | PASS | See bot-clamp-fix.png |

![Advisor test](advisor-test.png)
![Advisor in a real game](advisor-in-game.png)
