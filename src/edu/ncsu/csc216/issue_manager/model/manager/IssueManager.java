package edu.ncsu.csc216.issue_manager.model.manager;

import java.util.ArrayList;

import edu.ncsu.csc216.issue_manager.model.command.Command;
import edu.ncsu.csc216.issue_manager.model.io.IssueReader;
import edu.ncsu.csc216.issue_manager.model.io.IssueWriter;
import edu.ncsu.csc216.issue_manager.model.issue.Issue;
import edu.ncsu.csc216.issue_manager.model.issue.Issue.IssueType;


/**
 * The IssueManager Class controls the creation of many issue lists and can alter the list of issues. 
 * There are methods to add issues to list, delete from list, or create a new list.
 * You can also save this issue list to a file, load issues from a file, or get
 * the list as an array.
 * IssueList has one field a issueList object for the list of issues
 * @author Austin Warren
 */
public class IssueManager {
	
	/** An IssueList object field for a list of Issues */
	private IssueList issueList;
	
	/** An single instance of IssueManager */
	private static volatile IssueManager singleton; 
	
	/**
	 * Conctructor for IssueManager
	 */
	private IssueManager() {
		issueList = new IssueList();
	}
	
	/**
	 * Method used to get the instance of IssueManager for the GUI class
	 * Uses the Singleton pattern.
	 * @return IssueManager a issue mananger for the GUI
	 */
	public static IssueManager getInstance() {
		if (singleton == null) {
            synchronized(IssueManager.class) {
                if (singleton == null) {
                	singleton = new IssueManager();
                }
            }
        }
        return singleton;
	}
	
	/**
	 * Writes/saves the given list of Issues to the desired output file 
	 * @param filename a string for the file's name to output the list of Issues to
	 */
	public void saveIssuesToFile(String filename) {
		ArrayList<Issue> exportedIssues = issueList.getIssues();
		IssueWriter.writeIssuesToFile(filename, exportedIssues);
	}

	/**
	 * Method that will load Isses from an input file and store into a list of issues.
	 * @param filename a string value for the name of file in which 
	 * issues are to be read from
	 */
	public void loadIssuesFromFile(String filename) {
		issueList.addIssues(IssueReader.readIssuesFromFile(filename));
	}
	
	/**
	 * Method that will create a new IssueList using the Issue Manager 
	 */
	public void createNewIssueList() {
		issueList = new IssueList();
	}
	
	/**
	 * Method that will get populate a 2D array with issue information
	 * @return a 2D Object array that is used to populate the IssueTableModel	 
	 */
	public Object[][] getIssueListAsArray() {
		ArrayList<Issue> issues = new ArrayList<>(issueList.getIssues());
		Object[][] array = new Object[issues.size()][4];
		for (int i = 0; i < issues.size(); i++) {
			array[i][0] = issues.get(issues.size() - i - 1).getIssueId();
			array[i][1] = issues.get(issues.size() - i - 1).getStateName();
			array[i][2] = issues.get(issues.size() - i - 1).getIssueType();
			array[i][3] = issues.get(issues.size() - i - 1).getSummary();
		}
		return array;
	}
	
	/**
	 * Method that will get populate a 2D array with issue information using the issues type
	 * @param type a string value that corresponds to an issues type
	 * @return a 2D Object array that is used to populate the IssueTableModel	 
	 */
	public Object[][] getIssueListAsArrayByIssueType(String type) {
		ArrayList<Issue> issuesType = new ArrayList<>(issueList.getIssuesByType(type));
		Object[][] array = new Object[issuesType.size()][4];
		
		for (int i = 0; i < issuesType.size(); i++) {
			array[i][0] = issuesType.get(issuesType.size() - i - 1).getIssueId();
			array[i][1] = issuesType.get(issuesType.size() - i - 1).getStateName();
			array[i][2] = issuesType.get(issuesType.size() - i - 1).getIssueType();
			array[i][3] = issuesType.get(issuesType.size() - i - 1).getSummary();
		}
		return array;
	}
	
	/**
	 * Method that will get an Issue using an id.
	 * @param id an integer that corresponds to an issue
	 * @return an Issue by its corresponding id 
	 */
	public Issue getIssueById(int id) {
		return issueList.getIssueById(id);
	}
	
	/**
	 * Method will execute a command on an issue using a users command
	 * @param id an integer value of an issue in the list to be commanded 
	 * @param command a Command that is used to execute on an issue
	 */
	public void executeCommand(int id, Command command) {
		issueList.executeCommand(id, command);
	}
	
	/**
	 * Removes an issue from the issue list using an id
	 * @param id an integer value corresponding to an issue to 
	 * remove from the list of issues
	 */
	public void deleteIssueById(int id) {
		issueList.deleteIssueById(id);
	}
	
	/**
	 * This method adds an issue to a list using its type, summary and a note
	 * @param issueType a IssueType for the construction of the added issue object
	 * @param summary a string value for the summary of the added issue object
	 * @param note a string value for a note of the issue added objec
	 */
	public void addIssueToList(IssueType issueType, String summary, String note) {
		issueList.addIssue(issueType, summary, note);
	}
	
	
}
