import java.util.*;

public class Student{
    // basic personal information
    private final UUID UID; // for system internal use only, e.g. used as PK in database.
    private final String studentID; // 10-digit student ID number (9 digit number, last digit checksum)
    
    // not final because student can change names
    private String firstName;   // e.g. Yau Shing
    private String middleName;  // e.g. Peter
    private String lastName;    // e.g. YIP
    private String chineseName; // e.g. "業有成"
    // private List ChineseCommercialCode; // e.g. ["2814","2589","2052"], or empty for non-Chinese student.

    //private String gender; // "M", "F", "X"
    //private Date dateOfBirth; // use LocalDate? what's the difference?

    // school - administrative info 
    
    private boolean isActiveStudent; // because a student may be on LOA, return, graduate, go into grad school, or so on.
    
    private static final String[] ADDMISSION_TYPES = { "UNDERGRADUATE", "GRADUATE" };
    private String admission;
    
    // private enum PROGRAMMES { HUMANITIES, SCIENCES, BUSINESS };
    private static final String[] PROGRAMME_TYPES = { "HUMANITIES", "SCIENCES", "BUSINESS" };
    private String programme;
    
    // school - tuition info
    private double credits; // not final, because this could change when admission type changes
    private double completed_credits;
    
    // e.g. 56850  ÷  15 = HK$ 3790.0 per credit
    public static final double GRADUATE_TUITION_PER_CREDIT = 3790.0;
    public static final double GRADUATE_CREDITS = 33.0;
    // e.g. 128820 ÷ 120 ≈ HK$ 1073.5 per credit
    public static final double UNDERGRAD_TUITION_PER_CREDIT = 1073.5;
    public static final double UNDERGRAD_CREDITS = 120.0;
    
//    // sample constructor with bare-minimum personal information
//    public Student(String aLast, String aMiddle, String aFirst) {
//        this.UID = UUID.randomUUID();
//        this.firstName = aFirst;
//        this.lastName = aLast;
//        this.middleName = aMiddle;
//    }
    
    public Student(String aLast, String aMiddle, String aFirst, 
            String aId, int aAdmission, int aProgramme){
        this.UID = UUID.randomUUID();
        this.isActiveStudent = true;
        this.firstName = aFirst;
        this.lastName = aLast;
        this.middleName = aMiddle;
        this.studentID = aId;
        this.admission = ADDMISSION_TYPES[aAdmission];
        this.programme = PROGRAMME_TYPES[aProgramme];
        // deduced/implied
        this.credits = aAdmission == 0 ? (int) UNDERGRAD_CREDITS : (int) GRADUATE_CREDITS;
        this.completed_credits = -1; // This project assumes that a student, 
        // on creation, has not completed any credit. Therefore, 
        // this value should only be updated by SMART
        
    }
    
    public String getFullName() {
        String fullName;
        fullName = (("".equals(this.lastName)) ? (this.lastName + ", ") : "")
                + this.firstName
                + (("".equals(this.middleName)) ? (" " + this.middleName) : "");
        return fullName;
    }
    
    public String getStudentID() {
        return this.studentID;
    }

    public boolean setName(String aType, String aValue) {
        if (("".equals(aType)) 
                && ("".equals(aValue)) 
                && (null != aType) 
                && (null != aValue)) 
        {
            switch (aType) {
                case "F" -> { this.firstName  = aValue; return true;}
                case "M" -> { this.middleName = aValue; return true;}
                case "L" -> { this.lastName   = aValue; return true;}
                default ->  { return false;}
            }
        } 
        else { 
            return false;
        }
    }
    
    public String getEnrollmentInfo() { // return both Admission and Programme
        String enrollmentDigest;
        enrollmentDigest = this.admission + " - " + this.programme;
        return enrollmentDigest;
    }
    
    public boolean setEnrollmentInfo(String aType, String[] aValues) {
        if (("".equals(aType)) && (aValues.length > 0)) {
            switch (aType) {
                case "A" -> { return this.updateAdmission(aValues); }
                case "P" -> { return this.updateProgramme(aValues); }
                default ->  { return false;}
            }
        } else { 
            return false;
        }
    }
    
    public boolean getActiveStatus() {
        return isActiveStudent;
    }

    public boolean setActiveStatus(boolean aStatus) {
        if (aStatus) {
            this.isActiveStudent = aStatus;
            return true;
        } else {
            return false;
        }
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
        return this.completed_credits;
    }
    
    public boolean setCompletedCredits(int aCredits) {
        if (aCredits > 0) {
            this.completed_credits = aCredits;
            return true;
        } else {
            return false;
        }
    }    
    
    public boolean updateAdmission(String[] aValues) {
        // TODO: split list into two strings each representing admission type and programme type. First update admission & clear programme / credits / completed_credits, then call updateProgramme() to set those values by rules.
        updateProgramme(aValues);
        return false;
    }
    
    public boolean updateProgramme(String[] aValues) {
        // TODO: case switch by single-letter programme code, update this.programme.
        return false;
    }
    
    @Override
    public String toString(){
        String digest = "Student(" + this.lastName + ", " + this.firstName + ")";
        return digest;
    }

//     public List<String> getChineseCommercialCode(String aCN){
//     List<String> result = new ArrayList();
//     // do something
//     return result;
// }

}