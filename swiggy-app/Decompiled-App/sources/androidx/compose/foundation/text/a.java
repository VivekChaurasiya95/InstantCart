package androidx.compose.foundation.text;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class a implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4558a;
    public final /* synthetic */ long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f4559c;

    public /* synthetic */ a(long j2, androidx.compose.ui.q qVar) {
        this.f4558a = 0;
        this.b = j2;
        this.f4559c = qVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f4558a;
        Object obj3 = this.f4559c;
        long j2 = this.b;
        switch (i2) {
            case 0:
                androidx.compose.ui.q qVar = (androidx.compose.ui.q) obj3;
                androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
                int iIntValue = ((Integer) obj2).intValue();
                androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
                if (!i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    i0Var.c0();
                } else if (j2 != 9205357640488583168L) {
                    i0Var.j0(-1244013944);
                    androidx.compose.ui.q qVarM = androidx.compose.foundation.layout.n2.m(qVar, androidx.compose.ui.unit.i.b(j2), androidx.compose.ui.unit.i.a(j2), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12);
                    androidx.compose.ui.layout.z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.b, false);
                    int iHashCode = Long.hashCode(i0Var.T);
                    androidx.compose.runtime.internal.k kVarM = i0Var.m();
                    androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarM);
                    androidx.compose.ui.node.g.N0.getClass();
                    Function0 function0 = androidx.compose.ui.node.f.b;
                    i0Var.n0();
                    if (i0Var.S) {
                        i0Var.l(function0);
                    } else {
                        i0Var.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var, z0VarD, androidx.compose.ui.node.f.f7797g);
                    androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
                    androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
                    androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                    androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
                    d.b(0, 1, i0Var, null);
                    i0Var.s(true);
                    i0Var.s(false);
                } else {
                    i0Var.j0(-1243644858);
                    d.b(0, 0, i0Var, qVar);
                    i0Var.s(false);
                }
                break;
            case 1:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.menu.header.compose.b.b(j2, (androidx.compose.ui.q) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                break;
            default:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.discovery.card.compose.k.a(j2, (String) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ a(Object obj, long j2, int i2, int i3) {
        this.f4558a = i3;
        this.b = j2;
        this.f4559c = obj;
    }
}
