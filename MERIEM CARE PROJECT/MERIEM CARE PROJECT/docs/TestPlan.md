# CARE Prototype Test Plan

| # | Purpose | Test Data / Steps | Expected Result | Actual Result |
|---|---------|-------------------|-----------------|---------------|
| 1 | Recruit champion within budget | Treasury 800, enter "Aurelia" | Method returns true, team lists Aurelia, treasury reduces by 120 | TBD |
| 2 | Prevent duplicate recruit | Enter "Aurelia" twice | Second call returns false, team unchanged | TBD |
| 3 | Retire team member and refund half | Enter "Brannor", retire "Brannor" | Refund of 45 gulden added, champion back to reserve state | TBD |
| 4 | Handle invalid champion retire | Retire "Unknown" | Message indicates unknown champion | TBD |
| 5 | Meet challenge success path | Recruit "Aurelia", run challenge 1 | Return code 0, treasury increased by reward | TBD |
| 6 | Meet challenge failure path | Recruit "Jaro", run challenge 4 | Return code 1, treasury reduced by penalty, champion defeated | TBD |
| 7 | Challenge listing | Invoke `viewChallenges()` | Returns formatted list containing all challenge names | TBD |
| 8 | Persistence roundtrip | Save tournament to `care.sav`, load file | Treasury, team, and champion states match pre-save state | TBD |

