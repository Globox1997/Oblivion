package net.oblivion.init;

import me.shedaniel.autoconfig.AutoConfig;
import me.shedaniel.autoconfig.serializer.JanksonConfigSerializer;
import net.oblivion.config.OblivionConfig;

public class ConfigInit {

    public static OblivionConfig CONFIG = new OblivionConfig();

    public static void init() {
        AutoConfig.register(OblivionConfig.class, JanksonConfigSerializer::new);
        CONFIG = AutoConfig.getConfigHolder(OblivionConfig.class).getConfig();
    }
}
