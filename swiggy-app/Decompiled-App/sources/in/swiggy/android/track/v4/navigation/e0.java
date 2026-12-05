package in.swiggy.android.track.v4.navigation;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class e0 extends o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f66862a;

    public e0(String str) {
        str.getClass();
        this.f66862a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof e0) && Intrinsics.e(this.f66862a, ((e0) obj).f66862a);
    }

    public final int hashCode() {
        return Long.hashCode(4000L) + (this.f66862a.hashCode() * 31);
    }

    public final String toString() {
        return defpackage.w.D("ShowCriticalCommsToast(message=", this.f66862a, ", durationMs=4000)");
    }
}
