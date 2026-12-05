package in.swiggy.android.feature.fingerprint;

import androidx.camera.camera2.internal.l;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f48836a;
    public final String b;

    public d(String str, String str2) {
        str2.getClass();
        this.f48836a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f48836a.equals(dVar.f48836a) && Intrinsics.e(this.b, dVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f48836a.hashCode() * 31);
    }

    public final String toString() {
        return l.q("PlayIntegrityFingerprint(apiResponse=", this.f48836a, ", errorCode=", this.b, ")");
    }
}
