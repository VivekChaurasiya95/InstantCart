package com.swiggy.android.dw.renderer.view.ui.view;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.Color;
import androidx.appcompat.widget.AppCompatImageView;
import com.swiggy.android.dw.schema.model.v2.h0;
import com.swiggy.android.dw.schema.model.v2.k1;
import com.swiggy.android.dw.schema.model.v2.w;
import com.swiggy.android.dw.schema.properties.c8;
import com.swiggy.android.dw.schema.properties.e5;
import com.swiggy.android.dw.schema.properties.x7;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final class g extends AppCompatImageView implements com.swiggy.android.dw.renderer.view.ui.behaviour.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.swiggy.android.dw.renderer.view.ui.behaviour.c f25753a;

    public g(com.swiggy.android.dw.renderer.view.h hVar) {
        com.swiggy.android.dw.renderer.view.ui.behaviour.c cVar = new com.swiggy.android.dw.renderer.view.ui.behaviour.c(hVar);
        super(hVar.f25691a);
        this.f25753a = cVar;
    }

    private final void setAdditionalOptions(h0 h0Var) {
        int color;
        int i2 = h0Var.f26040f;
        if (i2 == 1) {
            setFlatIcon(h0Var);
            return;
        }
        if (i2 != 2) {
            return;
        }
        super.setImageResource(com.swiggy.android.dw.renderer.view.d.dw_ic_rating_star);
        try {
            color = Color.parseColor(in.swiggy.android.tejas.feature.instamart.pathways.transformer.b.PATHWAY_SCROLL_MASTHEAD_SELECTED_COLOR);
        } catch (Exception unused) {
            color = -16777216;
        }
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(color);
        colorStateListValueOf.getClass();
        setImageTintList(colorStateListValueOf);
    }

    private final void setFlatIcon(h0 h0Var) {
        int color;
        int i2 = com.swiggy.android.dw.renderer.view.d.dw_ic_rating_star;
        String str = h0Var.f26038d;
        if (str == null) {
            str = "#000000";
        }
        super.setImageResource(i2);
        try {
            color = Color.parseColor(str);
        } catch (Exception unused) {
            color = -16777216;
        }
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(color);
        colorStateListValueOf.getClass();
        setImageTintList(colorStateListValueOf);
    }

    public final void c(g gVar, h0 h0Var, w wVar) {
        h0Var.getClass();
        h0 h0VarD = h0Var.d();
        k1 k1Var = h0VarD.f26037c;
        c8 c8Var = k1Var.f26052c;
        x7 x7Var = c8Var instanceof x7 ? (x7) c8Var : null;
        c8 c8Var2 = k1Var.f26053d;
        x7 x7Var2 = c8Var2 instanceof x7 ? (x7) c8Var2 : null;
        if (h0VarD.f26040f == 2 && x7Var != null) {
            float f2 = x7Var.b;
            if (f2 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && x7Var2 != null) {
                float f3 = x7Var2.b;
                if (f3 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    h0VarD = h0.c(h0VarD, null, k1.b(k1Var, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, new x7(f2 - 1.6f), new x7(f3 - 1.6f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, k1Var.f26059j.a(new e5(0.8f, 0.8f, 0.8f, 0.8f)), null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 2096627), null, null, 0, 29);
                }
            }
        }
        this.f25753a.m(gVar, h0VarD, wVar);
        setAdditionalOptions(h0VarD);
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.getClass();
        canvas.getClass();
        com.swiggy.android.dw.renderer.view.ui.behaviour.c cVar = this.f25753a;
        cVar.i(canvas, this);
        super.dispatchDraw(canvas);
        cVar.g(canvas, this);
    }

    @NotNull
    public final com.swiggy.android.dw.renderer.view.ui.behaviour.c getBehaviour() {
        return this.f25753a;
    }

    @Override // com.swiggy.android.dw.renderer.view.ui.behaviour.d
    public h0 getDataModel() {
        return (h0) this.f25753a.b;
    }

    @NotNull
    public com.swiggy.android.dw.renderer.view.h getViewContext() {
        return this.f25753a.f25717a;
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f25753a.f();
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f25753a.l();
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.getClass();
        canvas.getClass();
        com.swiggy.android.dw.renderer.view.ui.behaviour.c cVar = this.f25753a;
        cVar.j(canvas, this);
        super.onDraw(canvas);
        cVar.h(canvas, this);
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onMeasure(int i2, int i3) {
        com.swiggy.android.dw.renderer.view.ui.behaviour.c cVar = this.f25753a;
        super.onMeasure(cVar.b(i2, i3), cVar.a(i2, i3));
    }

    @Override // com.swiggy.android.dw.renderer.view.ui.behaviour.d
    public void setDebugMode(boolean z) {
        this.f25753a.p = z;
    }
}
