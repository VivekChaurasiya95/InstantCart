package com.swiggy.android.dw.renderer.view;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;

/* JADX INFO: loaded from: classes4.dex */
public final class b extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f25690a;
    public final float b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(Context context) {
        super(context);
        context.getClass();
        this.f25690a = -1.0f;
        this.b = -1.0f;
        setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        setAlpha(0.05f);
        setBackgroundResource(d.dw_bg_placeholder);
    }

    @Override // android.view.View
    public final float getHeight() {
        return this.b;
    }

    @Override // android.view.View
    public final float getWidth() {
        return this.f25690a;
    }
}
