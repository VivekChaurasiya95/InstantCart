package in.swiggy.android.track.v4.navigation;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class k1 extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f66882a;

    public k1(String str) {
        str.getClass();
        this.f66882a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof k1) && Intrinsics.e(this.f66882a, ((k1) obj).f66882a);
    }

    public final int hashCode() {
        return this.f66882a.hashCode();
    }

    public final String toString() {
        return defpackage.w.D("LaunchIMWebTracking(orderId=", this.f66882a, ")");
    }
}
