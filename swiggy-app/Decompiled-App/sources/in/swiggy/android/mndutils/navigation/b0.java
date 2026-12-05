package in.swiggy.android.mndutils.navigation;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class b0 extends u4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f57231a;

    public b0(String str) {
        str.getClass();
        this.f57231a = str;
    }

    public final String a() {
        return this.f57231a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b0) && Intrinsics.e(this.f57231a, ((b0) obj).f57231a);
    }

    public final int hashCode() {
        return this.f57231a.hashCode();
    }

    public final String toString() {
        return defpackage.w.D("GetCurrentLocation(screenName=", this.f57231a, ")");
    }
}
