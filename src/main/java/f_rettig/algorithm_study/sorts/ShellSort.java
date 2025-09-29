/**
 * UMGC CMSC 451
 * Project 1 Assignment
 * Class ShellSort: Sorts an Array and counts the number of swaps, modified from
 * its original source.
 * Title: Shell Sort Code in Java
 * Date Retrieved: April 3, 2025 
 * Availability: https://www.programiz.com/dsa/shell-sort
 * Java 22
 */

package f_rettig.algorithm_study.sorts;
import f_rettig.algorithm_study.exceptions.UnsortedException;

public class ShellSort extends AbstractSort {

	@Override
	public int[] sort(int[] array) throws UnsortedException {
		int n = array.length;
		
		startSort();
		
		for (int interval = n/2; interval > 0; interval /= 2) {
			for (int i = interval; i < n; i += 1) {
				int temp = array[i];
				int j;
				
				for (j = i; j >= interval && array[j - interval] > temp; j -= interval) {
					array[j] = array[j - interval];
					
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
