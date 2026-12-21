/**
 * Optional, detachable sample dataset module containing 20 fictional student records.
 * The core application compiles and runs normally even if this file is removed.
 */
public class SampleData {

    private SampleData() {
        // Utility class; prevent instantiation.
    }

    public static Student[] getStudents() {
        return new Student[] {

            new Student("CHAN", "Tai Man", "Jason", "9709010000", 0, 1),
            new Student("WONG", "", "Mei Ling", "9709010001", 0, 2),
            new Student("LEE", "Wing Yan", "Claire", "9709010002", 1, 1),
            new Student("CHEUNG", "Ka Ho", "Kevin", "9709010003", 1, 0),
            new Student("LAM", "", "Siu Fung", "9709010004", 0, 0),
            new Student("LAU", "Tsz Hin", "Marcus", "9709010005", 0, 1),
            new Student("NG", "Hoi Ching", "Emily", "9709010006", 0, 2),
            new Student("HO", "", "Wai Kit", "9709010007", 1, 2),
            new Student("LEUNG", "Sze Wing", "Sophie", "9709010008", 0, 0),
            new Student("TANG", "Lok Hang", "Daniel", "9709010009", 0, 1),
            
            new Student("CHUNG", "", "Yee Man", "2609010001", 1, 0),
            new Student("YIP", "Chun Hei", "Owen", "2609010002", 0, 2),
            new Student("TSANG", "Nga Man", "Chloe", "2609010003", 0, 0),
            new Student("POON", "Chi Keung", "Vincent", "2609010004", 1, 1),
            new Student("MAK", "", "Hiu Tung", "2609010005", 0, 1),
            new Student("KONG", "Man Fai", "Arthur", "2609010006", 1, 2),
            new Student("LUK", "Cheuk Yin", "Grace", "2609010007", 0, 2),
            new Student("SIU", "", "Pak Lam", "2609010008", 0, 0),
            new Student("FUNG", "Yuen Ting", "Natalie", "2609010009", 1, 0),
            new Student("CHENG", "Hon Ming", "Lucas", "2609010010", 0, 1)
        };
    }
}
