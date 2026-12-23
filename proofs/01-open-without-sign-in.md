# Proof 1: can the page open without a sign-in?

**The question.** The secretary's files belong to a school account. School accounts are often set
so that nothing is visible from outside. If a family has to sign in with a school account to see
the page, the project is over: they do not have one.

**What I ran.** The smallest page I could write: it reads one cell from one of her files and shows
it.

```javascript
function doGet() {
  var sheet = SpreadsheetApp.openById(FILE_ID).getSheets()[0];
  return ContentService.createTextOutput(sheet.getRange("A1").getValue());
}
```

I published it from the secretary's account with two settings: it runs as her, and anyone may open
it. Then I opened the link in a private browser window, where nobody is signed in.

**The result.** The cell's text appeared. A family can open the page with no account, and the page
can read a file the family itself cannot open.

**What it changed.** Nothing, and that was the point: I could stop worrying and go on. I ran this
before drawing a single screen. Then I took the page down.
