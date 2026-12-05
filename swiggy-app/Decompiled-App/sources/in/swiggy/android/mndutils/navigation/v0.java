package in.swiggy.android.mndutils.navigation;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class v0 extends u4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Function0 f57403a;
    public final Function0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Function0 f57404c;

    public v0(Function0 function0, Function0 function1, in.swiggy.android.food.pageviewmodels.b bVar) {
        this.f57403a = function0;
        this.b = function1;
        this.f57404c = bVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v0)) {
            return false;
        }
        v0 v0Var = (v0) obj;
        return Intrinsics.e(this.f57403a, v0Var.f57403a) && Intrinsics.e(this.b, v0Var.b) && Intrinsics.e(this.f57404c, v0Var.f57404c);
    }

    public final int hashCode() {
        Function0 function0 = this.f57403a;
        int iHashCode = (function0 == null ? 0 : function0.hashCode()) * 31;
        Function0 function1 = this.b;
        int iHashCode2 = (iHashCode + (function1 == null ? 0 : function1.hashCode())) * 31;
        Function0 function2 = this.f57404c;
        return iHashCode2 + (function2 != null ? function2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LaunchGpsOffTwoStepsFragment(turnOnGPSAction=");
        sb.append(this.f57403a);
        sb.append(", dismissedByUserAction=");
        sb.append(this.b);
        sb.append(", onCancelDismissAction=");
        return com.swiggy.assure.v1.x0.o(sb, this.f57404c, ")");
    }
}
