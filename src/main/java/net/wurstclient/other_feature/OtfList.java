/*
 * Copyright (c) 2014-2026 Wurst-Imperium and contributors.
 *
 * This source code is subject to the terms of the GNU General Public
 * License, version 3. If a copy of the GPL was not distributed with this
 * file, You can obtain one at: https://www.gnu.org/licenses/gpl-3.0.txt
 */
package net.wurstclient.other_feature;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.TreeMap;

import net.minecraft.CrashReport;
import net.minecraft.ReportedException;
import net.wurstclient.addon.OtherFeatureAddon;
import net.wurstclient.other_features.*;

public final class OtfList
{
	public final ChangelogOtf changelogOtf = new ChangelogOtf();
	public final CleanUpOtf cleanUpOtf = new CleanUpOtf();
	public final DisableOtf disableOtf = new DisableOtf();
	public final HackListOtf hackListOtf = new HackListOtf();
	public final KeybindManagerOtf keybindManagerOtf = new KeybindManagerOtf();
	public final LastServerOtf lastServerOtf = new LastServerOtf();
	public final NoChatReportsOtf noChatReportsOtf = new NoChatReportsOtf();
	public final NoTelemetryOtf noTelemetryOtf = new NoTelemetryOtf();
	public final ReconnectOtf reconnectOtf = new ReconnectOtf();
	public final ServerFinderOtf serverFinderOtf = new ServerFinderOtf();
	public final TabGuiOtf tabGuiOtf = new TabGuiOtf();
	public final TranslationsOtf translationsOtf = new TranslationsOtf();
	public final VanillaSpoofOtf vanillaSpoofOtf = new VanillaSpoofOtf();
	public final WikiDataExportOtf wikiDataExportOtf = new WikiDataExportOtf();
	public final WurstCapesOtf wurstCapesOtf = new WurstCapesOtf();
	public final WurstLogoOtf wurstLogoOtf = new WurstLogoOtf();
	public final WurstOptionsOtf wurstOptionsOtf = new WurstOptionsOtf();
	public final ZoomOtf zoomOtf = new ZoomOtf();
	
	private final TreeMap<String, OtherFeature> otfs =
		new TreeMap<>(String::compareToIgnoreCase);
	private final List<OtherFeatureAddon> otfAddons = new ArrayList<>();
	
	public OtfList()
	{
		try
		{
			for(Field field : OtfList.class.getDeclaredFields())
			{
				if(!field.getName().endsWith("Otf"))
					continue;
				
				OtherFeature otf = (OtherFeature)field.get(this);
				otfs.put(otf.getName(), otf);
			}
			
		}catch(Exception e)
		{
			String message = "Initializing other Wurst features";
			CrashReport report = CrashReport.forThrowable(e, message);
			throw new ReportedException(report);
		}
	}
	
	public OtherFeature getOtfByName(String name)
	{
		return otfs.get(name);
	}
	
	public Collection<OtherFeature> getAllOtfs()
	{
		return otfs.values();
	}
	
	public int countOtfs()
	{
		return otfs.size();
	}
	
	/**
	 * Registers an addon that provides other-features.
	 */
	public void registerOtfAddon(OtherFeatureAddon addon)
	{
		otfAddons.add(addon);
		
		Set<String> overrides = addon.getOverriddenOtfNames();
		
		for(OtherFeature otf : addon.getOtfs())
		{
			String name = otf.getName();
			OtherFeature existing = otfs.get(name);
			
			if(existing != null)
			{
				if(!overrides.contains(name))
					throw new IllegalArgumentException(
						"[Wurst] Addon '" + addon.getAddonName()
							+ "' tried to register duplicate other feature '"
							+ name + "'. To replace an existing feature, add"
							+ " its name to getOverriddenOtfNames().");
				
				System.out.println("[Wurst] Addon '" + addon.getAddonName()
					+ "' overrode other feature '" + name
					+ "' (previously provided by "
					+ existing.getClass().getName() + ").");
			}
			
			otfs.put(name, otf);
		}
	}
	
	/**
	 * Gets all registered other-feature addons.
	 */
	public List<OtherFeatureAddon> getOtfAddons()
	{
		return new ArrayList<>(otfAddons);
	}
}
