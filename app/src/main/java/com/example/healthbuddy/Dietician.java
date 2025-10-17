package com.example.healthbuddy;

public class Dietician {
    public String Fullname, Age, Gender, PhoneNumber, Email, Specialization, Experience, Location;

    // Required empty constructor for Firebase
    public Dietician() {}

    public Dietician(String Fullname, String Age, String Gender, String PhoneNumber, String Email,
                     String Specialization, String Experience, String Location) {
        this.Fullname = Fullname;
        this.Age = Age;
        this.Gender = Gender;
        this.PhoneNumber = PhoneNumber;
        this.Email = Email;
        this.Specialization = Specialization;
        this.Experience = Experience;
        this.Location = Location;
    }
}
