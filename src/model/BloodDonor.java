package model;

public class BloodDonor extends CommunityMember {
    private String donorId;
    private String bloodGroup;
    private int age;

    public BloodDonor(String donorId, String fullName, String contactPhone, String bloodGroup, int age) {
        super(fullName, contactPhone);
        this.donorId = donorId;
        this.bloodGroup = bloodGroup;
        this.age = age;
    }

    public String getDonorId() {
        return donorId;
    }

    public String getBloodGroup() {
        return bloodGroup;
    }

    public int getAge() {
        return age;
    }

    public void setBloodGroup(String bloodGroup) {
        this.bloodGroup = bloodGroup;
    }

    public void setAge(int age) {
        this.age = age;
    }

    @Override
    public void displayDetails() {
        System.out.println("Donor ID: " + donorId);
        System.out.println("Full Name: " + getFullName());
        System.out.println("Contact Phone: " + getContactPhone());
        System.out.println("Blood Group: " + bloodGroup);
        System.out.println("Age: " + age);
    }
}