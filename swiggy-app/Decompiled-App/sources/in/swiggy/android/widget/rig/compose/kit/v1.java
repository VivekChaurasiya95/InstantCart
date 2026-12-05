package in.swiggy.android.widget.rig.compose.kit;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class v1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f77827a;
    public final Integer b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.widget.compose.kit.h0 f77828c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final RigToingNestedImpressionPolicy f77829d;

    public v1(String str, Integer num, in.swiggy.android.widget.compose.kit.h0 h0Var, RigToingNestedImpressionPolicy rigToingNestedImpressionPolicy) {
        rigToingNestedImpressionPolicy.getClass();
        this.f77827a = str;
        this.b = num;
        this.f77828c = h0Var;
        this.f77829d = rigToingNestedImpressionPolicy;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof v1) {
            v1 v1Var = (v1) obj;
            if (this.f77827a.equals(v1Var.f77827a) && Intrinsics.e(this.b, v1Var.b) && this.f77828c == v1Var.f77828c && this.f77829d == v1Var.f77829d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.f77827a.hashCode() * 31;
        Integer num = this.b;
        return this.f77829d.hashCode() + ((this.f77828c.hashCode() + ((iHashCode + (num == null ? 0 : num.hashCode())) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sbM = com.appsflyer.internal.k.m("RigToingNestedItemSlot(occurrenceKey=", this.f77827a, ", oneBasedDishPosition=", ", slot=", this.b);
        sbM.append(this.f77828c);
        sbM.append(", impressionPolicy=");
        sbM.append(this.f77829d);
        sbM.append(")");
        return sbM.toString();
    }
}
