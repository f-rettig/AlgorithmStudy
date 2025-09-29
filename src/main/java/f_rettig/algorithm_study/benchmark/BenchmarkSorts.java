/**
 * UMGC CMSC 451
 * Project 1 Assignment
 * Class BenchmarkSorts: Generates random Arrays of Integers and uses Shell Sort and
 * Bubble Sort to sort copies of each array. Creates a .txt file of the array size,
 * number of swaps, and time to execute for each array.
 * @author Felicia Rettig
 * Date: April 4, 2025
 * Java 22
 */

package f_rettig.algorithm_study.benchmark;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Random;
import f_rettig.algorithm_study.sorts.AbstractSort;
import f_rettig.algorithm_study.sorts.BubbleSort;
import f_rettig.algorithm_study.sorts.ShellSort;
import f_rettig.algorithm_study.exceptions.UnsortedException;

public class BenchmarkSorts {
	static ArrayList<int[]> arrays = new ArrayList<>();
	static ArrayList<String> bubbleResults = new ArrayList<>();
	static ArrayList<String> shellResults = new ArrayList<>();
	static BubbleSort bubbleSort = new BubbleSort();
	static ShellSort shellSort = new ShellSort();
	
	public static void main(String[] args) throws UnsortedException {
		
		warmUp(bubbleSort);
		warmUp(shellSort);
		
		for (int i = 100; i <= 1200; i += 100) {
			generateArrays(i);
			
			StringBuilder bubbleResult = new StringBuilder();
			StringBuilder shellResult = new StringBuilder();
			
			bubbleResult.append(i);
			shellResult.append(i);
			
			for (int j = 0; j < 40; j++) {
				int[] original = arrays.get(j);
				int[] copy1 = Arrays.copyOf(original,  original.length);
				int[] copy2 = Arrays.copyOf(original, original.length);
				
				bubbleSort.sort(copy1);
				bubbleResult.append(" ").append(bubbleSort.getCount()).append(" ")
					.append(bubbleSort.getTime());
				
				shellSort.sort(copy2);
				shellResult.append(" ").append(shellSort.getCount()).append(" ")
				.append(shellSort.getTime());
			}
			
			bubbleResults.add(bubbleResult.toString());
			shellResults.add(shellResult.toString());
		}
		
		updateFile("BubbleSort", bubbleResults);
		updateFile("ShellSort", shellResults);
		
	}
	
	// Creates an ArrayList of random int[]
	static void generateArrays(int size) {
		
		arrays.clear();
		
		for (int i = 1; i <= 40; i++) {
			arrays.add(fillArray(size));
			
		}
	}
	
	// Creates an random array of n integers from 1 to 5000
	static int[] fillArray(int n) {
		int [] array = new int[n];
		Random rnd = new Random();
		
		for (int i = 0; i < n; i++) {
			array[i] = rnd.nextInt(5000) + 1;
		}
		
		return array;
	}
	
	
	// JMV warm up, sorts 20 arrays of 2000 integers for a given algorithm
	static void warmUp(AbstractSort sort) throws UnsortedException {
		
		generateArrays(2000);
		
		for (int i = 0; i < 20; i++) {
			sort.sort(arrays.get(i));
		}
	}
	
	// Writes benchmark data to file from array of stored results
	static void updateFile(String algorithm, ArrayList<String> results) {
		DateTimeFormatter format = DateTimeFormatter.ofPattern("yyyMMdd_HHmm");
		String time = LocalDateTime.now().format(format);
		String filename = algorithm + "_Benchmark_" + time + ".txt";
		
		try (BufferedWriter writer = new BufferedWriter(new FileWriter(filename))) {
			
			System.out.println("File Created: " + filename);
			
			for (String result: results) {
				writer.write(result);
				writer.newLine();
			}
			
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

}
