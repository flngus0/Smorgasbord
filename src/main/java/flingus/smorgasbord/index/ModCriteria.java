package flingus.smorgasbord.index;

import flingus.smorgasbord.advancement.PorterLinkCriterion;
import moriyashiine.strawberrylib.api.module.SLibRegistries;

public class ModCriteria {
    public static final PorterLinkCriterion PORTER_LINK = SLibRegistries.registerCriterion("porter_link", new PorterLinkCriterion());

    public static void init(){}
}
