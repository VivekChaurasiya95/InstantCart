package in.swiggy.android.compose.search.suggestion;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class c implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f37564a;

    public c(String str) {
        str.getClass();
        this.f37564a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c) && Intrinsics.e(this.f37564a, ((c) obj).f37564a);
    }

    public final int hashCode() {
        return this.f37564a.hashCode();
    }

    public final String toString() {
        return defpackage.w.D("QueryDebounced(query=", this.f37564a, ")");
    }
}
