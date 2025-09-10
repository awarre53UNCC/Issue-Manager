package edu.ncsu.csc216.issue_manager.model.manager;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;

import org.junit.jupiter.api.Test;

import edu.ncsu.csc216.issue_manager.model.command.Command;
import edu.ncsu.csc216.issue_manager.model.command.Command.CommandValue;
import edu.ncsu.csc216.issue_manager.model.io.IssueReader;
import edu.ncsu.csc216.issue_manager.model.issue.Issue;
import edu.ncsu.csc216.issue_manager.model.issue.Issue.IssueType;

/**
* Tests the IssueList class.
* @author Austin Warren
*/
public class IssueListTest {
	
	/**
	 * Tests adding a single issue, returning the correct issue id
	 */
	@Test
    public void testAddIssue() {
        IssueList issueList = new IssueList();
 
        int id = issueList.addIssue(IssueType.ENHANCEMENT, "Summary 1", "Note 1");
        
        assertEquals(1, id); 
        
	}
	
	/**
	 * Tests getting a list of issues and checking they are ordered correctly
	 */
	@Test
	public void testGetIssues() {
		IssueList issueList = new IssueList();

        issueList.addIssue(IssueType.ENHANCEMENT, "Summary 1", "Note 1");
        issueList.addIssue(IssueType.BUG, "Summary 2", "Note 2");
        issueList.addIssue(IssueType.ENHANCEMENT, "Summary 3", "Note 3");

        ArrayList<Issue> getIssues = issueList.getIssues();

        assertEquals(3, getIssues.size());
        
        assertEquals(1, getIssues.get(0).getIssueId());
        assertEquals(2, getIssues.get(1).getIssueId());
        assertEquals(3, getIssues.get(2).getIssueId());
        assertEquals("Bug", getIssues.get(1).getIssueType());
	}
	
	
	/**
	 * Tests getting a list of issues by type and checking they are ordered correctly
	 */
	@Test
	public void testGetIssuesByTypeEnhancement() {
		IssueList issueList = new IssueList();

        issueList.addIssue(IssueType.ENHANCEMENT, "Summary 1", "Note 1");
        issueList.addIssue(IssueType.ENHANCEMENT, "Summary 2", "Note 2");
        issueList.addIssue(IssueType.BUG, "Summary 3", "Note 3");

        ArrayList<Issue> getIssues = issueList.getIssuesByType("Enhancement");
        
        assertEquals(2, getIssues.size()); //Excludes the bug
        
        assertEquals(1, getIssues.get(0).getIssueId());
        assertEquals(2, getIssues.get(1).getIssueId());
	}
	
	/**
	 * Tests getting a list of issues by type and checking they are ordered correctly
	 */
	@Test
	public void testGetIssuesByTypeBug() {
		IssueList issueList = new IssueList();

        issueList.addIssue(IssueType.ENHANCEMENT, "Summary 1", "Note 1");
        issueList.addIssue(IssueType.ENHANCEMENT, "Summary 2", "Note 2");
        issueList.addIssue(IssueType.BUG, "Summary 3", "Note 3");

        ArrayList<Issue> getIssues = issueList.getIssuesByType("Bug");
        
        assertEquals(1, getIssues.size()); //Excludes the enhancements
        
        assertEquals(3, getIssues.get(0).getIssueId());
	}
	
	/**
	 * Tests removing an issue using its id
	 */
	@Test
	public void testRemoveIssue() {
		IssueList issueList = new IssueList();

        issueList.addIssue(IssueType.ENHANCEMENT, "Summary 1", "Note 1");
        issueList.addIssue(IssueType.ENHANCEMENT, "Summary 2", "Note 2");
        issueList.addIssue(IssueType.BUG, "Summary 3", "Note 3");

        issueList.deleteIssueById(3);
        
        ArrayList<Issue> getIssues = issueList.getIssues();
        
        
        assertEquals(2, getIssues.size()); //Excludes the deleted issue
        
        assertEquals(1, getIssues.get(0).getIssueId());
        assertEquals(2, getIssues.get(1).getIssueId());
        
	}
	
	
	/**
	 * Tests getting an issue from the list using its id
	 */
	@Test
	public void testGetIssueFromId() {
		IssueList issueList = new IssueList();

        issueList.addIssue(IssueType.ENHANCEMENT, "Summary 1", "Note 1");
        issueList.addIssue(IssueType.ENHANCEMENT, "Summary 2", "Note 2");
        issueList.addIssue(IssueType.BUG, "Summary 3", "Note 3");

        Issue issue = issueList.getIssueById(3);
        
        ArrayList<Issue> getIssues = issueList.getIssues();
        
        assertEquals(issue, getIssues.get(2));
	}
	
	/**
	 * Tests executing a command on an issue in the list
	 */
	@Test
	public void testExecuteCommand() {
		IssueList issueList = new IssueList();

        issueList.addIssue(IssueType.ENHANCEMENT, "Summary 1", "Note 1");
        issueList.addIssue(IssueType.ENHANCEMENT, "Summary 2", "Note 2");
        issueList.addIssue(IssueType.BUG, "Summary 3", "Note 3");
        
		Command c = new Command (CommandValue.ASSIGN, "owner", null, "assigned onwer"); 

        issueList.executeCommand(1, c);
        
        assertEquals("*1,Working,Enhancement,Summary 1,owner,false,\n"
        		+ "-[New] Note 1\n"
        		+ "-[Working] assigned onwer", issueList.getIssueById(1).toString());
	}
	
	/**
	 * Tests adding a list of issues to the issue list
	 */
	@Test
	public void testAddIssues() {
		IssueList issueList = new IssueList();
		
		ArrayList<Issue> addedIssues = new ArrayList<>();
		addedIssues.add(new Issue(1, IssueType.ENHANCEMENT, "Summary1", "Note1"));
		addedIssues.add(new Issue(2, IssueType.BUG, "Summary2", "Note2"));

		issueList.addIssues(addedIssues);

		issueList.getIssues();

		assertEquals(2, issueList.getIssues().get(0).getIssueId());
		assertEquals(1, issueList.getIssues().get(1).getIssueId());
	}

}