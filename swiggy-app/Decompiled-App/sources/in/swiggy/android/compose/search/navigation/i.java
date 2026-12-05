package in.swiggy.android.compose.search.navigation;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.p0;

/* JADX INFO: loaded from: classes5.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p0 f36376a;
    public final kotlinx.coroutines.flow.g b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final kotlinx.coroutines.flow.c0 f36377c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a f36378d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Function1 f36379e;

    public i(p0 p0Var, kotlinx.coroutines.flow.g gVar, kotlinx.coroutines.flow.c0 c0Var, a aVar, Function1 function1) {
        p0Var.getClass();
        gVar.getClass();
        c0Var.getClass();
        this.f36376a = p0Var;
        this.b = gVar;
        this.f36377c = c0Var;
        this.f36378d = aVar;
        this.f36379e = function1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof i) {
            i iVar = (i) obj;
            if (Intrinsics.e(this.f36376a, iVar.f36376a) && Intrinsics.e(this.b, iVar.b) && Intrinsics.e(this.f36377c, iVar.f36377c) && this.f36378d == iVar.f36378d && this.f36379e.equals(iVar.f36379e)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f36379e.hashCode() + ((this.f36378d.hashCode() + ((this.f36377c.hashCode() + ((this.b.hashCode() + (this.f36376a.hashCode() * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SearchBarStatePort(state=");
        sb.append(this.f36376a);
        sb.append(", actions=");
        sb.append(this.b);
        sb.append(", childState=");
        sb.append(this.f36377c);
        sb.append(", dismissPredictionIfVisible=");
        sb.append(this.f36378d);
        sb.append(", dispatch=");
        return androidx.activity.a.q(sb, this.f36379e, ")");
    }
}
