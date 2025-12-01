/* Copyright (c) 2015-2016 MIT 6.005 course staff, all rights reserved.
 * Redistribution of original or derived work requires permission of course staff.
 */
package expressivo;

/**
 * An immutable type representing a numeric constant in an expression.
 * Represents nonnegative integer and floating-point numbers.
 */
class Number implements Expression {
    
    private final double value;
    
    // Abstraction function:
    //   AF(value) = the numeric constant with value equal to 'value'
    // Representation invariant:
    //   value >= 0
    // Safety from rep exposure:
    //   All fields are private, final, and immutable (double is immutable)
    
    /**
     * Create a numeric expression.
     * @param value the numeric value, must be nonnegative
     */
    public Number(double value) {
        this.value = value;
        checkRep();
    }
    
    /**
     * Check that the rep invariant is maintained.
     */
    private void checkRep() {
        assert value >= 0 : "value must be nonnegative";
    }
    
    /**
     * @return string representation of this number.
     *         Integers are formatted without decimal points (e.g., "5").
     *         Floating-point numbers include decimal points (e.g., "3.14").
     */
    @Override
    public String toString() {
        // If the value is an integer, display without decimal point
        if (value == Math.floor(value) && !Double.isInfinite(value)) {
            return String.valueOf((long) value);
        }
        return String.valueOf(value);
    }
    
    /**
     * @param thatObject any object
     * @return true if and only if thatObject is a Number with the same numeric value.
     *         Uses standard double equality, so 1.0 equals 1.000, etc.
     */
    @Override
    public boolean equals(Object thatObject) {
        if (!(thatObject instanceof Number)) {
            return false;
        }
        Number that = (Number) thatObject;
        return this.value == that.value;
    }
    
    /**
     * @return hash code consistent with equals(), based on the numeric value.
     */
    @Override
    public int hashCode() {
        return Double.hashCode(value);
    }
}
