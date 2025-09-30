package cs341assignment1part2;

public class CalcLateFee {
    /**
     * Computes late fee based on rules.
     *
     * @param daysOverdue number of days overdue
     * @param bookType 1 = Normal, 2 = Reference
     * @param memberType 1 = Student, 2 = Staff
     * @return total fee (int), or -1 if invalid
     */
    public static int computeLateFee(int daysOverdue, int bookType, int memberType) {
        // Validate input
        if (daysOverdue < 0 || (bookType != 1 && bookType != 2) || (memberType != 1 && memberType != 2)) {
            return -1;
        }
        // No fee if not overdue
        if (daysOverdue == 0) {
            return 0;
        }
        // Reference books (any member)
        if (bookType == 2) {
            return daysOverdue * 10;
        }
        // Normal books
        if (bookType == 1) {
            if (memberType == 1) { // Student
                if (daysOverdue >= 1 && daysOverdue <= 7) {
                    return daysOverdue * 1; // $1 per day
                } else if (daysOverdue >= 8 && daysOverdue <= 14) {
                    return 7 + (daysOverdue - 7) * 2; // $7 for days 1-7 + $2/day for 8-14
                } else { // > 14 days
                    // $7 (days 1-7) + $14 (days 8-14) + $5/day for additional days
                    return 7 + 14 + (daysOverdue - 14) * 5; // + suspension (can log separately)
                }
            } else { // Staff
                if (daysOverdue >= 1 && daysOverdue <= 14) {
                    return daysOverdue * 1; // $1 per day
                } else { // > 14 days
                    return 14 + (daysOverdue - 14) * 3; // $14 for days 1-14 + $3/day
                }
            }
        }
        return -1; // Unreachable, kept for safety
    }

    // Quick manual testing
    public static void main(String[] args) {
        System.out.println("Student, Normal, 5 days: " + computeLateFee(5, 1, 1)); // 5
        System.out.println("Student, Normal, 10 days: " + computeLateFee(10, 1, 1)); // 13 (7 + 6)
        System.out.println("Student, Normal, 20 days: " + computeLateFee(20, 1, 1)); // 41 (7 + 14 + 30)
        System.out.println("Staff, Normal, 7 days: " + computeLateFee(7, 1, 2)); // 7
        System.out.println("Staff, Normal, 15 days: " + computeLateFee(15, 1, 2)); // 17 (14 + 3)
        System.out.println("Reference, Student, 3 days: " + computeLateFee(3, 2, 1)); // 30
        System.out.println("Reference, Staff, 5 days: " + computeLateFee(5, 2, 2)); // 50
        System.out.println("Invalid bookType: " + computeLateFee(5, 3, 1)); // -1
        System.out.println("Invalid memberType: " + computeLateFee(5, 1, 3)); // -1
    }
}