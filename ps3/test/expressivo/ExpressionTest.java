/* Copyright (c) 2015-2016 MIT 6.005 course staff, all rights reserved.
 * Redistribution of original or derived work requires permission of course staff.
 */
package expressivo;

import static org.junit.Assert.*;

import org.junit.Test;

/**
 * Tests for the Expression abstract data type.
 */
public class ExpressionTest {

    // Testing strategy for Expression ADT:
    //
    // Partition for Number:
    //   - value: integer (0, positive), floating-point (positive)
    //   - toString(): integer format, floating-point format
    //   - equals(): same value, different value, different type
    //   - hashCode(): equal objects have equal hash codes
    //
    // Partition for Variable:
    //   - name: single letter, multiple letters, mixed case
    //   - toString(): returns the name
    //   - equals(): same name, different name, different type
    //   - hashCode(): equal objects have equal hash codes
    //
    // Partition for Plus:
    //   - left, right: Number, Variable, Plus, Times
    //   - toString(): correct format with parentheses
    //   - equals(): same operands, different operands, different order, different type
    //   - hashCode(): equal objects have equal hash codes
    //
    // Partition for Times:
    //   - left, right: Number, Variable, Plus, Times
    //   - toString(): correct format with parentheses
    //   - equals(): same operands, different operands, different order, different type
    //   - hashCode(): equal objects have equal hash codes
    
    @Test(expected=AssertionError.class)
    public void testAssertionsEnabled() {
        assert false; // make sure assertions are enabled with VM argument: -ea
    }
    
    // Tests for Number
    
    @Test
    public void testNumberZero() {
        Expression zero = Expression.makeNumber(0);
        assertEquals("0", zero.toString());
    }
    
    @Test
    public void testNumberInteger() {
        Expression five = Expression.makeNumber(5);
        assertEquals("5", five.toString());
    }
    
    @Test
    public void testNumberFloatingPoint() {
        Expression pi = Expression.makeNumber(3.14);
        assertEquals("3.14", pi.toString());
    }
    
    @Test
    public void testNumberEquals() {
        Expression num1 = Expression.makeNumber(42);
        Expression num2 = Expression.makeNumber(42);
        Expression num3 = Expression.makeNumber(43);
        
        assertTrue(num1.equals(num2));
        assertTrue(num2.equals(num1));
        assertFalse(num1.equals(num3));
        assertFalse(num1.equals("42"));
    }
    
    @Test
    public void testNumberHashCode() {
        Expression num1 = Expression.makeNumber(42);
        Expression num2 = Expression.makeNumber(42);
        
        assertEquals(num1.hashCode(), num2.hashCode());
    }
    
    // Tests for Variable
    
    @Test
    public void testVariableSingleLetter() {
        Expression x = Expression.makeVariable("x");
        assertEquals("x", x.toString());
    }
    
    @Test
    public void testVariableMultipleLetters() {
        Expression foo = Expression.makeVariable("foo");
        assertEquals("foo", foo.toString());
    }
    
    @Test
    public void testVariableMixedCase() {
        Expression varName = Expression.makeVariable("VarName");
        assertEquals("VarName", varName.toString());
    }
    
    @Test
    public void testVariableEquals() {
        Expression var1 = Expression.makeVariable("x");
        Expression var2 = Expression.makeVariable("x");
        Expression var3 = Expression.makeVariable("y");
        Expression var4 = Expression.makeVariable("X");
        
        assertTrue(var1.equals(var2));
        assertTrue(var2.equals(var1));
        assertFalse(var1.equals(var3));
        assertFalse(var1.equals(var4)); // case-sensitive
        assertFalse(var1.equals("x"));
    }
    
    @Test
    public void testVariableHashCode() {
        Expression var1 = Expression.makeVariable("x");
        Expression var2 = Expression.makeVariable("x");
        
        assertEquals(var1.hashCode(), var2.hashCode());
    }
    
    // Tests for Plus
    
    @Test
    public void testPlusNumbers() {
        Expression sum = Expression.makePlus(
            Expression.makeNumber(3),
            Expression.makeNumber(4)
        );
        assertEquals("(3 + 4)", sum.toString());
    }
    
    @Test
    public void testPlusVariables() {
        Expression sum = Expression.makePlus(
            Expression.makeVariable("x"),
            Expression.makeVariable("y")
        );
        assertEquals("(x + y)", sum.toString());
    }
    
    @Test
    public void testPlusNested() {
        Expression nested = Expression.makePlus(
            Expression.makePlus(
                Expression.makeNumber(1),
                Expression.makeNumber(2)
            ),
            Expression.makeNumber(3)
        );
        assertEquals("((1 + 2) + 3)", nested.toString());
    }
    
    @Test
    public void testPlusEquals() {
        Expression plus1 = Expression.makePlus(
            Expression.makeNumber(3),
            Expression.makeNumber(4)
        );
        Expression plus2 = Expression.makePlus(
            Expression.makeNumber(3),
            Expression.makeNumber(4)
        );
        Expression plus3 = Expression.makePlus(
            Expression.makeNumber(4),
            Expression.makeNumber(3)
        );
        
        assertTrue(plus1.equals(plus2));
        assertTrue(plus2.equals(plus1));
        assertFalse(plus1.equals(plus3)); // different order
        assertFalse(plus1.equals("(3 + 4)"));
    }
    
    @Test
    public void testPlusHashCode() {
        Expression plus1 = Expression.makePlus(
            Expression.makeNumber(3),
            Expression.makeNumber(4)
        );
        Expression plus2 = Expression.makePlus(
            Expression.makeNumber(3),
            Expression.makeNumber(4)
        );
        
        assertEquals(plus1.hashCode(), plus2.hashCode());
    }
    
    // Tests for Times
    
    @Test
    public void testTimesNumbers() {
        Expression product = Expression.makeTimes(
            Expression.makeNumber(3),
            Expression.makeNumber(4)
        );
        assertEquals("(3 * 4)", product.toString());
    }
    
    @Test
    public void testTimesVariables() {
        Expression product = Expression.makeTimes(
            Expression.makeVariable("x"),
            Expression.makeVariable("y")
        );
        assertEquals("(x * y)", product.toString());
    }
    
    @Test
    public void testTimesNested() {
        Expression nested = Expression.makeTimes(
            Expression.makeTimes(
                Expression.makeNumber(2),
                Expression.makeNumber(3)
            ),
            Expression.makeNumber(4)
        );
        assertEquals("((2 * 3) * 4)", nested.toString());
    }
    
    @Test
    public void testTimesEquals() {
        Expression times1 = Expression.makeTimes(
            Expression.makeNumber(3),
            Expression.makeNumber(4)
        );
        Expression times2 = Expression.makeTimes(
            Expression.makeNumber(3),
            Expression.makeNumber(4)
        );
        Expression times3 = Expression.makeTimes(
            Expression.makeNumber(4),
            Expression.makeNumber(3)
        );
        
        assertTrue(times1.equals(times2));
        assertTrue(times2.equals(times1));
        assertFalse(times1.equals(times3)); // different order
        assertFalse(times1.equals("(3 * 4)"));
    }
    
    @Test
    public void testTimesHashCode() {
        Expression times1 = Expression.makeTimes(
            Expression.makeNumber(3),
            Expression.makeNumber(4)
        );
        Expression times2 = Expression.makeTimes(
            Expression.makeNumber(3),
            Expression.makeNumber(4)
        );
        
        assertEquals(times1.hashCode(), times2.hashCode());
    }
    
    // Tests for mixed expressions
    
    @Test
    public void testMixedExpression() {
        // (x + 3) * (y + 2)
        Expression expr = Expression.makeTimes(
            Expression.makePlus(
                Expression.makeVariable("x"),
                Expression.makeNumber(3)
            ),
            Expression.makePlus(
                Expression.makeVariable("y"),
                Expression.makeNumber(2)
            )
        );
        assertEquals("((x + 3) * (y + 2))", expr.toString());
    }
    
    @Test
    public void testComplexExpression() {
        // ((2 * x) + (3 * y)) + 5
        Expression expr = Expression.makePlus(
            Expression.makePlus(
                Expression.makeTimes(
                    Expression.makeNumber(2),
                    Expression.makeVariable("x")
                ),
                Expression.makeTimes(
                    Expression.makeNumber(3),
                    Expression.makeVariable("y")
                )
            ),
            Expression.makeNumber(5)
        );
        assertEquals("(((2 * x) + (3 * y)) + 5)", expr.toString());
    }
    
    @Test
    public void testStructuralEquality() {
        // Test that structurally equal expressions are equal
        Expression expr1 = Expression.makePlus(
            Expression.makeVariable("x"),
            Expression.makeNumber(1)
        );
        Expression expr2 = Expression.makePlus(
            Expression.makeVariable("x"),
            Expression.makeNumber(1)
        );
        
        assertTrue(expr1.equals(expr2));
        assertEquals(expr1.hashCode(), expr2.hashCode());
    }
    
    @Test
    public void testDifferentTypes() {
        Expression num = Expression.makeNumber(5);
        Expression var = Expression.makeVariable("x");
        Expression plus = Expression.makePlus(num, var);
        Expression times = Expression.makeTimes(num, var);
        
        assertFalse(num.equals(var));
        assertFalse(num.equals(plus));
        assertFalse(var.equals(times));
        assertFalse(plus.equals(times));
    }
    
    // Additional tests for structural equality requirements
    
    @Test
    public void testNumberEquality() {
        // 1 and 1.0 and 1.000 should be equal (integers represented as doubles)
        Expression one1 = Expression.makeNumber(1);
        Expression one2 = Expression.makeNumber(1.0);
        Expression one3 = Expression.makeNumber(1.000);
        
        assertTrue(one1.equals(one2));
        assertTrue(one2.equals(one3));
        assertTrue(one1.equals(one3));
        assertEquals(one1.hashCode(), one2.hashCode());
        assertEquals(one2.hashCode(), one3.hashCode());
    }
    
    @Test
    public void testOrderMatters() {
        // (1 + x) should NOT equal (x + 1)
        Expression expr1 = Expression.makePlus(
            Expression.makeNumber(1),
            Expression.makeVariable("x")
        );
        Expression expr2 = Expression.makePlus(
            Expression.makeVariable("x"),
            Expression.makeNumber(1)
        );
        
        assertFalse(expr1.equals(expr2));
        // Hash codes should typically be different (not guaranteed but highly likely)
    }
    
    @Test
    public void testOrderMattersMultiplication() {
        // (3 * x) should NOT equal (x * 3)
        Expression expr1 = Expression.makeTimes(
            Expression.makeNumber(3),
            Expression.makeVariable("x")
        );
        Expression expr2 = Expression.makeTimes(
            Expression.makeVariable("x"),
            Expression.makeNumber(3)
        );
        
        assertFalse(expr1.equals(expr2));
    }
    
    @Test
    public void testGroupingMatters() {
        // ((3 + 4) + 5) should NOT equal (3 + (4 + 5))
        Expression expr1 = Expression.makePlus(
            Expression.makePlus(
                Expression.makeNumber(3),
                Expression.makeNumber(4)
            ),
            Expression.makeNumber(5)
        );
        Expression expr2 = Expression.makePlus(
            Expression.makeNumber(3),
            Expression.makePlus(
                Expression.makeNumber(4),
                Expression.makeNumber(5)
            )
        );
        
        assertFalse(expr1.equals(expr2));
    }
    
    @Test
    public void testGroupingMattersMultiplication() {
        // ((2 * 3) * 4) should NOT equal (2 * (3 * 4))
        Expression expr1 = Expression.makeTimes(
            Expression.makeTimes(
                Expression.makeNumber(2),
                Expression.makeNumber(3)
            ),
            Expression.makeNumber(4)
        );
        Expression expr2 = Expression.makeTimes(
            Expression.makeNumber(2),
            Expression.makeTimes(
                Expression.makeNumber(3),
                Expression.makeNumber(4)
            )
        );
        
        assertFalse(expr1.equals(expr2));
    }
    
    @Test
    public void testSameExpressionEqualsItself() {
        // An expression should equal itself
        Expression expr = Expression.makePlus(
            Expression.makePlus(
                Expression.makeNumber(3),
                Expression.makeNumber(4)
            ),
            Expression.makeNumber(5)
        );
        
        assertTrue(expr.equals(expr));
    }
    
    @Test
    public void testReflexiveProperty() {
        // Test reflexive property: e.equals(e) should be true
        Expression num = Expression.makeNumber(42);
        Expression var = Expression.makeVariable("x");
        Expression plus = Expression.makePlus(num, var);
        Expression times = Expression.makeTimes(var, num);
        
        assertTrue(num.equals(num));
        assertTrue(var.equals(var));
        assertTrue(plus.equals(plus));
        assertTrue(times.equals(times));
    }
    
    @Test
    public void testSymmetricProperty() {
        // Test symmetric property: if e1.equals(e2), then e2.equals(e1)
        Expression expr1 = Expression.makePlus(
            Expression.makeVariable("x"),
            Expression.makeNumber(5)
        );
        Expression expr2 = Expression.makePlus(
            Expression.makeVariable("x"),
            Expression.makeNumber(5)
        );
        
        assertTrue(expr1.equals(expr2));
        assertTrue(expr2.equals(expr1));
    }
    
    @Test
    public void testTransitiveProperty() {
        // Test transitive property: if e1.equals(e2) and e2.equals(e3), then e1.equals(e3)
        Expression expr1 = Expression.makeTimes(
            Expression.makeNumber(2),
            Expression.makeVariable("y")
        );
        Expression expr2 = Expression.makeTimes(
            Expression.makeNumber(2),
            Expression.makeVariable("y")
        );
        Expression expr3 = Expression.makeTimes(
            Expression.makeNumber(2),
            Expression.makeVariable("y")
        );
        
        assertTrue(expr1.equals(expr2));
        assertTrue(expr2.equals(expr3));
        assertTrue(expr1.equals(expr3));
    }
    
    @Test
    public void testEqualsNull() {
        // Expression should not equal null
        Expression expr = Expression.makeNumber(5);
        assertFalse(expr.equals(null));
    }
    
    @Test
    public void testObservationalEquality() {
        // Expressions that are structurally equal should behave identically
        Expression expr1 = Expression.makePlus(
            Expression.makeVariable("x"),
            Expression.makeNumber(1)
        );
        Expression expr2 = Expression.makePlus(
            Expression.makeVariable("x"),
            Expression.makeNumber(1)
        );
        
        // They should have the same string representation
        assertEquals(expr1.toString(), expr2.toString());
        
        // They should have the same hash code
        assertEquals(expr1.hashCode(), expr2.hashCode());
        
        // They should be equal
        assertTrue(expr1.equals(expr2));
    }
    
}
