
package com.smartcart;

public class UserContactManager {

    // Get university information
    public String getUniversity() {
        return ContactUs.getUniversity();
    }

    // Get department information
    public String getDepartment() {
        return ContactUs.getDepartment();
    }

    // Get subject
    public String getSubject() {
        return ContactUs.getSubject();
    }

    // Get project name
    public String getProjectName() {
        return ContactUs.getProjectName();
    }

    // Get supervisor name
    public String getSupervisor() {
        return ContactUs.getSupervisor();
    }

    // Get group members
    public String getGroupMembers() {
        return ContactUs.getGroupMembers();
    }

    // Generate Contact Us page content
    public String generateContactDetails() {

        StringBuilder details = new StringBuilder();

        details.append("========== CONTACT US ==========\n\n");

        details.append("University: ")
               .append(getUniversity())
               .append("\n");

        details.append("Department: ")
               .append(getDepartment())
               .append("\n");

        details.append("Subject: ")
               .append(getSubject())
               .append("\n");

        details.append("Project: ")
               .append(getProjectName())
               .append("\n\n");

        details.append("Supervisor: ")
               .append(getSupervisor())
               .append("\n\n");

        details.append("Group Members:\n");

        details.append(getGroupMembers()).append("\n");

        details.append("\nThank you for visiting SmartCart!");

        return details.toString();
    }
}
