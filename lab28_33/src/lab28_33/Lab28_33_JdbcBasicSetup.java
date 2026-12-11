package lab28_33;

public class Lab28_33_JdbcBasicSetup {
    public static void main(String[] args) {
        StudentDatabaseHelper helper = new StudentDatabaseHelper();
        helper.runJdbcOperations();
    }
}