package androidx.camera.camera2.internal.compat.params;

import android.hardware.camera2.params.OutputConfiguration;

/* JADX INFO: loaded from: classes3.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final OutputConfiguration f993a;
    public long b = 1;

    public n(OutputConfiguration outputConfiguration) {
        this.f993a = outputConfiguration;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return this.f993a.equals(nVar.f993a) && this.b == nVar.b;
    }

    public final int hashCode() {
        int iHashCode = this.f993a.hashCode() ^ 31;
        return Long.hashCode(this.b) ^ ((iHashCode << 5) - iHashCode);
    }
}
