package in.swiggy.android.composer.feature.referral.data;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class x0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Boolean f38314a;
    public final String b;

    public x0(Boolean bool, String str) {
        this.f38314a = bool;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x0)) {
            return false;
        }
        x0 x0Var = (x0) obj;
        return Intrinsics.e(this.f38314a, x0Var.f38314a) && Intrinsics.e(this.b, x0Var.b);
    }

    public final int hashCode() {
        Boolean bool = this.f38314a;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        String str = this.b;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        return "SearchDataModel(searchBar=" + this.f38314a + ", placeHolder=" + this.b + ")";
    }
}
