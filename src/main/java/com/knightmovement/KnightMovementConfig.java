package com.knightmovement;

import net.runelite.client.config.Alpha;
import net.runelite.client.config.Config;
import net.runelite.client.config.ConfigGroup;
import net.runelite.client.config.ConfigItem;
import net.runelite.client.config.Range;

import java.awt.Color;

@ConfigGroup(KnightMovementConfig.GROUP)
public interface KnightMovementConfig extends Config
{
	String GROUP = "knightindicators";

	@Alpha
	@ConfigItem(
			keyName = "tileFillColour",
			name = "Fill colour",
			description = "Fill colour for tiles",
			position = 0
	)
	default Color tileFillColour()
	{
		return new Color(0, 0, 0, 75);
	}

	@Range(min = 0, max = 5)
	@ConfigItem(
			keyName = "tileBorderWidth",
			name = "Border width",
			description = "Width of the tile marker border",
			position = 1
	)
	default double tileBorderWidth()
	{
		return 0.5;
	}

	@Alpha
	@ConfigItem(
			keyName = "perimeterColour",
			name = "Border colour",
			description = "Border colour for tiles",
			position = 2
	)
	default Color tileBorderColour()
	{
		return Color.CYAN;
	}
}
