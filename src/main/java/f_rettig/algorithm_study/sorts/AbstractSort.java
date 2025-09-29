/**
 * UMGC CMSC 451
 * Project 1 Assignment
 * Class AbstractSort: Abstract class for sorting algorithms. Provides methods for
 * tracking execution time, counting number of critical operations and checking if
 * array is sorted. Provides the abstract method sort which takes a int[] as its 
 * parameter
 * @author Felicia Rettig
 * Date: April 4, 2025
 * Java 22
 */

package f_rettig.algorithm_study.sorts;
import f_rettig.algorithm_study.exceptions.UnsortedException;

public abstract class AbstractSort {
	private int count;
	private long startTime, endTime;
	
	public abstract int[] sort(int[] array) throws UnsortedException;
	
	protected void startSort() {
		count = 0;
		startTime = System.nanoTime();
	}
	
	protected void endSort() {
		endTime = System.nanoTime();
	}
	
	protected void incrementCount() {
		count++;
	}
	
	public int getCount() {
		return count;
	}
	
	public long getTime() {
		return endTime - startTime;
	}
	
	protected void checkSorted(int[] array) throws UnsortedException {
		for (int i = 1; i < array.length; i++) {
			if (array[i - 1] > array[i]) {
				throw new UnsortedException("Array is not sorted.");
			}
		}
	}
	

}
