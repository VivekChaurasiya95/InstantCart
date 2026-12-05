package in.swiggy.android.compose.search.result;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class r implements t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f37165a;

    public r(String str) {
        str.getClass();
        this.f37165a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof r) && Intrinsics.e(this.f37165a, ((r) obj).f37165a);
    }

    public final int hashCode() {
        return this.f37165a.hashCode();
    }

    public final String toString() {
        return defpackage.w.D("ServerMessage(message=", this.f37165a, ")");
    }
}
