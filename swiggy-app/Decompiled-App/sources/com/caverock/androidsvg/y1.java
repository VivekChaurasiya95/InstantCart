package com.caverock.androidsvg;

import android.graphics.Paint;
import android.graphics.Typeface;
import androidx.camera.camera2.internal.t2;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;

/* JADX INFO: loaded from: classes3.dex */
public final class y1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final r0 f15862a;
    public boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f15863c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Paint f15864d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Paint f15865e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public t2 f15866f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public t2 f15867g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f15868h;

    public y1(y1 y1Var) {
        this.b = y1Var.b;
        this.f15863c = y1Var.f15863c;
        this.f15864d = new Paint(y1Var.f15864d);
        this.f15865e = new Paint(y1Var.f15865e);
        t2 t2Var = y1Var.f15866f;
        if (t2Var != null) {
            this.f15866f = new t2(t2Var);
        }
        t2 t2Var2 = y1Var.f15867g;
        if (t2Var2 != null) {
            this.f15867g = new t2(t2Var2);
        }
        this.f15868h = y1Var.f15868h;
        try {
            this.f15862a = (r0) y1Var.f15862a.clone();
        } catch (CloneNotSupportedException e2) {
            LogInstrumentation.e("SVGAndroidRenderer", "Unexpected clone error", e2);
            this.f15862a = r0.a();
        }
    }

    public y1() {
        Paint paint = new Paint();
        this.f15864d = paint;
        paint.setFlags(193);
        paint.setHinting(0);
        paint.setStyle(Paint.Style.FILL);
        Typeface typeface = Typeface.DEFAULT;
        paint.setTypeface(typeface);
        Paint paint2 = new Paint();
        this.f15865e = paint2;
        paint2.setFlags(193);
        paint2.setHinting(0);
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setTypeface(typeface);
        this.f15862a = r0.a();
    }
}
