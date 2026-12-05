package in.swiggy.android.compose.search.result.filters;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class e0 implements g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f36702a;

    public e0(String str) {
        str.getClass();
        this.f36702a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof e0) && Intrinsics.e(this.f36702a, ((e0) obj).f36702a);
    }

    public final int hashCode() {
        return this.f36702a.hashCode();
    }

    public final String toString() {
        return defpackage.w.D("SortClicked(chipId=", this.f36702a, ")");
    }
}
