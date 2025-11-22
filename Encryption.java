package boundary;

import java.nio.file.Path;
import java.util.List;

import entity.Effort;

public class Encryption {

	/**
	 * Take a path to an effort object and decrypt it.
	 * @param p The path to the effort to decrypt.
	 * @return The effort that was just decrypted.
	 */
	public Effort decryptEffort(Path p)
	{
		// TOOD
		return null;
	}

	/**
	 * Returns a list of all effort that has been decrypted
	 * but also not forgotten or deleted.
	 * @return All effort that have been decrypted.
	 * @see #decryptEffort
	 * @see #forgetEffort
	 * @see #deleteEffort
	 */
	public List<Effort> getEffort()
	{
		// TODO
		return null;
	}

	/**
	 * Makes a specific effort not be returned by getEffort on further calls.
	 * @param e Effort to forget
	 * @return True if an effort was genuinely forgotten.
	 */
	public boolean forgetEffort(Effort e)
	{
		// TODO
		return false;
	}

	/**
	 * Deletes the effort file for a specific effort.
	 * @param e The effort who's file will be deleted.
	 */
	public void deleteEffort(Effort e)
	{
		// TODO
	}

	/**
	 * Writes the updated version of the effort to the given file.
	 * If the effort does not have an effort, a new file will be written.
	 * @param e The effort who's file will be written.
	 */
	public void writeEffort(Effort e)
	{
		// TODO
	}

}
