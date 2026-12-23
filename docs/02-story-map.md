# My project as a story map

**Project (working name):** Open Day

## 0. From my one-pager

- The person it is for: a family that walks into our Open Day, ten minutes before the first
  workshop. (The secretary asked for the app; the family is who uses it.)
- The one line: For a family arriving at our Open Day, who today queue at the secretary's desk to
  learn where to go, this app shows the child's workshops from an ID number and registers them on
  the spot if needed, unlike the three files that only the secretary can open.

## 1. The map

|  | Step 1 | Step 2 | Step 3 | Step 4 | Step 5 |
|---|---|---|---|---|---|
| **What the person is doing** | Walking in | Saying who the child is | Filling in what is missing | Getting a place | Going to the workshops |
| **MVP** | open the app from the QR code at the entrance | type the child's ID number | choose tracks, if none were chosen | ★ get a place in each round | see my two workshops: topic, teacher, room, time |
| **MVP** |  | see the child's name, to be sure it is the right child | register on the spot, if not registered | be told to come to the secretary about a track that is full |  |
| **— the line —** | — | — | — | — | — |
| **Later** | get the link by message the day before | scan the ID card with the camera | change the tracks I chose | join a waiting list when a track is full | see a map of the school |
| **Later** |  |  |  | ask to be with a friend | be ticked off at the door |
| **Later** |  |  |  |  | get a reminder before round two |

**How a place works.** There are two rounds, and every workshop runs in both. A child gets a seat
in one workshop in round one and a seat in another workshop in round two. The two seats are chosen
separately: the children of a workshop do not move on together.

## 2. The MVP as user stories

- As a parent, I open the app from the QR code at the entrance, so I do not stand in the queue at
  the secretary's desk.
- As a parent, I type my child's ID number, so the app finds what we already registered.
- As a parent, I see my child's name before I go on, so a slip of one digit does not put us in
  another child's place.
- As a parent who registered without choosing tracks, I choose them now, so my child still gets
  the workshops they want.
- As a parent who never registered, I register on the spot, so my child can take part tonight.
- As a parent, my child gets a place in a workshop of each track we chose, one in each round, so
  there is a seat waiting in both.
- As a parent whose child chose a track that is full, I still get the place that fits, and I am
  told to come to the secretary about the other, so we do not leave with nothing.
- As the secretary, I want every family that came to be written down, even when I could not
  seat the child, so that I can call them tomorrow.
- As the secretary, I want one group to fill up before the next one opens, so that no teacher
  stands in front of four children while the room next door is full.
- As a parent, I see each workshop's topic, teacher, room and time, so we walk straight there.

## 3. The MVP walkthrough

A girl and her father walk in at ten to six. He scans the QR code on the door and the app opens.
He types her ID number and the app greets her by name. They registered a month ago but did not
choose tracks, so the app asks for them: she picks science and art. The app gives her a place in each round and shows two
workshops: science in the chemistry lab at six, art in the sculpture room at half past. They walk
to the lab.

## 4. The riskiest card

- The card: **get a place in each round**.
- Why: it is the only card where the app decides something, and it decides for many people in the
  same few minutes. If two parents press the button together and one seat is left, both may get
  it.
- What I will try: a small program with two threads that take a seat from the same group at the
  same moment, a thousand times. Does the group ever end up over its limit?
