# My project as screens

**Project (working name):** Open Day

Every place in `03-flows.md` becomes one screen. The drawings are rough on purpose: grey boxes, no
colours, invented people. The numbers on a drawing are the rows of the table next to it.

For every element I wrote the question it raises. I do not answer them here. They are what the
architecture has to answer.

## Start

<img src="screens/start.svg" width="230" alt="Start">

| # | What is there | Sees, types or taps | The question it raises |
|---|---|---|---|
| 1 | "יום פתוח", the name of the evening | sees | Where is the name kept, so next year's evening does not need a new app? |
| 2 | a box for the ID number | types | An ID number can start with zero. Does it survive being stored as a number? |
| 3 | "מספר תעודת הזהות אינו תקין", the ID number is not valid. Shown only after a bad number. | sees | What makes an ID number "not valid", when the app has no list of everyone's numbers? |
| 4 | "המשך", continue | taps | How does the app know which of the three paths this ID number takes? |

## Choose tracks

<img src="screens/choose-tracks.svg" width="230" alt="Choose tracks">

| # | What is there | Sees, types or taps | The question it raises |
|---|---|---|---|
| 1 | "בחירת מסלולים", the title | sees | |
| 2 | "שלום, נועה כהן", hello and the child's name | sees | Where does the name come from? The family did not type it. |
| 3 | "לא את/ה?", not you? | taps | |
| 4 | first track, a list, required | taps | Where does the list of tracks come from? |
| 5 | second track, a list, optional | taps | What stops the same track being chosen twice? |
| 6 | notes | types | Who reads the notes, and where? |
| 7 | "סיום וצפייה בקבוצות", finish and see my workshops | taps | Where is the choice saved? The file from the registration system must not change. |

## Quick registration

<img src="screens/quick-registration.svg" width="230" alt="Quick registration">

| # | What is there | Sees, types or taps | The question it raises |
|---|---|---|---|
| 1 | "הרשמה מהירה", the title | sees | |
| 2–5 | the child's name, the parent's name, phone and email | types | Where do late registrations live? Not in the file from the registration system. |
| 6–7 | first and second track | taps | The same list as in Choose tracks? |
| 8 | notes | types | |
| 9 | "רישום וצפייה בקבוצות", register and see my workshops | taps | Registering and getting a place are two things. What if the first works and the second does not? |
| 10 | "שינוי מספר תעודת זהות", change the ID number | taps | |

## My workshops

<img src="screens/my-workshops.svg" width="230" alt="My workshops">

| # | What is there | Sees, types or taps | The question it raises |
|---|---|---|---|
| 1 | "הקבוצות שלך", your groups | sees | |
| 2 | the child's name | sees | |
| 3 | round one: its time, the topic, the teacher, the room | sees | Four facts. Which of them belong to the child's place, and which to the group? |
| 4 | round two, the same | sees | If a teacher or a room changes at the last moment, how many places must be fixed? |
| 5 | "בדיקת תעודת זהות נוספת", check another ID number | taps | |

## No room

<img src="screens/no-room.svg" width="230" alt="No room">

| # | What is there | Sees, types or taps | The question it raises |
|---|---|---|---|
| 1 | "אין מקום", no room | sees | |
| 2 | which track is full | sees | How does the app know a group is full? Is the count stored, or counted? |
| 3 | "בחירה מחדש", choose again | taps | Was anything saved before the family was sent back? |

## Go to the secretary

<img src="screens/go-to-the-secretary.svg" width="230" alt="Go to the secretary">

| # | What is there | Sees, types or taps | The question it raises |
|---|---|---|---|
| 1 | "נא לגשת למזכירות", please go to the secretary's desk | sees | |
| 2 | one line saying something went wrong | sees | Which failures end here? |
| 3 | "חזרה להתחלה", back to the start | taps | |

## Busy

<img src="screens/busy.svg" width="230" alt="Busy">

| # | What is there | Sees, types or taps | The question it raises |
|---|---|---|---|
| 1 | "המערכת עמוסה כרגע", the system is busy | sees | |
| 2 | one line asking to try again in a moment | sees | Busy with what? How long does one family make the others wait? |
| 3 | "נסו שוב", try again | taps | |

## Walking the MVP through the screens

Start (types the ID number, continue) → Choose tracks (sees her name; science, art, finish) → My workshops (two
cards). Every sentence of the walkthrough in `02-story-map.md` has a screen, and no screen is
visited that the walkthrough does not need.
