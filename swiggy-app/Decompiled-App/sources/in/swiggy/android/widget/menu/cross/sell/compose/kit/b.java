package in.swiggy.android.widget.menu.cross.sell.compose.kit;

import defpackage.w;

/* JADX INFO: loaded from: classes8.dex */
public final class b implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f75099a;

    public b(String str) {
        this.f75099a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b) && this.f75099a.equals(((b) obj).f75099a);
    }

    public final int hashCode() {
        return this.f75099a.hashCode();
    }

    public final String toString() {
        return w.D("AddTap(dishId=", this.f75099a, ")");
    }
}
