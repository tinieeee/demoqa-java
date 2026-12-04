package data;

import java.util.List;
import java.util.stream.Stream;

// Student registration profiles for data-driven testing
// Instead of hardcoding inputs inside PracticeFormTest

public class StudentData {
    public record StudentProfile(
            String firstName,
            String lastName,
            String email,
            String gender,
            String mobile,
            String dob,
            List<String> subjects,
            List<String> hobbies,
            String address,
            String state,
            String city) {
    }

    public static Stream<StudentProfile> studentProfiles() {
        return Stream.of(
                new StudentProfile(
                        "Maria",
                        "Santos",
                        "maria.santos@example.com",
                        "Female",
                        "9175550101",
                        "12 Aug 1997",
                        List.of("Computer Science", "Maths"),
                        List.of("Reading", "Music"),
                        "123 Ayala Avenue, Makati City",
                        "NCR",
                        "Delhi"),
                new StudentProfile(
                        "Miguel",
                        "Dela Cruz",
                        "miguel.dc@example.com",
                        "Male",
                        "9185550202",
                        "24 Nov 1995",
                        List.of("Physics", "Chemistry"),
                        List.of("Sports"),
                        "456 Bonifacio High Street, Taguig",
                        "Uttar Pradesh",
                        "Lucknow"),
                new StudentProfile(
                        "Sofia",
                        "Reyes",
                        "sofia.reyes@example.com",
                        "Female",
                        "9195550303",
                        "05 Mar 1999",
                        List.of("English", "Biology"),
                        List.of("Sports", "Reading"),
                        "789 Ortigas Center, Pasig City",
                        "Rajasthan",
                        "Jaipur"));
    }
}
