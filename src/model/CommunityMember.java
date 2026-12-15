package model;

public abstract class CommunityMember {
    private String fullName;
    private String contactPhone;

    public CommunityMember(String fullName, String contactPhone) {
        this.fullName = fullName;
        this.contactPhone = contactPhone;
    }

    public String getFullName() {
        return fullName;
    }

    public String getContactPhone() {
        return contactPhone;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public void setContactPhone(String contactPhone) {
        this.contactPhone = contactPhone;
    }

    public abstract void displayDetails();
}