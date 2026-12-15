package service;

import java.util.ArrayList;
import model.BloodDonor;

public class DonorService {
    private ArrayList<BloodDonor> donors = new ArrayList<>();

    public boolean addDonor(BloodDonor donor) {
        if (searchDonor(donor.getDonorId()) != null) {
            return false;
        }
        donors.add(donor);
        return true;
    }

    public ArrayList<BloodDonor> getAllDonors() {
        return donors;
    }

    public BloodDonor searchDonor(String id) {
        for (BloodDonor d : donors) {
            if (d.getDonorId().equalsIgnoreCase(id)) {
                return d;
            }
        }
        return null;
    }

    public boolean updateDonor(String id, String fullName, String contactPhone, String bloodGroup, int age) {
        BloodDonor d = searchDonor(id);
        if (d != null) {
            d.setFullName(fullName);
            d.setContactPhone(contactPhone);
            d.setBloodGroup(bloodGroup);
            d.setAge(age);
            return true;
        }
        return false;
    }

    public boolean deleteDonor(String id) {
        BloodDonor d = searchDonor(id);
        if (d != null) {
            donors.remove(d);
            return true;
        }
        return false;
    }
}