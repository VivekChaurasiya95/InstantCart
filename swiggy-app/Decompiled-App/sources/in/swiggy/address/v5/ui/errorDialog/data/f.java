package in.swiggy.address.v5.ui.errorDialog.data;

/* JADX INFO: loaded from: classes5.dex */
public final class f extends h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.koordinates.core.e f29039a;
    public final boolean b;

    public f(in.swiggy.koordinates.core.e eVar, boolean z) {
        this.f29039a = eVar;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return this.f29039a.equals(fVar.f29039a) && this.b == fVar.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.f29039a.hashCode() * 31);
    }

    public final String toString() {
        return "RETRY_RG_CALL(latLng=" + this.f29039a + ", animateToLocation=" + this.b + ")";
    }
}
