package in.swiggy.android.track.v4.navigation;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class i extends o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.tejas.oldapi.models.track.pageconfig.e f66872a;

    public i(in.swiggy.android.tejas.oldapi.models.track.pageconfig.e eVar) {
        eVar.getClass();
        this.f66872a = eVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof i) && Intrinsics.e(this.f66872a, ((i) obj).f66872a);
    }

    public final int hashCode() {
        return this.f66872a.hashCode();
    }

    public final String toString() {
        return "AddProductExpiryAlert(productExpiryAlert=" + this.f66872a + ")";
    }
}
