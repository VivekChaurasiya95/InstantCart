package com.caverock.androidsvg;

import androidx.camera.camera2.internal.t2;

/* JADX INFO: loaded from: classes3.dex */
public final class d0 implements Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f15761a;
    public final SVG$Unit b;

    public d0(float f2) {
        this.f15761a = f2;
        this.b = SVG$Unit.px;
    }

    public final float a(a2 a2Var) {
        if (this.b != SVG$Unit.percent) {
            return d(a2Var);
        }
        y1 y1Var = a2Var.f15752c;
        t2 t2Var = y1Var.f15867g;
        if (t2Var == null) {
            t2Var = y1Var.f15866f;
        }
        float f2 = this.f15761a;
        if (t2Var == null) {
            return f2;
        }
        float fSqrt = t2Var.f1233d;
        float f3 = t2Var.f1234e;
        if (fSqrt != f3) {
            fSqrt = (float) (Math.sqrt((f3 * f3) + (fSqrt * fSqrt)) / 1.414213562373095d);
        }
        return (f2 * fSqrt) / 100.0f;
    }

    public final float b(a2 a2Var, float f2) {
        return this.b == SVG$Unit.percent ? (this.f15761a * f2) / 100.0f : d(a2Var);
    }

    public final float c() {
        float f2;
        float f3;
        int i2 = r.f15806a[this.b.ordinal()];
        float f4 = this.f15761a;
        if (i2 == 1) {
            return f4;
        }
        switch (i2) {
            case 4:
                return f4 * 96.0f;
            case 5:
                f2 = f4 * 96.0f;
                f3 = 2.54f;
                break;
            case 6:
                f2 = f4 * 96.0f;
                f3 = 25.4f;
                break;
            case 7:
                f2 = f4 * 96.0f;
                f3 = 72.0f;
                break;
            case 8:
                f2 = f4 * 96.0f;
                f3 = 6.0f;
                break;
            default:
                return f4;
        }
        return f2 / f3;
    }

    public final float d(a2 a2Var) {
        float textSize;
        int i2 = r.f15806a[this.b.ordinal()];
        float f2 = this.f15761a;
        switch (i2) {
            case 2:
                textSize = a2Var.f15752c.f15864d.getTextSize();
                break;
            case 3:
                textSize = a2Var.f15752c.f15864d.getTextSize() / 2.0f;
                break;
            case 4:
                a2Var.getClass();
                return f2 * 96.0f;
            case 5:
                a2Var.getClass();
                return (f2 * 96.0f) / 2.54f;
            case 6:
                a2Var.getClass();
                return (f2 * 96.0f) / 25.4f;
            case 7:
                a2Var.getClass();
                return (f2 * 96.0f) / 72.0f;
            case 8:
                a2Var.getClass();
                return (f2 * 96.0f) / 6.0f;
            case 9:
                y1 y1Var = a2Var.f15752c;
                t2 t2Var = y1Var.f15867g;
                if (t2Var == null) {
                    t2Var = y1Var.f15866f;
                }
                if (t2Var != null) {
                    return (f2 * t2Var.f1233d) / 100.0f;
                }
            default:
                return f2;
        }
        return textSize * f2;
    }

    public final float e(a2 a2Var) {
        if (this.b != SVG$Unit.percent) {
            return d(a2Var);
        }
        y1 y1Var = a2Var.f15752c;
        t2 t2Var = y1Var.f15867g;
        if (t2Var == null) {
            t2Var = y1Var.f15866f;
        }
        float f2 = this.f15761a;
        return t2Var == null ? f2 : (f2 * t2Var.f1234e) / 100.0f;
    }

    public final boolean f() {
        return this.f15761a < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
    }

    public final boolean g() {
        return this.f15761a == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
    }

    public final String toString() {
        return String.valueOf(this.f15761a) + this.b;
    }

    public d0(float f2, SVG$Unit sVG$Unit) {
        this.f15761a = f2;
        this.b = sVG$Unit;
    }
}
