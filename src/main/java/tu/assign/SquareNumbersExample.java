package tu.assign;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class SquareNumbersExample 
{
	
    public static void main(String[] args) 
    {
        // Given list of numbers
//        List<Integer> llistNums = Arrays.asList(1, 2, 3, 4, 5);
        List<Integer> llistNums = new ArrayList<>();
        
        for(int i = 1 ; i <= 15 ; i++)
        {
        	llistNums.add(i) ;
        }

        // Using Streams to find square of each number
        List<Integer> llistSquares = llistNums.stream()
                                       .map(n -> n * n)   // map each number to its square
                                       .collect(Collectors.toList());
        
        // Using Streams to find square of all even numbers
        List<Integer> llistSqresOfEvenNos = llistNums.stream()
        		.filter(n -> n % 2 == 0) // keep only even numbers
        		.map(n -> n * n)   // map each number to its square
        		.collect(Collectors.toList());

        // Print result
        System.out.println("Original numbers: " + llistNums);
        System.out.println("Squares of all numbers: " + llistSquares);
        System.out.println("Squares of all even numbers: " + llistSqresOfEvenNos);
    }
}
