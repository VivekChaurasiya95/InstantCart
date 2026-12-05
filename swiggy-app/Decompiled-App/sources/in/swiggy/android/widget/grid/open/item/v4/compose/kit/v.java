package in.swiggy.android.widget.grid.open.item.v4.compose.kit;

/* JADX INFO: loaded from: classes8.dex */
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f72701a;
    public final boolean b;

    public v(int i2, boolean z) {
        this.f72701a = i2;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v)) {
            return false;
        }
        v vVar = (v) obj;
        return this.f72701a == vVar.f72701a && this.b == vVar.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(false) + defpackage.w.c(Integer.hashCode(this.f72701a) * 31, 31, this.b);
    }

    public final String toString() {
        return "OpenItemV4PassPriceUiModel(price=" + this.f72701a + ", isAvailable=" + this.b + ", isCurrentPriceVariant=false)";
    }
}
