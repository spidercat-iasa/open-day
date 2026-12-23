# Proof 3: the placement rule

**The question.** The starred card on my story map is "get a place in each round". Can I write the
rule so that it is always right, and can I know that before a hundred families depend on it?

**What I ran.** `PlacementRule.java`. The rule is plain logic: it is given the groups and how full
they are, and it answers with places. It reads and writes nothing, so I can try it on a table of
cases, and then on a whole invented evening of 190 children who each choose two tracks at random.

**The rule, as it stands.**

- One seat: the fullest group of that track in that round that still has room, so that one group
  fills up before the next one opens. Between equals, the lowest group id.
- Two tracks: the first track in round one and the second in round two. If that does not fit, the
  other way round. If neither fits, nothing: the family is sent back to choose again.
- One track: round one, and round two only when round one is full.

**The result.**

```
ok   empty evening, science + art                               got [A:G01, B:G12]
ok   the next science child joins the same groups               got [A:G01, B:G12]
ok   G01 full, G02 half full: G02 before the empty G03          got [A:G02]
ok   music full in A: the two tracks swap rounds                got [A:G04, B:G14]
ok   music full everywhere: nothing is given                    got []
ok   ... and no seat was taken on the way                       got 0
ok   one track: round A first                                   got [A:G06]
ok   one track: round B only when A is full                     got [B:G14]

190 children: 150 got two places, 40 were sent back to choose again
G01=25/25 G02=23/25 G03=0/25 G04=20/20 G05=20/20 G06=25/25 G07=25/25 G08=12/25 G09=25/25 G10=20/25 G11=0/25 G12=20/20 G13=20/20 G14=25/25 G15=25/25 G16=15/25
ok   no group went over its limit                               got false
```

**What it showed.** The same 190 children as before, and the picture is different: full rooms,
and two science rooms (G03 and G11) that are not needed at all. Before this change the same
children were spread at 15 or 16 to a room across all six.

The 40 children sent back are still there. Filling groups does not help them: music has one room
and art has small ones.

**An earlier version of the rule** picked the emptiest group, to keep groups even. It is in this
file's history.
