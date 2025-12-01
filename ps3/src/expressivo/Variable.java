/* Copyright (c) 2015-2016 MIT 6.005 course staff, all rights reserved.
 * Redistribution of original or derived work requires permission of course staff.
 */
package expressivo;

/**
 * An immutable type representing a variable in an expression.
 * Variables are case-sensitive nonempty strings of letters.
 */
class Variable implements Expression {
    
    private final String name;
    
    // Abstraction function:
    //   AF(name) = the variable with identifier 'name'
    // Representation invariant:
    //   name is nonempty and contains only letters [a-zA-Z]
    // Safety from rep exposure:
    //   All fields are private, final, and immutable (String is immutable)
    
    /**
     * Create a variable expression.
     * @param name the variable name, must be a nonempty string of letters
     */
    public Variable(String name) {
        this.name = name;
        checkRep();
    }
    
    /**
     * Check that the rep invariant is maintained.
     */
    private void checkRep() {
        assert name != null : "name must not be null";
        assert !name.isEmpty() : "name must not be empty";
        assert name.matches("[a-zA-Z]+") : "name must contain only letters";
    }
    
    /**
     * @return the variable name as its string representation.
     */
    @Override
    public String toString() {
        return name;
    }
    
    /**
     * @param thatObject any object
     * @return true if and only if thatObject is a Variable with the same name.
     *         Variable names are case-sensitive, so "x" does not equal "X".
     */
    @Override
    public boolean equals(Object thatObject) {
        if (!(thatObject instanceof Variable)) {
            return false;
        }
        Variable that = (Variable) thatObject;
        return this.name.equals(that.name);
    }
    
    /**
     * @return hash code consistent with equals(), based on the variable name.
     */
    @Override
    public int hashCode() {
        return name.hashCode();
    }
}
