package flingus.smorgasbord.index;

import flingus.smorgasbord.advancement.ExtractinatorFuelCriterion;
import flingus.smorgasbord.advancement.PorterLinkCriterion;
import flingus.smorgasbord.advancement.ServiceBellTntCriterion;
import moriyashiine.strawberrylib.api.module.SLibRegistries;

public class ModCriteria {
    public static final PorterLinkCriterion PORTER_LINK = SLibRegistries.registerCriterion("porter_link", new PorterLinkCriterion());
    public static final ExtractinatorFuelCriterion FUEL_EXTRACTINATOR = SLibRegistries.registerCriterion("fuel_extractinator", new ExtractinatorFuelCriterion());
    public static final ServiceBellTntCriterion SERVICE_BELL_TNT = SLibRegistries.registerCriterion("service_bell_tnt", new ServiceBellTntCriterion());

    public static void init(){}
}
