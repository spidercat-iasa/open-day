# Proof 2: two families at once

**The question.** The app looks whether a group has a free seat, and then writes the place. Between
the looking and the writing, a second family can look too. One seat is left. Do both get it?

**What I ran.** `TwoAtOnce.java`: a group with one seat left and two threads that each do what the
app does: look, wait as long as a write takes, write. A thousand times. Then the same again, with
only one thread allowed in at a time.

**The result.**

```
One seat left, two families at once, 1000 times.
Both let in together:  the group went over its limit 1000 times
One at a time:         the group went over its limit 0 times
```

**What it changed.** Every request goes through one door, one family at a time, and inside it the
app reads the places again before it decides. Nothing read before the door is trusted. The price
is that a family may wait a few seconds, and that is the "Busy" screen.
