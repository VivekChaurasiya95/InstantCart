package in.swiggy.address.formV2.statemanagers.common;

/* JADX INFO: loaded from: classes5.dex */
public final class c0 extends e0 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f27973g;

    public c0(int i2) {
        super(false, true, 1, false, false, true);
        this.f27973g = i2;
    }

    @Override // in.swiggy.address.formV2.statemanagers.common.e0
    public final int a() {
        return this.f27973g;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c0) && this.f27973g == ((c0) obj).f27973g;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f27973g);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.j(this.f27973g, "Recorded(audioDuration=", ")");
    }
}
