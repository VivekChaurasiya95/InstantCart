package com.caverock.androidsvg;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;

/* JADX INFO: loaded from: classes3.dex */
public final class x1 extends in.swiggy.android.widget_item_large_dinersone_restaurant.di.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15852a;
    public float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f15853c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a2 f15854d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f15855e;

    public x1(a2 a2Var, float f2, float f3) {
        this.f15852a = 1;
        this.f15854d = a2Var;
        this.f15855e = new RectF();
        this.b = f2;
        this.f15853c = f3;
    }

    @Override // in.swiggy.android.widget_item_large_dinersone_restaurant.di.a
    public final boolean l(k1 k1Var) {
        switch (this.f15852a) {
            case 0:
                if (!(k1Var instanceof l1)) {
                    return true;
                }
                LogInstrumentation.w("SVGAndroidRenderer", "Using <textPath> elements in a clip path is not supported.");
                return false;
            default:
                if (!(k1Var instanceof l1)) {
                    return true;
                }
                l1 l1Var = (l1) k1Var;
                x0 x0VarG = k1Var.f15874a.g(l1Var.n);
                if (x0VarG == null) {
                    a2.o("TextPath path reference '%s' not found", l1Var.n);
                    return false;
                }
                j0 j0Var = (j0) x0VarG;
                Path path = (Path) new u1(j0Var.o).f15840c;
                Matrix matrix = j0Var.n;
                if (matrix != null) {
                    path.transform(matrix);
                }
                RectF rectF = new RectF();
                path.computeBounds(rectF, true);
                ((RectF) this.f15855e).union(rectF);
                return false;
        }
    }

    @Override // in.swiggy.android.widget_item_large_dinersone_restaurant.di.a
    public final void w(String str) {
        String str2;
        int i2 = this.f15852a;
        Object obj = this.f15855e;
        a2 a2Var = this.f15854d;
        switch (i2) {
            case 0:
                if (a2Var.V()) {
                    Path path = new Path();
                    str2 = str;
                    a2Var.f15752c.f15864d.getTextPath(str2, 0, str.length(), this.b, this.f15853c, path);
                    ((Path) obj).addPath(path);
                } else {
                    str2 = str;
                }
                this.b = a2Var.f15752c.f15864d.measureText(str2) + this.b;
                break;
            default:
                if (a2Var.V()) {
                    Rect rect = new Rect();
                    a2Var.f15752c.f15864d.getTextBounds(str, 0, str.length(), rect);
                    RectF rectF = new RectF(rect);
                    rectF.offset(this.b, this.f15853c);
                    ((RectF) obj).union(rectF);
                }
                this.b = a2Var.f15752c.f15864d.measureText(str) + this.b;
                break;
        }
    }

    public x1(a2 a2Var, float f2, float f3, Path path) {
        this.f15852a = 0;
        this.f15854d = a2Var;
        this.b = f2;
        this.f15853c = f3;
        this.f15855e = path;
    }
}
