# Open Day

An example project, told from its first page to its architecture.

## What the app is

Every winter our school holds an Open Day for sixth-graders who think about joining us. Each
candidate tries two short workshops. This app tells a family, on their own phone, which workshops
the child is in, in which rooms and when, and it registers on the spot a child who was not
registered.

I built it for the school secretary, who runs the evening.

## Why it is here

It is small, it was really built and really used, and it went through every stage a project goes
through before any code is written. The stages are the files in `docs`, in the order I wrote them:

1. `docs/01-one-pager.md`: who it is for, their problem, what they get, what it will not do.
2. `docs/02-story-map.md`: what the first working version holds.
3. `docs/03-flows.md`: the places in the app and how you get from one to the next.
4. `docs/04-screens.md`: what is on each screen.
5. `docs/05-architecture.md`: what is under the hood, and the risks.

## How to read it

Read the files in order. Then read the history: the list of commits shows the documents growing
one stage at a time, and the pull requests show every time I changed my mind, or the secretary
changed hers. A change in a late stage always starts by fixing the earlier pages.

## What is real and what is not

- The app is real. It runs on Google Apps Script with Google Sheets as its database. The documents
  here do not depend on that: they name the parts by what they do.
- I worked the design out in a long conversation with an AI model. The decisions were mine and the
  secretary's.
- Every name, ID number, teacher and room in this repository is invented.
- A few details of the real app are left out to keep the example readable.
