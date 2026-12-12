package com.bonelessdev.bonelesshorse.network;

import com.bonelessdev.bonelesshorse.BonelessHorse;
import com.bonelessdev.bonelesshorse.movement.HorseJumpService;

import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;

@EventBusSubscriber(modid = BonelessHorse.MODID)
public record HorseJumpPayload(Action action) implements CustomPacketPayload {
  public enum Action { START, RELEASE, CANCEL }

  public static final Type<HorseJumpPayload> TYPE = new Type<>(
      ResourceLocation.fromNamespaceAndPath(BonelessHorse.MODID, "horse_jump"));
  public static final StreamCodec<RegistryFriendlyByteBuf, HorseJumpPayload> STREAM_CODEC = StreamCodec.of(
      (buffer, payload) -> buffer.writeEnum(payload.action()),
      buffer -> new HorseJumpPayload(buffer.readEnum(Action.class)));

  @Override
  public Type<HorseJumpPayload> type() {
    return TYPE;
  }

  @SubscribeEvent
  public static void register(RegisterPayloadHandlersEvent event) {
    event.registrar("1").playToServer(TYPE, STREAM_CODEC, (payload, context) -> {
      if (context.player() instanceof ServerPlayer player) {
        HorseJumpService.handle(player, payload.action());
      }
    });
  }
}
