import cs341assignment1part2.CalcLateFee;
import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

public class CalcLateFeeTest {
    @Test
    public void testInvalidDaysOverdue() {
        assertEquals(-1, CalcLateFee.computeLateFee(-1, 1, 1));
    }
    @Test
    public void testZeroDaysOverdue() {
        assertEquals(0, CalcLateFee.computeLateFee(0, 1, 1));
    }
    @Test
    public void testNormalBookStudent1Day() {
        assertEquals(1, CalcLateFee.computeLateFee(1, 1, 1));
    }
    @Test
    public void testNormalBookStudent7Days() {
        assertEquals(7, CalcLateFee.computeLateFee(7, 1, 1));
    }
    @Test
    public void testNormalBookStudent8Days() {
        assertEquals(9, CalcLateFee.computeLateFee(8, 1, 1));
    }
    @Test
    public void testNormalBookStudent14Days() {
        assertEquals(21, CalcLateFee.computeLateFee(14, 1, 1));
    }
    @Test
    public void testNormalBookStudent15Days() {
        assertEquals(26, CalcLateFee.computeLateFee(15, 1, 1));
    }
    @Test
    public void testNormalBookStaff1Day() {
        assertEquals(1, CalcLateFee.computeLateFee(1, 1, 2));
    }
    @Test
    public void testNormalBookStaff14Days() {
        assertEquals(14, CalcLateFee.computeLateFee(14, 1, 2));
    }
    @Test
    public void testNormalBookStaff15Days() {
        assertEquals(17, CalcLateFee.computeLateFee(15, 1, 2));
    }
    @Test
    public void testReferenceBookStudent1Day() {
        assertEquals(10, CalcLateFee.computeLateFee(1, 2, 1));
    }
    @Test
    public void testReferenceBookStaff1Day() {
        assertEquals(10, CalcLateFee.computeLateFee(1, 2, 2));
    }
    @Test
    public void testInvalidBookType() {
        assertEquals(-1, CalcLateFee.computeLateFee(5, 0, 1));
    }
    @Test
    public void testInvalidMemberType() {
        assertEquals(-1, CalcLateFee.computeLateFee(5, 1, 0));
    }
    @Test
    public void testNormalBookStudentMidRange() {
        assertEquals(13, CalcLateFee.computeLateFee(10, 1, 1));
    }
    @Test
    public void testNormalBookStaffMidRange() {
        assertEquals(10, CalcLateFee.computeLateFee(10, 1, 2));
    }
    @Test
    public void testReferenceBookStudentMidRange() {
        assertEquals(50, CalcLateFee.computeLateFee(5, 2, 1));
    }
    @Test
    public void testInvalidCombinationAtBoundary() {
        assertEquals(-1, CalcLateFee.computeLateFee(0, 0, 1));
    }
    @Test
    public void testLargeDaysOverdueReference() {
        assertEquals(1000, CalcLateFee.computeLateFee(100, 2, 1));
    }
    @Test
    public void testEdgeCaseNearZero() {
        assertEquals(-1, CalcLateFee.computeLateFee(0, 1, 0));
    }
    @Test
    public void testReferenceBookStaffLargeDays() {
        assertEquals(500, CalcLateFee.computeLateFee(50, 2, 2));
    }
    @Test
    public void testAllInvalidInputs() {
        assertEquals(-1, CalcLateFee.computeLateFee(-1, 0, 0));
    }
}