package in.swiggy.android.mndutils.navigation;

import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class j3 extends u4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.mndutils.model.e f57307a;
    public final BusinessLine b;

    public j3(in.swiggy.android.mndutils.model.e eVar, BusinessLine businessLine) {
        businessLine.getClass();
        this.f57307a = eVar;
        this.b = businessLine;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j3)) {
            return false;
        }
        j3 j3Var = (j3) obj;
        return Intrinsics.e(this.f57307a, j3Var.f57307a) && this.b == j3Var.b;
    }

    public final int hashCode() {
        in.swiggy.android.mndutils.model.e eVar = this.f57307a;
        return this.b.hashCode() + ((eVar == null ? 0 : eVar.hashCode()) * 31);
    }

    public final String toString() {
        return "ShowHomeFullScreenAnimation(lottieData=" + this.f57307a + ", businessLine=" + this.b + ")";
    }

    public /* synthetic */ j3() {
        this(null, BusinessLine.Food);
    }
}
