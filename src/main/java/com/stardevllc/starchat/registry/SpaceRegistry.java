package com.stardevllc.starchat.registry;

import com.stardevllc.registry.HashRegistry;
import com.stardevllc.registry.RegistryFlag;
import com.stardevllc.starchat.space.ChatSpace;
import com.stardevllc.starlib.objects.key.Keys;

public class SpaceRegistry extends HashRegistry<ChatSpace> {
    public SpaceRegistry() {
        super(Keys.of("spaces"), "Spaces", RegistryFlag.UNREGISTERING);
    }
}