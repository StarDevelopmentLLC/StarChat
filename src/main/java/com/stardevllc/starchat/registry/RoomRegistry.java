package com.stardevllc.starchat.registry;

import com.stardevllc.registry.HashRegistry;
import com.stardevllc.registry.RegistryFlag;
import com.stardevllc.starchat.rooms.ChatRoom;
import com.stardevllc.starlib.objects.key.Keys;

public class RoomRegistry extends HashRegistry<ChatRoom> {
    public RoomRegistry(SpaceRegistry spaceRegistry) {
        super(Keys.of("chatrooms"), "Chat Rooms", RegistryFlag.UNREGISTERING);
    }
}
