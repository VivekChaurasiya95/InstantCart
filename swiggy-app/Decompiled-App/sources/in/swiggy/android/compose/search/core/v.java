package in.swiggy.android.compose.search.core;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class v implements o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f36148a;

    public v(String str) {
        str.getClass();
        this.f36148a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof v) && Intrinsics.e(this.f36148a, ((v) obj).f36148a);
    }

    public final int hashCode() {
        return this.f36148a.hashCode();
    }

    public final String toString() {
        return defpackage.w.D("QueryChanged(rawQuery=", this.f36148a, ")");
    }
}
