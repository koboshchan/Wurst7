/*
 * Copyright (c) 2014-2026 Wurst-Imperium and contributors.
 *
 * This source code is subject to the terms of the GNU General Public
 * License, version 3. If a copy of the GPL was not distributed with this
 * file, You can obtain one at: https://www.gnu.org/licenses/gpl-3.0.txt
 */
package net.wurstclient.addon;

import java.util.Set;

import net.wurstclient.command.Command;

public interface CommandAddon
{
	/**
	 * Returns the name of this addon
	 */
	String getAddonName();
	
	/**
	 * Returns all commands provided by this addon
	 */
	Command[] getCommands();
	
	/**
	 * Returns the names of commands (built-in or from other addons) that
	 * this addon intentionally wants to replace. Any name returned here is
	 * exempted from the duplicate-command check in
	 * {@link net.wurstclient.command.CmdList#registerCommandAddon}.
	 * <p>
	 * Note that this only replaces the entry in the command lookup registry
	 * (used by {@code getCmdByName} and command dispatch). Any code
	 * elsewhere in Wurst that references the original command directly via
	 * its public field on {@link net.wurstclient.command.CmdList} will
	 * still use the original instance.
	 */
	default Set<String> getOverriddenCommandNames()
	{
		return Set.of();
	}
}
