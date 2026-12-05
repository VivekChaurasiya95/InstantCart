package in.swiggy.dls.componentkit.restaurantlist.datamodels;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class k extends l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f81883a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f81884c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.c f81885d;

    public k(String str, String str2, String str3, in.swiggy.android.commons.utils.c cVar) {
        str.getClass();
        this.f81883a = str;
        this.b = str2;
        this.f81884c = str3;
        this.f81885d = cVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return Intrinsics.e(this.f81883a, kVar.f81883a) && Intrinsics.e(this.b, kVar.b) && Intrinsics.e(this.f81884c, kVar.f81884c) && this.f81885d.equals(kVar.f81885d);
    }

    public final int hashCode() {
        int iHashCode = this.f81883a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f81884c;
        return this.f81885d.hashCode() + ((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbW = defpackage.w.w("OneLabel(title=", this.f81883a, ", description=", this.b, ", offerSubText=");
        sbW.append(this.f81884c);
        sbW.append(", type=");
        sbW.append(this.f81885d);
        sbW.append(")");
        return sbW.toString();
    }
}
