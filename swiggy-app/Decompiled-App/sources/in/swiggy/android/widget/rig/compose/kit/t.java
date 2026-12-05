package in.swiggy.android.widget.rig.compose.kit;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RigBaseOneType f77806a;
    public final String b;

    public t(RigBaseOneType rigBaseOneType, String str) {
        rigBaseOneType.getClass();
        this.f77806a = rigBaseOneType;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t)) {
            return false;
        }
        t tVar = (t) obj;
        return this.f77806a == tVar.f77806a && Intrinsics.e(this.b, tVar.b);
    }

    public final int hashCode() {
        int iHashCode = this.f77806a.hashCode() * 31;
        String str = this.b;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return "RigOptimisedOneUiModel(type=" + this.f77806a + ", offerText=" + this.b + ")";
    }
}
