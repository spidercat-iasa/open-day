# Proof 5: a mistyped ID number

**The question.** The app has no sign-in. A parent who gets one digit wrong may type a number that
belongs to another child, see that child's place, or register under that number. Can the app tell
a slip from a real number, without a list of everyone's numbers?

**What I ran.** `IdNumber.java`. The last digit of an Israeli ID number is worked out from the
other eight. The program checks it, and then tries every way to get one digit of a good number
wrong.

**The result.**

```
ok   a number that passes                                 got true
ok   the same with spaces around it                       got true
ok   a leading zero that was lost comes back              got 012345674
ok   ... and the number still passes                      got true
ok   letters                                              got false
ok   ten digits                                           got false
ok   nothing typed                                        got false
ok   one wrong digit, every way to do it: caught          got 81 of 81
     two digits swapped: caught 8 of 8
```

**What it changed.** The Start screen refuses a number that fails the check. The check cannot know
*whose* number it is, so the app also shows the child's name before anything is saved, with a
"not you?" beside it.
