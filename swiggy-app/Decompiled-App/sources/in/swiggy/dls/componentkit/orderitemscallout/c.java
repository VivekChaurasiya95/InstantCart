package in.swiggy.dls.componentkit.orderitemscallout;

import defpackage.w;
import in.swiggy.android.dls.icon.Icon;
import in.swiggy.android.dls.icon.IconColor;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f81427a;
    public final in.swiggy.android.dls.span.e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.dls.span.e f81428c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Icon f81429d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final IconColor f81430e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.dls.span.e f81431f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f81432g;

    public c(String str, in.swiggy.android.dls.span.e eVar, in.swiggy.android.dls.span.e eVar2, Icon icon, IconColor iconColor, in.swiggy.android.dls.span.e eVar3, boolean z) {
        this.f81427a = str;
        this.b = eVar;
        this.f81428c = eVar2;
        this.f81429d = icon;
        this.f81430e = iconColor;
        this.f81431f = eVar3;
        this.f81432g = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof c) {
            c cVar = (c) obj;
            if (this.f81427a.equals(cVar.f81427a) && this.b == cVar.b && Intrinsics.e(this.f81428c, cVar.f81428c) && this.f81429d == cVar.f81429d && this.f81430e == cVar.f81430e && Intrinsics.e(this.f81431f, cVar.f81431f) && this.f81432g == cVar.f81432g) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (this.f81427a.hashCode() * 31)) * 31;
        in.swiggy.android.dls.span.e eVar = this.f81428c;
        int iHashCode2 = (iHashCode + (eVar == null ? 0 : eVar.hashCode())) * 31;
        Icon icon = this.f81429d;
        int iHashCode3 = (iHashCode2 + (icon == null ? 0 : icon.hashCode())) * 31;
        IconColor iconColor = this.f81430e;
        int iHashCode4 = (iHashCode3 + (iconColor == null ? 0 : iconColor.hashCode())) * 31;
        in.swiggy.android.dls.span.e eVar2 = this.f81431f;
        return Boolean.hashCode(this.f81432g) + ((iHashCode4 + (eVar2 != null ? eVar2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("OrderItemRowData(quantityBadge=");
        sb.append(this.f81427a);
        sb.append(", label=");
        sb.append(this.b);
        sb.append(", trailingText=");
        sb.append(this.f81428c);
        sb.append(", trailingIcon=");
        sb.append(this.f81429d);
        sb.append(", trailingIconColor=");
        sb.append(this.f81430e);
        sb.append(", subtitle=");
        sb.append(this.f81431f);
        sb.append(", showDivider=");
        return w.q(sb, this.f81432g, ")");
    }
}
