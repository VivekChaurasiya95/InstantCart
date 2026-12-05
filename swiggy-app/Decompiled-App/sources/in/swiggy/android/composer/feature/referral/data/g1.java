package in.swiggy.android.composer.feature.referral.data;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class g1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f38224a;
    public final String b;

    public g1(String str, String str2) {
        str.getClass();
        str2.getClass();
        this.f38224a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g1)) {
            return false;
        }
        g1 g1Var = (g1) obj;
        return Intrinsics.e(this.f38224a, g1Var.f38224a) && Intrinsics.e(this.b, g1Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f38224a.hashCode() * 31);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.q("TrackerItemState(title=", this.f38224a, ", subTitle=", this.b, ")");
    }
}
