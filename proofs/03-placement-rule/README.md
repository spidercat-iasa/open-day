# Proof 3: the placement rule

**The question.** The starred card on my story map is "get a place in each round". Can I write the
rule so that it is always right, and can I know that before a hundred families depend on it?

**What I ran.** `PlacementRule.java`. The rule is plain logic: it is given the groups and how full
they are, and it answers with places. It reads and writes nothing, so I can try it on a table of
cases, and then on a whole invented evening of 190 children who each choose two tracks at random.

**The rule, as it stands.**

- One seat: the emptiest group of that track in that round, so that groups stay even.
- Two tracks: the first track in round one and the second in round two. If that does not fit, the
  other way round. If neither fits, nothing: the family is sent back to choose again.
- One track: the round where that track is emptier.

**The result.**

```
ok   empty evening, science + art                               got [A:G01, B:G12]
ok   the next science child goes to an emptier group            got [A:G02, B:G13]
ok   music full in A: the two tracks swap rounds                got [A:G04, B:G14]
ok   music full everywhere: nothing is given                    got []
ok   ... and no seat was taken on the way                       got 0
ok   one track: the emptier round                               got [B:G14]

190 children: 150 got two places, 40 were sent back to choose again
G01=16/25 G02=16/25 G03=16/25 G04=20/20 G05=20/20 G06=25/25 G07=19/25 G08=18/25 G09=15/25 G10=15/25 G11=15/25 G12=20/20 G13=20/20 G14=25/25 G15=20/25 G16=20/25
ok   no group went over its limit                               got false
```

**What it showed.** The rule is right: no group goes over its limit, and nobody gets half a place.
But 40 children of 190 were sent back, while most science and humanities groups still had room.
Music has one room, and art has small ones. I do not like this, and I do not yet know what the
secretary would want instead.
