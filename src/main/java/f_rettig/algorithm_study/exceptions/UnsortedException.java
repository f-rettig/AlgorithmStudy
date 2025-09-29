/**
 * UMGC CMSC 451
 * Project 1 Assignment
 * Class UnsortedException: Custom exception class for failed sorting of an Array.
 * @author Felicia Rettig
 * Date: April 4, 2025
 * Java 22
 */

package f_rettig.algorithm_study.exceptions;

public class UnsortedException extends Exception {
	
	private static final long serialVersionUID = 7165880263733301424L;

	public UnsortedException (String message) {
		super(message);
	}

}
