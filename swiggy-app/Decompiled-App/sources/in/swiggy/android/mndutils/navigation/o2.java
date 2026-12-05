package in.swiggy.android.mndutils.navigation;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class o2 extends u4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f57348a;

    public o2(String str) {
        this.f57348a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof o2) && Intrinsics.e(this.f57348a, ((o2) obj).f57348a);
    }

    public final int hashCode() {
        String str = this.f57348a;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final String toString() {
        return defpackage.w.D("RefreshCollection(link=", this.f57348a, ")");
    }
}
