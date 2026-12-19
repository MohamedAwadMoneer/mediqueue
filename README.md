# MediQueue

A clinic queue manager for outpatient clinics: a Java Swing desktop app with three roles (patient, reception, doctor), two queues per clinic, visit history and a waiting-hall screen. English and Arabic, light and dark.

![Take a ticket screen](screenshots/after/2_queue.png)

## What it is

- **A ticket with a real position.** Every patient gets a ticket number, a place in the queue, an expected wait, and a "Where is my turn?" lookup for the waiting room.
- **Two queues per clinic.** A priority queue (65+, pregnant, people with disabilities) and a normal queue. The doctor calls from the priority queue first.
- **A missed turn is not a lost turn.** The first no-show puts the ticket back three places. The second one drops it.
- **Visit history.** Each patient keeps a list of visits. The doctor sees the last visit the moment the patient is called.
- **Waiting hall screen.** Big "now serving" numbers per clinic, the next tickets, and the calls that just went out.
- **Arabic and English, light and dark.** Arabic runs right to left and the whole window flips with it.

## Stack

- Java 8 or newer, Java Swing (no build tool, no dependencies, no internet access at run time)
- Hand-written data structures only: array, linked list, stack, queue (`PatientList`, `AccountList`, `ClinicList`, `PatientQueue`, `QueueNode`, `VisitHistory`, `RecentCallsStack`)
- All state is in memory; the demo data is seeded on start in `Hospital.java`

## Run it locally

You need a JDK (Java 8 or newer). Check with `java -version`.

1. Clone the repo and enter the folder:

   ```bash
   git clone https://github.com/MohamedAwadMoneer/mediqueue.git
   cd mediqueue
   ```

2. Compile the sources into an `out` folder:

   ```bash
   javac -encoding UTF-8 -d out src/*.java
   ```

3. Start the app from the project folder:

   ```bash
   java -cp out MainWindow
   ```

   Run it from the project folder so it finds `src/resources/reception.jpg` for the login panel. If the image is missing the panel falls back to a plain teal gradient; nothing breaks.

The window opens at 1240 x 780 and resizes.

## Demo logins

| Role | ID | Password |
|---|---|---|
| Reception | 100 | 1234 |
| Doctor, Internal Medicine | 201 | 1234 |
| Doctor, Pediatrics | 202 | 1234 |
| Doctor, Orthopedics | 203 | 1234 |
| Patient (Mahmoud Ali) | 1 | 6789 |

A patient's password is the last four digits of the phone number on file. Reception sees it after registering someone, and the login screen prints the demo one at the bottom.

## Screenshots

`screenshots/after` is the current interface, `screenshots/before` the original one. Both sets come from the running app at the same window size, so each pair shows the same state of the same screen.

## Layout

| Area | Files |
|---|---|
| Data structures | `PatientList`, `AccountList`, `ClinicList`, `PatientQueue`, `QueueNode`, `VisitHistory`, `RecentCallsStack` |
| Model | `Patient`, `Account`, `Clinic`, `Visit`, `CallRecord`, `Hospital`, `DoctorDesk` |
| Look | `Theme`, `Lang`, `Icons`, `Refreshable` |
| Screens | `LoginPanel`, `ReceptionPanel`, `QueuePanel`, `DoctorPanel`, `PatientPanel`, `HallScreenPanel`, `MainWindow` |

`CHANGES.md` explains the interface redesign and the colour tokens in `Theme.java`.

## Image credit

The reception photo on the login screen is from Pexels (photo 7108329), free to use without attribution. It is downloaded into `src/resources/` and tinted to the brand teal at draw time, so the app never loads anything from the internet.
