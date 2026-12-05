package in.swiggy.dls.componentkit.basecrouton.models;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class k0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Integer f80067a;
    public final Integer b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Integer f80068c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Integer f80069d;

    public k0(Integer num, Integer num2, Integer num3, Integer num4) {
        this.f80067a = num;
        this.b = num2;
        this.f80068c = num3;
        this.f80069d = num4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k0)) {
            return false;
        }
        k0 k0Var = (k0) obj;
        return Intrinsics.e(this.f80067a, k0Var.f80067a) && Intrinsics.e(this.b, k0Var.b) && Intrinsics.e(this.f80068c, k0Var.f80068c) && Intrinsics.e(this.f80069d, k0Var.f80069d);
    }

    public final int hashCode() {
        Integer num = this.f80067a;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.b;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.f80068c;
        int iHashCode3 = (iHashCode2 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.f80069d;
        return iHashCode3 + (num4 != null ? num4.hashCode() : 0);
    }

    public final String toString() {
        return "Spacing(start=" + this.f80067a + ", top=" + this.b + ", end=" + this.f80068c + ", bottom=" + this.f80069d + ")";
    }

    public /* synthetic */ k0(int i2) {
        this(null, null, null, null);
    }
}
