package in.swiggy.android.compose.search.result;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class n implements t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f36929a;
    public final String b;

    public n(String str, String str2) {
        this.f36929a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return Intrinsics.e(this.f36929a, nVar.f36929a) && Intrinsics.e(this.b, nVar.b);
    }

    public final int hashCode() {
        String str = this.f36929a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.q("BlackZone(title=", this.f36929a, ", message=", this.b, ")");
    }
}
