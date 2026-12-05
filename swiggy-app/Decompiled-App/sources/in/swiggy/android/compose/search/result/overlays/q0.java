package in.swiggy.android.compose.search.result.overlays;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class q0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f37122a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f37123c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f37124d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f37125e;

    public q0(String str, String str2, String str3, String str4, String str5) {
        androidx.compose.ui.unit.a.D(str, str2, str3, str4);
        this.f37122a = str;
        this.b = str2;
        this.f37123c = str3;
        this.f37124d = str4;
        this.f37125e = str5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q0)) {
            return false;
        }
        q0 q0Var = (q0) obj;
        return Intrinsics.e(this.f37122a, q0Var.f37122a) && Intrinsics.e(this.b, q0Var.b) && Intrinsics.e(this.f37123c, q0Var.f37123c) && Intrinsics.e(this.f37124d, q0Var.f37124d) && Intrinsics.e(this.f37125e, q0Var.f37125e);
    }

    public final int hashCode() {
        int iB = defpackage.w.b(defpackage.w.b(defpackage.w.b(this.f37122a.hashCode() * 31, 31, this.b), 31, this.f37123c), 31, this.f37124d);
        String str = this.f37125e;
        return iB + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sbW = defpackage.w.w("SearchNextQueryPredictionRow(id=", this.f37122a, ", query=", this.b, ", contentDescription=");
        androidx.compose.ui.unit.a.z(sbW, this.f37123c, ", actionLabel=", this.f37124d, ", imageUrl=");
        return androidx.camera.camera2.internal.l.v(sbW, this.f37125e, ")");
    }
}
