package com.trickmaster;

import com.trickmaster.item.ModItems;
import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class TrickMasterMod implements ModInitializer {
	public static final String MOD_ID = "trickmaster";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		ModItems.initialize();
		LOGGER.info("Trick Master Sword loaded - the Trick Sword is ready!");
	}
}
