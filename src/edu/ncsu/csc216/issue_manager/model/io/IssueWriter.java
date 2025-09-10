package edu.ncsu.csc216.issue_manager.model.io;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintStream;
import java.util.List;

import edu.ncsu.csc216.issue_manager.model.issue.Issue;

/**
 * The IssueWriter class handles the output side of the IO package in which it contains one methods,
 * writeIssuesToFile which will use a print stream to outpat a list of issues to output file.
 * @author Austin Warren
 */
public class IssueWriter {
	
	
	/**
	 * Writes the given list of Issues to the desired output file 
	 * @param filename a string for the file's name to output the list of Issues to
	 * @param issues an array list of Issue(s) to output to file
	 * @throws IllegalArgumentException if output file is not found
	 */
	public static void writeIssuesToFile(String filename, List<Issue> issues) {
		PrintStream fileWriter;
		try {
			fileWriter = new PrintStream(new File(filename));
			for (int i = 0; i < issues.size(); i++) {
			    fileWriter.print(issues.get(i).toString2());
			}
		
			fileWriter.close();
		} catch (FileNotFoundException e) {
			throw new IllegalArgumentException("Unable to save file.");
		}
		

	}
	

}
