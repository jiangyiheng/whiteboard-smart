import java.util.*;

public class Student{
    // basic personal information
    private final UUID UID; 
    private final String studentID; // 10-digit student ID number)
    
    // not final because student can change names
    private String firstName;   // e.g. Yau Shing
    private String middleName;  // e.g. Peter
    private String lastName;    // e.g. YIP
    private String chineseName; // e.g. "業有成"

    // school - administrative info 
    
    private boolean isActiveStudent; // because a student may be on LOA, return, graduate, go into grad school, or so on.
    
    private static final String[] ADMISSION_TYPES = { "UNDERGRADUATE", "GRADUATE" };
    private String admission;
    
    // private enum PROGRAMMES { HUMANITIES, SCIENCES, BUSINESS };
    private static final String[] PROGRAMME_TYPES = { "HUMANITIES", "SCIENCES", "BUSINESS" };
    private String programme;
    
    // school - tuition info
    private double credits; // not final, because this could change when admission type changes
    private double completedCredits;
    
    // e.g. 56850  ÷  15 = HK$ 3790.0 per credit
    public static final double GRADUATE_TUITION_PER_CREDIT = 3790.0;
    public static final double GRADUATE_CREDITS = 33.0;
    // e.g. 128820 ÷ 120 ≈ HK$ 1073.5 per credit
    public static final double UNDERGRAD_TUITION_PER_CREDIT = 1073.5;
    public static final double UNDERGRAD_CREDITS = 120.0;
    
    public static String[] getAdmissionTypes() {
        return ADMISSION_TYPES.clone();
    }

    public static String[] getProgrammeTypes() {
        return PROGRAMME_TYPES.clone();
    }

    public Student(String aLast, String aMiddle, String aFirst, 
            String aId, int aAdmission, int aProgramme){
        this.UID = UUID.randomUUID();
        this.isActiveStudent = true;
        this.firstName = aFirst;
        this.lastName = aLast;
        this.middleName = aMiddle;
        this.studentID = aId;
        this.admission = ADMISSION_TYPES[aAdmission];
        this.programme = PROGRAMME_TYPES[aProgramme];
        // deduced/implied
        this.credits = aAdmission == 0 ? UNDERGRAD_CREDITS : GRADUATE_CREDITS;
        this.completedCredits = 0;
    }

    /**
     * Full constructor used when restoring a student record from CSV persistence.
     */
    public Student(String aLast, String aMiddle, String aFirst,
            String aId, String aAdmission, String aProgramme,
            double aCredits, double aCompletedCredits, boolean aIsActive) {
        this.UID        = UUID.randomUUID();
        this.lastName    = aLast != null ? aLast.trim().toUpperCase() : "";
        this.middleName = aMiddle != null ? aMiddle.trim() : "";
        this.firstName  = aFirst != null ? aFirst.trim() : "";
        this.studentID  = aId != null ? aId.trim() : "";
        this.admission  = aAdmission != null ? aAdmission.trim().toUpperCase() : ADMISSION_TYPES[0];
        this.programme  = aProgramme != null ? aProgramme.trim().toUpperCase() : PROGRAMME_TYPES[0];
        this.credits    = aCredits >= 0 ? aCredits : 0;
        this.completedCredits   = aCompletedCredits >= 0 ? aCompletedCredits : 0;
        this.isActiveStudent    = aIsActive;
    }
    
    public String getFirstName() {
        return this.firstName;
    }

    public String getMiddleName() {
        return this.middleName;
    }

    public String getLastName() {
        return this.lastName;
    }

    public String getFullName() {
        String last = (this.lastName != null && !this.lastName.isEmpty()) ? (this.lastName + ", ") : "";
        String middle = (this.middleName != null && !this.middleName.isEmpty()) ? (" " + this.middleName) : "";
        return last + this.firstName + middle;
    }
    
    public String getStudentID() {
        return this.studentID;
    }

    public String getAdmission() {
        return this.admission;
    }

    public String getProgramme() {
        return this.programme;
    }

    public boolean setName(String aType, String aValue) {
        if (aType != null && !aType.trim().isEmpty() && aValue != null) {
            String trimmed = aValue.trim();
            switch (aType.toUpperCase()) {
                case "F" -> {
                    if (trimmed.isEmpty()) return false;
                    this.firstName = trimmed;
                    return true;
                }
                case "M" -> {
                    this.middleName = trimmed;
                    return true;
                }
                case "L" -> {
                    this.lastName = trimmed.toUpperCase();
                    return true;
                }
                default -> { return false; }
            }
        }
        return false;
    }
    
    public String getEnrollmentInfo() { // return both Admission and Programme
        return this.admission + " - " + this.programme;
    }
    
    public boolean setEnrollmentInfo(String aType, String[] aValues) {
        if (aType != null && !aType.isEmpty() && aValues != null && aValues.length > 0) {
            switch (aType.toUpperCase()) {
                case "A" -> { return this.updateAdmission(aValues); }
                case "P" -> { return this.updateProgramme(aValues); }
                default ->  { return false; }
            }
        }
        return false;
    }

    public boolean setAdmission(int aAdmission) {
        if (aAdmission >= 0 && aAdmission < ADMISSION_TYPES.length) {
            this.admission = ADMISSION_TYPES[aAdmission];
            this.setCredits();
            return true;
        }
        return false;
    }

    public boolean setProgramme(int aProgramme) {
        if (aProgramme >= 0 && aProgramme < PROGRAMME_TYPES.length) {
            this.programme = PROGRAMME_TYPES[aProgramme];
            return true;
        }
        return false;
    }
    
    public boolean getActiveStatus() {
        return isActiveStudent;
    }

    public boolean setActiveStatus(boolean aStatus) {
        this.isActiveStudent = aStatus;
        return true;
    }
        
    public double getCredits() {
        return this.credits;
    }
    
    public boolean setCredits() { 
        if (null == this.admission) {
            return false;
        } else switch (this.admission) {
            case "UNDERGRADUATE" -> {
                this.credits = UNDERGRAD_CREDITS;
                return true;
            }
            case "GRADUATE" -> {
                this.credits = GRADUATE_CREDITS;
                return true;
            }
            default -> {
                return false;
            }
        }
    }

    public double getCompletedCredits() {
        return this.completedCredits;
    }
    
    public boolean setCompletedCredits(double aCredits) {
        if (aCredits >= 0 && aCredits <= this.credits) {
            this.completedCredits = aCredits;
            return true;
        }
        return false;
    }

    public double getTuitionRate() {
        if ("GRADUATE".equals(this.admission)) {
            return GRADUATE_TUITION_PER_CREDIT;
        }
        return UNDERGRAD_TUITION_PER_CREDIT;
    }

    public double calculateTuition() {
        double payableCredits = Math.max(0, this.credits - this.completedCredits); // mitigate negative number
        return payableCredits * this.getTuitionRate();
    }
    
    public boolean updateAdmission(String[] aValues) {
        if (aValues == null || aValues.length == 0) {
            return false;
        }
        String val = aValues[0].trim().toUpperCase();
        for (int i = 0; i < ADMISSION_TYPES.length; i++) {
            if (ADMISSION_TYPES[i].equals(val) || String.valueOf(i).equals(val)) {
                this.setAdmission(i);
                if (aValues.length > 1) {
                    return this.updateProgramme(new String[]{aValues[1]});
                }
                return true;
            }
        }
        return false;
    }
    
    public boolean updateProgramme(String[] aValues) {
        if (aValues == null || aValues.length == 0) {
            return false;
        }
        String val = aValues[0].trim().toUpperCase();
        for (int i = 0; i < PROGRAMME_TYPES.length; i++) {
            if (PROGRAMME_TYPES[i].equals(val) || String.valueOf(i).equals(val)) {
                return this.setProgramme(i);
            }
        }
        return false;
    }
    
    @Override
    public String toString(){
        return String.format("%s | %s | %s | %.1f credits | HK$ %,.2f",
                this.studentID, this.getFullName(), this.getEnrollmentInfo(),
                this.credits, this.calculateTuition());
    }

}