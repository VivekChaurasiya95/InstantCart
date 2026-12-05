package in.swiggy.android.widget.menu.cross.sell.compose.kit;

import defpackage.w;

/* JADX INFO: loaded from: classes8.dex */
public final class d implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f75101a;

    public d(String str) {
        this.f75101a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof d) && this.f75101a.equals(((d) obj).f75101a);
    }

    public final int hashCode() {
        return this.f75101a.hashCode();
    }

    public final String toString() {
        return w.D("DecrementTap(dishId=", this.f75101a, ")");
    }
}
