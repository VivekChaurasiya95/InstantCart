package in.swiggy.android.widget.rig.compose.kit;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class s0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f77800a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final RigRestaurantCardOfferType f77801c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final e f77802d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final RigRestaurantCardOfferLocalIcon f77803e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f77804f;

    public s0(String str, String str2, RigRestaurantCardOfferType rigRestaurantCardOfferType, e eVar, RigRestaurantCardOfferLocalIcon rigRestaurantCardOfferLocalIcon, String str3) {
        rigRestaurantCardOfferType.getClass();
        this.f77800a = str;
        this.b = str2;
        this.f77801c = rigRestaurantCardOfferType;
        this.f77802d = eVar;
        this.f77803e = rigRestaurantCardOfferLocalIcon;
        this.f77804f = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s0)) {
            return false;
        }
        s0 s0Var = (s0) obj;
        return this.f77800a.equals(s0Var.f77800a) && this.b.equals(s0Var.b) && this.f77801c == s0Var.f77801c && Intrinsics.e(this.f77802d, s0Var.f77802d) && this.f77803e == s0Var.f77803e && this.f77804f.equals(s0Var.f77804f);
    }

    public final int hashCode() {
        int iHashCode = (this.f77801c.hashCode() + defpackage.w.b(this.f77800a.hashCode() * 31, 31, this.b)) * 31;
        e eVar = this.f77802d;
        int iHashCode2 = (iHashCode + (eVar == null ? 0 : eVar.hashCode())) * 31;
        RigRestaurantCardOfferLocalIcon rigRestaurantCardOfferLocalIcon = this.f77803e;
        return this.f77804f.hashCode() + ((iHashCode2 + (rigRestaurantCardOfferLocalIcon != null ? rigRestaurantCardOfferLocalIcon.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbW = defpackage.w.w("RigRestaurantCardOfferUiModel(id=", this.f77800a, ", text=", this.b, ", type=");
        sbW.append(this.f77801c);
        sbW.append(", icon=");
        sbW.append(this.f77802d);
        sbW.append(", localIcon=");
        sbW.append(this.f77803e);
        sbW.append(", contentDescription=");
        sbW.append(this.f77804f);
        sbW.append(")");
        return sbW.toString();
    }
}
