package com.swiggy.android.dw.renderer.view.ui.view;

import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.view.View;
import android.view.ViewGroup;
import com.swiggy.android.dw.schema.model.v2.b0;
import com.swiggy.android.dw.schema.model.v2.w;
import com.swiggy.android.dw.schema.properties.g3;
import com.swiggy.android.dw.schema.properties.h3;
import com.swiggy.android.dw.schema.properties.k3;
import com.swiggy.android.dw.schema.properties.p3;
import com.swiggy.android.dw.schema.properties.s3;
import com.swiggy.android.dw.schema.properties.v3;
import com.swiggy.android.dw.schema.properties.w3;
import com.swiggy.android.dw.schema.properties.x3;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.a0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final class c extends View implements com.swiggy.android.dw.renderer.view.ui.behaviour.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.swiggy.android.dw.renderer.view.h f25747a;
    public final com.swiggy.android.dw.renderer.view.ui.behaviour.c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Lazy f25748c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Lazy f25749d;

    public c(com.swiggy.android.dw.renderer.view.h hVar) {
        com.swiggy.android.dw.renderer.view.ui.behaviour.c cVar = new com.swiggy.android.dw.renderer.view.ui.behaviour.c(hVar);
        super(hVar.f25691a);
        this.f25747a = hVar;
        this.b = cVar;
        this.f25748c = LazyKt.lazy(new com.swiggy.android.dw.renderer.compose.n(9));
        this.f25749d = LazyKt.lazy(new com.swiggy.android.dw.renderer.compose.n(10));
    }

    private final Paint getPaint() {
        return (Paint) this.f25749d.getF87262a();
    }

    private final Path getPath() {
        return (Path) this.f25748c.getF87262a();
    }

    private final void setAdditionalOptions(b0 b0Var) {
        setLineProperties(b0Var);
    }

    private final void setLineProperties(b0 b0Var) {
        getPath().reset();
        getPaint().reset();
        Paint paint = getPaint();
        h3 h3Var = b0Var.f26007f;
        h3Var.getClass();
        if (h3Var instanceof g3) {
            paint.setColor(in.swiggy.android.widget.grid.rxcards.view.di.b.V(((g3) h3Var).b));
        } else {
            androidx.work.impl.model.p.j();
        }
    }

    public final void a(Canvas canvas, s3 s3Var, b0 b0Var) {
        s3Var.getClass();
        getPaint().setPathEffect(new DashPathEffect(new float[]{getViewContext().c() * s3Var.f26254c, getViewContext().c() * s3Var.b}, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO));
        c(canvas, b0Var);
    }

    public final void b(Canvas canvas, v3 v3Var, float f2, b0 b0Var) {
        getPaint().setStyle(Paint.Style.FILL);
        int i2 = b0Var.f26006e;
        k3.Companion.getClass();
        int i3 = 0;
        boolean z = i2 == 1;
        float width = getWidth();
        float height = getHeight();
        coil3.disk.a aVar = new coil3.disk.a(this, 7);
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        float marginStart = layoutParams instanceof ViewGroup.MarginLayoutParams ? ((ViewGroup.MarginLayoutParams) layoutParams).getMarginStart() : 0;
        ViewGroup.LayoutParams layoutParams2 = getLayoutParams();
        float marginEnd = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? ((ViewGroup.MarginLayoutParams) layoutParams2).getMarginEnd() : 0;
        ViewGroup.LayoutParams layoutParams3 = getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams3 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams3 : null;
        float f3 = marginLayoutParams != null ? marginLayoutParams.topMargin : 0;
        ViewGroup.LayoutParams layoutParams4 = getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams4 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams4 : null;
        ArrayList arrayListH = in.swiggy.android.instamart_widgets.di.a.h(v3Var, z, width, height, aVar, f2, marginStart, marginEnd, f3, marginLayoutParams2 != null ? marginLayoutParams2.bottomMargin : 0);
        getPath().reset();
        for (Object obj : arrayListH) {
            int i4 = i3 + 1;
            if (i3 < 0) {
                a0.p();
                throw null;
            }
            com.swiggy.android.dw.renderer.commons.a aVar2 = (com.swiggy.android.dw.renderer.commons.a) obj;
            if (i3 == 0) {
                getPath().moveTo(aVar2.f25463a, aVar2.b);
            }
            getPath().addCircle(aVar2.f25463a, aVar2.b, aVar2.f25464c, Path.Direction.CW);
            i3 = i4;
        }
        canvas.drawPath(getPath(), getPaint());
    }

    public final void c(Canvas canvas, b0 b0Var) {
        int paddingTop;
        int paddingBottom;
        com.swiggy.android.dw.renderer.commons.b bVar;
        int i2 = b0Var.f26006e;
        k3.Companion.getClass();
        boolean z = i2 == 1;
        if (z) {
            paddingTop = getPaddingStart();
            paddingBottom = getPaddingEnd();
        } else {
            paddingTop = getPaddingTop();
            paddingBottom = getPaddingBottom();
        }
        int i3 = paddingBottom + paddingTop;
        float width = getWidth();
        float height = getHeight();
        float f2 = i3;
        if (!z) {
            width = height;
        }
        float f3 = width - f2;
        Paint paint = getPaint();
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(f3);
        float width2 = getWidth();
        float height2 = getHeight();
        float paddingStart = getPaddingStart();
        float paddingEnd = getPaddingEnd();
        float paddingTop2 = getPaddingTop();
        float paddingBottom2 = getPaddingBottom();
        if (z) {
            float f4 = width2 / 2.0f;
            bVar = new com.swiggy.android.dw.renderer.commons.b(new com.swiggy.android.dw.renderer.commons.c(f4, paddingTop2), new com.swiggy.android.dw.renderer.commons.c(f4, height2 - paddingBottom2));
        } else {
            float f5 = height2 / 2.0f;
            bVar = new com.swiggy.android.dw.renderer.commons.b(new com.swiggy.android.dw.renderer.commons.c(paddingStart, f5), new com.swiggy.android.dw.renderer.commons.c(width2 - paddingEnd, f5));
        }
        com.swiggy.android.dw.renderer.commons.c cVar = bVar.f25465a;
        float f6 = cVar.f25466a;
        float f7 = cVar.b;
        com.swiggy.android.dw.renderer.commons.c cVar2 = bVar.b;
        canvas.drawLine(f6, f7, cVar2.f25466a, cVar2.b, getPaint());
    }

    public final void d(c cVar, b0 b0Var, w wVar) {
        b0Var.getClass();
        this.b.m(cVar, b0Var, wVar);
        setAdditionalOptions(b0Var);
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.getClass();
        canvas.getClass();
        com.swiggy.android.dw.renderer.view.ui.behaviour.c cVar = this.b;
        cVar.i(canvas, this);
        super.dispatchDraw(canvas);
        cVar.g(canvas, this);
    }

    @NotNull
    public final com.swiggy.android.dw.renderer.view.ui.behaviour.c getBehaviour() {
        return this.b;
    }

    @Override // com.swiggy.android.dw.renderer.view.ui.behaviour.d
    public b0 getDataModel() {
        return (b0) this.b.b;
    }

    @NotNull
    public com.swiggy.android.dw.renderer.view.h getViewContext() {
        return this.f25747a;
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.b.f();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.b.l();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int i2;
        int paddingStart;
        canvas.getClass();
        canvas.getClass();
        com.swiggy.android.dw.renderer.view.ui.behaviour.c cVar = this.b;
        cVar.j(canvas, this);
        super.onDraw(canvas);
        b0 dataModel = getDataModel();
        if (dataModel != null) {
            x3 x3Var = dataModel.f26005d;
            if (x3Var instanceof w3) {
                c(canvas, dataModel);
            } else if (x3Var instanceof s3) {
                a(canvas, (s3) x3Var, dataModel);
            } else if (x3Var instanceof v3) {
                b(canvas, (v3) x3Var, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, dataModel);
            } else {
                if (!(x3Var instanceof p3)) {
                    androidx.work.impl.model.p.j();
                    return;
                }
                p3 p3Var = (p3) x3Var;
                float f2 = p3Var.b;
                float f3 = p3Var.f26236c;
                int i3 = dataModel.f26006e;
                k3.Companion.getClass();
                boolean z = i3 == 1;
                float width = getWidth();
                float height = getHeight();
                if (!z) {
                    width = height;
                }
                float f4 = 2.0f * f2;
                s3 s3Var = new s3((width / getViewContext().c()) + f4, f3);
                v3 v3Var = new v3(f4 + f3);
                a(canvas, s3Var, dataModel);
                float fC = getViewContext().c() * (f2 + f3);
                if (z) {
                    ViewGroup.LayoutParams layoutParams = getLayoutParams();
                    ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
                    i2 = -(marginLayoutParams != null ? marginLayoutParams.topMargin : 0);
                    paddingStart = getPaddingTop();
                } else {
                    ViewGroup.LayoutParams layoutParams2 = getLayoutParams();
                    i2 = -(layoutParams2 instanceof ViewGroup.MarginLayoutParams ? ((ViewGroup.MarginLayoutParams) layoutParams2).getMarginStart() : 0);
                    paddingStart = getPaddingStart();
                }
                b(canvas, v3Var, fC + paddingStart + i2, dataModel);
            }
        }
        cVar.h(canvas, this);
    }

    @Override // android.view.View
    public final void onMeasure(int i2, int i3) {
        com.swiggy.android.dw.renderer.view.ui.behaviour.c cVar = this.b;
        super.onMeasure(cVar.b(i2, i3), cVar.a(i2, i3));
    }

    @Override // com.swiggy.android.dw.renderer.view.ui.behaviour.d
    public void setDebugMode(boolean z) {
        this.b.p = z;
    }
}
