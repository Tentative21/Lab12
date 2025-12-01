/* Copyright (c) 2015-2016 MIT 6.005 course staff, all rights reserved.
 * Redistribution of original or derived work requires permission of course staff.
 */
package expressivo;

/**
 * Demo program to show the Expression ADT in action.
 */
public class Demo {
    
    public static void main(String[] args) {
        System.out.println("=== Expression ADT Demo ===\n");
        
        // Create some simple expressions
        Expression num = Expression.makeNumber(5);
        Expression var = Expression.makeVariable("x");
        
        System.out.println("Number: " + num);
        System.out.println("Variable: " + var);
        System.out.println();
        
        // Create addition expression: x + 5
        Expression plus1 = Expression.makePlus(var, num);
        System.out.println("Addition (x + 5): " + plus1);
        System.out.println();
        
        // Create multiplication expression: 3 * x
        Expression times1 = Expression.makeTimes(Expression.makeNumber(3), var);
        System.out.println("Multiplication (3 * x): " + times1);
        System.out.println();
        
        // Create complex expression: (3 * x) + (y + 2)
        Expression complex = Expression.makePlus(
            Expression.makeTimes(
                Expression.makeNumber(3),
                Expression.makeVariable("x")
            ),
            Expression.makePlus(
                Expression.makeVariable("y"),
                Expression.makeNumber(2)
            )
        );
        System.out.println("Complex expression: " + complex);
        System.out.println();
        
        // Demonstrate equality
        Expression plus2 = Expression.makePlus(var, num);
        System.out.println("Testing equality:");
        System.out.println("  Expression 1: " + plus1);
        System.out.println("  Expression 2: " + plus2);
        System.out.println("  Are they equal? " + plus1.equals(plus2));
        System.out.println("  Hash code 1: " + plus1.hashCode());
        System.out.println("  Hash code 2: " + plus2.hashCode());
        System.out.println();
        
        // Demonstrate order matters
        Expression plus3 = Expression.makePlus(num, var); // 5 + x (reversed)
        System.out.println("Testing order sensitivity:");
        System.out.println("  Expression (x + 5): " + plus1);
        System.out.println("  Expression (5 + x): " + plus3);
        System.out.println("  Are they equal? " + plus1.equals(plus3));
        System.out.println();
        
        // Demonstrate grouping matters
        Expression left = Expression.makePlus(
            Expression.makePlus(Expression.makeNumber(1), Expression.makeNumber(2)),
            Expression.makeNumber(3)
        );
        Expression right = Expression.makePlus(
            Expression.makeNumber(1),
            Expression.makePlus(Expression.makeNumber(2), Expression.makeNumber(3))
        );
        System.out.println("Testing grouping sensitivity:");
        System.out.println("  Expression ((1 + 2) + 3): " + left);
        System.out.println("  Expression (1 + (2 + 3)): " + right);
        System.out.println("  Are they equal? " + left.equals(right));
        System.out.println();
        
        // Demonstrate number equality
        Expression one1 = Expression.makeNumber(1);
        Expression one2 = Expression.makeNumber(1.0);
        Expression one3 = Expression.makeNumber(1.000);
        System.out.println("Testing number equality:");
        System.out.println("  1 == 1.0? " + one1.equals(one2));
        System.out.println("  1.0 == 1.000? " + one2.equals(one3));
        System.out.println();
        
        // Complex nested expression
        Expression nested = Expression.makeTimes(
            Expression.makePlus(
                Expression.makeNumber(2),
                Expression.makeVariable("x")
            ),
            Expression.makePlus(
                Expression.makeVariable("y"),
                Expression.makeNumber(3)
            )
        );
        System.out.println("Nested expression: " + nested);
        System.out.println();
        
        System.out.println("=== Demo Complete ===");
    }
}
