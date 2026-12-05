package in.swiggy.android.widget.menu.cross.sell.compose.kit;

import defpackage.w;

/* JADX INFO: loaded from: classes8.dex */
public final class e implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f75102a;

    public e(String str) {
        this.f75102a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof e) && this.f75102a.equals(((e) obj).f75102a);
    }

    public final int hashCode() {
        return this.f75102a.hashCode();
    }

    public final String toString() {
        return w.D("DishTap(dishId=", this.f75102a, ")");
    }
}
