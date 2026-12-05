package in.swiggy.dls.im.componentkit.croutons.cart;

import androidx.appcompat.widget.a1;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f83550a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final double f83551c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f83552d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Function0 f83553e;

    public i(String str, String str2, double d2, boolean z, Function0 function0) {
        this.f83550a = str;
        this.b = str2;
        this.f83551c = d2;
        this.f83552d = z;
        this.f83553e = function0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return this.f83550a.equals(iVar.f83550a) && Intrinsics.e(this.b, iVar.b) && Double.compare(this.f83551c, iVar.f83551c) == 0 && this.f83552d == iVar.f83552d && this.f83553e.equals(iVar.f83553e);
    }

    public final int hashCode() {
        int iHashCode = this.f83550a.hashCode() * 31;
        String str = this.b;
        return this.f83553e.hashCode() + defpackage.w.c(a1.b(this.f83551c, (iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31), 31, this.f83552d);
    }

    public final String toString() {
        StringBuilder sbW = defpackage.w.w("ImCroutonBaseData(priceQuantityText=", this.f83550a, ", savingsText=", this.b, ", price=");
        sbW.append(this.f83551c);
        sbW.append(", isOutSideIMPage=");
        sbW.append(this.f83552d);
        sbW.append(", onExploreImClicked=");
        sbW.append(this.f83553e);
        sbW.append(")");
        return sbW.toString();
    }
}
