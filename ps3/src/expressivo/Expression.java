/* Copyright (c) 2015-2016 MIT 6.005 course staff, all rights reserved.
 * Redistribution of original or derived work requires permission of course staff.
 */
package expressivo;

/**
 * An immutable data type representing a polynomial expression of:
 *   + and *
 *   nonnegative integers and floating-point numbers
 *   variables (case-sensitive nonempty strings of letters)
 * 
 * <p>PS3 instructions: this is a required ADT interface.
 * You MUST NOT change its name or package or the names or type signatures of existing methods.
 * You may, however, add additional methods, or strengthen the specs of existing methods.
 * Declare concrete variants of Expression in their own Java source files.
 */
public interface Expression {
    
    // Datatype definition:
    //   Expression = Number(value:double)
    //                + Variable(name:String)
    //                + Plus(left:Expression, right:Expression)
    //                + Times(left:Expression, right:Expression)
    
    /**
     * Parse an expression.
     * @param input expression to parse, as defined in the PS3 handout.
     * @return expression AST for the input
     * @throws IllegalArgumentException if the expression is invalid
     */
    public static Expression parse(String input) {
        throw new RuntimeException("unimplemented");
    }
    
    /**
     * @return a parsable representation of this expression, such that
     * for all e:Expression, e.equals(Expression.parse(e.toString())).
     * 
     * The string representation follows these formatting rules:
     * - Numbers: displayed as their numeric value. Integers are shown without 
     *   decimal points (e.g., "5" not "5.0"), floating-point numbers include 
     *   decimal points (e.g., "3.14").
     * - Variables: displayed as their identifier (e.g., "x", "foo").
     * - Addition: displayed as "(left + right)" where left and right are the 
     *   string representations of the operands, with a single space before and 
     *   after the + operator, enclosed in parentheses.
     * - Multiplication: displayed as "(left * right)" where left and right are 
     *   the string representations of the operands, with a single space before 
     *   and after the * operator, enclosed in parentheses.
     */
    @Override 
    public String toString();

    /**
     * @param thatObject any object
     * @return true if and only if this and thatObject are structurally-equal
     * Expressions. Two expressions are structurally equal if:
     * - They contain the same variables, numbers, and operators
     * - Those variables, numbers, and operators are in the same order (left-to-right)
     * - They are grouped in the same way (same AST structure)
     * 
     * For numbers, integers that can be represented exactly as doubles are considered
     * equal (e.g., 1 equals 1.0 equals 1.000).
     * 
     * For binary operations, order matters: (a + b) is not equal to (b + a).
     * Grouping also matters: ((a + b) + c) is not equal to (a + (b + c)).
     * 
     * Note: Concrete syntax like parentheses in the source is not represented in
     * the AST, so "1+x", "(1+x)", and "(1)+(x)" all produce equal ASTs.
     */
    @Override
    public boolean equals(Object thatObject);
    
    /**
     * @return hash code value consistent with the equals() definition of structural
     * equality, such that for all e1,e2:Expression,
     *     e1.equals(e2) implies e1.hashCode() == e2.hashCode()
     * 
     * The hash code is computed recursively based on the structure and values
     * in the expression tree.
     */
    @Override
    public int hashCode();
    
    // Creator and producer methods
    
    /**
     * Create an expression representing a number.
     * @param value the numeric value, must be nonnegative
     * @return an expression representing the number
     */
    public static Expression makeNumber(double value) {
        return new Number(value);
    }
    
    /**
     * Create an expression representing a variable.
     * @param name the variable name, must be a nonempty string of letters
     * @return an expression representing the variable
     */
    public static Expression makeVariable(String name) {
        return new Variable(name);
    }
    
    /**
     * Create an expression representing addition.
     * @param left the left operand
     * @param right the right operand
     * @return an expression representing left + right
     */
    public static Expression makePlus(Expression left, Expression right) {
        return new Plus(left, right);
    }
    
    /**
     * Create an expression representing multiplication.
     * @param left the left operand
     * @param right the right operand
     * @return an expression representing left * right
     */
    public static Expression makeTimes(Expression left, Expression right) {
        return new Times(left, right);
    }
    
}
