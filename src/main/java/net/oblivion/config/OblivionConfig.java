package net.oblivion.config;

import me.shedaniel.autoconfig.ConfigData;
import me.shedaniel.autoconfig.annotation.Config;
import me.shedaniel.autoconfig.annotation.ConfigEntry;
import net.minecraft.util.math.MathHelper;

@Config(name = "oblivion")
@Config.Gui.Background("minecraft:textures/block/stone.png")
public class OblivionConfig implements ConfigData {

    @ConfigEntry.Gui.Tooltip
    @ConfigEntry.BoundedDiscrete(min = 20, max = 1200)
    public int guidelightTeleportTicks = 200;

    @ConfigEntry.Gui.Tooltip
    @ConfigEntry.BoundedDiscrete(min = 0, max = 6000)
    public int guidelightCooldownTicks = 200;

    @ConfigEntry.Gui.Tooltip
    @ConfigEntry.BoundedDiscrete(min = 0, max = 8)
    public int guidelightBaseRadius = 3;

    @ConfigEntry.Gui.Tooltip
    public double guidelightHorizontalRange = 2.5D;

    @ConfigEntry.Gui.Tooltip
    public double guidelightVerticalRange = 3.0D;

    @ConfigEntry.Gui.Tooltip
    public boolean guidelightTeleportNonPlayers = true;

    @ConfigEntry.Gui.Tooltip
    public float guidelightBreakExplosionPower = 7.0F;

    @Override
    public void validatePostLoad() {
        this.guidelightTeleportTicks = MathHelper.clamp(this.guidelightTeleportTicks, 20, 1200);
        this.guidelightCooldownTicks = MathHelper.clamp(this.guidelightCooldownTicks, 0, 6000);
        this.guidelightBaseRadius = MathHelper.clamp(this.guidelightBaseRadius, 0, 8);
        this.guidelightHorizontalRange = MathHelper.clamp(this.guidelightHorizontalRange, 0.5D, 16.0D);
        this.guidelightVerticalRange = MathHelper.clamp(this.guidelightVerticalRange, 0.5D, 16.0D);
        this.guidelightBreakExplosionPower = MathHelper.clamp(this.guidelightBreakExplosionPower, 0.0F, 20.0F);
    }
}
