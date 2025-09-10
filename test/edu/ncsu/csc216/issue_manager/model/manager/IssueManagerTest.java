package edu.ncsu.csc216.issue_manager.model.manager;

import static org.junit.jupiter.api.Assertions.*;

import java.io.File;

import org.junit.jupiter.api.Test;

import edu.ncsu.csc216.issue_manager.model.command.Command;
import edu.ncsu.csc216.issue_manager.model.command.Command.CommandValue;
import edu.ncsu.csc216.issue_manager.model.issue.Issue.IssueType;

/**
* Tests the IssueManager class.
* @author Austin Warren
*/
public class IssueManagerTest {

	/**
	 * Testing that two instances are the same for the getInstance method
	 * Tests the singleton pattern
	 */
	@Test
    public void testGetInstance() {
        IssueManager instance1 = IssueManager.getInstance();
        IssueManager instance2 = IssueManager.getInstance();

        assertEquals(instance1, instance2);
    }
	
	/**
	 * Testing saving issues of the current issue list
	 */	
	@Test
	public void testSaveIssuesToFile() {
	    IssueManager issueManager1 = IssueManager.getInstance();
	    
	    issueManager1.createNewIssueList(); 

	    String filename = "test-files/test_issues.txt";

	    String note = "This is a test issue.";
	    issueManager1.addIssueToList(IssueType.ENHANCEMENT, "Issue description1", note);
	    issueManager1.addIssueToList(IssueType.BUG, "Issue description2", note);
	    issueManager1.addIssueToList(IssueType.ENHANCEMENT, "Issue description3", note);

	    issueManager1.saveIssuesToFile(filename);

	    File file = new File(filename);
	    assertTrue(file.exists());
	}
	
	/**
	 * Testing adding issues to list, then checking that they are added to the array by using
	 * the getIssueListAsArray method, then reseting the list using createNewIssueList
	 */	
	@Test
	public void testCreateNewIssueListAndGetIssueListAsArray() {
		IssueManager issueManager2 = IssueManager.getInstance();
		
	    issueManager2.createNewIssueList(); 

	    String note = "This is a test issue.";
	    issueManager2.addIssueToList(IssueType.ENHANCEMENT, "Issue description1", note);
	    issueManager2.addIssueToList(IssueType.BUG, "Issue description2", note);
	    issueManager2.addIssueToList(IssueType.ENHANCEMENT, "Issue description3", note);

	    assertEquals(3, issueManager2.getIssueListAsArray().length);
	    
	    issueManager2.createNewIssueList(); 
	    	    
	    assertEquals(0, issueManager2.getIssueListAsArray().length);
	}
	
	/**
	 * Testing adding issues to list, then checking that they are added to the array by using
	 * the getIssueListAsArrayByIssueTyp method, 
	 */	
	@Test
	public void testGetIssueListAsArrayByIssueType() {
		IssueManager issueManager3 = IssueManager.getInstance();
		
	    issueManager3.createNewIssueList(); 

	    String note = "This is a test issue.";
	    issueManager3.addIssueToList(IssueType.ENHANCEMENT, "Issue description1", note);
	    issueManager3.addIssueToList(IssueType.BUG, "Issue description2", note);
	    issueManager3.addIssueToList(IssueType.ENHANCEMENT, "Issue description3", note);

	    assertEquals(1, issueManager3.getIssueListAsArrayByIssueType("Bug").length);
	    	    
	    assertEquals(2, issueManager3.getIssueListAsArrayByIssueType("Enhancement").length);
	}
	
	/**
	 * Testing deleting an issue from the list using its id
	 */	
	@Test
	public void testDeleteIssueById() {
		
		IssueManager issueManager4 = IssueManager.getInstance();
		
	    issueManager4.createNewIssueList(); 

	    String note = "This is a test issue.";
	    issueManager4.addIssueToList(IssueType.ENHANCEMENT, "Issue description1", note);
	    issueManager4.addIssueToList(IssueType.BUG, "Issue description2", note);
	    issueManager4.addIssueToList(IssueType.ENHANCEMENT, "Issue description3", note);
	    
	    issueManager4.deleteIssueById(1);
	    
	    assertEquals(2, issueManager4.getIssueListAsArray().length);
	}
	
	/**
	 * Testing getting an issue from the list using its id
	 */	
	@Test
	public void testGetIssueById() {
		
		IssueManager issueManager4 = IssueManager.getInstance();
		
	    issueManager4.createNewIssueList(); 

	    String note = "This is a test issue.";
	    issueManager4.addIssueToList(IssueType.ENHANCEMENT, "Issue description1", note);
	    issueManager4.addIssueToList(IssueType.BUG, "Issue description2", note);
	    issueManager4.addIssueToList(IssueType.ENHANCEMENT, "Issue description3", note);
	    issueManager4.addIssueToList(IssueType.ENHANCEMENT, "Issue description1", note);

	    
	 	    
	    assertEquals(issueManager4.getIssueById(4).getIssueType(),
	    		issueManager4.getIssueById(1).getIssueType());
	}
	
	/**
	 * Tests executing a command on an issue in the list
	 */
	@Test
	public void testExecuteCommand() {
        IssueManager instance = IssueManager.getInstance();

		instance.loadIssuesFromFile("test-files/issue1.txt");
        
		Command c = new Command (CommandValue.ASSIGN, "owner", null, "assigned onwer"); 

        instance.executeCommand(instance.getIssueById(1).getIssueId(), c);
        
        assertEquals("Working", instance.getIssueById(1).getStateName());
        
        
	}
	
}

