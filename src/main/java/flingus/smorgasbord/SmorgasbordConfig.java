package flingus.smorgasbord;

import eu.midnightdust.lib.config.MidnightConfig;

public class SmorgasbordConfig extends MidnightConfig {
    @Comment(centered = true) public static Comment wax;
    @Entry public static Boolean renderWax = true;

    @Comment(centered = true) public static Comment astral;
    @Entry public static Boolean applyProjectionShader = true;
}
