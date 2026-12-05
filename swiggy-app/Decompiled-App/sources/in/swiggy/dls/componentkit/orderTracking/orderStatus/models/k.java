package in.swiggy.dls.componentkit.orderTracking.orderStatus.models;

import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.referral.y;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f81328a;
    public final TextColor b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final y f81329c;

    public k(String str, TextColor textColor, y yVar) {
        this.f81328a = str;
        this.b = textColor;
        this.f81329c = yVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof k) {
            k kVar = (k) obj;
            return Intrinsics.e(this.f81328a, kVar.f81328a) && this.b == kVar.b && this.f81329c == kVar.f81329c;
        }
        return false;
    }

    public final int hashCode() {
        String str = this.f81328a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        TextColor textColor = this.b;
        return this.f81329c.hashCode() + ((iHashCode + (textColor != null ? textColor.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbS = com.swiggy.gandalf.widgets.v2.h.s("PillHeaderConfig(headerImageId=", this.f81328a, ", backgroundColor=", this.b, ", onClick=");
        sbS.append(this.f81329c);
        sbS.append(")");
        return sbS.toString();
    }
}
