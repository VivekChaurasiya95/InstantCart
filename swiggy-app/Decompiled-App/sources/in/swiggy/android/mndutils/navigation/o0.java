package in.swiggy.android.mndutils.navigation;

import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final class o0 extends u4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.feature.dineout.loyalty.a f57344a;

    public o0(in.swiggy.android.feature.dineout.loyalty.a aVar) {
        this.f57344a = aVar;
    }

    public final Function1 a() {
        return this.f57344a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof o0) && this.f57344a == ((o0) obj).f57344a;
    }

    public final int hashCode() {
        return this.f57344a.hashCode();
    }

    public final String toString() {
        return "L1DeeplinkItem(l1DeepLink=" + this.f57344a + ")";
    }
}
