package in.swiggy.dls.im.componentkit.items;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class a1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Integer f83760a;
    public final Integer b;

    public a1(Integer num, Integer num2) {
        this.f83760a = num;
        this.b = num2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a1)) {
            return false;
        }
        a1 a1Var = (a1) obj;
        return Intrinsics.e(this.f83760a, a1Var.f83760a) && Intrinsics.e(this.b, a1Var.b);
    }

    public final int hashCode() {
        Integer num = this.f83760a;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.b;
        return iHashCode + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        return "SwitchCardStyle(borderColor=" + this.f83760a + ", offerPriceColor=" + this.b + ")";
    }
}
