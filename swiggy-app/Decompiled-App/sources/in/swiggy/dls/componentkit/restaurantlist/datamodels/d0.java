package in.swiggy.dls.componentkit.restaurantlist.datamodels;

import in.swiggy.android.compose.screen.host.o6;
import in.swiggy.android.dls.icon.Icon;
import in.swiggy.android.dls.icon.IconColor;
import in.swiggy.android.dls.textview.TextColor;

/* JADX INFO: loaded from: classes8.dex */
public final class d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Icon f81859a;
    public final IconColor b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextColor f81860c;

    public d0(Icon icon, IconColor iconColor, TextColor textColor) {
        textColor.getClass();
        this.f81859a = icon;
        this.b = iconColor;
        this.f81860c = textColor;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d0)) {
            return false;
        }
        d0 d0Var = (d0) obj;
        return this.f81859a == d0Var.f81859a && this.b == d0Var.b && this.f81860c == d0Var.f81860c;
    }

    public final int hashCode() {
        Icon icon = this.f81859a;
        int iHashCode = (icon == null ? 0 : icon.hashCode()) * 31;
        IconColor iconColor = this.b;
        return this.f81860c.hashCode() + ((iHashCode + (iconColor != null ? iconColor.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SLAInfo(icon=");
        sb.append(this.f81859a);
        sb.append(", iconTint=");
        sb.append(this.b);
        sb.append(", textColor=");
        return o6.p(sb, this.f81860c, ")");
    }
}
