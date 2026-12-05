package androidx.camera.camera2.internal.compat.params;

import android.hardware.camera2.params.OutputConfiguration;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final OutputConfiguration f987a;
    public String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f988c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f989d = 1;

    public j(OutputConfiguration outputConfiguration) {
        this.f987a = outputConfiguration;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return this.f987a.equals(jVar.f987a) && this.f988c == jVar.f988c && this.f989d == jVar.f989d && Objects.equals(this.b, jVar.b);
    }

    public final int hashCode() {
        int iHashCode = this.f987a.hashCode() ^ 31;
        int i2 = (this.f988c ? 1 : 0) ^ ((iHashCode << 5) - iHashCode);
        int i3 = (i2 << 5) - i2;
        String str = this.b;
        int iHashCode2 = (str == null ? 0 : str.hashCode()) ^ i3;
        return Long.hashCode(this.f989d) ^ ((iHashCode2 << 5) - iHashCode2);
    }
}
