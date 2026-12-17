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

import net.runelite.api.Client;
import net.runelite.api.GameState;
import net.runelite.api.Perspective;
import net.runelite.api.Player;
import net.runelite.api.WorldView;
import net.runelite.api.coords.LocalPoint;
import net.runelite.api.coords.WorldPoint;
import net.runelite.api.coords.WorldArea;
import net.runelite.client.ui.overlay.Overlay;
import net.runelite.client.ui.overlay.OverlayUtil;
import net.runelite.client.ui.overlay.OverlayPosition;
import net.runelite.client.ui.overlay.OverlayLayer;

import javax.inject.Inject;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.BasicStroke;
import java.awt.Graphics2D;
import java.awt.Polygon;
import java.awt.Stroke;
import java.util.ArrayList;

public class KnightMovementOverlay extends Overlay
{
	private final Client client;
	private final KnightMovementConfig config;
	private ArrayList<WorldPoint> cache;

	@Inject
	private KnightMovementOverlay(Client client, KnightMovementConfig config)
	{
		this.client = client;
		this.config = config;
		setPosition(OverlayPosition.DYNAMIC);
		setLayer(OverlayLayer.ABOVE_SCENE);
	}

	void invalidateCache()
	{
		cache = null;
	}
	
	@Override
	public Dimension render(Graphics2D graphics)
	{
		if (client.getGameState() != GameState.LOGGED_IN)
		{
			return null;
		}
		
		Player player = client.getLocalPlayer();
		if (player == null)
		{
			return null;
		}
		
		ArrayList<WorldPoint> tiles = cache;
		if (tiles == null)
		{
			tiles = computeMovement();
			cache = tiles;
		}
		
		WorldView wv = client.getTopLevelWorldView();
		Stroke stroke = new BasicStroke((float) config.tileBorderWidth());
		for(int i = 0; i < tiles.size(); i++)
		{
			drawTile(graphics, wv, tiles.get(i), config.tileFillColour(), config.tileBorderColour(), stroke);
		}

		return null;
	}
	
	private void drawTile(Graphics2D graphics, WorldView wv, WorldPoint point, Color fillColour, Color strokeColour, Stroke borderStroke)
	{
		LocalPoint lp = LocalPoint.fromWorld(wv, point);
		if (lp == null)
		{
			return;
		}

		Polygon poly = Perspective.getCanvasTilePoly(client, lp);
		if (poly != null)
		{
			OverlayUtil.renderPolygon(graphics, poly, strokeColour, fillColour, borderStroke);
		}
	}

	private ArrayList<WorldPoint> computeMovement()
	{
		ArrayList<WorldPoint> tiles = new ArrayList<WorldPoint>();
		
		Player player = client.getLocalPlayer();
		if (player == null) return tiles;

		WorldPoint position = player.getWorldLocation();
		
		//Knight-based movement offsets
		//0 -> x:  2 y:  1
		//1 -> x:  2 y: -1
		//2 -> x:  1 y:  2
		//3 -> x:  1 y: -2
		//4 -> x: -1 y:  2
		//5 -> x: -1 y: -2
		//6 -> x: -2 y:  1
		//7 -> x: -2 y: -1
		//C3 Bit pattern is: 00111100
		//Helps construct the correct numbers in a one-liner
		
		for(int i = 0; i < 8; i++)
		{
			WorldPoint point = new WorldPoint(
									//Offset value						//Sign
				position.getX() + (2 - (1 * (((1 << i) & 0x3C) >> i))) * (1 - (2 * (i / 4))),
				position.getY() + (1 + (1 * (((1 << i) & 0x3C) >> i))) * (1 - (2 * (i % 2))),
				position.getPlane()
			);
			
			tiles.add(point);
		}

		return tiles;
	}
}
