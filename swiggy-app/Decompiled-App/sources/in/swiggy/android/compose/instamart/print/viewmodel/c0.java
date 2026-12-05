package in.swiggy.android.compose.instamart.print.viewmodel;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class c0 implements e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f33668a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.compose.instamart.print.composable.common.f f33669c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f33670d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f33671e;

    public c0(String str, String str2, in.swiggy.android.compose.instamart.print.composable.common.f fVar, String str3, String str4) {
        this.f33668a = str;
        this.b = str2;
        this.f33669c = fVar;
        this.f33670d = str3;
        this.f33671e = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c0)) {
            return false;
        }
        c0 c0Var = (c0) obj;
        return this.f33668a.equals(c0Var.f33668a) && this.b.equals(c0Var.b) && this.f33669c.equals(c0Var.f33669c) && Intrinsics.e(this.f33670d, c0Var.f33670d) && Intrinsics.e(this.f33671e, c0Var.f33671e);
    }

    public final int hashCode() {
        int iHashCode = (this.f33669c.hashCode() + defpackage.w.b(this.f33668a.hashCode() * 31, 31, this.b)) * 31;
        String str = this.f33670d;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f33671e;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = defpackage.w.w("Error(title=", this.f33668a, ", subtitle=", this.b, ", image=");
        sbW.append(this.f33669c);
        sbW.append(", superCtaLabel=");
        sbW.append(this.f33670d);
        sbW.append(", commonCtaLabel=");
        return androidx.camera.camera2.internal.l.v(sbW, this.f33671e, ")");
    }
}
