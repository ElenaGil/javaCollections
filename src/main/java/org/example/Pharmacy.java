package org.example;

import java.util.HashMap;
import java.util.Map;

public class Pharmacy {
    private String name;
    private final Map<String, Medication> medications = new HashMap<>();

    public Pharmacy(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public  int getCount() {
        return medications.size();
    }

    public  void save(Medication medication) {
        medications.put(medication.getName(), medication);
    }

    public  Medication find(String medicationName) {
        System.out.println("Found medication: ");
        return medications.get(medicationName);
    }

    public  void delete(String medicationName) {
        medications.remove(medicationName);
        System.out.println(medicationName + " has been deleted");
    }

    @Override
    public String toString() {
        return
            " Pharmacy '" + name + "'. " +
                "Discovered " + medications.size() + " medications: \n" + medications.values();
    }
}
