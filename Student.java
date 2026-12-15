import java.util.*;

public class Student{
    // basic personal information
    private final UUID UID; // for system internal use only, PK in database
    private String StudentID; // 10-digit student ID number (9 digit number, last digit checksum)

    // maybe take name as per ICAO 9303 travel document
    private String FirstName;  // e.g. Yau Shing
    // private String MiddleName;
    private String LastName;   // e.g. YIP

    // private String PreferredName; 
    // used for display across school app/website, regardless of real name.

    private String ChineseName; // e.g. "業有成"
    // private List ChineseCommercialCode; 
    // e.g. ["2814","2589","2052"], or empty for non-Chinese student.

    // private boolean isTransGender;
    private String Gender; // "M", "F", "X"

    private Date DateOfBirth; // use LocalDate? what's the difference?

    // identity documents
    // preferably make this a custom class or enum, as there may be different ID documents or identity verification records.

    private boolean isVerified;
    private String IDType;  // e.g. "Passport", "2GenID", "EEP", etc. Would have been a drop down in GUI.
    private String IDNumber;


    public Student(String aFirst, String aLast) {
        this.UID = UUID.randomUUID();
        this.FirstName = aFirst;
        this.LastName = aLast;
    }

    public Student(String aFirst, String aLast, String aCN){
        this.UID = UUID.randomUUID();
        this.FirstName = aFirst;
        this.LastName = aLast;
        if (aCN != null) {
            this.ChineseName = aCN; 
            //this.ChineseCommercialCode = getChineseCommercialCode(aCN);
        }
        
        // constructor
    }

    public String toString(){
        String info = "Student(" + this.LastName + ", " + this.FirstName + ")";
        return info;
    }

//     public List<String> getChineseCommercialCode(String aCN){
//     List<String> result = new ArrayList();
//     // do something
//     return result;
// }

}