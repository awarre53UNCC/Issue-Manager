package edu.ncsu.csc216.issue_manager.model.command;

/**
 * The Command class creates objects that encapsulate user actions (or transitions) 
 * that cause the state of a Issue to update.
 * This class includes two inner classes (enumerations), 
 * a constructor to create a Command Object, and getters for fields.
 * @author Austin Warren
 */
public class Command {
	
	/**
	 * Enumeration representing the five possible commands that a user can make for the Issue Manager program
	 * There are 5 commands, assign, confirm, resolve, verify, or reopen an issue.
	 */
	public enum CommandValue {
		/**
		 * Enumeration of CommandValue
	     * Represents a command to assign a worker to an issue
	     */
		ASSIGN, 
		/**
		 * Enumeration value of CommandValue
	     * Represents a command to confirm a bug
	     */
		CONFIRM,
		/**
		 * Enumeration value of CommandValue
	     * Represents a command to resolve a issue with its respective resolution
	     */
		RESOLVE,
		
		/**
		 * Enumeration value of CommandValue
	     * Represents a command to verify an issue moving it to the closed state
	     */
		VERIFY, 
		/**
		 * Enumeration value of CommandValue
	     * Represents a command to reopen an issue from the closed state to the working state
	     */
		REOPEN
	}
	
	/**
	 * Enumeration representing the four possible ways a user can resolve an issue.
	 * A issue can be resolved in 4 ways, Fixed, Duplicate, WontFix, or WorksForMe.
	 */
	public enum Resolution {
		/**
		 * Enumeration value of Resolution
	     * Represents a resolution of a fixed issue
	     */
		FIXED, 
		/**
		 * Enumeration value of Resolution
	     * Represents a duplicate of another issue
	     */
		DUPLICATE, 
		/**
		 * Enumeration value of Resolution
	     * Represents a resolution for a issue that will not be fixed
	     */
		WONTFIX, 
		/**
		 * Enumeration value of Resolution
	     * Represents a resolution for a issue that works (a misinterpreted issue) 
	     */
		WORKSFORME
	}
	
	/** A constant string value for an issue resoltion as to be fixed. */
	public static final String R_FIXED = "Fixed";
	
	/** A constant string value for an issue's resoltion as a duplicate of another issue. */
	public static final String R_DUPLICATE = "Duplicate";

	/** A constant string value for an issue resoltion as to not be fixed. */
	public static final String R_WONTFIX = "WontFix";
	
	/** A constant string value for an issue resoltion for when the issue works for the developer. */
	public static final String R_WORKSFORME = "WorksForMe";
	
	/** A string value for owner's ID. */
	private String ownerId;
	
	/** A string value for an issue's note. */
	private String note;
	
	/** A CommandValue for an issue. */
	private CommandValue c;

	/** A Resolution for an issue. */
	private Resolution r;
	
	/**
	 * Constructs a Command object with values for fields c, ownerId, r, and note
	 * @param c a commandValue for construction of command object
	 * @param ownerId a string value for construction of command object
	 * @param r a resolution for construction of command object
	 * @param note a string value for construction of command object
	 * @throws IllegalArgumentException if any infomation in the command is invalid
	 * such as a null command value, a command value of assign with a null ownerID, 
	 * a command value of resolve with a null resolution, or a empty/null note 
	 */
	public Command(CommandValue c, String ownerId, Resolution r, String note) {
		if (c == null) {
			throw new IllegalArgumentException("Invalid information.");
		}
		else if (c == CommandValue.ASSIGN && (ownerId == null || "".equals(ownerId))) {
			throw new IllegalArgumentException("Invalid information.");
		}
		else if (c == CommandValue.RESOLVE && r == null) {
			throw new IllegalArgumentException("Invalid information.");
		}
		else if (note == null || "".equals(note)) {
			throw new IllegalArgumentException("Invalid information.");
		}
		this.c = c;	
		this.ownerId = ownerId;
		this.r = r;
		this.note = note;
	}
	
	/**
	 * Using the CommandValue enumeration, this method is a getter for the issue's command.
	 * @return the command value of the issue
	 */
	public CommandValue getCommand() {
		return c;
	}
	
	/**
	 * This method is a getter for the ownerId string of the current issue.
	 * @return a string value for the ownerID of the issue
	 */
	public String getOwnerId() {
		return ownerId;
	}
	
	/**
	 * Using the Resolution enumeration, this method is a getter for the issue's resolution.
	 * @return the resolution of the issue
	 */
	public Resolution getResolution() {
		return r;
	}
	
	/**
	 * This method is a getter for the note of the current issue.
	 * @return a string value for the note of the issue
	 */
	public String getNote() {
		return note.trim();
	}

}
