package com.google.android.material.internal;

import android.widget.ImageButton;

/* JADX INFO: loaded from: classes4.dex */
public abstract class n extends ImageButton {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f22199a;

    public final void a(int i2, boolean z) {
        super.setVisibility(i2);
        if (z) {
            this.f22199a = i2;
        }
    }

    public final int getUserSetVisibility() {
        return this.f22199a;
    }

    @Override // android.widget.ImageView, android.view.View
    public void setVisibility(int i2) {
        a(i2, true);
    }
}
