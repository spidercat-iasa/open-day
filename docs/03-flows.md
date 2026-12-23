# My project as flows

**Project (working name):** Open Day

## 0. From my story map

A girl and her father walk in at ten to six. He scans the QR code on the door and the app opens.
He types her ID number and the app greets her by name. They registered a month ago but did not
choose tracks, so the app asks for them: she picks science and art. The app gives her a place in each round and shows two
workshops: science in the chemistry lab at six, art in the sculpture room at half past. They walk
to the lab.

## 1. The places

**Place:** Start

- Sees: the name of the evening, and a box for an ID number.
- Does: continue → stays here, with a line saying so, if what was typed is not a real ID number.
- Does: continue → leads to **My workshops**, if the child already has a place. That is most
  children: everyone who registered ahead with tracks was given a place the day before.
- Does: continue → leads to **Choose tracks**, if the child registered ahead without tracks.
- Does: continue → leads to **Quick registration**, if the app does not know this ID number.

**Place:** Choose tracks

- Sees: the child's name, a list for the first track, and a list for a second one.
- Does: "not you?" → leads to **Start**.
- Does: finish → leads to **My workshops**.
- Does: finish → leads to **No room**, if one of these tracks has no free seat in either round.

**Place:** Quick registration

- Sees: boxes for the child's name, the parent's name, phone and email, the two tracks, and notes.
- Does: register → leads to **My workshops**.
- Does: register → leads to **No room**, if one of these tracks has no free seat in either round.
- Does: change the ID number → leads to **Start**.

**Place:** My workshops

- Sees: the child's name, and two cards, one for each round. On each: the round and its time, the topic, the teacher
  and the room.
- Does: check another ID number → leads to **Start**.

**Place:** No room

- Sees: which track is full.
- Does: choose again → leads to **Choose tracks**.

**Place:** Go to the secretary

- Sees: a line asking the family to go to the secretary's desk. The app comes here when
  something went wrong that it cannot fix.
- Does: back to the start → leads to **Start**.

**Place:** Busy

- Sees: a line saying the app is busy.
- Does: try again → leads to **Start**.

## 2. The walkthrough, on the places

| The sentence | The place | The action |
|---|---|---|
| He scans the QR code on the door and the app opens. | Start | (arrives) |
| He types her ID number. | Start | continue |
| The app greets her by name. | Choose tracks | (sees) |
| The app asks for tracks: she picks science and art. | Choose tracks | finish |
| The app gives her a place in each round and shows two workshops. | My workshops | (sees) |
| They walk to the lab. | — | the app is done |

## 3. The first time

For a family, every time is the first time: they use the app once. A family that never registered
goes through **Quick registration**, which the walkthrough does not visit.

The real first time is the secretary's, days before the evening. She fills in the list of tracks
and the list of groups: which workshop in which round, with which teacher, in which room, and how
many seats. There is no place in the app for that. She does it in the database itself, and stops
touching it when the evening begins.

There is a third first time, and it is mine. The day before the evening I run the placement once
for every child who registered ahead with tracks. First as a rehearsal that writes nothing and
lists the rows it cannot place, so that those rows can be fixed. Then for real.

## 4. My risks, first list

| The risk | The smallest proof that it can be done |
|---|---|
| The page must open for anyone, with no sign-in, and still read files that belong to a school account. | A three-line page that reads one cell from one of the secretary's files, opened in a private browser window. |
| Two families press the button at the same moment and one seat is left. | A small program with two threads taking a seat from the same group, a thousand times, and a count at the end. |
| A parent gets one digit of the ID number wrong and lands on another child. | A small program that checks an ID number's last digit, tried on every way to get one digit wrong. |
| The file from the registration system is dirty: ID numbers that lost a leading zero, tracks we do not offer, the same track twice. | Read the real file with a small program and count the rows that do not fit. |
