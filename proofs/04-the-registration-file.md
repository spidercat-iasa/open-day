# Proof 4: how dirty is the file from the registration system?

**The question.** The app trusts this file to say who registered and for which tracks. I did not
write it and I cannot change how it is made. What is in it that I am not expecting?

**What I did.** I read the real file, row by row, against what I assumed about it.

**What I found.** No counts here, because the rows are real people.

| I assumed | The file has |
|---|---|
| An ID number is nine digits. | Some have eight: a leading zero was lost when the number was kept as a number. |
| Every row is about this Open Day. | Rows for an earlier Open Day are in the same file. |
| Every row has two tracks we offer. | Rows with no track, with one, with the same track twice, and with tracks we do not offer. |
| The columns line up. | At least one row is shifted: a track's name was split in two, and everything after it moved one column to the right. |
| Everything in it may be shown. | One column holds the office's private notes about candidates. |

**What it changed.**

- ID numbers are kept as text everywhere, and padded with zeros to nine digits before they are
  compared.
- The app reads the file by the names of the columns, not by their position.
- Only rows of the date written in Settings count. A child registered for the earlier date is, for
  tonight, not registered.
- A track that we do not offer, or a second track that repeats the first, is not dropped quietly
  any more. The rehearsal the day before lists these rows and they are fixed by hand. (At first I
  dropped them on the evening itself. A child would then have been placed by half of what they
  asked for, and nobody would have known.)
- The private notes are cut out by the server program. They are never sent to a phone.
