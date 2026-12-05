package androidx.camera.camera2.internal.compat.params;

import android.hardware.camera2.params.OutputConfiguration;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final OutputConfiguration f991a;
    public String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f992c = 1;

    public l(OutputConfiguration outputConfiguration) {
        this.f991a = outputConfiguration;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return this.f991a.equals(lVar.f991a) && this.f992c == lVar.f992c && Objects.equals(this.b, lVar.b);
    }

    public final int hashCode() {
        int iHashCode = this.f991a.hashCode() ^ 31;
        int i2 = (iHashCode << 5) - iHashCode;
        String str = this.b;
        int iHashCode2 = (str == null ? 0 : str.hashCode()) ^ i2;
        return Long.hashCode(this.f992c) ^ ((iHashCode2 << 5) - iHashCode2);
    }
}
