package in.swiggy.android.widget.menu.cross.sell.compose.kit;

import defpackage.w;

/* JADX INFO: loaded from: classes8.dex */
public final class g implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f75104a;

    public g(String str) {
        this.f75104a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof g) && this.f75104a.equals(((g) obj).f75104a);
    }

    public final int hashCode() {
        return this.f75104a.hashCode();
    }

    public final String toString() {
        return w.D("IncrementTap(dishId=", this.f75104a, ")");
    }
}
