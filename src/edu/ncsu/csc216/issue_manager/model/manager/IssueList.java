package edu.ncsu.csc216.issue_manager.model.manager;

import java.util.ArrayList;

import edu.ncsu.csc216.issue_manager.model.command.Command;
import edu.ncsu.csc216.issue_manager.model.issue.Issue;
import edu.ncsu.csc216.issue_manager.model.issue.Issue.IssueType;

/**
 * The IssueList Class is used create a list of issues, can get Issues, 
 * add Issues, and delete Issues from the ArrayList of Issues.
 * IssueList has two fields a counter for the list and the ArrayList itself
 * @author Austin Warren
 */
public class IssueList {
	
	/** An integer for lists counter. */
	private int counter;
	
	/** An Array List of Issues */
	private ArrayList<Issue> issues;
	
	/** 
	 * IssueList constructor
	 */
	public IssueList() {
		issues = new ArrayList<>();
		counter = 1;
	}
	
	/**
	 * This method adds an issue to IssueList using its type, summary and a note
	 * @param issueType a IssueType for the construction of the added issue object
	 * @param summary a string value for the summary of the added issue object
	 * @param note a string value for a note of the issue added objec
	 * @return an integer representing the id of the issue added to the list
	 */
	public int addIssue(IssueType issueType, String summary, String note) {
		int id;
		Issue issue = new Issue(counter, issueType, summary, note);
		
		issues.add(issue);
		id = counter;
		counter++;
		return id;
	}
	
	/**
	 * This method adds a list of issues to IssueList 
	 * @param addedIssues a list of Issues to be added
	 */
	public void addIssues(ArrayList<Issue> addedIssues) {
		issues = new ArrayList<>();
		if (addedIssues.size() > 0) {
	        int z = 0;
			for (int i = 0; i < addedIssues.size(); i++) {
				for (int j = 0; j < i; j++) {
					if (addedIssues.get(i).getIssueId() == addedIssues.get(j).getIssueId()) {
						z = i;
					}
				}
			}
			if (z != 0) {
				addedIssues.remove(z);
			}
			
			for (int i = 0; i < addedIssues.size(); i++) {
				int index = 0;
			    Issue addedIssue = addedIssues.get(i);
			    while (index < addedIssues.size() && addedIssues.get(index).getIssueId() > addedIssue.getIssueId()) {
			    	index += 1;
			    	}
			    issues.add(index, addedIssue);

			}
 
		    counter = issues.get(0).getIssueId();
		    counter += 1;
		}
	}
	
	/**
	 * Gets the full list of issues that have been added to the list
	 * @return the current list of issues 
	 */
	public ArrayList<Issue> getIssues() {
		if (this.issues == null) {
			return null;
		}
		else {
			return this.issues;
		}
	}
	
	/**
	 * Gets the full list of issues that have been added to the list by their type, 
	 * enhancement list, or bug list
	 * @param type a string value to determine the type of the list returned 
	 * @return the current list of issues with the corresponding type 
	 */
	public ArrayList<Issue> getIssuesByType(String type) { 
		if (issues.size() > 0) {
		
			if ("Bug".equals(type)) {
				ArrayList<Issue> bugs = new ArrayList<>();
				for (int i = 0; i < issues.size(); i++) {
					if (issues.get(i).getIssueType().equals("Bug")) {
						bugs.add(issues.get(i));
					}
				}
				return bugs;
			}
			else if ("Enhancement".equals(type)) {
				ArrayList<Issue> enhancements = new ArrayList<>();
				for (int i = 0; i < issues.size(); i++) {
					if (issues.get(i).getIssueType().equals("Enhancement")) {
						enhancements.add(issues.get(i));
					}
				}
				return enhancements;
			}
			else {
				throw new IllegalArgumentException();
			}
			
		}
		else {
			throw new IllegalArgumentException();
		}
	}
	
	/**
	 * Gets an issue from the issue list using an id
	 * @param id an integer value corresponding to an issue 
	 * to get from the list of issues
	 * @return the Issue with the corresponding id 
	 */
	public Issue getIssueById(int id) {
		if (issues.size() > 0) {
			for (int i = 0; i < issues.size(); i++) {
				if (id == issues.get(i).getIssueId()) {
					return issues.get(i);
				}
			}
		}
		return null;
	}
	
	/**
	 * Method will execute a command on an issue using a users command
	 * @param id an integer value of an issue in the list to be commanded 
	 * @param command a Command that is used to execute on an issue
	 */
	public void executeCommand(int id, Command command) {
		if (issues.size() > 0) {
			Issue issue = getIssueById(id);
			issue.update(command);
		}
	}
	
	/**
	 * Removes an issue from the issue list using an id
	 * @param id an integer value corresponding to an issue to 
	 * remove from the list of issues
	 */
	public void deleteIssueById(int id) {
		if (issues.size() > 0) {
			for (int i = 0; i < issues.size(); i++) {
				if (id == issues.get(i).getIssueId()) {
					issues.remove(i);
					break;
				}
			}
		}
		counter--;
			
	}
}

