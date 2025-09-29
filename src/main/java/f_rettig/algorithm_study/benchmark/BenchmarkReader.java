/**
 * UMGC CMSC 451
 * Project 1 Assignment
 * Class BenchmarkReader: Reads a benchmark txt file,, stores the counts and times into
 * Arrays, and creates BenchmarkDatasets from the data.
 * Inner Class BenchmarkDataset: Takes an array size, an array of counts and an array of
 * time to create and calculate Benchmark data for report display.
 * @author Felicia Rettig
 * Date: April 4, 2025
 * Java 22
 */

package f_rettig.algorithm_study.benchmark;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.io.*;
import java.util.*;

public class BenchmarkReader {
	private ObservableList<BenchmarkDataset> datasets = FXCollections.observableArrayList();
	
	public class BenchmarkDataset {
		private int size;
		private int[] critCounts;
		private long[] nanoTimes;
		
		private double avgCount;
		private double countCoef;
		private double avgTime;
		private double timeCoef;
		
		// Inner Class BenchmarkDataset calculates stores information on benchmark
		public BenchmarkDataset(int size, int[] critCounts, long[] nanoTimes) {
			this.size = size;
			this.critCounts = critCounts;
			this.nanoTimes = nanoTimes;
			this.avgCount = Arrays.stream(critCounts).average().orElse(0);
			this.countCoef = calculateCoef(critCounts, avgCount);
			this.avgTime = calculateAverage(nanoTimes);
			this.timeCoef = calculateCoef(nanoTimes, avgTime);			
		}
		
		// Calculates average time as a double
		private double calculateAverage(long[] values) {
			
			if (values.length == 0) return 0;
			long sum = 0;
			
			for(long v : values) {
				sum += v;
			}
			
			return (double) sum / values.length;
		}
		
		// Calculates Coef from array of integers
		private double calculateCoef(int[] values, double avg) {
			
			if (avg == 0) return 0;
			double sumSq = 0.0;
			
			for(int v : values) {
				double diff = v - avg;
				sumSq += diff * diff;
			}
			
			double stdDev = Math.sqrt(sumSq / values.length);
			return (stdDev / avg) * 100;
		}
		
		// Overload method, calculates Coef from array of longs
		private double calculateCoef(long[] values, double avg) {
			
			if (avg == 0) return 0;
			double sumSq = 0.0;
			
			for(long v : values) {
				double diff = v - avg;
				sumSq += diff * diff;
			}
			
			double stdDev = Math.sqrt(sumSq / values.length);
			return (stdDev / avg) * 100;
		}
		
		public int getSize() {return size;}
		public double getAvgCount() { return avgCount;}
		public double getCountCoef() { return countCoef;}
		public double getAvgTime() { return avgTime;}
		public double getTimeCoef() { return timeCoef;}
		
	}
	
	// Fill observable list with datasets
	public ObservableList<BenchmarkDataset> getDatasets() {
		return datasets;
	}
	
	// Reads file and stores data for BenchmarkDataset creation
	public void readFile(File file) throws IOException {
		datasets.clear();
		
		try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
			String line;
			
			while ((line = reader.readLine()) != null) {
				String[] parts = line.trim().split("\\s+");
				
				if (parts.length != 81) continue;
				
				int size = Integer.parseInt(parts[0]);
				int[] critCounts = new int[40];
				long[] nanoTimes = new long[40];
				
				for (int i = 0; i < 40; i++) {
					critCounts[i] = Integer.parseInt(parts[1 + i * 2]);
					nanoTimes[i] = Long.parseLong(parts[2 + i * 2]);
				}
				
				BenchmarkDataset dataset = new BenchmarkDataset(size, critCounts, nanoTimes);
				datasets.add(dataset);
			}
		}
	}
}
