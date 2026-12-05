package com.swiggy.android.dw.renderer.view.ui.layout;

import android.graphics.Canvas;
import android.widget.FrameLayout;
import com.swiggy.android.dw.renderer.view.h;
import com.swiggy.android.dw.renderer.view.ui.behaviour.d;
import com.swiggy.android.dw.schema.model.v2.i;
import com.swiggy.android.dw.schema.model.v2.y;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final class a extends FrameLayout implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.swiggy.android.dw.renderer.view.ui.behaviour.b f25734a;

    public a(h hVar) {
        com.swiggy.android.dw.renderer.view.ui.behaviour.b bVar = new com.swiggy.android.dw.renderer.view.ui.behaviour.b(hVar);
        super(hVar.f25691a);
        this.f25734a = bVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.getClass();
        com.swiggy.android.dw.renderer.view.ui.behaviour.b bVar = this.f25734a;
        bVar.b.getClass();
        super.dispatchDraw(canvas);
        bVar.b.g(canvas, this);
    }

    @NotNull
    public final com.swiggy.android.dw.renderer.view.ui.behaviour.b getBehaviour() {
        return this.f25734a;
    }

    @Override // com.swiggy.android.dw.renderer.view.ui.behaviour.d
    public i getDataModel() {
        return (i) ((y) this.f25734a.b.b);
    }

    @NotNull
    public h getViewContext() {
        return this.f25734a.f25716a;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f25734a.b.f();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f25734a.b.l();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.getClass();
        com.swiggy.android.dw.renderer.view.ui.behaviour.b bVar = this.f25734a;
        bVar.b.j(canvas, this);
        super.onDraw(canvas);
        bVar.b.getClass();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i2, int i3) {
        com.swiggy.android.dw.renderer.view.ui.behaviour.b bVar = this.f25734a;
        super.onMeasure(bVar.b.b(i2, i3), bVar.b.a(i2, i3));
    }

    @Override // com.swiggy.android.dw.renderer.view.ui.behaviour.d
    public void setDebugMode(boolean z) {
        this.f25734a.b.p = z;
    }
}
