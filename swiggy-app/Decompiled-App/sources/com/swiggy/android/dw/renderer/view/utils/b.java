package com.swiggy.android.dw.renderer.view.utils;

import android.graphics.Outline;
import android.graphics.Path;
import android.graphics.RectF;
import android.os.Build;
import android.view.View;
import com.swiggy.android.dw.schema.properties.b1;

/* JADX INFO: loaded from: classes4.dex */
public final class b extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.swiggy.android.dw.renderer.view.h f25811a;
    public final b1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.swiggy.android.dw.schema.model.v2.properties.h f25812c;

    public b(com.swiggy.android.dw.renderer.view.h hVar, b1 b1Var, com.swiggy.android.dw.schema.model.v2.properties.h hVar2) {
        hVar.getClass();
        b1Var.getClass();
        this.f25811a = hVar;
        this.b = b1Var;
        this.f25812c = hVar2;
    }

    public final Path a(float[] fArr, float f2, float f3) {
        fArr.getClass();
        com.swiggy.android.dw.schema.model.v2.properties.h hVar = this.f25812c;
        float fC = (this.f25811a.c() * (hVar != null ? hVar.a() : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) / 2.0f;
        Path path = new Path();
        path.addRoundRect(new RectF(fC, fC, f2 - fC, f3 - fC), fArr, Path.Direction.CW);
        return path;
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        if (view == null) {
            return;
        }
        b1 b1Var = this.b;
        if (b1Var.a()) {
            if (outline != null) {
                outline.setRect(0, 0, view.getWidth(), view.getHeight());
                return;
            }
            return;
        }
        com.swiggy.android.dw.renderer.view.h hVar = this.f25811a;
        hVar.getClass();
        float fC = hVar.c() * b1Var.f26134a;
        float fC2 = hVar.c() * b1Var.b;
        float fC3 = hVar.c() * b1Var.f26135c;
        float fC4 = hVar.c() * b1Var.f26136d;
        Path pathA = a(new float[]{fC, fC, fC2, fC2, fC3, fC3, fC4, fC4}, view.getWidth(), view.getHeight());
        if (Build.VERSION.SDK_INT >= 30) {
            if (outline != null) {
                outline.setPath(pathA);
            }
        } else if (outline != null) {
            outline.setConvexPath(pathA);
        }
    }
}
