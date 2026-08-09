package project_learntrack.com.airtribe.learntrack.util;

import java.util.UUID;

public class CommonUtil {
    public static String[] enrollmentStatus = {"ACTIVE", "COMPLETED", "CANCELLED"};
    public static String INVALID_OPTION = "Invalid option!!";

    public static String getNextID(){
        return UUID.randomUUID().toString().replaceAll("-", "");
    }
}