package in.swiggy.address.formV2.statemanagers.buildingPhoto;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class i extends j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f27955a;

    public i(String str) {
        str.getClass();
        this.f27955a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof i) && Intrinsics.e(this.f27955a, ((i) obj).f27955a);
    }

    public final int hashCode() {
        return this.f27955a.hashCode();
    }

    public final String toString() {
        return w.D("Remote(url=", this.f27955a, ")");
    }
}
