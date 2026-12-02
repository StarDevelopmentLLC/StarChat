package com.stardevllc.starchat.registry;

import com.stardevllc.registry.HashRegistry;
import com.stardevllc.registry.RegistryFlag;
import com.stardevllc.starchat.channels.ChatChannel;
import com.stardevllc.starlib.objects.key.Keys;

public class ChannelRegistry extends HashRegistry<ChatChannel> {
    public ChannelRegistry(SpaceRegistry spaceRegistry) {
        super(Keys.of("channels"), "Channels", RegistryFlag.UNREGISTERING);
    }
}