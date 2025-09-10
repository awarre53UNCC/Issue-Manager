package edu.ncsu.csc216.issue_manager.model.issue;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;

import org.junit.jupiter.api.Test;

import edu.ncsu.csc216.issue_manager.model.command.Command;
import edu.ncsu.csc216.issue_manager.model.command.Command.CommandValue;
import edu.ncsu.csc216.issue_manager.model.command.Command.Resolution;
import edu.ncsu.csc216.issue_manager.model.issue.Issue.IssueType;

/**
* Tests the Issue class.
* @author Austin Warren
*/
public class IssueTest {
	
	/** An array list for an issues notes. */
	private ArrayList<String> notes = new ArrayList<>();
	
	/**
	 * Tests the update command method of ASSIGN on new state
	 */
	@Test
	public void testCommandValueAssginOnNewState() {
		notes.add("[New] 123");

		Issue i = new Issue(12, "New", "Enhancement", "Issue with io", "owner123", false, "WontFix", notes);
		Issue i3 = new Issue(12, IssueType.ENHANCEMENT, "Issue with io", "123");
		Command c = new Command (CommandValue.ASSIGN, "owner", null, "assigned onwer");
	
		assertEquals(i3.getStateName(), i.getStateName());
		
		i3.update(c);
		
		assertNotEquals(i3.getStateName(), i.getStateName());
		assertEquals(i3.getOwner(), "owner");
	}
	
	/**
	 * Tests the update command method of CONFIRM on new state
	 */
	@Test
	public void testCommandValueConfirmOnNewState() {
		notes.add("[New] 123");

		Issue i = new Issue(12, "New", "BUG", "Issue with io", "owner123", true, "WontFix", notes);
		Issue i3 = new Issue(12, IssueType.BUG, "Issue with io", "123");
		Command c = new Command (CommandValue.CONFIRM, "owner", null, "assigned onwer");
	
		assertEquals(i3.getStateName(), i.getStateName());
		
		i.update(c);
		
		assertNotEquals(i3.getStateName(), i.getStateName());
		assertEquals("Confirmed", i.getStateName());
	}
	
	/**
	 * Tests the update command method of RESOLVE on new state
	 */
	@Test
	public void testCommandValueResolveOnNewState() {
		notes.add("[New] 123");

		Issue i = new Issue(12, "New", "Bug", "Issue with io", "owner123", false, "WontFix", notes);
		Issue i3 = new Issue(12, IssueType.ENHANCEMENT, "Issue with io", "123");
		Command c = new Command (CommandValue.RESOLVE, "owner", Resolution.WONTFIX, "assigned onwer");
	
		assertEquals(i3.getStateName(), i.getStateName());
		
		i3.update(c);
		
		assertNotEquals(i3.getStateName(), i.getStateName());
		assertEquals("Closed", i3.getStateName());
		assertEquals("WontFix", i3.getResolution());
	}
	
	/**
	 * Tests the update command method of Unsupported on new state
	 */
	@Test
	public void testCommandValueUnsupportedOnNewState() {
		notes.add("[New] 123");

		Issue i = new Issue(12, "New", "BUG", "Issue with io", "owner123", false, "WontFix", notes);
		Issue i3 = new Issue(12, IssueType.BUG, "Issue with io", "123");
		Command c = new Command (CommandValue.VERIFY, "owner", Resolution.FIXED, "assigned onwer");
	
		assertEquals(i3.getStateName(), i.getStateName());
		
		assertThrows(UnsupportedOperationException.class, () -> i3.update(c));
		
	}
	
	/**
	 * Tests the update command method of RESOLVE on working state
	 */
	@Test
	public void testCommandValueResolveOnWorkingState() {
		notes.add("[New] 123");

		Issue i = new Issue(12, "Working", "Enhancement", "Issue with io", "owner123", false, "", notes);
		Issue i3 = new Issue(12, "Working", "Enhancement", "Issue with io", "owner123", false, "", notes);
		Command c = new Command (CommandValue.RESOLVE, "", Resolution.FIXED, "description");
	
		assertEquals(i3.getStateName(), i.getStateName());
		
		i3.update(c);
		
		assertNotEquals(i3.getStateName(), i.getStateName());
		assertEquals("Verifying", i3.getStateName());
		assertEquals("Fixed", i3.getResolution());
	}
	
	/**
	 * Tests the update command method of RESOLVE on working state
	 */
	@Test
	public void testCommandValueResolveOnWorkingState2() {
		notes.add("[New] 123");

		Issue i = new Issue(12, "Working", "Enhancement", "Issue with io", "owner123", false, "WontFix", notes);
		Issue i3 = new Issue(12, "Working", "Enhancement", "Issue with io", "owner123", false, "WontFix", notes);
		Command c = new Command (CommandValue.RESOLVE, "owner", Resolution.WONTFIX, "assigned onwer");
	
		assertEquals(i3.getStateName(), i.getStateName());
		
		i3.update(c);
		
		assertNotEquals(i3.getStateName(), i.getStateName());
		assertEquals("Closed", i3.getStateName());
		assertEquals("WontFix", i3.getResolution());
	}
	
	/**
	 * Tests the update command method of Unsupported Operation on working state
	 */
	@Test
	public void testCommandValueUnsupportedOnWorkingState() {
		notes.add("[New] 123");

		Issue i = new Issue(12, "Working", "Enhancement", "Issue with io", "owner123", false, "WontFix", notes);
		Issue i3 = new Issue(12, "Working", "Enhancement", "Issue with io", "owner123", false, "WontFix", notes);
		Command c = new Command (CommandValue.ASSIGN, "owner", Resolution.WONTFIX, "assigned onwer");
	
		assertEquals(i3.getStateName(), i.getStateName());
				
		assertThrows(UnsupportedOperationException.class, () -> i3.update(c));
	}
	
	/**
	 * Tests the update command method of ASSIGN on confirmed state
	 */
	@Test
	public void testCommandValueAssignOnConfirmedState() {
		notes.add("[New] 123");

		Issue i = new Issue(12, "Confirmed", "Enhancement", "Issue with io", "owner123", false, "", notes);
		Issue i3 = new Issue(12, "Confirmed", "Enhancement", "Issue with io", "owner123", false, "", notes);
		Command c = new Command (CommandValue.ASSIGN, "owner123", null, "added owner");
			
		assertEquals(i3.getStateName(), i.getStateName());
		
		i3.update(c);
		
		assertNotEquals(i3.getStateName(), i.getStateName());
		assertEquals(i3.getStateName(), "Working");
		assertEquals(i3.getOwner(), "owner123");
	}
	
	/**
	 * Tests the update command method of RESOLVE on confirmed state
	 */
	@Test
	public void testCommandValueResolveOnConfirmedState() {
		notes.add("[New] 123");

		Issue i = new Issue(12, "Confirmed", "Enhancement", "Issue with io", "owner123", false, "", notes);
		Issue i3 = new Issue(12, "Confirmed", "Enhancement", "Issue with io", "owner123", false, "", notes);
		Command c = new Command (CommandValue.RESOLVE, "owner123", Resolution.WONTFIX, "resolved");
			
		assertEquals(i3.getStateName(), i.getStateName());
		
		i3.update(c);
		
		assertNotEquals(i3.getStateName(), i.getStateName());
		assertEquals(i3.getStateName(), "Closed");
	}
	
	/**
	 * Tests the update command method of Unsupported Operation on confirmed state
	 */
	@Test
	public void testCommandValueUnsupportedOnConfirmedState() {
		notes.add("[New] 123");

		Issue i = new Issue(12, "Confirmed", "Enhancement", "Issue with io", "owner123", false, "", notes);
		Issue i3 = new Issue(12, "Confirmed", "Enhancement", "Issue with io", "owner123", false, "", notes);
		Command c = new Command (CommandValue.REOPEN, "owner", null, "description");
	
		assertEquals(i3.getStateName(), i.getStateName());
				
		assertThrows(UnsupportedOperationException.class, () -> i3.update(c));
	}
	
	/**
	 * Tests the update command method of VERIFY on verifying state
	 */
	@Test
	public void testCommandValueVerifyOnVerifyingState() {
		notes.add("[New] 123");

		Issue i = new Issue(12, "Verifying", "Enhancement", "Issue with io", "owner123", false, "Fixed", notes);
		Issue i3 = new Issue(12, "Verifying", "Enhancement", "Issue with io", "owner123", false, "Fixed", notes);
		Command c = new Command (CommandValue.VERIFY, "owner123", null, "added owner");
			
		assertEquals(i3.getStateName(), i.getStateName());
		
		i3.update(c);
		
		assertNotEquals(i3.getStateName(), i.getStateName());
		assertEquals(i3.getStateName(), "Closed");
	}
	
	/**
	 * Tests the update command method of REOPEN on verifying state
	 */
	@Test
	public void testCommandValueReopenOnVerifyingState() {
		notes.add("[New] 123");

		Issue i = new Issue(12, "Verifying", "Enhancement", "Issue with io", "owner123", false, "Fixed", notes);
		Issue i3 = new Issue(12, "Verifying", "Enhancement", "Issue with io", "owner123", false, "Fixed", notes);
		Command c = new Command (CommandValue.REOPEN, "owner123", null, "added owner");
			
		assertEquals(i3.getStateName(), i.getStateName());
		
		i3.update(c);
		
		assertNotEquals(i3.getStateName(), i.getStateName());
		assertEquals(i3.getStateName(), "Working");
	}
	
	/**
	 * Tests the update command method of Unsupported Operation on verifying state
	 */
	@Test
	public void testCommandValueUnsupportedOnVerifyingState() {
		notes.add("[New] 123");

		Issue i = new Issue(12, "Verifying", "Enhancement", "Issue with io", "owner123", false, "Fixed", notes);
		Issue i3 = new Issue(12, "Verifying", "Enhancement", "Issue with io", "owner123", false, "Fixed", notes);
		Command c = new Command (CommandValue.ASSIGN, "owner", null, "description");
	
		assertEquals(i3.getStateName(), i.getStateName());
				
		assertThrows(UnsupportedOperationException.class, () -> i3.update(c));
	}
	
	/**
	 * Tests the update command method of REOPEN on closed state
	 */
	@Test
	public void testCommandValueReopenOnClosedState() {
		notes.add("[New] 123");

		Issue i = new Issue(12, "Closed", "Enhancement", "Issue with io", "owner123", false, "Fixed", notes);
		Issue i2 = new Issue(12, "Closed", "Enhancement", "Issue with io", "owner123", false, "Fixed", notes);
		Command c = new Command (CommandValue.REOPEN, "owner", null, "assigned onwer");
		
		assertEquals(i.getStateName(), i2.getStateName());

		i2.update(c);
		
		assertNotEquals(i.getStateName(), i2.getStateName());
		assertEquals("Working", i2.getStateName());
	}
	
	/**
	 * Tests the update command method of REOPEN on closed state
	 */
	@Test
	public void testCommandValueReopenOnClosedState2() {
		notes.add("[New] 123");
		
		Issue i = new Issue(12, "Closed", "Bug", "Issue with io", "owner123", true, "Fixed", notes);
		Issue i2 = new Issue(12, "Closed", "Bug", "Issue with io", "owner123", true, "Fixed", notes);
		Command c = new Command (CommandValue.REOPEN, "owner", null, "assigned owner");
		
		assertEquals(i.getStateName(), i2.getStateName());

		i.update(c);
		
		assertNotEquals(i.getStateName(), i2.getStateName());
		assertEquals("Working", i.getStateName());
	}
	
	/**
	 * Tests the update command method of REOPEN on closed state
	 */
	@Test
	public void testCommandValueReopenOnClosedState3() {
		notes.add("[New] 123");

		Issue i = new Issue(12, "Closed", "Bug", "Issue with io", "", true, "Fixed", notes);
		Issue i2 = new Issue(12, "Closed", "Bug", "Issue with io", "", true, "Fixed", notes);
		Command c = new Command (CommandValue.REOPEN, "owner", null, "assigned onwer");
		
		assertEquals(i.getStateName(), i2.getStateName());

		i2.update(c);
		
		assertNotEquals(i.getStateName(), i2.getStateName());
		assertEquals("Confirmed", i2.getStateName());
	}
	
	/**
	 * Tests the update command method of REOPEN on closed state
	 */
	@Test
	public void testCommandValueReopenOnClosedState4() {
		notes.add("[New] 123");

		Issue i = new Issue(12, "Closed", "Enhancement", "Issue with io", "", false, "Fixed", notes);
		Issue i2 = new Issue(12, "Closed", "Enhancement", "Issue with io", "", false, "Fixed", notes);
		Command c = new Command (CommandValue.REOPEN, "", null, "assigned onwer");
		
		assertEquals(i.getStateName(), i2.getStateName());

		i2.update(c);
		
		assertNotEquals(i.getStateName(), i2.getStateName());
		//assertEquals("New", i2.getStateName());
	}
	
	/**
	 * Tests the update command method of unsupported operation on closed state
	 */
	@Test
	public void testCommandValueUnsupportedClosedState() {
		notes.add("[New] 123");

		Issue i = new Issue(12, "Closed", "Enhancement", "Issue with io", "", false, "Fixed", notes);
		Issue i2 = new Issue(12, "Closed", "Enhancement", "Issue with io", "", false, "Fixed", notes);
		Command c = new Command (CommandValue.VERIFY, "", null, "assigned onwer");
		
		assertEquals(i.getStateName(), i2.getStateName());

		assertThrows(UnsupportedOperationException.class, () -> i2.update(c));
			
		}
	/**
	 * Tests an illegal issue constructor 
	 */
	@Test
	public void testIllegalConstructor() {
		assertThrows(IllegalArgumentException.class, () -> 
			new Issue(1, "Working", "Bug", "summary", "", false, "", notes));
	}
	
	/**
	 * Tests an illegal issue constructor 
	 */
	@Test
	public void testIllegalConstructor2() {
		assertThrows(IllegalArgumentException.class, () -> 
		new Issue(1, "Working", "Bug", "summary", "owner", false, "", notes));
	}
	
	/**
	 * Tests an illegal issue constructor 
	 */
	@Test
	public void testIllegalConstructor3() {
		assertThrows(IllegalArgumentException.class, () -> 
		new Issue(1, "Closed", "Bug", "summary", "owner", false, "", notes));
	}
	
	/**
	 * Tests an illegal issue constructor 
	 */
	@Test
	public void testIllegalConstructor4() {
		assertThrows(IllegalArgumentException.class, () -> 
		new Issue(1, "Verifying", "Bug", "summary", "owner", false, "", notes));
	}
	/**
	 * Tests an illegal issue constructor 
	 */
	@Test
	public void testIllegalConstructor5() {
		assertThrows(IllegalArgumentException.class, () -> 
		new Issue(1, "Verifying", "Bug", "summary", "owner", true, null, notes));
	}
	
	/**
	 * Tests an illegal issue constructor 
	 */
	@Test
	public void testIllegalConstructor6() {
		assertThrows(IllegalArgumentException.class, () -> 
		new Issue(1, "Working", "Enhancement", "summary", "owner", true, "", notes));
	}
	
	/**
	 * Tests an illegal issue constructor 
	 */
	@Test
	public void testIllegalConstructor7() {
		assertThrows(IllegalArgumentException.class, () -> 
		new Issue(1, "New", "Bug", "summary", "", false, "", null));
	}
	
	/**
	 * Tests an illegal issue constructor 
	 */
	@Test
	public void testIllegalConstructor8() {
		assertThrows(IllegalArgumentException.class, () -> 
		new Issue(1, "Closed", "Bug", "summary", "owner", false, "", notes));
	}
	

	
}