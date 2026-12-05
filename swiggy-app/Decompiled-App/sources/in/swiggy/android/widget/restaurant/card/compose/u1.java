package in.swiggy.android.widget.restaurant.card.compose;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class u1 extends _COROUTINE.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f77114e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f77115f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f77116g;

    public u1(String str, String str2, String str3) {
        this.f77114e = str;
        this.f77115f = str2;
        this.f77116g = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u1)) {
            return false;
        }
        u1 u1Var = (u1) obj;
        return Intrinsics.e(this.f77114e, u1Var.f77114e) && Intrinsics.e(this.f77115f, u1Var.f77115f) && Intrinsics.e(this.f77116g, u1Var.f77116g);
    }

    public final int hashCode() {
        String str = this.f77114e;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f77115f;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f77116g;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.v(defpackage.w.w("Closed(title=", this.f77114e, ", subtitle=", this.f77115f, ", message="), this.f77116g, ")");
    }
}
