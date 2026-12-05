package com.swiggy.android.dw.renderer.view.ui.view;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.Color;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import com.swiggy.android.dw.schema.model.v2.k1;
import com.swiggy.android.dw.schema.model.v2.w;
import com.swiggy.android.dw.schema.properties.b8;
import com.swiggy.android.dw.schema.properties.c8;
import com.swiggy.android.dw.schema.properties.l2;
import com.swiggy.android.dw.schema.properties.m2;
import com.swiggy.android.dw.schema.properties.q2;
import com.swiggy.android.dw.schema.properties.t2;
import com.swiggy.android.dw.schema.properties.w2;
import com.swiggy.android.dw.schema.properties.x2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final class b extends AppCompatImageView implements com.swiggy.android.dw.renderer.view.ui.behaviour.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.swiggy.android.dw.renderer.view.h f25746a;
    public final com.swiggy.android.dw.renderer.view.ui.behaviour.c b;

    public b(com.swiggy.android.dw.renderer.view.h hVar) {
        com.swiggy.android.dw.renderer.view.ui.behaviour.c cVar = new com.swiggy.android.dw.renderer.view.ui.behaviour.c(hVar);
        hVar.getClass();
        super(hVar.f25691a);
        this.f25746a = hVar;
        this.b = cVar;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0058  */
    private final void setAdditionalOptions(com.swiggy.android.dw.schema.model.v2.r rVar) {
        int i2 = rVar.f26095e;
        k1 k1Var = rVar.f26093c;
        m2.Companion.getClass();
        boolean z = false;
        int i3 = 1;
        boolean z2 = i2 == 2;
        c8 c8Var = k1Var.f26052c;
        b8 b8Var = b8.INSTANCE;
        boolean z3 = Intrinsics.e(c8Var, b8Var) || Intrinsics.e(k1Var.f26053d, b8Var);
        if (z2 && z3) {
            z = true;
        }
        setAdjustViewBounds(z);
        setScaleType(rVar);
        setTint(rVar);
        x2 x2Var = rVar.f26094d;
        if (x2Var == null) {
            setImageDrawable(null);
            return;
        }
        androidx.compose.foundation.j jVar = new androidx.compose.foundation.j(13, this, x2Var, rVar);
        if (x2Var instanceof t2) {
            t2 t2Var = (t2) x2Var;
            if (t2Var.f26258c == null && t2Var.f26259d == null) {
                if (getLayoutParams().width > 0 || getLayoutParams().height <= 0) {
                    if (isLaidOut() || isLayoutRequested()) {
                        addOnLayoutChangeListener(new androidx.viewpager2.adapter.a(i3, this, rVar, jVar));
                        return;
                    } else {
                        if (getDataModel() == rVar) {
                            jVar.invoke(Integer.valueOf(getWidth()), Integer.valueOf(getHeight()));
                            return;
                        }
                        return;
                    }
                }
            }
        } else if (x2Var instanceof w2) {
            if (getLayoutParams().width > 0) {
            }
            if (isLaidOut()) {
            }
            addOnLayoutChangeListener(new androidx.viewpager2.adapter.a(i3, this, rVar, jVar));
            return;
        } else if (!(x2Var instanceof q2)) {
            androidx.work.impl.model.p.j();
            return;
        }
        jVar.invoke(Integer.valueOf(getLayoutParams().width), Integer.valueOf(getLayoutParams().height));
    }

    private final void setScaleType(com.swiggy.android.dw.schema.model.v2.r rVar) {
        ImageView.ScaleType scaleType;
        int i2 = rVar.f26095e;
        l2 l2Var = m2.Companion;
        l2Var.getClass();
        if (i2 == 1) {
            scaleType = ImageView.ScaleType.FIT_XY;
        } else {
            l2Var.getClass();
            if (i2 == 2) {
                scaleType = ImageView.ScaleType.FIT_CENTER;
            } else {
                l2Var.getClass();
                scaleType = i2 == 3 ? ImageView.ScaleType.CENTER_CROP : ImageView.ScaleType.CENTER_CROP;
            }
        }
        setScaleType(scaleType);
    }

    private final void setTint(com.swiggy.android.dw.schema.model.v2.r rVar) {
        int color;
        ColorStateList colorStateListValueOf;
        String strO = in.swiggy.android.widget.rxcards.viewmodels.rdg.h.o(rVar.f26097g);
        if (strO != null) {
            try {
                color = Color.parseColor(strO);
            } catch (Exception unused) {
                color = -16777216;
            }
            colorStateListValueOf = ColorStateList.valueOf(color);
        } else {
            colorStateListValueOf = null;
        }
        setImageTintList(colorStateListValueOf);
    }

    public final void c(View view, com.swiggy.android.dw.schema.model.v2.r rVar, w wVar) {
        view.getClass();
        rVar.getClass();
        this.b.m(view, rVar, wVar);
        setAdditionalOptions(rVar);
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
    public com.swiggy.android.dw.schema.model.v2.r getDataModel() {
        return (com.swiggy.android.dw.schema.model.v2.r) this.b.b;
    }

    @NotNull
    public com.swiggy.android.dw.renderer.view.h getViewContext() {
        return this.f25746a;
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.b.f();
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.b.l();
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.getClass();
        canvas.getClass();
        com.swiggy.android.dw.renderer.view.ui.behaviour.c cVar = this.b;
        cVar.j(canvas, this);
        super.onDraw(canvas);
        cVar.h(canvas, this);
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onMeasure(int i2, int i3) {
        com.swiggy.android.dw.renderer.view.ui.behaviour.c cVar = this.b;
        super.onMeasure(cVar.b(i2, i3), cVar.a(i2, i3));
    }

    @Override // com.swiggy.android.dw.renderer.view.ui.behaviour.d
    public void setDebugMode(boolean z) {
        this.b.p = z;
    }
}
