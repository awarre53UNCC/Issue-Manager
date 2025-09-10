package edu.ncsu.csc216.issue_manager.model.issue;

import java.util.ArrayList;


import edu.ncsu.csc216.issue_manager.model.command.Command;
import edu.ncsu.csc216.issue_manager.model.command.Command.CommandValue;
import edu.ncsu.csc216.issue_manager.model.command.Command.Resolution;

/**
 * Class to set issue information, such as issueId, summary, owner, confirmed, type, 
 * resolution, notes, and state, which are all the fields of issue.
 * Issue has 2 constructors, 1 with 4 paramters: id, issueType, summary, and notes
 * The other Issue constructor uses 8 parameters: id, state, issueType, summary, 
 * owner, confirmed, resolution, and notes
 * Methods contain getters/setters for fields, update to command, toString, 
 * and a private addNote method.
 * Lastly there are 6 inner classes for states, 1 inner enumeration, and 1 inner interface.
 * @author Austin Warren
 */
public class Issue {
	
	/**
	 * Enumeration representing the two possible issue types that a issue can be
	 * There are 2 Issue Types an issue can be, either an Enhancement, or a bug.
	 */
	public enum IssueType {
		/**
		 * Enumeration of IssueType
	     * Represents an Enhancement as the issue type.
	     * An Enhancement issue represents a new feature to be improved.
	     */
		ENHANCEMENT,
		/**
		 * Enumeration of IssueType
	     * Represents a Bug as the issue type.
	     * An Bug issue represents a feature that is causing problems.
	     */
		BUG	
	}
	
	/**
	 * Concrete class that represents the "new" state of the Issue Manager
	 * Implements the interface IssueState and contains methods to update the state
	 * when given a command and a method to return the states name
	 * @author Austin Warren
	 */
	public class NewState implements IssueState {
		
		/**
		 * A private constructor to control the instantiation of the NewState class
		 */
		private NewState() {
			state = newState;
		}
		
		/**
		 * Method will update the state using a users command
		 * @param command a Command that is used to update the state
		 * @throws UnsupportedOperationException if the command dosen't exist in new state
		 */
		public void updateState(Command command) {
			if (command.getCommand() == CommandValue.ASSIGN && getIssueType() == I_ENHANCEMENT) {
				state = new WorkingState();
				setOwner(command.getOwnerId());
				addNote(command.getNote().trim());
			}
			else if (getIssueType() == I_BUG & command.getCommand() == CommandValue.CONFIRM) {
				setConfirmed(true);
				state = new ConfirmedState();
				addNote(command.getNote().trim());
			}
			else if (command.getCommand() == CommandValue.RESOLVE) {
				if (getIssueType() == I_ENHANCEMENT && command.getResolution() == Resolution.WORKSFORME) {
			        throw new UnsupportedOperationException();
			    }
				if (getIssueType() == I_BUG && command.getResolution() == Resolution.FIXED) {
			        throw new UnsupportedOperationException();
			    }
				if (getIssueType() == I_ENHANCEMENT && command.getResolution() == Resolution.FIXED) {
			        throw new UnsupportedOperationException();
			    }
				resolution = command.getResolution();
				state = new ClosedState(); 
				addNote(command.getNote().trim());
			}
			else {
				throw new UnsupportedOperationException();
			}
		}
		
		/**
		 * Getter method to get the states name to return a string
		 * @return a string value of states name
		 * @throws UnsupportedOperationException if the command dosen't exist in new state
		 */
		public String getStateName() {
			if (state instanceof WorkingState) {
				return WORKING_NAME;
			}
			else if (state instanceof ConfirmedState) {
				return CONFIRMED_NAME;
			}
			else if (state instanceof ClosedState) {
				return CLOSED_NAME;
			}
			else {
				throw new UnsupportedOperationException();
			}
		}
		
	}
	
	/**
	 * Concrete class that represents the "working" state of the Issue Manager
	 * Implements the interface IssueState and contains methods to update the state
	 * when given a command and a method to return the states name
	 * @author Austin Warren
	 */
	public class WorkingState implements IssueState {
		
		/**
		 * A private constructor to control the instantiation of the WorkingState class
		 */
		private WorkingState() {
			state = workingState;
		}
		
		/**
		 * Method will update the state using a users command
		 * @param command a Command that is used to update the state
		 * @throws UnsupportedOperationException if the command dosen't exist in working state

		 */
		public void updateState(Command command) {
			if (command.getCommand() == CommandValue.RESOLVE && 
					command.getResolution() == Resolution.FIXED) {
				state = new VerifyingState();
				resolution = command.getResolution();
				addNote(command.getNote().trim());

			}
			else if (command.getCommand() == CommandValue.RESOLVE && 
					command.getResolution() != Resolution.FIXED){
				if (command.getResolution() == Resolution.WORKSFORME && getIssueType() != I_BUG) {
					throw new UnsupportedOperationException();
				}
				state = new ClosedState();
				resolution = command.getResolution();
				addNote(command.getNote().trim());
			}
			
			else {
				throw new UnsupportedOperationException();
			}
			
		}
		
		/**
		 * Getter method to get the states name to return a string
		 * @return a string value of states name
		 * @throws UnsupportedOperationException if the command dosen't exist in working state

		 */
		public String getStateName() {
			if (state instanceof VerifyingState) {
				return VERIFYING_NAME;
			}
			else if (state instanceof ClosedState) {
				return CLOSED_NAME;
			}
			else {
				throw new UnsupportedOperationException();
			}
		}
		
	}
	
	/**
	 * Concrete class that represents the "confirmed" state of the Issue Manager
	 * Implements the interface IssueState and contains methods to update the state
	 * when given a command and a method to return the states name
	 * @author Austin Warren
	 */
	public class ConfirmedState implements IssueState {

		/**
		 * A private constructor to control the instantiation of the ConfirmedState class
		 */
		private ConfirmedState() {
			state = confirmedState;
		}
		
		/**
		 * Method will update the state using a users command
		 * @param command a Command that is used to update the state
		 * @throws UnsupportedOperationException if the command dosen't exist in confirmed state
		 */
		public void updateState(Command command) {
			
			if (command.getCommand() == CommandValue.ASSIGN) {
				state = new WorkingState();
				setOwner(command.getOwnerId());
				addNote(command.getNote().trim());

			}
			else if (command.getCommand() == CommandValue.RESOLVE && 
					command.getResolution() == Resolution.WONTFIX) {
				resolution = command.getResolution();
				state = new ClosedState();
				addNote(command.getNote().trim());
			}
			
			else {
				throw new UnsupportedOperationException();
			}
		}
		
		/**
		 * Getter method to get the states name to return a string
		 * @return a string value of states name
		 * @throws UnsupportedOperationException if the command dosen't exist in confirmed state

		 */
		public String getStateName() {
			if (state instanceof WorkingState) {
				return WORKING_NAME;
			}
			else if (state instanceof ClosedState) {
				return CLOSED_NAME;
			}
			else {
				throw new UnsupportedOperationException();
			}
		}
		
	}
	
	/**
	 * Concrete class that represents the "verifying" state of the Issue Manager
	 * Implements the interface IssueState and contains methods to update the state
	 * when given a command and a method to return the states name
	 * @author Austin Warren
	 */
	public class VerifyingState implements IssueState {
		
		/**
		 * A private constructor to control the instantiation of the VerifyingState class
		 */
		private VerifyingState() {
			state = verifyingState;
		}
		
		/**
		 * Method will update the state using a users command
		 * @param command a Command that is used to update the state
		 * @throws UnsupportedOperationException if the command dosen't exist in verifying state

		 */
		public void updateState(Command command) {
			
			if (command.getCommand() == CommandValue.VERIFY) {
				state = new ClosedState();
				addNote(command.getNote().trim());
			}
			else if (command.getCommand() == CommandValue.REOPEN) {
				state = new WorkingState();
				resolution = null;
				addNote(command.getNote().trim());
			}
			else {
				throw new UnsupportedOperationException();
			}
			
		}
		
		/**
		 * Getter method to get the states name to return a string
		 * @return a string value of states name
		 * @throws UnsupportedOperationException if the command dosen't exist in verifying state

		 */
		public String getStateName() {
			if (state instanceof ClosedState) {
				return CLOSED_NAME;
			}
			else if (state instanceof WorkingState) {
				return WORKING_NAME;
			}
			else {
				throw new UnsupportedOperationException();
			}
		}
		
	}
	
	/**
	 * Concrete class that represents the "closed" state of the Issue Manager
	 * Implements the interface IssueState and contains methods to update the state
	 * when given a command and a method to return the states name
	 * @author Austin Warren
	 */
	public class ClosedState implements IssueState {

		/**
		 * A private constructor to control the instantiation of the ClosedState class
		 */
		private ClosedState() {
			state = closedState;
		}
		
		/**
		 * Method will update the state using a users command
		 * @param command a Command that is used to update the state
		 * @throws UnsupportedOperationException if the command dosen't exist in closed state
		 */
		public void updateState(Command command) {
			
			if (command.getCommand() == CommandValue.REOPEN && 
					getIssueType() == I_ENHANCEMENT && getOwner() != null) {
				state = new WorkingState();
				resolution = null;
				addNote(command.getNote().trim());
			}
			else if (command.getCommand() == CommandValue.REOPEN && 
					getIssueType() == I_BUG &&
					getOwner() == null && confirmed) {
				state = new ConfirmedState();
				resolution = null;
				addNote(command.getNote().trim());
			}
			else if (command.getCommand() == CommandValue.REOPEN && 
					getIssueType() == I_BUG && 
					getOwner() != null && confirmed) {
				state = new WorkingState();
				resolution = null;
				addNote(command.getNote().trim());
			}
			else if (command.getCommand() == CommandValue.REOPEN && 
					getOwner() == null && !confirmed) {
				state = new NewState();
				resolution = null;
				addNote(command.getNote().trim());
			}
			else {
				throw new UnsupportedOperationException();
			}
		}
		
		/**
		 * Getter method to get the states name to return a string
		 * @return a string value of states name
		 * @throws UnsupportedOperationException if the command dosen't exist in closed state 
		 */
		public String getStateName() {
			if (state instanceof WorkingState) {
				return WORKING_NAME;
			}
			else if (state instanceof ConfirmedState) {
				return CONFIRMED_NAME;
			}
			else if (state instanceof NewState) {
				return NEW_NAME;
			}
			else {
				throw new UnsupportedOperationException();
			}
		}
		
	}
	
	/**
	 * Interface for states in the Issue State Pattern.  All 
	 * concrete issue states must implement the IssueState interface.
	 * The IssueState interface should be a private interface of the 
	 * Issue class.
	 * 
	 * @author Dr. Sarah Heckman (sarah_heckman@ncsu.edu) 
	 */
	private interface IssueState {
		
		/**
		 * Update the Issue based on the given Command.
		 * An UnsupportedOperationException is throw if the Command
		 * is not a valid action for the given state.  
		 * @param command Command describing the action that will update the Issue's
		 * state.
		 * @throws UnsupportedOperationException if the Command is not a valid action
		 * for the given state.
		 */
		void updateState(Command command);
		
		/**
		 * Returns the name of the current state as a String.
		 * @return the name of the current state as a String.
		 */
		String getStateName();

	}
	
	/** A constant string value for an issue of type enhancement. */
	public static final String I_ENHANCEMENT = "Enhancement";
	
	/** A constant string value for an issue of type bug. */
	public static final String I_BUG = "Bug";
	
	/** A string value for an issues ID. */
	private int issueID;
	
	/** A string value for an issues summary. */
	private String summary;
	
	/** A string value for an issues owner. */
	private String owner;
	
	/** A boolean value for whether an issue has been confirmed. */
	private boolean confirmed;
	
	/** A IssueType for an issues type (Bug or enhancement). */
	private IssueType type;
	
	/** A Resolution for an issues resolution. */
	private Resolution resolution;
	
	/** An array list for an issues notes. */
	private ArrayList<String> notes = new ArrayList<>();;
	
	/** A constant string value for an issue of new state. */
	public static final String NEW_NAME = "New";
	
	/** A constant string value for an issue of working state. */
	public static final String WORKING_NAME = "Working";
	
	/** A constant string value for an issue of confirmed state. */
	public static final String CONFIRMED_NAME = "Confirmed";
	
	/** A constant string value for an issue of verifying state. */
	public static final String VERIFYING_NAME = "Verifying";
	
	/** A constant string value for an issue of closed state. */
	public static final String CLOSED_NAME = "Closed";
	
	/** A NewState for an issue of new state. */
	private NewState newState;
	
	/** A WorkingState for an issue of working state. */
	private WorkingState workingState; 
	
	/** A ConfirmedState for an issue of confirmed state. */
	private ConfirmedState confirmedState;
	
	/** A VerifyingState for an issue of verifying state. */
	private VerifyingState verifyingState;
	
	/** A ClosedState for an issue of closed state. */
	private ClosedState closedState;
	
	/** An IssueState for an issue of a certain state. */
	private IssueState state; 
	
	/** Constructs a Issue object with values for fields id, issueType, summary, and note
	 * @param id a integer for the id of the issue object
	 * @param issueType a IssueType for the construction of the issue object
	 * @param summary a string value for the summary of the issue object
	 * @param note a string value for a note of the issue object
	 * @throws IllegalArgumentException if the issue paramaters don't comply with the FSM
	 */
	public Issue(int id, IssueType issueType, String summary, String note) {
		
		this.newState = new NewState();
	    this.workingState = new WorkingState();
	    this.confirmedState = new ConfirmedState();
	    this.verifyingState = new VerifyingState();
	    this.closedState = new ClosedState();
	    
		this.state = newState;
		
		setIssueId(id);
		setIssueType(String.valueOf(issueType));
		setSummary(summary);
		if (note == null || note.isEmpty()) {
			throw new IllegalArgumentException("Issue cannot be created.");
		}
		setNotes(notes);
		addNote(note);
		this.owner = null;
		this.confirmed = false;
		this.resolution = null;	
	}
	
	/** Constructs a Issue object with values for fields id, state, issueType, 
	 * summary, owner, confirmed, resolution and notes.
	 * @param id a integer for the id of issue object
	 * @param state a string value for the state of the issue object
	 * @param issueType a IssueType for the construction of issue object
	 * @param summary a string value for the summary of issue object
	 * @param owner a string value for the owner of the issue object
	 * @param confirmed a boolan value for whether the issue object is confirmed
	 * @param resolution a string value for the resolution status of the issue object
	 * @param notes an array list for a series of notes for the issue object
	 * @throws IllegalArgumentException if the issue paramaters don't comply with the FSM
	 */
	public Issue(int id, String state, String issueType, String summary, String owner, 
			boolean confirmed, String resolution, ArrayList<String> notes) {
		
		this.newState = new NewState();
	    this.workingState = new WorkingState();
	    this.confirmedState = new ConfirmedState();
	    this.verifyingState = new VerifyingState();
	    this.closedState = new ClosedState();
	    
	    String resolution2;
	    if (resolution == null) {
	    	resolution2 = "";
	    }
	    else {
	    	resolution2  = resolution;
	    }
	    
	    if (owner == null) {
			throw new IllegalArgumentException("Issue cannot be created.");
		}
	    
	    else if ("Enhancement".equals(issueType) && confirmed) {
			throw new IllegalArgumentException("Issue cannot be created.");
		}
	    
	    else if (notes == null || notes.isEmpty()) {
	    	throw new IllegalArgumentException("Issue cannot be created.");
	    }
		
	    else if ("Enhancement".equals(issueType) && "WorksForMe".equals(resolution2)) {
			throw new IllegalArgumentException("Issue cannot be created.");
        }
	    
		else if (("Working".equals(state) || "Verifying".equals(state)) && owner.isEmpty()) {
			throw new IllegalArgumentException("Issue cannot be created.");
        }
	    
		else if ("Working".equals(state) && "Bug".equals(issueType) && !confirmed) {
			throw new IllegalArgumentException("Issue cannot be created.");
        }
	    
		else if ("Confirmed".equals(state) && !resolution2.isEmpty()) {
            throw new IllegalArgumentException("Issue cannot be created.");
		}
		
		else if ("Verifying".equals(state) && "Bug".equals(issueType) && !confirmed) {
            throw new IllegalArgumentException("Issue cannot be created.");
        }
		else if ("Verifying".equals(state) && "Bug".equals(issueType)  && resolution2.isEmpty()) {
            throw new IllegalArgumentException("Issue cannot be created.");
		}
		else if ("Verifying".equals(state) && !"Fixed".equals(resolution2)) {
            throw new IllegalArgumentException("Issue cannot be created.");
		}
		else if ("Closed".equals(state) && resolution2.isEmpty()) {
            throw new IllegalArgumentException("Issue cannot be created.");
		}
		
	    		
		setIssueId(id);
		setState(state);
		setIssueType(String.valueOf(issueType));
		setSummary(summary);
		setOwner(owner);
		setConfirmed(confirmed);
		setResolution(resolution);
		setNotes(notes);
	}
	
	/**
	 * Sets the issue's Id for an issue
	 * @param id an integer value for an issue's id
	 * @throws IllegalArgumentException if the id is less than one
	 */
	private void setIssueId(int id) {
		if (id < 1) {
			throw new IllegalArgumentException("Issue cannot be created.");
		}
		this.issueID = id;
	}
	
	/**
	 * Sets the issue's state for an issue
	 * @param state a string value for an issue's state
	 * @throws IllegalArgumentException if the issue state is invalid
	 */
	private void setState(String state) {
		
		if (state.equals(NEW_NAME)) {
			this.state = new NewState();
			
		}
		else if (state.equals(WORKING_NAME)) {
			this.state = new WorkingState();
		}
		else if (state.equals(CONFIRMED_NAME)) {
			this.state = new ConfirmedState();
		}
		else if (state.equals(VERIFYING_NAME)) {
			this.state = new VerifyingState();
		}
		else if (state.equals(CLOSED_NAME)) {
			this.state = new ClosedState();
		}
		else {
			throw new IllegalArgumentException("Issue cannot be created.");
		}
		
	}
	
	/**
	 * Sets the issue's type for an issue
	 * @param issueType a string value for an issue's type
	 * @throws IllegalArgumentException if the issue type isn't bug or enhancement
	 */
	private void setIssueType(String issueType) {
		if (I_BUG.toLowerCase().equals(issueType.toLowerCase())) {
			this.type = IssueType.BUG;
		}
		else if (I_ENHANCEMENT.toLowerCase().equals(issueType.toLowerCase())) {
			this.type = IssueType.ENHANCEMENT;
		}
		else {
			throw new IllegalArgumentException("Issue cannot be created.");
		}
	
	}
	
	/**
	 * Sets the issue's summary for an issue
	 * @param summary a string value for an issue's summary
	 * @throws IllegalArgumentException if the issue summary is empty or null
	 */
	private void setSummary(String summary) {
		if (summary == null || summary.isEmpty()) {
			throw new IllegalArgumentException("Issue cannot be created.");
		}
		this.summary = summary;
	}
	
	/**
	 * Sets the issue's owner for an issue
	 * @param owner a string value for an issue's owner
	 */
	private void setOwner(String owner) {
		if ("".equals(owner)) {
			this.owner = null;
		}
		else {
			this.owner = owner;
		}
		
	}
	
	/**
	 * Sets the issue's confirmed status for an issue
	 * @param confirmed a boolean value for whether an issue is confirmed
	 */
	private void setConfirmed(boolean confirmed) {
		if (I_BUG.equals(getIssueType())) {
			this.confirmed = confirmed;
		}
		else {
			this.confirmed = false;
		}
	}
	
	/**
	 * Sets the issue's resolution for an issue
	 * @param resolution a string value for an issue's resolution
	 */
	private void setResolution(String resolution) {
		if ("Fixed".equals(resolution)) {
			this.resolution = Resolution.FIXED;
		}
		else if ("WontFix".equals(resolution)) {
			this.resolution = Resolution.WONTFIX;
		}
		else if ("Duplicate".equals(resolution)) {
			this.resolution = Resolution.DUPLICATE;
		}
		else if ("WorksForMe".equals(resolution)) {
			this.resolution = Resolution.WORKSFORME;
		}
		else {
			this.resolution = null;
		}
		
		
	}
	
	/**
	 * Sets the issue's note list for an issue
	 * @param notes an array list for an issue's notes
	 */
	private void setNotes(ArrayList<String> notes) {
		this.notes = notes;
	}
	
	/**
	 * This method is a getter for the id of the current issue.
	 * @return an integer for an issues ID
	 */
	public int getIssueId() {
		return this.issueID;
	}
	
	/**
	 * This method is a getter for the state of the current issue.
	 * @return a string value for an issue's state
	 */
	public String getStateName() {
		if (state instanceof NewState) {
	        return NEW_NAME;
	    } 
		else if (state instanceof WorkingState) {
	        return WORKING_NAME;
	    } 
		else if (state instanceof ConfirmedState) {
	        return CONFIRMED_NAME;
	    }
		else if (state instanceof VerifyingState) {
	        return VERIFYING_NAME;
	    } 
		else if (state instanceof ClosedState) {
	        return CLOSED_NAME;
	    } 
	    else {
	    	return "";
	    }
	    
	}
	
	/**
	 * This method is a getter for the type of the current issue.
	 * @return a string value for an issues type
	 */
	public String getIssueType() {
		if (this.type == IssueType.BUG) {
			return I_BUG; 
		}
		else  {
			return I_ENHANCEMENT;
		}
	}
	
	/**
	 * This method is a getter for the resolution of the current issue.
	 * @return a string value for an issues resolution
	 */
	public String getResolution() {
		if (this.resolution == Resolution.FIXED) {
			return "Fixed";
		}
		else if (this.resolution == Resolution.WONTFIX) {
			return "WontFix";
		}
		else if (this.resolution == Resolution.DUPLICATE) {
			return "Duplicate";
		}
		else if (this.resolution == Resolution.WORKSFORME){
			return "WorksForMe";
		}
		else {
			return null;
		}
	}
	
	/**
	 * This method is a getter for the ownwer of the current issue.
	 * @return a string value for an issues owner
	 */
	public String getOwner() {
		if (this.owner == null) {
			return null;
		}
		else {
			return this.owner;
		}
	}
	
	/**
	 * This method is a getter for the summary of the current issue.
	 * @return a string value for an issues summary
	 */
	public String getSummary() {
		return this.summary;
	}
	
	/**
	 * This method is a getter for the notes of the current issue.
	 * @return an array list for an issues list of notes
	 */
	public ArrayList<String> getNotes() {
		return this.notes;
	}
	
	/**
	 * This method is a getter for the note of the current issue.
	 * @return a string value for an issues note
	 */
	public String getNotesString() {
		String s = "";
		s += "-" + notes.get(0) + "\n";
		for (int i = 1; i < notes.size(); i++) {
			
			s += "-" + notes.get(i) + "\n";
		}
		return s;
	
	}
	
	/**
	 * This method is a getter for the confirmed status of the current issue.
	 * @return a string value for an issues confirmed status
	 */
	public boolean isConfirmed() {
		return this.confirmed;
	}
	
	/**
	 * This method is a toString which will format the issues objects fields 
	 * to be printed to the user
	 * Used for Issue Reader
	 * @return a formatted string for an issues object
	 */
	public String toString() {
		String resolutionString;
		if (this.resolution == null) {
			resolutionString = "";	
		}
		else {
			resolutionString = getResolution();
		}
		String ownerString;
		if (this.owner == null) {
			ownerString = "";	
		}
		else {
			ownerString = getOwner();
		}
		String s =  "*" + getIssueId() + "," + getStateName() + "," + getIssueType() + "," + getSummary() + "," 
				+ ownerString  + "," + isConfirmed() + "," + resolutionString + ""
						+ "\n" + getNotesString().trim();
		return s;
	}
	
	/**
	 * This method is a toString which will format the issues objects fields 
	 * to be printed to the user
	 * Used for Issue Writer
	 * @return a formatted string for an issues object
	 */
	public String toString2() {
		String resolutionString;
		if (this.resolution == null) {
			resolutionString = "";	
		}
		else {
			resolutionString = getResolution();
		}
		
		return  "*" + getIssueId() + "," + getStateName() + "," + getIssueType() + "," + getSummary() + "," 
				+ getOwner()  + "," + isConfirmed() + "," + resolutionString + ""
						+ "\n" + getNotesString();
	}
	
	/**
	 * This private method can add a note of the current issue.
	 * @param note a string value for a note to be added to the list of notes 
	 * for a specific issue
	 */
	private void addNote(String note) {
		 if (!note.isEmpty()) {
			 String noteAdded = "[" + getStateName() + "] " + note.trim();
			 notes.add(noteAdded);
		 }
	}
	
	/**
	 * Method will update the state using a users command
	 * @param command a Command that is used to update the state
	 * @throws UnsupportedOperationException if the command dosen't exist in the inner state
	 */
	public void update(Command command)  {
		if (state instanceof NewState) {
			newState.updateState(command);
			newState.getStateName();

		}
		else if (state instanceof WorkingState) {
			workingState.updateState(command);
			workingState.getStateName();

		}
		else if (state instanceof ConfirmedState) {
			confirmedState.updateState(command);
			confirmedState.getStateName();

		}
		else if (state instanceof VerifyingState) {
			verifyingState.updateState(command);
			verifyingState.getStateName();

		}
		else if (state instanceof ClosedState) {
			closedState.updateState(command);
			closedState.getStateName();

		}
		
	}

}
