/*
 * Copyright 2023 - 2026 dima_dencep.
 *
 * Licensed under the Open Software License, Version 3.0 (the "License");
 * you may not use this file except in compliance with the License.
 *
 * You may obtain a copy of the License at
 *     https://spdx.org/licenses/OSL-3.0.txt
 */

package org.redlance.dima_dencep.mods.rrls.screens;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.LoadingOverlay;
import net.minecraft.server.packs.resources.ReloadInstance;
import org.jetbrains.annotations.NotNull;

import java.util.concurrent.CompletableFuture;

/**
 * Plays the loading overlay over a config section screen, so a changed setting can be seen in action.
 */
public class OverlayPreview implements ReloadInstance {
    private final Minecraft minecraft = Minecraft.getInstance();
    private final LoadingOverlay overlay = new LoadingOverlay(this.minecraft, this, th -> {}, false);
    private float currentProgress;

    public void restart() {
        this.currentProgress = 0F;
        this.overlay.rrls$resetProgress();
        if (this.minecraft.gui.overlay == null) {
            this.minecraft.gui.setOverlay(this.overlay);
        }
    }

    public void tick() {
        if (isShown()) {
            this.currentProgress += 0.1F;
        }
    }

    public void hide() {
        if (isShown()) {
            this.minecraft.gui.setOverlay(null);
        }
    }

    private boolean isShown() {
        return this.minecraft.gui.overlay == this.overlay;
    }

    @Override
    public @NotNull CompletableFuture<?> done() {
        return CompletableFuture.completedFuture(null);
    }

    @Override
    public float getActualProgress() {
        return Math.clamp(this.currentProgress, 0.0F, 1.0F);
    }

    @Override
    public boolean isDone() {
        return isShown() && this.currentProgress > 1.5F;
    }
}
