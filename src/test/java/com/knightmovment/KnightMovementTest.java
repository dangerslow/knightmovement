package com.knightmovement;

import net.runelite.client.RuneLite;
import net.runelite.client.externalplugins.ExternalPluginManager;

public class KnightMovementTest
{
	public static void main(String[] args) throws Exception
	{
		ExternalPluginManager.loadBuiltin(KnightMovementPlugin.class);
		RuneLite.main(args);
	}
}