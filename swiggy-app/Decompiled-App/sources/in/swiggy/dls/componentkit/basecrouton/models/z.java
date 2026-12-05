package in.swiggy.dls.componentkit.basecrouton.models;

import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f80175a;
    public final x b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final x f80176c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Function0 f80177d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Function0 f80178e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final a0 f80179f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final y f80180g;

    public z(List list, x xVar, x xVar2, Function0 function0, Function0 function1, a0 a0Var, y yVar) {
        this.f80175a = list;
        this.b = xVar;
        this.f80176c = xVar2;
        this.f80177d = function0;
        this.f80178e = function1;
        this.f80179f = a0Var;
        this.f80180g = yVar;
    }

    public static z a(z zVar, a0 a0Var) {
        List list = zVar.f80175a;
        x xVar = zVar.b;
        x xVar2 = zVar.f80176c;
        Function0 function0 = zVar.f80177d;
        Function0 function1 = zVar.f80178e;
        y yVar = zVar.f80180g;
        zVar.getClass();
        return new z(list, xVar, xVar2, function0, function1, a0Var, yVar);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z)) {
            return false;
        }
        z zVar = (z) obj;
        return this.f80175a.equals(zVar.f80175a) && this.b.equals(zVar.b) && this.f80176c.equals(zVar.f80176c) && this.f80177d.equals(zVar.f80177d) && this.f80178e.equals(zVar.f80178e) && Intrinsics.e(this.f80179f, zVar.f80179f) && this.f80180g.equals(zVar.f80180g);
    }

    public final int hashCode() {
        int iE = androidx.activity.a.e(this.f80178e, androidx.activity.a.e(this.f80177d, (this.f80176c.hashCode() + ((this.b.hashCode() + (this.f80175a.hashCode() * 31)) * 31)) * 31, 31), 31);
        a0 a0Var = this.f80179f;
        return this.f80180g.hashCode() + ((iE + (a0Var == null ? 0 : a0Var.hashCode())) * 31);
    }

    public final String toString() {
        return "CroutonsHalfCardDataModel(items=" + this.f80175a + ", primaryAction=" + this.b + ", secondaryAction=" + this.f80176c + ", onCloseClick=" + this.f80177d + ", onBackgroundClick=" + this.f80178e + ", slideOutTransition=" + this.f80179f + ", appearanceConfig=" + this.f80180g + ")";
    }
}
