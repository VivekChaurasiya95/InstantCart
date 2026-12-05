package com.swiggy.android.dw.renderer.view.ui.view;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import androidx.appcompat.widget.AppCompatImageView;
import com.swiggy.android.dw.schema.model.v2.w;
import com.swiggy.android.dw.schema.properties.Icon;
import com.swiggy.android.dw.schema.properties.f2;
import com.swiggy.android.dw.schema.properties.g2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final class a extends AppCompatImageView implements com.swiggy.android.dw.renderer.view.ui.behaviour.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.swiggy.android.dw.renderer.view.ui.behaviour.c f25745a;

    public a(com.swiggy.android.dw.renderer.view.h hVar) {
        com.swiggy.android.dw.renderer.view.ui.behaviour.c cVar = new com.swiggy.android.dw.renderer.view.ui.behaviour.c(hVar);
        super(hVar.f25691a);
        this.f25745a = cVar;
    }

    private final void setAdditionalOptions(com.swiggy.android.dw.schema.model.v2.o oVar) {
        Icon icon = oVar.f26077d;
        if (icon == null) {
            super.setImageResource(0);
            return;
        }
        in.swiggy.android.dls.icon.Icon iconJ = in.swiggy.android.utils.toolargetool.d.J(icon);
        g2 g2Var = oVar.f26078e;
        g2Var.getClass();
        if (!(g2Var instanceof f2)) {
            androidx.work.impl.model.p.j();
            return;
        }
        String str = ((f2) g2Var).b;
        super.setImageResource(iconJ.getResId());
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(in.swiggy.android.widget.grid.rxcards.view.di.b.V(str));
        colorStateListValueOf.getClass();
        setImageTintList(colorStateListValueOf);
    }

    public final void c(a aVar, com.swiggy.android.dw.schema.model.v2.o oVar, w wVar) {
        oVar.getClass();
        this.f25745a.m(aVar, oVar, wVar);
        setAdditionalOptions(oVar);
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.getClass();
        canvas.getClass();
        com.swiggy.android.dw.renderer.view.ui.behaviour.c cVar = this.f25745a;
        cVar.i(canvas, this);
        super.dispatchDraw(canvas);
        cVar.g(canvas, this);
    }

    @NotNull
    public final com.swiggy.android.dw.renderer.view.ui.behaviour.c getBehaviour() {
        return this.f25745a;
    }

    @Override // com.swiggy.android.dw.renderer.view.ui.behaviour.d
    public com.swiggy.android.dw.schema.model.v2.o getDataModel() {
        return (com.swiggy.android.dw.schema.model.v2.o) this.f25745a.b;
    }

    @NotNull
    public com.swiggy.android.dw.renderer.view.h getViewContext() {
        return this.f25745a.f25717a;
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f25745a.f();
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f25745a.l();
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.getClass();
        canvas.getClass();
        com.swiggy.android.dw.renderer.view.ui.behaviour.c cVar = this.f25745a;
        cVar.j(canvas, this);
        super.onDraw(canvas);
        cVar.h(canvas, this);
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onMeasure(int i2, int i3) {
        com.swiggy.android.dw.renderer.view.ui.behaviour.c cVar = this.f25745a;
        super.onMeasure(cVar.b(i2, i3), cVar.a(i2, i3));
    }

    @Override // com.swiggy.android.dw.renderer.view.ui.behaviour.d
    public void setDebugMode(boolean z) {
        this.f25745a.p = z;
    }
}
