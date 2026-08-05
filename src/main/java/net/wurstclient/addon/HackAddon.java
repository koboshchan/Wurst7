/*
 * Copyright (c) 2014-2026 Wurst-Imperium and contributors.
 *
 * This source code is subject to the terms of the GNU General Public
 * License, version 3. If a copy of the GPL was not distributed with this
 * file, You can obtain one at: https://www.gnu.org/licenses/gpl-3.0.txt
 */
package net.wurstclient.addon;

import java.util.Set;

import net.wurstclient.hack.Hack;

public interface HackAddon
{
	/**
	 * Returns the name of this addon
	 */
	String getAddonName();
	
	/**
	 * Returns all hacks provided by this addon
	 */
	Hack[] getHacks();
	
	/**
	 * Returns the names of hacks (built-in or from other addons) that this
	 * addon intentionally wants to replace. Any name returned here is
	 * exempted from the duplicate-hack check in
	 * {@link net.wurstclient.hack.HackList#registerHackAddon}.
	 * <p>
	 * Note that this only replaces the entry in the hack lookup registry
	 * (used by the click GUI, keybinds, {@code .help}, and
	 * {@code getHackByName}). Any code elsewhere in Wurst that references
	 * the original hack directly via its public field on
	 * {@link net.wurstclient.hack.HackList} will still use the original
	 * instance.
	 */
	default Set<String> getOverriddenHackNames()
	{
		return Set.of();
	}
}
