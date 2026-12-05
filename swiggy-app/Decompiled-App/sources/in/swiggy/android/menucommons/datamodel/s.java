package in.swiggy.android.menucommons.datamodel;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class s extends g1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f56093a;

    public s(String str) {
        this.f56093a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof s) && Intrinsics.e(this.f56093a, ((s) obj).f56093a);
    }

    public final int hashCode() {
        String str = this.f56093a;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final String toString() {
        return defpackage.w.D("LaunchDeeplink(url=", this.f56093a, ")");
    }
}
