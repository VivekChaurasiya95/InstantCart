package in.swiggy.android.compose.screen.host;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class s2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h3 f35549a;
    public final a2 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.compose.navigation.i f35550c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final c2 f35551d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.compose.navigation.d f35552e;

    public s2(h3 h3Var, a2 a2Var, in.swiggy.android.compose.navigation.i iVar, c2 c2Var, in.swiggy.android.compose.navigation.d dVar) {
        h3Var.getClass();
        iVar.getClass();
        c2Var.getClass();
        dVar.getClass();
        this.f35549a = h3Var;
        this.b = a2Var;
        this.f35550c = iVar;
        this.f35551d = c2Var;
        this.f35552e = dVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof s2) {
            s2 s2Var = (s2) obj;
            if (Intrinsics.e(this.f35549a, s2Var.f35549a) && this.b == s2Var.b && Intrinsics.e(this.f35550c, s2Var.f35550c) && Intrinsics.e(this.f35551d, s2Var.f35551d) && Intrinsics.e(this.f35552e, s2Var.f35552e)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f35552e.hashCode() + ((this.f35551d.hashCode() + ((this.f35550c.hashCode() + ((this.b.hashCode() + (this.f35549a.hashCode() * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "ComposeHostNavigationContext(controller=" + this.f35549a + ", commandSink=" + this.b + ", navigationResultDecorator=" + this.f35550c + ", componentStore=" + this.f35551d + ", entryNavigationHandlerFactory=" + this.f35552e + ")";
    }
}
