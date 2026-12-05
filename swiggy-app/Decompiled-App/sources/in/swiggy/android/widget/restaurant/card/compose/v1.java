package in.swiggy.android.widget.restaurant.card.compose;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class v1 extends _COROUTINE.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f77132e;

    public v1(String str) {
        this.f77132e = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof v1) && Intrinsics.e(this.f77132e, ((v1) obj).f77132e);
    }

    public final int hashCode() {
        String str = this.f77132e;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final String toString() {
        return defpackage.w.D("Disabled(description=", this.f77132e, ")");
    }
}
