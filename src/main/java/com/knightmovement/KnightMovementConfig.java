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

	@Range(min = 0, max = 10)
	@ConfigItem(
			keyName = "tileBorderWidth",
			name = "Border width",
			description = "Width of the tile marker border",
			position = 0
	)
	default double tileBorderWidth()
	{
		return 0.5;
	}

	@Alpha
	@ConfigItem(
			keyName = "fillColor",
			name = "Fill color",
			description = "Fill color for tiles",
			position = 1
	)
	default Color fillColor()
	{
		return new Color(0, 0, 0, 75);
	}

	@Alpha
	@ConfigItem(
			keyName = "perimeterColor",
			name = "Perimeter color",
			description = "Perimeter color for tiles",
			position = 2
	)
	default Color perimeterColor()
	{
		return Color.CYAN;
	}
}