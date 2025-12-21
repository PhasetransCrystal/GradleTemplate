package net.custom.testmod;

import net.neoforged.fml.common.Mod;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

@Mod(TestMod.MOD_ID)
public class TestMod {

    public static final String MOD_ID = "testmod";
    public static final Logger LOGGER = LogManager.getLogger(MOD_ID);
}
