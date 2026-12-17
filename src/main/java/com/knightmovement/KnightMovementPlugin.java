package com.knightmovement;

import com.google.inject.Provides;
import javax.inject.Inject;

import net.runelite.api.events.GameTick;
import net.runelite.client.config.ConfigManager;
import net.runelite.client.eventbus.Subscribe;
import net.runelite.client.events.ConfigChanged;
import net.runelite.client.plugins.Plugin;
import net.runelite.client.plugins.PluginDescriptor;
import net.runelite.client.ui.overlay.OverlayManager;

@PluginDescriptor(
	name = "Knights of Gilenor",
	description = "Highlights tiles in a L-shaped pattern around the player",
	tags = {"tile", "marker", "ground", "highlight", "overlay", "knight"}
)

public class KnightMovementPlugin extends Plugin
{
	@Inject
	private OverlayManager overlayManager;

	@Inject
	private KnightMovementOverlay overlay;

	@Override
	protected void startUp() throws Exception
	{
		overlayManager.add(overlay);
	}

	@Override
	protected void shutDown() throws Exception
	{
		overlayManager.remove(overlay);
		overlay.invalidateCache();
	}

	@Subscribe
	public void onGameTick(GameTick event)
	{
		overlay.invalidateCache();
	}

	@Subscribe
	public void onConfigChanged(ConfigChanged event)
	{
		if (KnightMovementConfig.GROUP.equals(event.getGroup()))
		{
			overlay.invalidateCache();
		}
	}

	@Provides
	KnightMovementConfig provideConfig(ConfigManager configManager)
	{
		return configManager.getConfig(KnightMovementConfig.class);
	}
}