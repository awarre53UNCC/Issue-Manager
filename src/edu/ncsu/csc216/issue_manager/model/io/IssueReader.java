package edu.ncsu.csc216.issue_manager.model.io;

import java.io.FileInputStream;


import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

import edu.ncsu.csc216.issue_manager.model.issue.Issue;

/**
 * The IssueReader class handles the input side of the IO package in which it contains two methods,
 * readIssuesFromFile and processIssue which will parse through a file for issues.
 * The constructor will create an issue object from the file input recieved from the file input methods.
 * Issues read from the file will be stored in a ArrayList 
 * @author Austin Warren
 */
public class IssueReader {
	 
	/**
	 * Method that will create a scanner over a file and parse through each line of the file 
	 * creating issues and adding them to an array.
	 * @param fileName a string value for the name of file in which issues are to be read from
	 * @return an ArrayList of issues that are read from file input
	 * @throws IllegalArgumentException if file cannot be processed 
	 */
     public static ArrayList<Issue> readIssuesFromFile(String fileName) {
    	 try {
			Scanner fileReader = new Scanner(new FileInputStream(fileName));
			ArrayList<Issue> issues = new ArrayList<Issue>();
			fileReader.useDelimiter("\\r?\\n?[*]");
			try {
				while(fileReader.hasNext()) {
					String currentIssue = fileReader.next();
					Scanner in = new Scanner(currentIssue);
					in.useDelimiter(",");

					Issue issue;
						
					int id;
					id = in.nextInt();
					
					String state;
					state = in.next();
										
					String type;
					type = in.next();
					
					String summary;
					summary = in.next();
					
					String owner;
					owner = in.next();
					
					boolean confirmed;
					confirmed = in.nextBoolean();

					String resolution;
					resolution = in.next();
					int indexOfNewLine = resolution.indexOf('\n');	                
					String resolution2 = resolution.substring(0, indexOfNewLine).trim();
					
					
					ArrayList<String> notes = new ArrayList<String>();
					
					int indexOfDash = currentIssue.indexOf('-');	                
	                	                
					String currentNotes = currentIssue.substring(indexOfDash);
					
					String currentNotes2 = currentNotes.substring(1).trim();	

					
					String[] notesArray = currentNotes2.split("\\r?\\n?[-]");
					
					for (int i = 0; i < notesArray.length; i++) {
			            notesArray[i] = notesArray[i].trim();
			            
					}
					for (int i = 0; i < notesArray.length; i++) {
			            notes.add(notesArray[i]);
					}
					
					for (int i = 0; i < notesArray.length; i++) {
						if (notes.get(i).contains("\r")) {
							String[] notesArray2 = notes.get(i).split("\\r\n");
							String combined = notesArray2[0] + "\n" + notesArray2[1];
							notes.remove(i);
							notes.add(i, combined);
						}
					}
					
					issue = new Issue(id, state, type, summary, owner, confirmed, resolution2, notes);
					issues.add(issue);

					in.close();
				}	
			} catch (Exception e) {
				throw new IllegalArgumentException("Unable to load file.");
			}
			return issues;
			
		} catch (FileNotFoundException e) {
			throw new IllegalArgumentException("Unable to load file.");
		}
    	 
     }
     

}