package com.swiggy.android.dw.renderer.view.ui.layout;

import android.graphics.Canvas;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.swiggy.android.dw.renderer.view.h;
import com.swiggy.android.dw.renderer.view.ui.behaviour.d;
import com.swiggy.android.dw.schema.model.v2.k1;
import com.swiggy.android.dw.schema.model.v2.m1;
import com.swiggy.android.dw.schema.model.v2.t0;
import com.swiggy.android.dw.schema.model.v2.w;
import com.swiggy.android.dw.schema.model.v2.y;
import com.swiggy.android.dw.schema.properties.h5;
import java.util.Collection;
import java.util.Iterator;
import kotlin.collections.k0;
import kotlin.ranges.j;
import kotlin.ranges.r;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final class b extends LinearLayout implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.swiggy.android.dw.renderer.view.ui.behaviour.b f25735a;

    public b(h hVar) {
        com.swiggy.android.dw.renderer.view.ui.behaviour.b bVar = new com.swiggy.android.dw.renderer.view.ui.behaviour.b(hVar);
        super(hVar.f25691a);
        this.f25735a = bVar;
    }

    private final void setAdditionalOptions(t0 t0Var) {
        int i2 = t0Var.f26115f;
        h5.Companion.getClass();
        setOrientation((i2 == 0 ? 1 : 0) ^ 1);
        setGravity(in.swiggy.android.widget.grid.meals.view.di.a.m(t0Var.f26116g));
    }

    public final void a(b bVar, t0 t0Var, w wVar) {
        t0Var.getClass();
        com.swiggy.android.dw.renderer.view.ui.behaviour.b bVar2 = this.f25735a;
        bVar2.getClass();
        bVar.setClipToPadding(false);
        bVar2.b.m(bVar, t0Var, wVar);
        setAdditionalOptions(t0Var);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.getClass();
        com.swiggy.android.dw.renderer.view.ui.behaviour.b bVar = this.f25735a;
        bVar.b.getClass();
        super.dispatchDraw(canvas);
        bVar.b.g(canvas, this);
    }

    @NotNull
    public final com.swiggy.android.dw.renderer.view.ui.behaviour.b getBehaviour() {
        return this.f25735a;
    }

    @Override // com.swiggy.android.dw.renderer.view.ui.behaviour.d
    public t0 getDataModel() {
        return (t0) ((y) this.f25735a.b.b);
    }

    @NotNull
    public h getViewContext() {
        return this.f25735a.f25716a;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f25735a.b.f();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f25735a.b.l();
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.getClass();
        com.swiggy.android.dw.renderer.view.ui.behaviour.b bVar = this.f25735a;
        bVar.b.j(canvas, this);
        super.onDraw(canvas);
        bVar.b.getClass();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i2, int i3) {
        ViewGroup.LayoutParams layoutParams;
        m1 dataModel;
        com.swiggy.android.dw.renderer.view.ui.behaviour.b bVar = this.f25735a;
        int iB = bVar.b.b(i2, i3);
        int iA = bVar.b.a(i2, i3);
        super.onMeasure(iB, iA);
        if (View.MeasureSpec.getMode(iB) != 1073741824) {
            Iterable iterableK = r.k(0, getChildCount());
            if ((iterableK instanceof Collection) && ((Collection) iterableK).isEmpty()) {
                return;
            }
            Iterator it = iterableK.iterator();
            while (((j) it).f87490c) {
                View childAt = getChildAt(((k0) it).nextInt());
                k1 k1VarB = null;
                d dVar = childAt instanceof d ? (d) childAt : null;
                if (dVar != null && (dataModel = dVar.getDataModel()) != null) {
                    k1VarB = dataModel.b();
                }
                if (k1VarB != null && k1VarB.f26056g > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && (layoutParams = childAt.getLayoutParams()) != null && layoutParams.width == -1) {
                    super.onMeasure(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824), iA);
                    return;
                }
            }
        }
    }

    @Override // com.swiggy.android.dw.renderer.view.ui.behaviour.d
    public void setDebugMode(boolean z) {
        this.f25735a.b.p = z;
    }
}
