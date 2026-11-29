
package com.apexnine.powers;

import net.minecraft.item.Item;

public class PowerCoreItem extends Item {

    private final String powerId;

    public PowerCoreItem(String powerId, Settings settings) {
        super(settings);
        this.powerId = powerId;
    }

    public String getPowerId() {
        return powerId;
    }
}
