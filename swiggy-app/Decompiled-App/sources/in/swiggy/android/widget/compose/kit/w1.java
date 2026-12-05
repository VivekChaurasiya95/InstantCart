package in.swiggy.android.widget.compose.kit;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class w1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f69982a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f69983c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f69984d;

    public w1(String str, String str2, String str3, String str4) {
        str.getClass();
        this.f69982a = str;
        this.b = str2;
        this.f69983c = str3;
        this.f69984d = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w1)) {
            return false;
        }
        w1 w1Var = (w1) obj;
        return Intrinsics.e(this.f69982a, w1Var.f69982a) && this.b.equals(w1Var.b) && Intrinsics.e(this.f69983c, w1Var.f69983c) && Intrinsics.e(this.f69984d, w1Var.f69984d);
    }

    public final int hashCode() {
        int iB = defpackage.w.b(this.f69982a.hashCode() * 31, 31, this.b);
        String str = this.f69983c;
        int iHashCode = (iB + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f69984d;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.w(defpackage.w.w("SimilarRestaurantsTrigger(parentSlotId=", this.f69982a, ", menuLink=", this.b, ", relevanceSectionId="), this.f69983c, ", parentTheme=", this.f69984d, ")");
    }
}
