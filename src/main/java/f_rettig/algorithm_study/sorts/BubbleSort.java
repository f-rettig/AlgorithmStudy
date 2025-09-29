/**
 * UMGC CMSC 451
 * Project 1 Assignment
 * Class BubbleSort: Sorts an Array and counts the number of swaps, modified from
 * its original source.
 * Title: Bubble Sort Code in Java
 * Date Retrieved: April 3, 2025 
 * Availability: https://www.programiz.com/dsa/bubble-sort
 * Java 22
 */

package f_rettig.algorithm_study.sorts;
import f_rettig.algorithm_study.exceptions.UnsortedException;

public class BubbleSort extends AbstractSort {

	@Override
	public int[] sort(int[] array) throws UnsortedException {
		int size = array.length;
		
		startSort();
		for (int i = 0; i < size - 1; i++) {
			
			for (int j = 0; j < size - i - 1; j++) {

				if (array[j] > array[j + 1]) {
					int temp = array[j];
					
					array[j] = array[j + 1];
					array[j + 1] = temp;
					
					//counting swaps
					incrementCount();
				}
			}
		}
		
		endSort();
		checkSorted(array);
		
		return array;
	}
}
