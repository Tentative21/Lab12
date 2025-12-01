/* Copyright (c) 2015-2016 MIT 6.005 course staff, all rights reserved.
 * Redistribution of original or derived work requires permission of course staff.
 */
package expressivo;

/**
 * An immutable type representing multiplication of two expressions.
 */
class Times implements Expression {
    
    private final Expression left;
    private final Expression right;
    
    // Abstraction function:
    //   AF(left, right) = the expression left * right
    // Representation invariant:
    //   left and right are non-null
    // Safety from rep exposure:
    //   All fields are private, final, and immutable (Expression is immutable)
    
    /**
     * Create a multiplication expression.
     * @param left the left operand
     * @param right the right operand
     */
    public Times(Expression left, Expression right) {
        this.left = left;
        this.right = right;
        checkRep();
    }
    
    /**
     * Check that the rep invariant is maintained.
     */
    private void checkRep() {
        assert left != null : "left must not be null";
        assert right != null : "right must not be null";
    }
    
    /**
     * @return string representation in the format "(left * right)" where left 
     *         and right are recursively converted to strings, with a single space
     *         before and after the * operator, enclosed in parentheses.
     */
    @Override
    public String toString() {
        return "(" + left.toString() + " * " + right.toString() + ")";
    }
    
    /**
     * @param thatObject any object
     * @return true if and only if thatObject is a Times expression with recursively
     *         equal left and right operands. Order matters: (a * b) is not equal to (b * a).
     *         Grouping matters: ((a * b) * c) is not equal to (a * (b * c)).
     */
    @Override
    public boolean equals(Object thatObject) {
        if (!(thatObject instanceof Times)) {
            return false;
        }
        Times that = (Times) thatObject;
        return this.left.equals(that.left) && this.right.equals(that.right);
    }
    
    /**
     * @return hash code computed recursively from left and right operands.
     *         Since order matters for equality, the hash computation is asymmetric
     *         to ensure (a * b) and (b * a) typically have different hashes.
     */
    @Override
    public int hashCode() {
        // Use a different prime multiplier than Plus to distinguish + from *
        return 37 * left.hashCode() + right.hashCode();
    }
}
