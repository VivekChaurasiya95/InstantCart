package in.swiggy.android.dls.compose.superbutton;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class u extends x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f44517a;
    public final Function0 b;

    public u(long j2, Function0 function0) {
        this.f44517a = j2;
        this.b = function0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u)) {
            return false;
        }
        u uVar = (u) obj;
        return this.f44517a == uVar.f44517a && Intrinsics.e(this.b, uVar.b);
    }

    public final int hashCode() {
        int iHashCode = Long.hashCode(this.f44517a) * 31;
        Function0 function0 = this.b;
        return iHashCode + (function0 == null ? 0 : function0.hashCode());
    }

    public final String toString() {
        return "Definite(duration=" + this.f44517a + ", onLoadFinished=" + this.b + ")";
    }
}
