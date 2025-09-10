package edu.ncsu.csc216.issue_manager.model.io;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;

import org.junit.jupiter.api.Test;

import edu.ncsu.csc216.issue_manager.model.issue.Issue;



/**
* Tests the IssueReader class.
* @author Austin Warren
*/
public class IssueReaderTest {

	/** A string value for a valid file input of isses */
	private final String validTestFile = "test-files/issue1.txt";
	/** A string value for a valid inputted issue */
	private final String s1 = "*1,New,Enhancement,Issue description,,false,\n-[New] Note 1";
	/** A string value for a valid inputted issue */
	private final String s2 = "*3,Confirmed,Bug,Issue description,,true,\n-[New] Note 1\n-[Confirmed] Note 2\nthat goes on a new line";
	/** A string value for a valid inputted issue */
	private final String s3 = "*7,Working,Bug,Issue description,owner,true,\n"
			+ "-[New] Note 1\n"
			+ "-[Confirmed] Note 2\n"
			+ "-[Working] Note 3";
	/** A string value for a valid inputted issue */
	private final String s4 = "*14,Verifying,Enhancement,Issue description,owner,false,Fixed\n"
			+ "-[New] Note 1\n"
			+ "-[Working] Note 2\n"
			+ "that goes on a new line\n" + "-[Verifying] Note 3";
	/** A string value for a valid inputted issue */
	private final String s5 = "*15,Closed,Enhancement,Issue description,owner,false,WontFix\n"
			+ "-[New] Note 1\n"
			+ "that goes on a new line\n"
			+ "-[Working] Note 2\n"
			+ "-[Verifying] Note 3\n"
			+ "-[Working] Note 4\n"
			+ "-[Closed] Note 6";

	/** A ArrayList of strings to populate with valid inputted issues */
	private final ArrayList<String> exampleFile = new ArrayList<String>();
	
	/**
	 * Tests reading a valid file filled with issues/notes 
	 */
	@Test
	public void testReadValidIssueFile() {
		ArrayList<Issue> issues = IssueReader.readIssuesFromFile(validTestFile);
		assertEquals(5, issues.size());
		
		exampleFile.add(s1);
		exampleFile.add(s2);
		exampleFile.add(s3);
		exampleFile.add(s4);
		exampleFile.add(s5);
		
		for (int i = 0; i < issues.size(); i++) {
			assertEquals(exampleFile.get(i).toString(), issues.get(i).toString());
		}
		
	}

}



