package in.swiggy.android.compose.search.core;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class z0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f36156a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f36157c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f36158d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f36159e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f36160f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f36161g;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ z0(String str, String str2, boolean z, boolean z2, long j2, int i2) {
        boolean z3;
        String str3 = (i2 & 1) != 0 ? "" : str;
        String str4 = (i2 & 2) != 0 ? "" : str2;
        boolean z4 = (i2 & 8) != 0 ? false : z;
        if ((i2 & 16) != 0) {
            z3 = str3.length() > 0;
        } else {
            z3 = z2;
        }
        this(str3, str4, false, z4, z3, (i2 & 32) != 0 ? 0L : j2, 0L);
    }

    public static z0 a(z0 z0Var, String str, String str2, boolean z, boolean z2, boolean z3, long j2, long j3, int i2) {
        if ((i2 & 1) != 0) {
            str = z0Var.f36156a;
        }
        String str3 = str;
        if ((i2 & 2) != 0) {
            str2 = z0Var.b;
        }
        String str4 = str2;
        if ((i2 & 4) != 0) {
            z = z0Var.f36157c;
        }
        boolean z4 = z;
        if ((i2 & 8) != 0) {
            z2 = z0Var.f36158d;
        }
        boolean z5 = z2;
        if ((i2 & 16) != 0) {
            z3 = z0Var.f36159e;
        }
        boolean z6 = z3;
        long j4 = (i2 & 32) != 0 ? z0Var.f36160f : j2;
        long j5 = (i2 & 64) != 0 ? z0Var.f36161g : j3;
        z0Var.getClass();
        str3.getClass();
        str4.getClass();
        return new z0(str3, str4, z4, z5, z6, j4, j5);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z0)) {
            return false;
        }
        z0 z0Var = (z0) obj;
        return Intrinsics.e(this.f36156a, z0Var.f36156a) && Intrinsics.e(this.b, z0Var.b) && this.f36157c == z0Var.f36157c && this.f36158d == z0Var.f36158d && this.f36159e == z0Var.f36159e && this.f36160f == z0Var.f36160f && this.f36161g == z0Var.f36161g;
    }

    public final int hashCode() {
        return Long.hashCode(this.f36161g) + androidx.camera.camera2.internal.l.c(defpackage.w.c(defpackage.w.c(defpackage.w.c(defpackage.w.b(this.f36156a.hashCode() * 31, 31, this.b), 31, this.f36157c), 31, this.f36158d), 31, this.f36159e), 31, this.f36160f);
    }

    public final String toString() {
        StringBuilder sbW = defpackage.w.w("SearchInputState(rawQuery=", this.f36156a, ", normalizedQuery=", this.b, ", isFocused=");
        com.airbnb.lottie.compose.a.A(sbW, this.f36157c, ", keyboardIntentActive=", this.f36158d, ", clearVisible=");
        sbW.append(this.f36159e);
        sbW.append(", cursorRequestId=");
        sbW.append(this.f36160f);
        return androidx.compose.ui.unit.a.k(this.f36161g, ", revision=", ")", sbW);
    }

    public z0(String str, String str2, boolean z, boolean z2, boolean z3, long j2, long j3) {
        str.getClass();
        str2.getClass();
        this.f36156a = str;
        this.b = str2;
        this.f36157c = z;
        this.f36158d = z2;
        this.f36159e = z3;
        this.f36160f = j2;
        this.f36161g = j3;
    }
}
