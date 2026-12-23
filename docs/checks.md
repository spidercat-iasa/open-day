# Is it good? The six checks

The same six checks the teacher uses. I ran them on the pages as they stand after the last change.

| The check | What it means | Here |
|---|---|---|
| The walkthrough runs | I can follow my story map's MVP walkthrough from screen to screen, with no step missing. | Start → Choose tracks → My workshops. Every sentence has a screen (`04-screens.md`, last section). |
| It solves the problem | What the screens do is what my one-pager promised, and nothing from its "will not do". | The promise was "where do we go, without the queue". No screen has a password, a way to change a place, or a waiting list. |
| The first time works | A new person can get in. | A family that never registered goes through Quick registration. The secretary's own first time is in the database, before the evening (`03-flows.md`, part 3). |
| The data has a home | Everything a screen shows or collects lives in some part of the architecture. | Every question the screens raised is answered in `05-architecture.md`, section 3. |
| Nothing is unnamed | Every part, and every conversation between parts, is in the picture. | Five parts and the secretary. The page talks only to the server program. |
| Every risk has a proof | Each one is on the list, and I can run its proof and show the result. | Five risks, five proofs, in `proofs/`. Three are Java programs that anyone can run. |

One check failed on the way and is worth remembering. After the architecture was written, "it
solves the problem" was true and "the walkthrough runs" was true, and 40 children of 190 were
still being sent back to choose again. The checks say whether the pages agree with each other.
They do not say whether the secretary agrees with the pages. She did not, and that is pull
request 5.
