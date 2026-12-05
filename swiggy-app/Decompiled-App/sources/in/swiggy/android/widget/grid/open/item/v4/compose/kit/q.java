package in.swiggy.android.widget.grid.open.item.v4.compose.kit;

/* JADX INFO: loaded from: classes8.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f72684a;
    public final boolean b;

    public q(boolean z, boolean z2) {
        this.f72684a = z;
        this.b = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        return this.f72684a == qVar.f72684a && this.b == qVar.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (Boolean.hashCode(this.f72684a) * 31);
    }

    public final String toString() {
        return "OpenItemV4FavouriteUiModel(isVisible=" + this.f72684a + ", isSelected=" + this.b + ")";
    }
}
