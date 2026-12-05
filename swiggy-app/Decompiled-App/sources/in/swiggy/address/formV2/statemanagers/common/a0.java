package in.swiggy.address.formV2.statemanagers.common;

/* JADX INFO: loaded from: classes5.dex */
public final class a0 extends e0 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f27969g;

    public a0(int i2) {
        super(false, false, 0, false, false, false);
        this.f27969g = i2;
    }

    @Override // in.swiggy.address.formV2.statemanagers.common.e0
    public final int a() {
        return this.f27969g;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a0) && this.f27969g == ((a0) obj).f27969g;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f27969g);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.j(this.f27969g, "Paused(audioDuration=", ")");
    }
}
