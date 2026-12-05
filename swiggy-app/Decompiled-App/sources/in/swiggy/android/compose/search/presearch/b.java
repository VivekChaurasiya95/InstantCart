package in.swiggy.android.compose.search.presearch;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f36456a;

    public b(String str) {
        str.getClass();
        this.f36456a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b) && Intrinsics.e(this.f36456a, ((b) obj).f36456a);
    }

    public final int hashCode() {
        return this.f36456a.hashCode();
    }

    public final String toString() {
        return w.D("RecentSearch(fullQuery=", this.f36456a, ")");
    }
}
