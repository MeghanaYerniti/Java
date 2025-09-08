package FuctionalProgramming;
import java.util.Comparator;
import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Collectors;

import static java.util.List.*;

// have to implement allMatch, noneMatch, anyMatch, sorting

// used skip, limit, takeWhile, dropWhile, max,

public class CustomClasses {
    public static void main(String[] args) {
        List<Course> courses =
                of(
                        new Course("Spring", "Framework", 98, 20000),
                        new Course("Spring Boot", "Framework", 95, 18000),
                        new Course("API", "Microservices", 97, 22000),
                        new Course("Microservices", "Microservices", 96, 25000),
                        new Course("FullStack", "FullStack", 91, 14000),
                        new Course("AWS", "Cloud", 92, 21000),
                        new Course("Azure", "Cloud", 99, 21000),
                        new Course("Docker", "Cloud", 92, 20000),
                        new Course("Kubernetes", "Cloud", 91, 20000)
                );

        Predicate<Course> reviewScoreGreaterThan95Predicate =  course -> course.getReviewScore() > 95;
        Comparator<Course> comparingByNoOfStudentsAndNo0fReviews
                = Comparator.comparingInt(Course::getNoOfStudents).thenComparingInt(Course::getReviewScore).reversed();
        Comparator<Course> comparingByReviewScore = Comparator.comparing(Course :: getReviewScore);

        // limit() is used to set a limit for obtaining specific no.of collection of a cls
        System.out.println(courses.stream().limit(2).collect(Collectors.toList()));

        // skip() => skips first 3 rec in collection
        System.out.println(courses.stream().skip(3).collect(Collectors.toList()));

        // takeWhile(condition) => takes value until ele dosen't meet the criteria
        // if one break the criteria the iteration will break
        System.out.println(courses.stream().takeWhile(course -> course.getReviewScore() >= 95).collect(Collectors.toList()));

        // dropWhile(condition) => It processes elements of the stream from the beginning and drops them (ignores them) as long as the given condition is true.
        // once condition becomes false, it stops dropping and returns the remaining elements (including the one that failed the condition).
        List<Integer> numbers = List.of(1, 2, 3, 4, 5, 6, 7);
        List<Integer> result = numbers.stream()
                .dropWhile(n -> n < 4)
                .toList();
        System.out.println(result); // [4, 5, 6, 7]

        // max()
        System.out.println(
                courses.stream()
                        .max(comparingByReviewScore));

        // min()
        System.out.println(
                courses.stream()
                        .min(comparingByReviewScore));

        // findFirst() => return first value that meat criteria
        System.out.println(
                courses.stream()
                        .filter(reviewScoreGreaterThan95Predicate)
                        .findFirst()
        );

        //  finAny() => generate some random ele which meat criteria
        System.out.println(
                courses.stream()
                        .filter(reviewScoreGreaterThan95Predicate)
                        .findAny()
        );

        // .sum() => returns sum of values
        System.out.println("Sum of students in courses whose review score is greater than 95: " +
                courses.stream()
                        .filter(reviewScoreGreaterThan95Predicate)
                        .mapToInt(Course::getNoOfStudents)
                        .sum());
        // .count() => return count
        System.out.println("Count of courses whose reviewScore is greater than 95: " +
                courses.stream()
                        .filter(reviewScoreGreaterThan95Predicate) // no need of filter() bcs we dont need the value just need the count
                        .count());
    }

}

class Course {
    private String name;
    private String category;
    private int reviewScore;
    private int noOfStudents;

    public Course(String name, String category, int reviewScore, int noOfStudents) {
        this.name = name;
        this.category = category;
        this.reviewScore = reviewScore;
        this.noOfStudents = noOfStudents;
    }

    public String getName() {
        return name;
    }

    public String getCategory() {
        return category;
    }

    public int getReviewScore() {
        return reviewScore;
    }

    public int getNoOfStudents() {
        return noOfStudents;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public void setReviewScore(int reviewScore) {
        this.reviewScore = reviewScore;
    }

    public void setNoOfStudents(int noOfStudents) {
        this.noOfStudents = noOfStudents;
    }

    public String toString() {
        return "Course{" +
                "name='" + name + '\'' +
                ", category='" + category + '\'' +
                ", reviewScore=" + reviewScore +
                ", noOfStudents=" + noOfStudents +
                "} \n";
    }


}
