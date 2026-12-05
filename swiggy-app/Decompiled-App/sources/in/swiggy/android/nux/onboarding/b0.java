package in.swiggy.android.nux.onboarding;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class b0 extends d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f60873a;

    public b0(String str) {
        str.getClass();
        this.f60873a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b0) && Intrinsics.e(this.f60873a, ((b0) obj).f60873a);
    }

    public final int hashCode() {
        return Integer.hashCode(0) + (this.f60873a.hashCode() * 31);
    }

    public final String toString() {
        return defpackage.w.D("showSnackBar(message=", this.f60873a, ", duration=0)");
    }
}
