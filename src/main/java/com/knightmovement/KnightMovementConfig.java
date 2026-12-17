/*
 * Copyright (c) 2026, dangerslow
 * All rights reserved.
 *
 * Redistribution and use in source and binary forms, with or without
 * modification, are permitted provided that the following conditions are met:
 *
 * 1. Redistributions of source code must retain the above copyright notice, this
 *    list of conditions and the following disclaimer.
 * 2. Redistributions in binary form must reproduce the above copyright notice,
 *    this list of conditions and the following disclaimer in the documentation
 *    and/or other materials provided with the distribution.
 *
 * THIS SOFTWARE IS PROVIDED BY THE COPYRIGHT HOLDERS AND CONTRIBUTORS "AS IS" AND
 * ANY EXPRESS OR IMPLIED WARRANTIES, INCLUDING, BUT NOT LIMITED TO, THE IMPLIED
 * WARRANTIES OF MERCHANTABILITY AND FITNESS FOR A PARTICULAR PURPOSE ARE
 * DISCLAIMED. IN NO EVENT SHALL THE COPYRIGHT OWNER OR CONTRIBUTORS BE LIABLE FOR
 * ANY DIRECT, INDIRECT, INCIDENTAL, SPECIAL, EXEMPLARY, OR CONSEQUENTIAL DAMAGES
 * (INCLUDING, BUT NOT LIMITED TO, PROCUREMENT OF SUBSTITUTE GOODS OR SERVICES;
 * LOSS OF USE, DATA, OR PROFITS; OR BUSINESS INTERRUPTION) HOWEVER CAUSED AND
 * ON ANY THEORY OF LIABILITY, WHETHER IN CONTRACT, STRICT LIABILITY, OR TORT
 * (INCLUDING NEGLIGENCE OR OTHERWISE) ARISING IN ANY WAY OUT OF THE USE OF THIS
 * SOFTWARE, EVEN IF ADVISED OF THE POSSIBILITY OF SUCH DAMAGE.
 */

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
