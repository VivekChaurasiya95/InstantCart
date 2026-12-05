package in.swiggy.android.dls.titleBar.state;

import in.swiggy.android.dls.icon.Icon;
import in.swiggy.android.dls.icon.IconColor;

/* JADX INFO: loaded from: classes6.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Icon f45301a;
    public final IconColor b;

    public i(Icon icon, IconColor iconColor) {
        icon.getClass();
        iconColor.getClass();
        this.f45301a = icon;
        this.b = iconColor;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return this.f45301a == iVar.f45301a && this.b == iVar.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f45301a.hashCode() * 31);
    }

    public final String toString() {
        return "DlsIcon(icon=" + this.f45301a + ", iconColor=" + this.b + ")";
    }
}
