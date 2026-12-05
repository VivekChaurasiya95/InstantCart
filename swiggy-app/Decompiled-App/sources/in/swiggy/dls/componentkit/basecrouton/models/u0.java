package in.swiggy.dls.componentkit.basecrouton.models;

import androidx.compose.foundation.lazy.layout.v0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class u0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final v0 f80157a;
    public final Function0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final t0 f80158c;

    public u0(v0 v0Var, Function0 function0, t0 t0Var) {
        v0Var.getClass();
        this.f80157a = v0Var;
        this.b = function0;
        this.f80158c = t0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u0)) {
            return false;
        }
        u0 u0Var = (u0) obj;
        return Intrinsics.e(this.f80157a, u0Var.f80157a) && Intrinsics.e(this.b, u0Var.b) && Intrinsics.e(this.f80158c, u0Var.f80158c);
    }

    public final int hashCode() {
        int iHashCode = this.f80157a.hashCode() * 31;
        Function0 function0 = this.b;
        int iHashCode2 = (iHashCode + (function0 == null ? 0 : function0.hashCode())) * 31;
        t0 t0Var = this.f80158c;
        return iHashCode2 + (t0Var != null ? t0Var.hashCode() : 0);
    }

    public final String toString() {
        return "TrailingIconConfig(icon=" + this.f80157a + ", onClick=" + this.b + ", iconAsset=" + this.f80158c + ")";
    }

    public /* synthetic */ u0(v0 v0Var, Function0 function0, int i2) {
        this(v0Var, (i2 & 2) != 0 ? null : function0, (t0) null);
    }
}
