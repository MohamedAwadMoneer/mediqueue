# What changed, and why

The interface was rebuilt around the existing code. Every class, method and data structure that runs the program is the same one as before; what changed is how the screens are drawn and laid out.

## Where things sit

**A top bar instead of a side column.** The navigation, the product name and the session controls all live in one 82 px bar across the top:

- the brand sits at the start edge (left in English, right in Arabic);
- the screens the logged-in role can open are tabs in the middle of the bar, each with its icon, and the one on show is a solid teal block with white text;
- the far end holds the user chip (initials, name, role), the dark/light switch, the language switch and Log out, so they are reachable on every screen without moving the mouse far.

The reason is the content. A side column costs 248 px of width on every screen, and on the widest screens the tables and the queue were squeezed into what was left. With the navigation on top the content gets the full window width, and the bar doubles as the place where the user always knows who they are and which screen they are on.

**The ticket panel and the hall's calls moved to the top of the content.** On "Take a ticket", the new-ticket form, the printed ticket and "Where is my turn?" now sit side by side in a band across the top, and the clinic queue runs the full width underneath, so the queue reads across the screen instead of down a narrow strip. On the waiting hall, "Recently called" is a horizontal band at the top and the clinics run full width below it.

**A bolder page header.** Each screen opens with a 29 px title, a one-line description and a thick accent bar. It is the largest text in the window on purpose: it tells a receptionist at a glance which screen is open.

## Colour

Every colour comes from `Theme.java` as a named constant, so the palette can be changed in one file:

| Token | Value | Used for |
|---|---|---|
| `PRIMARY` | `#0E7490` | primary buttons, the active tab, focus rings, accent bars |
| `PRIMARY_DARK` | `#155E75` | hover and pressed on primary |
| `PRIMARY_SOFT` | `#E0F2F5` | "next" pills, info panels, the avatar |
| `INK` | `#0F172A` | headings, ticket numbers, the top bar in light mode |
| `TEXT` | `#334155` | body text |
| `MUTED` | `#64748B` | descriptions, placeholders, table headers |
| `BORDER` | `#E2E8F0` | card borders, table rules, field outlines |
| `SURFACE` | `#FFFFFF` | cards |
| `PAGE` | `#F6F7F9` | page background |
| `NOW` / `NOW_SOFT` | `#F59E0B` / `#FFF7E6` | "now serving" only |
| `SUCCESS` | `#16A34A` | ticket ready, saved visit |
| `WARNING` | `#D97706` | priority pills, "didn't come" |
| `DANGER` | `#DC2626` | destructive actions |
| `INFO` | `#2563EB` | the "pregnant / disabled" pill |

The old screen used one saturated blue for everything clickable and a second blue for everything selected, so buttons, pills and headers all competed. Now one colour means "this is the main action", amber means "this is being served right now" and nothing else uses it, and green / amber / red mean state. Everything that is not a state is neutral grey, which is why the tables read calmly.

The top bar is the one deliberately dark surface in light mode (`#0F172A`, `#060C15` in dark mode). It gives the window a clear edge, separates "where am I" from "what am I working on", and lets the teal active tab read as the strongest thing on the screen.

## Type and spacing

- One font family for the whole application, resolved once at start-up (`Theme.family()`): Noto Sans, Segoe UI, Inter, DejaVu Sans. Arabic uses its own chain, because it has to cover Latin names, digits, `#`, `~`, `+` and parentheses in the same label as the Arabic text. Noto Sans Arabic was tried and dropped: it has no Latin glyphs, so mixed labels showed boxes.
- A type scale instead of ad-hoc sizes: 29 (page title), 19-20 (brand, section titles), 17 (card titles), 14 (body), 12-13 (secondary), 11-12 (labels, table headers, pills). Bold for titles and numbers, plain for body, no italics anywhere.
- Spacing comes from a small set of numbers (8, 10, 12, 16, 18, 20) applied as borders and gaps, so cards line up with each other instead of each screen inventing its own padding.

## Components

- **Cards.** Card colour, 1 px border, 18 px radius, 20 px inner padding, no drop shadow. The old panels were grey rectangles with beveled edges; a border-only card keeps the page quiet when five of them are on screen.
- **Buttons.** Solid primary (one per screen), outlined secondary, and quiet chips in the top bar. Hover and pressed states are drawn in `Theme`, and focus is a 2 px primary ring instead of the default dotted rectangle.
- **Fields.** 44-46 px tall, 8 px radius, grey outline that turns primary on focus, placeholder text in the muted colour so an empty form still explains itself.
- **Segmented control.** The login role picker is one segmented control (Patient / Reception / Doctor) instead of three radio buttons.
- **Pills.** Category and status ("Elderly 65+", "Pregnant / Disabled", "Priority", "Normal", "Next") are small rounded pills on a tint of their own colour, so a column of them scans as colour, not as text.
- **Tables.** No vertical grid lines, a light header band with muted labels, 44 px rows, alternating rows and a 1 px separator. The doctor's visit history fits its card without a sideways scrollbar.
- **Ticket.** Drawn as a ticket: a teal band with "YOUR TICKET" and the clinic, the number in 40 px, the patient's name, a dashed perforation, then position and expected wait in two columns.

## Arabic

`Lang` still holds the two-language table and the whole window flips with `applyComponentOrientation`. What is new: the brand moves to the right of the top bar, the tabs read right to left, the settings cluster moves to the left, page headers and form labels right-align, and tables mirror so the first column (file number) is on the right. The Arabic font chain covers digits and symbols, and a left-to-right mark keeps the `#` in front of a ticket number (`#1007`, not `1007#`).

## Making it look made, not generated

A second pass went over the things that separate a mockup from a shipped screen.

**One photograph, used once.** The login screen has a photo panel: a receptionist and two patients, cropped to the top of the frame, tinted to the brand teal so it reads as part of the design rather than a stock image dropped in. It is a free-licence file from Pexels (photo 7108329), downloaded into `src/resources/reception.jpg` and drawn from there; nothing is hotlinked. `LoginPanel.readPhoto()` looks for it on disk and then on the classpath, and if it is not found the panel falls back to the teal gradient with the same lockup and headline, so the screen never breaks or shows a broken image.

**The mark.** The logo is one shape used everywhere: a filled rounded square in the brand teal (`#0E7490`), corners at 26% of the side, with a white heartbeat inside it - flat lead-in, one sharp upstroke, a deeper downstroke, back to flat, at a stroke weight of 8.5% of the side with round joins. On the login photo panel it is reversed (white square, teal pulse) because a teal square on a teal photo disappears. The small sizes are not the big one scaled down: at 16 px the line is one spike with no lead-out flat and a stroke of 15% of the side, at 24 px the same spike a little lighter, and only from 32 px up does the full six-point line appear. Scaled down, the full line turns the icon into a white blob at 16 px; drawn separately, each size still reads as a heartbeat. `screenshots/after/18_mark.png` shows every size at 1:1, on the top bar colour, and the 16 / 24 / 32 px versions blown up.

**Icons are drawn, not typed.** `Icons.java` paints each one on a 20 x 20 grid with `Graphics2D`: person, lock, stethoscope, ticket, monitor, sun, moon, globe, search, logout, check, the plus in the logo. They inherit the colour of whatever they sit in, so the same icon works on the dark top bar, on a white button and inside a field. No emoji, no text glyphs, nothing that depends on a font being installed.

**The states that make a screen feel alive.** Focus rings on every field (a 2 px primary outline, not the dotted rectangle Swing draws by default), disabled buttons that go flat grey instead of looking clickable, hover on every button, tab, row and link, and an empty state for every table: "No patients yet. Register the first one in the form.", "Nobody is waiting in this clinic yet.", "No visits recorded for this clinic yet.", "You have no tickets right now." Each one is drawn centred in the empty table, in both languages.

**Discipline.** One 8 px spacing grid, one type scale, one corner radius per kind of object (18 px cards, 12 px fields and buttons, 999 px pills), and one table row height (44 px) on every screen, so a table on one screen looks like a table on another.

**Details.** The window has a real title and a drawn app icon: the same mark as the top bar, a heartbeat in a filled teal rounded square, painted from scratch at 16, 24, 32, 48, 64, 128 and 256 px so it stays sharp in the dock and in the task switcher. The sample data is believable: Egyptian mobile numbers, patients aged 4 to 80, and visit notes that read like a doctor wrote them ("Blood pressure 150/95. Started amlodipine 5 mg once daily, review in 4 weeks."). The copy uses one voice throughout: short, plain, no exclamation marks, no lorem ipsum, no "TODO".

**Speed.** No animation beyond a hover colour change, no modal dialogs, no timers doing work on the event thread. The only timer is the hall clock.

## What Swing makes hard

- **No real shadows.** A soft drop shadow would need a custom blur on every repaint; cards use a border instead.
- **No web-style animation.** Hover states change colour instantly; there are no transitions.
- **Fonts are whatever the machine has.** The application asks for Noto Sans / Segoe UI / Inter, then DejaVu Sans; on a Linux machine without those it falls back to the system default and Arabic shaping then depends on that font.
- **Right-to-left is per-component.** Swing flips component order automatically but not the alignment of a table cell or the direction of a mixed string, so those two are handled in code.
- **Layout managers keep their own rules.** A `GridBagLayout` row that runs out of width will shrink a weightless cell to nothing, so the ticket band sets explicit minimum sizes.
