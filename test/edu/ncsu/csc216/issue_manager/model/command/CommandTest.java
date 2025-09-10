package edu.ncsu.csc216.issue_manager.model.command;

import static org.junit.jupiter.api.Assertions.*;



import org.junit.jupiter.api.Test;

import edu.ncsu.csc216.issue_manager.model.command.Command.CommandValue;
import edu.ncsu.csc216.issue_manager.model.command.Command.Resolution;

/**
 * Tests the Command class.
 * @author Austin Warren
 */
public class CommandTest {
	
	/** Example String value of an issues owner id */
	private static final String OWNERID = "owner123";
	/** Example String value of an issues note */
	private static final String NOTE = "Example note";
	/** Example Command value of an issue */
	private static final CommandValue COMMAND = CommandValue.REOPEN;
	/** Example resolution of an issue */
	private static final Resolution RESOLUTION = Resolution.FIXED;
	
	/**
	 * Tests the construction of a valid command and the getter methods
	 */
	@Test
	public void testValidCommandConstruction() {
		Command c = assertDoesNotThrow(
				() -> new Command(COMMAND, OWNERID, RESOLUTION, NOTE),
				"Should not throw exception");
		
		assertAll("Command", 
				() -> assertEquals(OWNERID, c.getOwnerId(), "incorrect owner id"), 
				() -> assertEquals(COMMAND, c.getCommand(), "incorrect command"),
				() -> assertEquals(RESOLUTION, c.getResolution(), "incorrect resolution"), 
				() -> assertEquals(NOTE, c.getNote(), "incorrect note"));
	}
	
	/**
	 * Tests the construction of a invalid command and the getter methods
	 */
	@Test
	public void testInvalidCommandConstruction() {
		Exception e1 = assertThrows(IllegalArgumentException.class,
				() -> new Command(null, null, null, null));
		assertEquals("Invalid information.", e1.getMessage(), "Incorrect exception thrown with invalid command");
		
		Exception e2 = assertThrows(IllegalArgumentException.class,
				() -> new Command(CommandValue.ASSIGN, null, null, null));
		assertEquals("Invalid information.", e2.getMessage(), "Incorrect exception thrown with invalid command");
		
		Exception e3 = assertThrows(IllegalArgumentException.class,
				() -> new Command(CommandValue.RESOLVE, null, null, null));
		assertEquals("Invalid information.", e3.getMessage(), "Incorrect exception thrown with invalid command");
		
		Exception e4 = assertThrows(IllegalArgumentException.class,
				() -> new Command(CommandValue.REOPEN, "owner123", Resolution.FIXED, ""));
		assertEquals("Invalid information.", e4.getMessage(), "Incorrect exception thrown with invalid command");
	}
	

}


