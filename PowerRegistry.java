
package com.apexnine.powers;

import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;

import java.util.LinkedHashMap;
import java.util.Map;

public class PowerRegistry {

    public static final Map<String, PowerCoreItem> POWERS =
            new LinkedHashMap<>();

    public static final PowerCoreItem WATER = registerPower("water");
    public static final PowerCoreItem ICE = registerPower("ice");
    public static final PowerCoreItem TELEPORTATION = registerPower("teleportation");

    public static final PowerCoreItem FIRE = registerPower("fire");
    public static final PowerCoreItem MAGMA = registerPower("magma");

    public static final PowerCoreItem TORNADO = registerPower("tornado");
    public static final PowerCoreItem STORM = registerPower("storm");

    public static final PowerCoreItem EXPLOSION = registerPower("explosion");
    public static final PowerCoreItem GAS = registerPower("gas");

    public static final PowerCoreItem TELEKINESIS = registerPower("telekinesis");
    public static final PowerCoreItem TELEPATHY = registerPower("telepathy");

    public static final PowerCoreItem SAND = registerPower("sand");
    public static final PowerCoreItem SHIELD = registerPower("shield");

    public static final PowerCoreItem SIZE_MANIPULATION = registerPower("size_manipulation");

    public static final PowerCoreItem THUNDER = registerPower("thunder");
    public static final PowerCoreItem ELECTRO_PORT = registerPower("electro_port");

    private static PowerCoreItem registerPower(String name) {
        PowerCoreItem item = new PowerCoreItem(
                name,
                new Item.Settings()
        );

        Registry.register(
                Registries.ITEM,
                ApexNinePowers.id(name + "_core"),
                item
        );

        POWERS.put(name, item);

        return item;
    }

    public static void register() {
        ApexNinePowers.LOGGER.info(
                "Registered " + POWERS.size() + " power cores."
        );
    }
}
