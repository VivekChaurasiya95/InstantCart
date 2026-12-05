package in.swiggy.android.widget.menu.filter.badge.compose;

/* JADX INFO: loaded from: classes8.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f75305a;
    public final int b;

    public s(int i2, int i3) {
        this.f75305a = i2;
        this.b = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s)) {
            return false;
        }
        s sVar = (s) obj;
        return this.f75305a == sVar.f75305a && this.b == sVar.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (Integer.hashCode(this.f75305a) * 31);
    }

    public final String toString() {
        return defpackage.w.l("MenuFilterScrollPosition(itemIndex=", ", itemOffset=", this.f75305a, this.b, ")");
    }
}
