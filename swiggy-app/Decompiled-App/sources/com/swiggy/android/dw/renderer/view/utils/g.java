package com.swiggy.android.dw.renderer.view.utils;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Float f25828a;
    public final Float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Float f25829c;

    public /* synthetic */ g(Float f2, Float f3, int i2) {
        this((i2 & 1) != 0 ? null : f2, (i2 & 2) != 0 ? null : f3, (Float) null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return Intrinsics.e(this.f25828a, gVar.f25828a) && Intrinsics.e(this.b, gVar.b) && Intrinsics.e(this.f25829c, gVar.f25829c);
    }

    public final int hashCode() {
        Float f2 = this.f25828a;
        int iHashCode = (f2 == null ? 0 : f2.hashCode()) * 31;
        Float f3 = this.b;
        int iHashCode2 = (iHashCode + (f3 == null ? 0 : f3.hashCode())) * 31;
        Float f4 = this.f25829c;
        return iHashCode2 + (f4 != null ? f4.hashCode() : 0);
    }

    public final String toString() {
        return "TypographyCorrection(ascentDelta=" + this.f25828a + ", descentDelta=" + this.b + ", characterSpacing=" + this.f25829c + ")";
    }

    public g(Float f2, Float f3, Float f4) {
        this.f25828a = f2;
        this.b = f3;
        this.f25829c = f4;
    }
}
