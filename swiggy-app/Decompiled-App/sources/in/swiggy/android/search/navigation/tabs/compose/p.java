package in.swiggy.android.search.navigation.tabs.compose;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final kotlinx.collections.immutable.b f63432a;
    public final String b;

    public p(String str, kotlinx.collections.immutable.b bVar) {
        bVar.getClass();
        str.getClass();
        this.f63432a = bVar;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        return Intrinsics.e(this.f63432a, pVar.f63432a) && Intrinsics.e(this.b, pVar.b);
    }

    public final int hashCode() {
        return Boolean.hashCode(false) + w.b(this.f63432a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return "SimpleSearchNavigationTabsState(tabs=" + this.f63432a + ", selectedRawTabId=" + this.b + ", hidden=false)";
    }
}
