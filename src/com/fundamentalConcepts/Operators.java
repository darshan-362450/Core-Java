package com.fundamentalConcepts;

public class Operators {

	public static void main (String[] args) {
		
		
		int a = 10 , b = 5 ;
		
		// ARITHMETIC OPERATOR (  + , - , * , / , %   )
		System.out.println(a + b);
		System.out.println(a - b);
		System.out.println(a * b);
		System.out.println(a / b);
		System.out.println(a % b);
		
		
		
		// RELATIONAL OPERATORS (    < , > , <= , >= , == , !=    )
		
		int c = 10 , d = 20 ;
		
		System.out.println(c < d);
		System.out.println(c > d);
		System.out.println(c <= d);
		System.out.println(c >= d);
		System.out.println(c == d);
		System.out.println(c != d);
		
	
		
		// LOGICAL OPERATORS  (    && , || , !    )
		 // && - only one condition has false so output is also false 
		//   || OR - only one condition has true so output is also true 
		int e = 10 , f = 20 ;
		
		//   && OPERATOR
		System.out.println( e < f && e > f); 
		System.out.println( e < f && e != f);
		
		//    || OR OPERATOR
		System.out.println( e > f || e < f);     // one condition is true  
		System.out.println(e > f || e == f);    // both are false condition

       //   ! NOT OPERATOR
	   //  TRUE KO FALSE OR FALSE KO TRUE 
		
		int x = 20 , y = 40 ;
		System.out.println(!(x < y)); //false
		System.out.println(!(x > y)); // true
		
		
		
		
		// UNARY OPERATORS  -- POSTFIX , PREFIX
		// ++ , -- 
		
	
		// POSTFIX EXAMPLE  ( variable++ ) 
		int i = 6 ;
		System.out.println(i++); 
		System.out.println(i);
		
		int g = 6; 
		System.out.println(g--);
		System.out.println(g);
		
		
		// PREFIX EXAMPLE ( --variable ) 
		int h = 7 ;
	    System.out.println(++h);
	  
	  
	    int j = 7 ;
	    System.out.println(--j);
	 
	    
	    // TURNARY OPERATOR
	    // SYNTAX :- ( condition )? expression1 : expression2 
	    int k = 20 , L = 30 ;
	    
	    
	    int Result = ( k < L ) ? k : L ;
	    System.out.println(Result);
	    
	    int result = ( k > L) ? k : L ;
	    System.out.println(result);
	    
	    
	    // ASSIGNMENT OPERATORS      = , += , -= 
	   
	    // = 
	    int O = 20 , P = 30 ;
	   System.out.println(O = P);
	   
	   int M = 34 , N = 45 ;
	    // M += N -->   M = M + N
	    System.out.println(M += N);
	    
	    int q = 30 , r = 40 ;
	    // q -=  r  --> q = q - r
	    System.out.println(q -= r);
	    
	    
	    
 
	} 
}


 
