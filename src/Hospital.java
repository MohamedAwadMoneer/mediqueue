/*
 * MediQueue - Data Structures Project
 * --------------------------------------------
 * PART 5 : Recent Calls (Stack) + Main Window      Owner: Person 5
 * File   : Hospital.java
 *
 * The one object that holds ALL the data of the program.
 * Every screen gets the same Hospital, so they all see the same lists.
 *
 *   patients     PatientList       (Part 1)  Linked List
 *   clinics      ClinicList        (Part 2)  Linked List, every clinic has 2 Queues (Part 3)
 *   recentCalls  RecentCallsStack  (Part 5)  Stack
 *   accounts     AccountList       (Part 1)  Linked List of the staff accounts
 */
import java.time.LocalDate;

public class Hospital {

    PatientList patients = new PatientList();
    ClinicList clinics = new ClinicList();
    RecentCallsStack recentCalls = new RecentCallsStack();
    AccountList accounts = new AccountList();

    // Patient login: file number + last 4 digits of the phone
    public Patient patientLogin(int fileNo, String password) {
        Patient p = patients.search(fileNo);
        if (p != null && p.checkPassword(password)) {
            return p;
        }
        return null;
    }

    // The clinic of a ticket: ticket 2005 belongs to clinic 2
    public Clinic clinicOfTicket(int ticketNo) {
        return clinics.search(Clinic.clinicIdOf(ticketNo));
    }

    // A patient leaves the queue by himself/herself
    public QueueNode leaveQueue(int ticketNo) {
        Clinic clinic = clinicOfTicket(ticketNo);
        if (clinic == null) {
            return null;
        }
        return clinic.remove(ticketNo);
    }

    // The doctor calls the next patient + the call is PUSHED on the recent-calls stack
    public QueueNode callNext(Clinic clinic) {
        QueueNode node = DoctorDesk.callNext(clinic);
        if (node != null) {
            recentCalls.push(node.ticketNo, node.patient.name, clinic.name, DoctorDesk.nowTime());
        }
        return node;
    }

    // A visit from before: saved in the patient's history AND in the clinic's visits
    void oldVisit(Patient p, Clinic c, int daysAgo, String time, String note) {
        Visit v = new Visit(LocalDate.now().minusDays(daysAgo).toString(), time, c.name, c.doctor, note,
                p.name, p.fileNo);
        p.history.addVisit(v);
        c.visits.addVisit(v.copy());
    }

    // The clinics, the staff accounts and sample patients, so the program is ready to try
    public void loadSampleData() {
        Clinic internal = clinics.addClinic("Internal Medicine", "Dr. Ahmed Samir", 12);
        Clinic pediatrics = clinics.addClinic("Pediatrics", "Dr. Mona Adel", 8);
        Clinic ortho = clinics.addClinic("Orthopedics", "Dr. Karim Fathy", 10);

        // staff accounts:  reception 100,  doctors 201 / 202 / 203  (password 1234)
        accounts.add(100, "1234", "Reception desk", "Reception", 0);
        accounts.add(201, "1234", internal.doctor, "Doctor", internal.id);
        accounts.add(202, "1234", pediatrics.doctor, "Doctor", pediatrics.id);
        accounts.add(203, "1234", ortho.doctor, "Doctor", ortho.id);

        Patient mahmoud  = patients.register("Mahmoud Ali", 35, "01023456789", false);
        Patient hoda     = patients.register("Hoda Hassan", 42, "01112345678", false);
        Patient abdallah = patients.register("Abdallah Mostafa", 71, "01223456789", false);
        Patient salma    = patients.register("Salma Nabil", 28, "01098765432", true);
        Patient youssef  = patients.register("Youssef Tarek", 6, "01145678901", false);
        Patient fatma    = patients.register("Fatma Saeed", 54, "01278901234", false);
        Patient omar     = patients.register("Omar Khaled", 4, "01034567890", false);
        Patient nagwa    = patients.register("Nagwa Ramadan", 67, "01156789012", false);

        // old visits, so the doctor opens a file that already has a history
        oldVisit(mahmoud, internal, 30, "09:30", "Blood pressure 150/95. Started amlodipine 5 mg once daily, review in 4 weeks.");
        oldVisit(mahmoud, internal, 120, "10:15", "Routine check. Weight down 3 kg, blood pressure 138/88. No change to the medication.");
        oldVisit(abdallah, ortho, 60, "11:10", "Right knee osteoarthritis. Physiotherapy twice a week for 2 weeks, paracetamol when needed.");
        oldVisit(hoda, internal, 45, "12:40", "Type 2 diabetes, HbA1c 7.8. Metformin 500 mg twice a day after meals, review in 3 months.");
        oldVisit(fatma, internal, 90, "08:50", "Dry cough for three weeks. Chest X-ray clear, antihistamine at night, review if it lasts.");

        // Internal Medicine: 3 normal patients came first, then 2 priority patients
        internal.join(mahmoud);
        internal.join(hoda);
        internal.join(fatma);
        internal.join(abdallah);   // elderly 71  -> priority queue
        internal.join(salma);      // pregnant    -> priority queue

        pediatrics.join(youssef);
        pediatrics.join(omar);

        ortho.join(nagwa);         // elderly 67  -> priority queue
    }
}
