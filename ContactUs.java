
package com.smartcart;

public class ContactUs {

    private static final String UNIVERSITY =
            "Hyderabad Institute for Technology and Management Sciences (HITMS)";

    private static final String DEPARTMENT =
            "Faculty of Computing and Emerging Technologies";

    private static final String SUBJECT =
            "Data Structures";

    private static final String PROJECT =
            "Smart Shopping Cart & Recommendation System";

    private static final String SUPERVISOR =
            "Sir Syed Mohid Hassan\nMiss Rashida Sohail";

    private static final String GROUP_MEMBERS =
            "Hussain Shaikh";

    // Get university information
    public static String getUniversity() {
        return UNIVERSITY;
    }

    // Get department information
    public static String getDepartment() {
        return DEPARTMENT;
    }

    // Get subject information
    public static String getSubject() {
        return SUBJECT;
    }

    // Get project name
    public static String getProjectName() {
        return PROJECT;
    }

    // Get supervisor information
    public static String getSupervisor() {
        return SUPERVISOR;
    }

    // Get group members
    public static String getGroupMembers() {
        return GROUP_MEMBERS;
    }

    // Generate complete contact information
    public static String getContactDetails() {

        StringBuilder details = new StringBuilder();

        details.append("SMARTCART PROJECT\n\n");

        details.append("University: ")
                .append(UNIVERSITY)
                .append("\n");

        details.append("Department: ")
                .append(DEPARTMENT)
                .append("\n");

        details.append("Subject: ")
                .append(SUBJECT)
                .append("\n");

        details.append("Project: ")
                .append(PROJECT)
                .append("\n");

        details.append("Supervisor: ")
                .append(SUPERVISOR)
                .append("\n\n");

        details.append("Group Members:\n")
                .append(GROUP_MEMBERS);

        return details.toString();
    }
}
