package androidx.camera.camera2.internal;

import android.graphics.RectF;

/* JADX INFO: loaded from: classes3.dex */
public final class t2 implements androidx.camera.core.v1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1231a = 0;
    public float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f1232c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f1233d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f1234e;

    public t2(t2 t2Var) {
        this.b = t2Var.b;
        this.f1232c = t2Var.f1232c;
        this.f1233d = t2Var.f1233d;
        this.f1234e = t2Var.f1234e;
    }

    @Override // androidx.camera.core.v1
    public float a() {
        return this.f1232c;
    }

    @Override // androidx.camera.core.v1
    public float b() {
        return this.f1234e;
    }

    @Override // androidx.camera.core.v1
    public float c() {
        return this.f1233d;
    }

    @Override // androidx.camera.core.v1
    public float d() {
        return this.b;
    }

    public float e() {
        return this.b + this.f1233d;
    }

    public float f() {
        return this.f1232c + this.f1234e;
    }

    public void g(float f2) {
        float f3 = this.f1233d;
        float f4 = this.f1232c;
        if (f2 > f4 || f2 < f3) {
            com.google.gson.internal.c.t(androidx.activity.a.h(f4, "]", defpackage.w.t("Requested zoomRatio ", f2, " is not within valid range [", f3, " , ")));
            return;
        }
        this.b = f2;
        float f5 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        if (f4 != f3) {
            if (f2 == f4) {
                f5 = 1.0f;
            } else if (f2 != f3) {
                float f6 = 1.0f / f3;
                f5 = ((1.0f / f2) - f6) / ((1.0f / f4) - f6);
            }
        }
        this.f1234e = f5;
    }

    public RectF h() {
        return new RectF(this.b, this.f1232c, e(), f());
    }

    public String toString() {
        switch (this.f1231a) {
            case 1:
                StringBuilder sb = new StringBuilder("[");
                sb.append(this.b);
                sb.append(" ");
                sb.append(this.f1232c);
                sb.append(" ");
                sb.append(this.f1233d);
                sb.append(" ");
                return androidx.activity.a.h(this.f1234e, "]", sb);
            default:
                return super.toString();
        }
    }

    public t2(float f2, float f3, float f4, float f5) {
        this.b = f2;
        this.f1232c = f3;
        this.f1233d = f4;
        this.f1234e = f5;
    }

    public t2(float f2, float f3) {
        this.f1232c = f2;
        this.f1233d = f3;
    }
}
