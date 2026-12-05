package com.swiggy.android.dw.renderer.view.utils;

import android.graphics.Outline;
import android.graphics.Path;
import android.graphics.RectF;
import android.os.Build;
import android.view.View;
import com.swiggy.android.dw.schema.properties.b1;

/* JADX INFO: loaded from: classes4.dex */
public final class f extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.swiggy.android.dw.renderer.view.h f25827a;
    public final b1 b;

    public f(com.swiggy.android.dw.renderer.view.h hVar, b1 b1Var) {
        hVar.getClass();
        b1Var.getClass();
        this.f25827a = hVar;
        this.b = b1Var;
    }

    public final float[] a(com.swiggy.android.dw.renderer.view.h hVar) {
        hVar.getClass();
        b1 b1Var = this.b;
        float fC = hVar.c() * b1Var.f26134a;
        float fC2 = hVar.c() * b1Var.b;
        float fC3 = hVar.c() * b1Var.f26135c;
        float fC4 = hVar.c() * b1Var.f26136d;
        return new float[]{fC, fC, fC2, fC2, fC3, fC3, fC4, fC4};
    }

    public final Path b(float[] fArr, float f2, float f3) {
        fArr.getClass();
        Path path = new Path();
        path.addRoundRect(new RectF(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f2, f3), fArr, Path.Direction.CW);
        return path;
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        if (view == null) {
            return;
        }
        if (this.b.a()) {
            if (outline != null) {
                outline.setRect(0, 0, view.getWidth(), view.getHeight());
                return;
            }
            return;
        }
        Path pathB = b(a(this.f25827a), view.getWidth(), view.getHeight());
        if (Build.VERSION.SDK_INT >= 30) {
            if (outline != null) {
                outline.setPath(pathB);
            }
        } else if (outline != null) {
            outline.setConvexPath(pathB);
        }
    }
}
