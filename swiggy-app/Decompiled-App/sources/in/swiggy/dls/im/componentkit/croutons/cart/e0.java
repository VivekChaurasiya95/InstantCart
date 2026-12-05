package in.swiggy.dls.im.componentkit.croutons.cart;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i0 f83512a;
    public final h0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public List f83513c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f83514d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Double f83515e;

    public e0(i0 i0Var, h0 h0Var, ArrayList arrayList, String str, Double d2) {
        this.f83512a = i0Var;
        this.b = h0Var;
        this.f83513c = arrayList;
        this.f83514d = str;
        this.f83515e = d2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e0)) {
            return false;
        }
        e0 e0Var = (e0) obj;
        return Intrinsics.e(this.f83512a, e0Var.f83512a) && Intrinsics.e(this.b, e0Var.b) && Intrinsics.e(this.f83513c, e0Var.f83513c) && Intrinsics.e(this.f83514d, e0Var.f83514d) && this.f83515e.equals(e0Var.f83515e);
    }

    public final int hashCode() {
        i0 i0Var = this.f83512a;
        int iHashCode = (i0Var == null ? 0 : i0Var.hashCode()) * 31;
        h0 h0Var = this.b;
        int iHashCode2 = (iHashCode + (h0Var == null ? 0 : h0Var.hashCode())) * 31;
        List list = this.f83513c;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        String str = this.f83514d;
        return this.f83515e.hashCode() + ((iHashCode3 + (str != null ? str.hashCode() : 0)) * 31);
    }

    public final String toString() {
        List list = this.f83513c;
        StringBuilder sb = new StringBuilder("OfferDataV2(progressNudgeData=");
        sb.append(this.f83512a);
        sb.append(", progressBarConfig=");
        sb.append(this.b);
        sb.append(", postNudge=");
        androidx.activity.a.B(sb, list, ", preNudgeData=", this.f83514d, ", itemTotal=");
        sb.append(this.f83515e);
        sb.append(")");
        return sb.toString();
    }
}
