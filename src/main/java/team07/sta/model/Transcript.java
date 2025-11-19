package team07.sta.dataaccess.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Transcript {

    private double idTag;
    private final ArrayList<Course> courseList;

    // Creates a transcript with the given idTag and initial list of courses.
    public Transcript(double idTag, List<Course> courseItems) {
        this.idTag = idTag;
        this.courseList = new ArrayList<Course>(courseItems);
    }

    public double getIdTag() {
        return idTag;
    }

    public void setIdTag(double idTag) {
        this.idTag = idTag;
    }

	//Returns an unmodifiable view of the courses on this transcript.
    public List<Course> getCourseList() {
        return Collections.unmodifiableList(courseList);
    }

	//Adds a course to this transcript if the course is not null.
    public void addCourse(Course course) {
        if (course != null) {
            courseList.add(course);
        }
    }

    /**
     * Returns the earliest year that appears in this transcript's courses.
     * four characters represent the year (for example "2019FA" or "2020/WI").
     */
    public int getStartYear() {
        int earliestYear = Integer.MAX_VALUE;

        for (Course course : courseList) {
            String term = course.getTerm();
            if (term == null || term.length() < 4) {
                continue;
            }

            try {
                int year = Integer.parseInt(term.substring(0, 4));
                if (year < earliestYear) {
                    earliestYear = year;
                }
            } catch (NumberFormatException exception) {
                 System.out.println("Invalid year in term: " + term);
            }
        }

        if (earliestYear == Integer.MAX_VALUE) {
            return -1;
        }

        return earliestYear;
    }

    //Counts how many courses on this transcript are transfer courses.  
    public int getTransfers() {
    	int transferCount = 0;

        for (Course course : courseList) {
            String flags = course.getTransferFlags();

            if (flags == null) {
                continue;
            }

            // Trim whitespace and check if there is any non-empty content.
            if (!flags.trim().isEmpty()) {
                transferCount++;
            }
        }

        return transferCount;
    }

    //Determines the main campus for this transcript.
    public String getCampus() {
        if (courseList.isEmpty()) {
            return "";
        }

        int frCount = 0;
        int sjCount = 0;
        int otherCount = 0;

        for (Course course : courseList) {
            String campus = course.getCampus();
            if (campus == null) {
                continue;
            }

            campus = campus.trim();
            if (campus.isEmpty()) {
                continue;
            }

            String normalizedCampus = campus.toUpperCase();

            if (normalizedCampus.equals("FR")) {
                frCount++;
            } 
            else if (normalizedCampus.equals("SJ")) {
                sjCount++;
            } 
            else {
                otherCount++;
            }
        }

        if (frCount >= sjCount && frCount >= otherCount) {
            return "FR";
        } 
	
	else if (sjCount >= frCount && sjCount >= otherCount) {
            return "SJ";
        } 
	else {
            return "OTHER";
        }
    }

    //Counts how many courses on this transcript are co-op courses.
     public int getCountCoops() {
        int coopCount = 0;

        for (Course course : courseList) {
            String title = course.getTitle();
            if (title == null) {
                continue;
            }

            String normalizedTitle = title.trim().toUpperCase();

            if (normalizedTitle.contains("CO-OP WORK TERM")) {
                coopCount++;
            }
        }

        return coopCount;
    }

    @Override
    public String toString() {
        return String.format("Transcript{idTag=%.0f, courses=%d, startYear=%d, campus='%s', transfers=%d, coops=%d}", idTag, courseList.size(),
                getStartYear(), getCampus(), getTransfers(), getCountCoops());
    }
}
