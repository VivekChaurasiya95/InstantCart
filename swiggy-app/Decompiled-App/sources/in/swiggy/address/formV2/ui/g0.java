package in.swiggy.address.formV2.ui;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f28253a;
    public final boolean b;

    public g0(List list, boolean z) {
        list.getClass();
        this.f28253a = list;
        this.b = z;
    }

    public final boolean a() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g0)) {
            return false;
        }
        g0 g0Var = (g0) obj;
        return Intrinsics.e(this.f28253a, g0Var.f28253a) && this.b == g0Var.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.f28253a.hashCode() * 31);
    }

    public final String toString() {
        return "ScreenComposition(order=" + this.f28253a + ", isTestVariant=" + this.b + ")";
    }
}
