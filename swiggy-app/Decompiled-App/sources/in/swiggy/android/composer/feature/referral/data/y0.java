package in.swiggy.android.composer.feature.referral.data;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class y0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f38316a;
    public final String b;

    public y0(String str, String str2) {
        this.f38316a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y0)) {
            return false;
        }
        y0 y0Var = (y0) obj;
        return Intrinsics.e(this.f38316a, y0Var.f38316a) && Intrinsics.e(this.b, y0Var.b);
    }

    public final int hashCode() {
        String str = this.f38316a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.q("SearchTabChipModel(contactTitle=", this.f38316a, ", remainderTitle=", this.b, ")");
    }
}
