package in.swiggy.android.dodigitalmenu.model.response;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f46034a;
    public final Boolean b;

    public i(Boolean bool, boolean z) {
        this.f46034a = z;
        this.b = bool;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return this.f46034a == iVar.f46034a && Intrinsics.e(this.b, iVar.b);
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.f46034a) * 31;
        Boolean bool = this.b;
        return iHashCode + (bool == null ? 0 : bool.hashCode());
    }

    public final String toString() {
        return "UserSessionConfigState(exists=" + this.f46034a + ", consentValueV2=" + this.b + ")";
    }
}
