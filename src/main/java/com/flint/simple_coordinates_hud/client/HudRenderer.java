
package com.flint.simple_coordinates_hud.client;

import com.flint.simple_coordinates_hud.SimpleCoordinatesHud;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Player;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RegisterGuiLayersEvent;

import java.util.Locale;

@EventBusSubscriber(
        modid = SimpleCoordinatesHud.MODID,
        bus = EventBusSubscriber.Bus.MOD,
        value = Dist.CLIENT
)
public class HudRenderer {

    private static final int X_OFFSET = 10;
    private static final int Y_OFFSET = 10;

    @SubscribeEvent
    public static void registerGuiLayers(RegisterGuiLayersEvent event) {
        ResourceLocation layerId = ResourceLocation.fromNamespaceAndPath(
                SimpleCoordinatesHud.MODID,
                "coordinates"
        );

        event.registerAboveAll(layerId, HudRenderer::render);
    }

    private static void render(GuiGraphics guiGraphics,
                               net.minecraft.client.DeltaTracker deltaTracker) {

        Minecraft minecraft = Minecraft.getInstance();
        Player player = minecraft.player;

        if (player == null || minecraft.level == null) {
            return;
        }

        if (minecraft.options.hideGui || minecraft.getDebugOverlay().showDebugScreen()) {
            return;
        }

        String coordinates = String.format(
                Locale.ROOT,
                "XYZ: %.1f / %.1f / %.1f",
                player.getX(),
                player.getY(),
                player.getZ()
        );

//        String direction = "Facing: " + getDirection(player);

        guiGraphics.drawString(
                minecraft.font,
                coordinates,
                X_OFFSET,
                Y_OFFSET,
                0xFFFFFF,
                true
        );

//        guiGraphics.drawString(
//                minecraft.font,
//                direction,
//                X_OFFSET,
//                Y_OFFSET + 12,
//                0xAAAAAA,
//                true
//        );
//    }


//    private static String getDirection(Player player) {
//        float yaw = player.getYRot();
//
//        int direction = Math.floorMod(
//                Math.round(yaw / 90.0F),
//                4
//        );
//
//        return switch (direction) {
//            case 0 -> "South (S)";
//            case 1 -> "West (W)";
//            case 2 -> "North (N)";
//            case 3 -> "East (E)";
//            default -> "Unknown";
//        };
    }

}
