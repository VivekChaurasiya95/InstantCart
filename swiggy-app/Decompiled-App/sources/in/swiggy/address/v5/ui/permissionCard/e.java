package in.swiggy.address.v5.ui.permissionCard;

/* JADX INFO: loaded from: classes5.dex */
public final class e extends d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.address.ui.addAddress.b f29208a;

    public e(in.swiggy.address.ui.addAddress.b bVar) {
        this.f29208a = bVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof e) && this.f29208a.equals(((e) obj).f29208a);
    }

    public final int hashCode() {
        return this.f29208a.hashCode();
    }

    public final String toString() {
        return "Visible(locationPermissionState=" + this.f29208a + ")";
    }
}
