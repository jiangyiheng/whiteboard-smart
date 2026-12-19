import java.util.*;

public class Student{
    // basic personal information
    private final UUID UID; // for system internal use only, PK in database
    private String StudentID; // 10-digit student ID number (9 digit number, last digit checksum)

    private String FirstName;  // e.g. Yau Shing
    private String MiddleName; // e.g. Peter
    private String LastName;   // e.g. YIP
    private String ChineseName; // e.g. "業有成"
    // private List ChineseCommercialCode; // e.g. ["2814","2589","2052"], or empty for non-Chinese student.

    private String Gender; // "M", "F", "X"
    private Date DateOfBirth; // use LocalDate? what's the difference?

    private boolean isVerified = false;
    private enum IDTypes { PASSPORT, HKID, EEP };
    private IDTypes idType;
    private String IDNumber;

    // school related info
    private boolean isActiveStudent = false;
    private enum ADMISSIONS { UNDERGRADUATE, GRADUATE };
    private ADMISSIONS Admission;
    private enum PROGRAMMES { HUMANITIES, SCIENCES, BUSINESS };
    private PROGRAMMES Programme;
    private enum ATTENDANCES { FULLTIME, PARTTIME };
    private ATTENDANCES Attendance;


    public Student(String aFirst, String aLast, String aMiddle) {
        this.UID = UUID.randomUUID();
        this.FirstName = aFirst;
        this.LastName = aLast;
        this.MiddleName = aMiddle;
    }

    public Student(String aFirst, String aLast, String aMiddle, String aCN){
        this.UID = UUID.randomUUID();
        this.FirstName = aFirst;
        this.LastName = aLast;
        if (aCN != null) {
            this.ChineseName = aCN; 
            //this.ChineseCommercialCode = getChineseCommercialCode(aCN);
        }
    }

    public boolean UpdateIdentityDocument(IDTypes aType, String aNum){
        try {
            this.idType = aType;
            this.IDNumber = aNum;

            if (this.isVerified) {
                System.out.println("Identity document updated.");
            }
            else {
                this.isVerified = true;
                System.out.println("Identity document added.");
            }

            return true;
        } catch (Exception e) {
            throw e;
        }
    }

    @Override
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