package in.swiggy.android.menucommons.datamodel;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class h extends g1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f56062a;
    public final String b;

    public h(String str, String str2) {
        str.getClass();
        this.f56062a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return Intrinsics.e(this.f56062a, hVar.f56062a) && Intrinsics.e(this.b, hVar.b);
    }

    public final int hashCode() {
        int iHashCode = this.f56062a.hashCode() * 31;
        String str = this.b;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.q("HandOnOutletSelectorClicked(restId=", this.f56062a, ", subSource=", this.b, ")");
    }
}
