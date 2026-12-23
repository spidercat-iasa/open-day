# My project's architecture

**Project (working name):** Open Day

The screens are what a family sees and does. This page is everything under the hood that makes
them work: the parts, who talks to whom, where the data lives, and the risks.

## 1. The parts

<img src="architecture.svg" width="820" alt="The parts and who talks to whom">

| Part | What it is for |
|---|---|
| The page on the phone | Draws the screens and sends what was typed. It decides nothing and knows nothing it was not sent. |
| The server program | The only part that decides. It finds the child, runs the placement rule and writes the places. The day before the evening it also runs once over everyone who registered ahead. |
| The registration file | Who registered ahead. It comes out of another system. The app reads it and never writes to it. |
| The database | Everything the app owns: the settings, the tracks, the groups, the late registrations and the places. |
| The printed board | The names in each group, for the teachers at the doors. It is worked out from the places. Nobody types into it. |
| The secretary | Not a part, but she is on the drawing: she fills in the settings, tracks and groups before the evening and touches nothing during it. |

The page never talks to the database or to the registration file. It talks to the server program,
and only the server program reads and writes. That is why the secretary's private notes cannot
reach a phone: the server program does not send them.

## 2. The data

Five tables in the database, and one file that is not ours.

**Settings**: one row for each setting.

| Column | Example |
|---|---|
| key | event date, event title, round one time, round two time |
| value | 23.12.2026, "יום פתוח", 18:00-18:25, 18:30-18:55 |

**Tracks**: the closed list of what we offer.

| Column | Notes |
|---|---|
| name | science, humanities, art, music |
| active | a track that is switched off is offered nowhere |

**Groups**: one row for one workshop in one round.

| Column | Notes |
|---|---|
| group id | G01, G02… It never changes and is never used again. |
| round | one or two |
| track | → **Tracks** |
| seats | how many children the room takes |
| teacher, room | only for showing |
| active | switched off instead of deleted, so that places pointing at it stay valid |

**Registrations**: whatever a family typed into the app. Rows are only added.

| Column | Notes |
|---|---|
| time | when it was sent |
| ID number | text, nine digits |
| kind | "registered late" or "chose tracks" |
| child's name, parent's name, phone, email | only for "registered late" |
| first track, second track | → **Tracks**. The second may be empty and may not repeat the first. |
| notes | for the secretary |

**Places**: who sits where. One or two rows for a child. Rows are only added.

| Column | Notes |
|---|---|
| time | when the place was given |
| ID number | text, nine digits |
| child's name | copied in, so that the printed board needs nothing else |
| round, track | |
| group id | → **Groups** |

**The registration file** (not ours, read only): the child's name, the ID number, the first and
second track, the date of the Open Day they registered for, several columns the app ignores, and
the office's private notes.

### Four decisions about the data

1. **A place points at a group by its id. It does not copy the teacher or the room.** If a room
   changes ten minutes before the evening, the secretary fixes one row in Groups and every place
   shows the new room.
2. **How full a group is is never stored. It is counted from Places each time.** A stored count
   and the real rows can disagree. The rows cannot disagree with themselves.
3. **Rows in Registrations and Places are only added, never changed.** Whatever happened that
   evening can be read back afterwards, in order.
4. **The registration file is never corrected.** A child who chose tracks at the entrance gets a
   row in Registrations of the kind "chose tracks". When the two disagree, Registrations wins.

## 3. Every screen, under the hood

The questions are the ones `04-screens.md` raised.

| Screen | The question | The answer |
|---|---|---|
| Start | Where is the name of the evening kept? | Settings. Next year the secretary changes two rows and nothing else. |
| Start | Does an ID number that starts with zero survive? | It is text in every table, and padded to nine digits before it is compared. |
| Start | What makes an ID number "not valid"? | Its last digit is worked out from the other eight. The page checks it, and the server program checks it again. No list of numbers is needed. |
| Start | How does the app know which path? | The server program looks in this order: Places (has a place: show it), then the registration file and Registrations (registered, without tracks: ask for tracks), and if the ID number is nowhere, the registration form. A child who registered ahead with tracks is already in Places by the time the doors open. |
| Choose tracks | Where does the child's name come from? | The registration file. A family that is not in it types the name themselves, in Quick registration. |
| Choose tracks | Where does the list come from? | Tracks, the active rows. |
| Choose tracks | What stops the same track twice? | The page refuses it, and the server program checks again. The page is never trusted. |
| Choose tracks | Where is the choice saved? | A new row in Registrations, kind "chose tracks". |
| Quick registration | Where do late registrations live? | Registrations, kind "registered late". |
| Quick registration | What if registering works and placing does not? | The registration is always written. Places are written for whatever fits: two, one or none. See section 4. |
| My workshops | Which facts belong to the place, and which to the group? | The place holds the round, the track and the group id. The teacher and the room are read from Groups, and the time from Settings. |
| My workshops | Where is it written that a child asked for a track they did not get? | In Registrations, or in the registration file. The app compares what was asked for with the rows in Places, each time, and shows "come to us" for the difference. Nothing extra is stored. |
| My workshops | How does the app know a group is full? | It counts the rows in Places that point at the group and compares with its seats. |
| Go to the secretary | Which failures end here? | Anything the server program did not expect: a file it cannot read, a setting that is missing. |
| Busy | Busy with what? | Another family is inside the one door. See section 4. |

## 4. What happens when a family presses the button

1. The page checks that what was typed is complete and that the ID number is a real one, and
   sends it.
2. The server program checks it again.
3. It waits for its turn at **the one door**: only one request is inside at a time. If the wait is
   longer than fifteen seconds it gives up, and the family sees "Busy".
4. Inside, it reads the places, the registrations and the groups **again**. Nothing read before the
   door is used.
5. If the child already has a place, it answers with that place. Pressing twice gives one place.
6. Otherwise it runs the placement rule on what it just read.
7. It writes the registration, always, and then the places that fit, all of them in one go.
8. It leaves the door, and answers.

A child who already has a place is shown it even if the door is busy for too long. Showing a
place that exists harms nobody, and nobody should be stuck at the entrance.

### The day before

The same placement rule runs once in a loop over every child who registered ahead with tracks.

1. A rehearsal that writes nothing. It lists the rows it cannot use: an ID number that fails the
   check, the same child twice, a track we do not offer, the same track twice.
2. Those rows are fixed by hand, with the secretary, and the rehearsal runs again until it is
   clean.
3. The real run writes all the places in one go.
4. Running it a second time by mistake changes nothing: a child who has a place is skipped.

## 5. The placement rule

The rule is the app's own logic, and it is the starred card on the story map. It is given the
tracks a child chose and how full every group is, and it answers with places. It reads and writes
nothing itself, which is what lets me test it on its own (`proofs/03-placement-rule/`).

- **One seat:** the fullest group of that track in that round that still has room. One group
  fills up before the next one opens. Between equals, the lowest group id.
- **Two tracks:** the first track in round one and the second in round two. If that does not fit,
  the other way round. If neither fits, whatever does: the first track on its own, and if it has
  no seat anywhere, the second. The answer holds two places, one, or none.
- **One track:** round one, and round two only when round one is full.

## 6. The risks, and their proofs

A risk is something I had never seen working, and that would stop the project if it did not.

| # | The risk | The proof | What it showed |
|---|---|---|---|
| 1 | The page must open with no sign-in and still read a school account's files. | `proofs/01-open-without-sign-in.md` | It can. Checked before anything else was drawn. |
| 2 | Two families at once, one seat left. | `proofs/02-two-at-once/` | Both get it, unless only one is let in at a time. Hence the one door. |
| 3 | The placement rule is wrong in some case I did not think of. | `proofs/03-placement-rule/` | No group overfills, and groups fill one at a time. Nobody is sent back any more: of 190 invented children, 141 get two places, 43 get one and a "come to us", 6 get none, and all 190 are registered. |
| 4 | The registration file is not what I assume. | `proofs/04-the-registration-file.md` | It is not. Five assumptions were wrong, and each changed something above. Bad rows are now fixed the day before, not dropped on the evening. |
| 5 | A parent gets one digit wrong and lands on another child. | `proofs/05-id-number/` | The check on the last digit catches every slip of one digit. The name on the screen covers the rest. |

## 7. What it is really built with

The page and the server program are one Google Apps Script project. The database is one Google
Sheets file with a tab for each table, and the printed board is a tab of formulas. The
registration file is another Sheets file. "The one door" is the platform's lock. None of this
changes anything above: the same parts could be an Android app, a server and a real database.
