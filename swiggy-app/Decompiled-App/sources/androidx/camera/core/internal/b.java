package androidx.camera.core.internal;

import androidx.camera.core.v1;

/* JADX INFO: loaded from: classes3.dex */
public final class b implements v1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f1648a;
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f1649c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f1650d;

    public b(float f2, float f3, float f4, float f5) {
        this.f1648a = f2;
        this.b = f3;
        this.f1649c = f4;
        this.f1650d = f5;
    }

    public static b e(v1 v1Var) {
        return new b(v1Var.d(), v1Var.a(), v1Var.c(), v1Var.b());
    }

    @Override // androidx.camera.core.v1
    public final float a() {
        return this.b;
    }

    @Override // androidx.camera.core.v1
    public final float b() {
        return this.f1650d;
    }

    @Override // androidx.camera.core.v1
    public final float c() {
        return this.f1649c;
    }

    @Override // androidx.camera.core.v1
    public final float d() {
        return this.f1648a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof b) {
            b bVar = (b) obj;
            if (Float.floatToIntBits(this.f1648a) == Float.floatToIntBits(bVar.f1648a) && Float.floatToIntBits(this.b) == Float.floatToIntBits(bVar.b) && Float.floatToIntBits(this.f1649c) == Float.floatToIntBits(bVar.f1649c) && Float.floatToIntBits(this.f1650d) == Float.floatToIntBits(bVar.f1650d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Float.floatToIntBits(this.f1650d) ^ ((((((Float.floatToIntBits(this.f1648a) ^ 1000003) * 1000003) ^ Float.floatToIntBits(this.b)) * 1000003) ^ Float.floatToIntBits(this.f1649c)) * 1000003);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ImmutableZoomState{zoomRatio=");
        sb.append(this.f1648a);
        sb.append(", maxZoomRatio=");
        sb.append(this.b);
        sb.append(", minZoomRatio=");
        sb.append(this.f1649c);
        sb.append(", linearZoom=");
        return androidx.activity.a.h(this.f1650d, "}", sb);
    }
}
