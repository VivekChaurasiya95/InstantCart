package in.swiggy.dls.componentkit.basecrouton.models;

import com.swiggy.assure.v1.x0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final o0 f80161a;
    public final o0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Function0 f80162c;

    public x(o0 o0Var, o0 o0Var2, Function0 function0) {
        this.f80161a = o0Var;
        this.b = o0Var2;
        this.f80162c = function0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x)) {
            return false;
        }
        x xVar = (x) obj;
        return this.f80161a.equals(xVar.f80161a) && Intrinsics.e(this.b, xVar.b) && this.f80162c.equals(xVar.f80162c);
    }

    public final int hashCode() {
        int iHashCode = this.f80161a.hashCode() * 31;
        o0 o0Var = this.b;
        return this.f80162c.hashCode() + ((iHashCode + (o0Var == null ? 0 : o0Var.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CroutonsHalfCardAction(title=");
        sb.append(this.f80161a);
        sb.append(", subtitle=");
        sb.append(this.b);
        sb.append(", onClick=");
        return x0.o(sb, this.f80162c, ")");
    }
}
