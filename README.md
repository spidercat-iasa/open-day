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

Beside them:

- `proofs/`: one small proof for each risk. Three are Java programs you can run.
- `docs/decisions.md`: every decision that changed, with what it was and why it changed.
- `docs/checks.md`: the six checks, run on the finished pages.

## How to read it

Read the files in order. Then read the history: the list of commits shows the documents growing
one stage at a time, and the five pull requests show every time I changed my mind, or the
secretary changed hers. A change in a late stage always starts by fixing the earlier pages. The
last pull request goes all the way back to the one-pager.

The pages you read now are the last version. To see a page as it was first written, open its
history.

## What is real and what is not

- The app is real. It runs on Google Apps Script with Google Sheets as its database. The documents
  here do not depend on that: they name the parts by what they do.
- I worked the design out in a long conversation with an AI model. The decisions were mine and the
  secretary's.
- Every name, ID number, teacher and room in this repository is invented.
- The proofs are of two kinds. Proofs 1 and 4 are what was done in the real project. Proofs 2, 3
  and 5 are small Java programs written for this example: they ask the same questions the real
  project had to answer, in a form you can run.
- A few details of the real app are left out to keep the example readable.
