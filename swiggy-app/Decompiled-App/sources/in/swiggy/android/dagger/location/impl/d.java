package in.swiggy.android.dagger.location.impl;

import androidx.camera.camera2.internal.l;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f39933a;
    public final String b;

    public d(String str, String str2) {
        this.f39933a = str;
        this.b = str2;
    }

    public final String a() {
        return this.f39933a;
    }

    public final String b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.e(this.f39933a, dVar.f39933a) && Intrinsics.e(this.b, dVar.b);
    }

    public final int hashCode() {
        String str = this.f39933a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        return l.q("CellTowerKey(cellId=", this.f39933a, ", cellLac=", this.b, ")");
    }
}
