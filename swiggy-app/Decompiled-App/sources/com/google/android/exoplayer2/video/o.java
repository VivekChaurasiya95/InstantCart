package com.google.android.exoplayer2.video;

import android.hardware.display.DisplayManager;
import android.os.Handler;
import androidx.camera.core.b0;
import com.google.android.exoplayer2.util.x;

/* JADX INFO: loaded from: classes3.dex */
public final class o implements n, DisplayManager.DisplayListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final DisplayManager f19820a;
    public b0 b;

    public o(DisplayManager displayManager) {
        this.f19820a = displayManager;
    }

    @Override // com.google.android.exoplayer2.video.n
    public final void i(b0 b0Var) {
        this.b = b0Var;
        Handler handlerL = x.l(null);
        DisplayManager displayManager = this.f19820a;
        displayManager.registerDisplayListener(this, handlerL);
        b0Var.i(displayManager.getDisplay(0));
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayAdded(int i2) {
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayChanged(int i2) {
        b0 b0Var = this.b;
        if (b0Var == null || i2 != 0) {
            return;
        }
        b0Var.i(this.f19820a.getDisplay(0));
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayRemoved(int i2) {
    }

    @Override // com.google.android.exoplayer2.video.n
    public final void unregister() {
        this.f19820a.unregisterDisplayListener(this);
        this.b = null;
    }
}
