package in.swiggy.android.track.v4.navigation;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class a0 extends o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f66850a;

    public a0(String str) {
        this.f66850a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a0) && Intrinsics.e(this.f66850a, ((a0) obj).f66850a);
    }

    public final int hashCode() {
        String str = this.f66850a;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final String toString() {
        return defpackage.w.D("SetStatusBarColor(color=", this.f66850a, ")");
    }
}
