package in.swiggy.android.track.v4.navigation;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class c extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f66855a;

    public c(String str) {
        str.getClass();
        this.f66855a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c) && Intrinsics.e(this.f66855a, ((c) obj).f66855a);
    }

    public final int hashCode() {
        return Integer.hashCode(0) + (this.f66855a.hashCode() * 31);
    }

    public final String toString() {
        return defpackage.w.D("OrderCancellationFailed(errorMessage=", this.f66855a, ", duration=0)");
    }
}
