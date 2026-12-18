/*
 * Copyright 2023 - 2026 dima_dencep.
 *
 * Licensed under the Open Software License, Version 3.0 (the "License");
 * you may not use this file except in compliance with the License.
 *
 * You may obtain a copy of the License at
 *     https://spdx.org/licenses/OSL-3.0.txt
 */

package org.redlance.dima_dencep.mods.rrls.fabric.screens;

import com.electronwill.nightconfig.core.UnmodifiableConfig;
import fuzs.forgeconfigapiport.fabric.neoforge.client.gui.ConfigurationScreen;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import org.jetbrains.annotations.NotNull;
import org.redlance.dima_dencep.mods.rrls.screens.OverlayPreview;

import java.util.Map;
import java.util.Set;

public class ConfigurationSectionScreenWithOverlay extends ConfigurationScreen.ConfigurationSectionScreen {
    private final OverlayPreview preview = new OverlayPreview();

    public ConfigurationSectionScreenWithOverlay(Context parentContext, Screen parent, Map<String, Object> valueSpecs, String key, Set<? extends UnmodifiableConfig.Entry> entrySet, Component title) {
        super(parentContext, parent, valueSpecs, key, entrySet, title);
    }

    @Override
    protected void onChanged(@NotNull String key) {
        super.onChanged(key);
        this.preview.restart();
    }

    @Override
    public @NotNull ConfigurationSectionScreenWithOverlay rebuild() {
        super.rebuild();
        return this;
    }

    @Override
    public void tick() {
        super.tick();
        this.preview.tick();
    }

    @Override
    public void added() {
        super.added();
        this.preview.restart();
    }

    @Override
    public void removed() {
        super.removed();
        this.preview.hide();
    }
}
