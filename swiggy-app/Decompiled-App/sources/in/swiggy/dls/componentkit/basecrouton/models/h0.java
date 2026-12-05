package in.swiggy.dls.componentkit.basecrouton.models;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.discovery.viewmodels.l f80033a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Integer f80034c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Integer f80035d;

    public h0(in.swiggy.android.discovery.viewmodels.l lVar, boolean z, Integer num, Integer num2) {
        this.f80033a = lVar;
        this.b = z;
        this.f80034c = num;
        this.f80035d = num2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h0)) {
            return false;
        }
        h0 h0Var = (h0) obj;
        return Intrinsics.e(this.f80033a, h0Var.f80033a) && this.b == h0Var.b && Intrinsics.e(this.f80034c, h0Var.f80034c) && Intrinsics.e(this.f80035d, h0Var.f80035d);
    }

    public final int hashCode() {
        in.swiggy.android.discovery.viewmodels.l lVar = this.f80033a;
        int iC = defpackage.w.c((lVar == null ? 0 : lVar.hashCode()) * 31, 31, this.b);
        Integer num = this.f80034c;
        int iHashCode = (iC + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.f80035d;
        return iHashCode + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        return "LayoutConfig(containerHeight=" + this.f80033a + ", showBackground=" + this.b + ", horizontalPadding=" + this.f80034c + ", contentHorizontalPadding=" + this.f80035d + ")";
    }

    public /* synthetic */ h0(in.swiggy.android.discovery.viewmodels.l lVar) {
        this(lVar, true, null, null);
    }
}
