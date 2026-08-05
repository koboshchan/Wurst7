/*
 * Copyright (c) 2014-2026 Wurst-Imperium and contributors.
 *
 * This source code is subject to the terms of the GNU General Public
 * License, version 3. If a copy of the GPL was not distributed with this
 * file, You can obtain one at: https://www.gnu.org/licenses/gpl-3.0.txt
 */
package net.wurstclient.addon;

import java.util.Set;

import net.wurstclient.other_feature.OtherFeature;

public interface OtherFeatureAddon
{
	/**
	 * Returns the name of this addon
	 */
	String getAddonName();
	
	/**
	 * Returns all other-features provided by this addon
	 */
	OtherFeature[] getOtfs();
	
	/**
	 * Returns the names of other-features (built-in or from other addons)
	 * that this addon intentionally wants to replace. Any name returned
	 * here is exempted from the duplicate-feature check in
	 * {@link net.wurstclient.other_feature.OtfList#registerOtfAddon}.
	 * <p>
	 * Note that this only replaces the entry in the other-feature lookup
	 * registry (used by the settings menu and {@code getOtfByName}). Any
	 * code elsewhere in Wurst that references the original feature
	 * directly via its public field on
	 * {@link net.wurstclient.other_feature.OtfList} will still use the
	 * original instance.
	 */
	default Set<String> getOverriddenOtfNames()
	{
		return Set.of();
	}
}
