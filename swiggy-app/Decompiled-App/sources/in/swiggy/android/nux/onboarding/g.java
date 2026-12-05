package in.swiggy.android.nux.onboarding;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class g extends d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f60880a;

    public g(String str) {
        str.getClass();
        this.f60880a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof g) && Intrinsics.e(this.f60880a, ((g) obj).f60880a);
    }

    public final int hashCode() {
        return this.f60880a.hashCode();
    }

    public final String toString() {
        return defpackage.w.D("LaunchBrowser(url=", this.f60880a, ")");
    }
}
