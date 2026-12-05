package in.swiggy.android.searchresults;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class a0 extends k0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.mvvm.base.a f63929a;
    public final int b;

    public a0(in.swiggy.android.mvvm.base.a aVar, int i2) {
        this.f63929a = aVar;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a0)) {
            return false;
        }
        a0 a0Var = (a0) obj;
        return Intrinsics.e(this.f63929a, a0Var.f63929a) && this.b == a0Var.b;
    }

    public final int hashCode() {
        in.swiggy.android.mvvm.base.a aVar = this.f63929a;
        return Integer.hashCode(this.b) + ((aVar == null ? 0 : aVar.hashCode()) * 31);
    }

    public final String toString() {
        return "CrossItemLocationChanged(crossSellItemViewModel=" + this.f63929a + ", position=" + this.b + ")";
    }
}
