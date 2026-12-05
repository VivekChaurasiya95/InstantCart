package in.swiggy.android.widget.restaurant.card.compose.factory;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f76921a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f76922c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.widget.restaurant.card.compose.p f76923d;

    public u(String str, String str2, String str3, in.swiggy.android.widget.restaurant.card.compose.p pVar) {
        this.f76921a = str;
        this.b = str2;
        this.f76922c = str3;
        this.f76923d = pVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u)) {
            return false;
        }
        u uVar = (u) obj;
        return Intrinsics.e(this.f76921a, uVar.f76921a) && Intrinsics.e(this.b, uVar.b) && Intrinsics.e(this.f76922c, uVar.f76922c) && Intrinsics.e(this.f76923d, uVar.f76923d);
    }

    public final int hashCode() {
        String str = this.f76921a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f76922c;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        in.swiggy.android.widget.restaurant.card.compose.p pVar = this.f76923d;
        return iHashCode3 + (pVar != null ? pVar.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = defpackage.w.w("OfferFields(overline=", this.f76921a, ", title=", this.b, ", description=");
        sbW.append(this.f76922c);
        sbW.append(", badge=");
        sbW.append(this.f76923d);
        sbW.append(")");
        return sbW.toString();
    }
}
