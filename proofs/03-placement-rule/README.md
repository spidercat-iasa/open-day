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
  other way round. If neither fits, whatever does: the first track on its own, and if it has no
  seat anywhere, the second.
- One track: round one, and round two only when round one is full.

**The result.**

```
ok   empty evening, science + art                               got [A:G01, B:G12]
ok   the next science child joins the same groups               got [A:G01, B:G12]
ok   G01 full, G02 half full: G02 before the empty G03          got [A:G02]
ok   music full in A: the two tracks swap rounds                got [A:G04, B:G14]
ok   music full everywhere: science is still given              got [A:G01]
ok   ... the same when the full track was chosen first          got [A:G01]
ok   ... and a child who wants only music gets nothing          got []
ok   one track: round A first                                   got [A:G06]
ok   one track: round B only when A is full                     got [B:G14]

190 children: 141 got two places, 43 got one place and a 'come to us', 6 got none
G01=25/25 G02=25/25 G03=9/25 G04=20/20 G05=20/20 G06=25/25 G07=25/25 G08=25/25 G09=25/25 G10=17/25 G11=0/25 G12=20/20 G13=20/20 G14=25/25 G15=25/25 G16=19/25
ok   no group went over its limit                               got false
```

**What it showed.** The same 190 children, three versions of the rule:

| The rule | Two places | One place | None |
|---|---|---|---|
| even groups, both or nothing | 150 | 0 | 40, sent back to choose again |
| full groups, both or nothing | 150 | 0 | 40, sent back to choose again |
| full groups, place what fits | 141 | 43 | 6 |

Two things I did not expect.

- Fewer children get two places: 141, and not 150. A child who takes one seat of a pair uses a
  seat that a later child could have used for a full pair. Placing what fits is not free.
- It is still much better for the evening: 184 children have somewhere to go, where 150 did
  before, and the secretary has all 190 written down. The six who got nothing chose art and music,
  and both were full.

**Earlier versions of the rule** are in this file's history: the emptiest group first, and then
both places or nothing.
