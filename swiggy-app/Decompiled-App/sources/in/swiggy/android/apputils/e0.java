package in.swiggy.android.apputils;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f30322a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f30323c;

    public e0(int i2, String str, int i3) {
        str.getClass();
        this.f30322a = i2;
        this.b = str;
        this.f30323c = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e0)) {
            return false;
        }
        e0 e0Var = (e0) obj;
        return this.f30322a == e0Var.f30322a && Intrinsics.e(this.b, e0Var.b) && this.f30323c == e0Var.f30323c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f30323c) + defpackage.w.b(Integer.hashCode(this.f30322a) * 31, 31, this.b);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.r(androidx.compose.ui.unit.a.n(this.f30322a, "ToingPriceComparisonConfig(stripFlipMaxCount=", ", tooltipImageAsset=", this.b, ", tooltipMaxLifetimeShows="), this.f30323c, ")");
    }
}
