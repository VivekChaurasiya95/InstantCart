package in.swiggy.android.compose.search.result.filters;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class d0 implements g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f36700a;

    public d0(String str) {
        str.getClass();
        this.f36700a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof d0) && Intrinsics.e(this.f36700a, ((d0) obj).f36700a);
    }

    public final int hashCode() {
        return this.f36700a.hashCode();
    }

    public final String toString() {
        return defpackage.w.D("QuickTooltipDismissed(chipId=", this.f36700a, ")");
    }
}
