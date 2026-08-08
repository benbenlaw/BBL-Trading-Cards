package com.benbenlaw.bbltcg.network;

import com.benbenlaw.bbltcg.BBLTCG;
import com.benbenlaw.bbltcg.network.packet.ChangeScrollOffsetPacket;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.network.registration.PayloadRegistrar;

public class TCGMessages {

    public static void registerNetworking(final RegisterPayloadHandlersEvent event) {
        final PayloadRegistrar registrar = event.registrar(BBLTCG.MOD_ID);

        //Client -> Server
        registrar.playToServer(ChangeScrollOffsetPacket.TYPE, ChangeScrollOffsetPacket.STREAM_CODEC, ChangeScrollOffsetPacket.HANDLER);
    }
}
