package com.codex.realseasons.network;

import com.codex.realseasons.RealSeasonsSharedData;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;

public final class RealSeasonsPackets {
    public static final Identifier ID_DISPLAY_DAYS = Identifier.fromNamespaceAndPath(RealSeasonsSharedData.MOD_ID, "display_days");
    public static final Identifier ID_SEASON_STATE = Identifier.fromNamespaceAndPath(RealSeasonsSharedData.MOD_ID, "season_state");

    public record DisplayDaysPayload(int days) implements CustomPacketPayload {
        public static final Type<DisplayDaysPayload> TYPE = new Type<>(ID_DISPLAY_DAYS);
        public static final StreamCodec<RegistryFriendlyByteBuf, DisplayDaysPayload> CODEC = StreamCodec.composite(
                ByteBufCodecs.VAR_INT, DisplayDaysPayload::days,
                DisplayDaysPayload::new
        );

        @Override
        public Type<? extends CustomPacketPayload> type() {
            return TYPE;
        }
    }

    public record SeasonStatePayload(int seasonCycleTicks) implements CustomPacketPayload {
        public static final Type<SeasonStatePayload> TYPE = new Type<>(ID_SEASON_STATE);
        public static final StreamCodec<RegistryFriendlyByteBuf, SeasonStatePayload> CODEC = StreamCodec.composite(
                ByteBufCodecs.VAR_INT, SeasonStatePayload::seasonCycleTicks,
                SeasonStatePayload::new
        );

        @Override
        public Type<? extends CustomPacketPayload> type() {
            return TYPE;
        }
    }

    private RealSeasonsPackets() {}
}
