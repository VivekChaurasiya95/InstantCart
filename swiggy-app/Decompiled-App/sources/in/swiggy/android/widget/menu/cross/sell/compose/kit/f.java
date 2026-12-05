package in.swiggy.android.widget.menu.cross.sell.compose.kit;

import defpackage.w;

/* JADX INFO: loaded from: classes8.dex */
public final class f implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f75103a;

    public f(String str) {
        this.f75103a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof f) && this.f75103a.equals(((f) obj).f75103a);
    }

    public final int hashCode() {
        return this.f75103a.hashCode();
    }

    public final String toString() {
        return w.D("DishVisible(dishId=", this.f75103a, ")");
    }
}
