package net.iamgold3nn.paxium.compat;

import net.neoforged.fml.ModList;

public class CompatManager {

	public static void init() {
		if (ModList.get().isLoaded("allthemodium")) {
			AllTheModiumTools.init();
		}

		if (ModList.get().isLoaded("mekanism")) {
			//MekanismTools.init();
		}

		if (ModList.get().isLoaded("ae2")) {
			//AE2Tools.init();
		}

		if (ModList.get().isLoaded("create")) {
			//CreateTools.init();
		}
	}
}
