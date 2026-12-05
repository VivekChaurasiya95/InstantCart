package in.swiggy.android.widget.restaurant.card.compose;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class v extends k.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f77117d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f77118e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f77119f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final CalloutType f77120g;

    public v(String str, String str2, String str3, CalloutType calloutType) {
        str.getClass();
        calloutType.getClass();
        this.f77117d = str;
        this.f77118e = str2;
        this.f77119f = str3;
        this.f77120g = calloutType;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v)) {
            return false;
        }
        v vVar = (v) obj;
        return Intrinsics.e(this.f77117d, vVar.f77117d) && Intrinsics.e(this.f77118e, vVar.f77118e) && Intrinsics.e(this.f77119f, vVar.f77119f) && this.f77120g == vVar.f77120g;
    }

    public final int hashCode() {
        int iHashCode = this.f77117d.hashCode() * 31;
        String str = this.f77118e;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f77119f;
        return this.f77120g.hashCode() + ((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbW = defpackage.w.w("OneLabel(title=", this.f77117d, ", description=", this.f77118e, ", offerSubText=");
        sbW.append(this.f77119f);
        sbW.append(", type=");
        sbW.append(this.f77120g);
        sbW.append(")");
        return sbW.toString();
    }
}
