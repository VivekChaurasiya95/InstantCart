package in.swiggy.android.widget.menu.header.compose.kit;

/* JADX INFO: loaded from: classes8.dex */
public final class r0 implements in.swiggy.android.widget.compose.kit.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f75600a;

    public r0(String str) {
        this.f75600a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof r0) && this.f75600a.equals(((r0) obj).f75600a);
    }

    public final int hashCode() {
        return this.f75600a.hashCode();
    }

    public final String toString() {
        return defpackage.w.D("OfferExpired(restaurantId=", this.f75600a, ")");
    }
}
