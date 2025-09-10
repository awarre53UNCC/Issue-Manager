package edu.ncsu.csc216.issue_manager.model.io;

import static org.junit.jupiter.api.Assertions.*;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

import org.junit.jupiter.api.Test;

import edu.ncsu.csc216.issue_manager.model.issue.Issue;

/**
* Tests the IssueWriter class.
* @author Austin Warren
*/
public class IssueWriterTest {

	
	
	/**
	 * Tests writeActivityRecords()
	 */
	@Test
	public void testWriteActivityRecords() {
		ArrayList<Issue> issues = new ArrayList<Issue>();
		
		ArrayList<String> notes = new ArrayList<String>();
		notes.add("[New] Note 1");
		issues.add(new Issue(1, "New", "Enhancement", "Issue description1", "owner1", false, "Fixed", notes));
		issues.add(new Issue(5, "Working", "Enhancement", "Issue description3", "owner3", false, "WontFix", notes));
		
		try {
			IssueWriter.writeIssuesToFile("test-files/actual_issues.txt", issues);
		} catch (IllegalArgumentException e) {
			fail("Cannot write to course records file");
		}
		
		
		checkFiles("test-files/expected_issues.txt", "test-files/actual_issues.txt");
	}

	/**
	 * Helper method to compare two files for the same contents
	 * @param expFile expected output
	 * @param actFile actual output
	 */
	private void checkFiles(String expFile, String actFile) {
		try (Scanner expScanner = new Scanner(new File(expFile));
			 Scanner actScanner = new Scanner(new File(actFile));) {
			
			while (expScanner.hasNextLine()) {
				assertEquals(expScanner.nextLine(), actScanner.nextLine());
			}
			
			expScanner.close();
			actScanner.close();
		} catch (IOException e) {
			fail("Error reading files.");
		}
	}

}

