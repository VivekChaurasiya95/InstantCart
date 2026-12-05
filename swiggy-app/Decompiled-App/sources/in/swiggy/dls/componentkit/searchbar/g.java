package in.swiggy.dls.componentkit.searchbar;

import in.swiggy.android.discovery.viewmodels.j;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class g extends in.swiggy.android.discovery.b {
    public final Function0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.dls.a f82000c;

    public g(j jVar, in.swiggy.android.dls.a aVar) {
        jVar.getClass();
        this.b = jVar;
        this.f82000c = aVar;
    }

    public final Function0 Z() {
        return this.b;
    }

    public final in.swiggy.android.dls.a a0() {
        return this.f82000c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return Intrinsics.e(this.b, gVar.b) && this.f82000c.equals(gVar.f82000c);
    }

    public final int hashCode() {
        return this.f82000c.hashCode() + (this.b.hashCode() * 31);
    }

    public final String toString() {
        return "Enable(clickListener=" + this.b + ", componentAccessibilityInfo=" + this.f82000c + ")";
    }
}
