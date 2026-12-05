package in.swiggy.android.mndutils.navigation;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class d1 extends u4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f57248a;

    public d1(String str) {
        str.getClass();
        this.f57248a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof d1) && Intrinsics.e(this.f57248a, ((d1) obj).f57248a);
    }

    public final int hashCode() {
        return this.f57248a.hashCode();
    }

    public final String toString() {
        return defpackage.w.D("LaunchMap(uri=", this.f57248a, ")");
    }
}
