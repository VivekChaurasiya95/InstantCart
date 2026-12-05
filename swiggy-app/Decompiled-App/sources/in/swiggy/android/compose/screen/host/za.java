package in.swiggy.android.compose.screen.host;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.FlowExtKt;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class za implements kotlin.jvm.functions.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35999a = 1;
    public final /* synthetic */ in.swiggy.android.widget.compose.factory.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f36000c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f36001d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f36002e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f36003f;

    public /* synthetic */ za(androidx.compose.ui.platform.f2 f2Var, androidx.compose.foundation.lazy.grid.y yVar, kotlinx.collections.immutable.b bVar, in.swiggy.android.widget.compose.factory.a aVar, in.swiggy.android.widget.compose.kit.k0 k0Var) {
        this.f36000c = f2Var;
        this.f36001d = yVar;
        this.f36002e = bVar;
        this.b = aVar;
        this.f36003f = k0Var;
    }

    @Override // kotlin.jvm.functions.c
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        int i2 = this.f35999a;
        Object obj4 = this.f36003f;
        Object obj5 = this.f36002e;
        Object obj6 = this.f36001d;
        Object obj7 = this.f36000c;
        switch (i2) {
            case 0:
                pb pbVar = (pb) obj7;
                androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj2;
                ((Integer) obj3).getClass();
                ((androidx.compose.animation.p) obj).getClass();
                vf vfVar = (vf) ((androidx.compose.runtime.y2) obj6).getValue();
                kotlinx.collections.immutable.b bVar = (kotlinx.collections.immutable.b) ((androidx.compose.runtime.y2) obj5).getValue();
                List list = (List) ((androidx.compose.runtime.y2) obj4).getValue();
                in.swiggy.android.widget.menu.cross.sell.compose.factory.f fVar = (in.swiggy.android.widget.menu.cross.sell.compose.factory.f) FlowExtKt.collectAsStateWithLifecycle(pbVar.m2, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, mVar, 0, 7).getValue();
                in.swiggy.android.widget.menu.cross.sell.compose.factory.d dVar = pbVar.s;
                in.swiggy.android.widget.compose.kit.h0 h0Var = ((in.swiggy.android.widget.menu.cross.sell.compose.factory.g) dVar.p.f87960a.getValue()).b;
                if (h0Var == null) {
                    h0Var = dVar.f75078l;
                }
                uf.e(vfVar, bVar, list, pbVar, this.b, fVar, h0Var, androidx.compose.foundation.layout.n2.f3607c, mVar, 12615680);
                break;
            default:
                androidx.compose.ui.platform.f2 f2Var = (androidx.compose.ui.platform.f2) obj7;
                androidx.compose.foundation.lazy.grid.y yVar = (androidx.compose.foundation.lazy.grid.y) obj6;
                kotlinx.collections.immutable.b bVar2 = (kotlinx.collections.immutable.b) obj5;
                in.swiggy.android.widget.compose.kit.k0 k0Var = (in.swiggy.android.widget.compose.kit.k0) obj4;
                androidx.compose.foundation.layout.y yVar2 = (androidx.compose.foundation.layout.y) obj;
                androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                yVar2.getClass();
                if ((iIntValue & 6) == 0) {
                    iIntValue |= ((androidx.compose.runtime.i0) mVar2).g(yVar2) ? 4 : 2;
                }
                androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar2;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 19) != 18)) {
                    boolean z = androidx.compose.ui.unit.g.b(yVar2.d(), 600.0f) >= 0;
                    int i3 = z ? 4 : 1;
                    androidx.compose.foundation.layout.k0 k0Var2 = androidx.compose.foundation.layout.n2.f3607c;
                    i0Var.j0(468356887);
                    in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                    i0Var.s(false);
                    androidx.compose.ui.q qVarD = androidx.compose.foundation.p.d(k0Var2, wVar.Q1(), androidx.compose.ui.graphics.i0.b);
                    boolean zG = i0Var.g(f2Var);
                    Object objU = i0Var.U();
                    androidx.compose.runtime.w0 w0Var = androidx.compose.runtime.l.f6605a;
                    if (zG || objU == w0Var) {
                        objU = new me(f2Var, 2);
                        i0Var.t0(objU);
                    }
                    androidx.compose.ui.q qVarA = androidx.compose.ui.input.pointer.f0.a(qVarD, f2Var, (PointerInputEventHandler) objU);
                    androidx.compose.foundation.lazy.grid.a aVar = new androidx.compose.foundation.lazy.grid.a(i3);
                    androidx.compose.foundation.layout.c2 c2VarC = androidx.compose.foundation.layout.k.c(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, z ? 150.0f : 102.0f, 7);
                    androidx.compose.foundation.layout.h hVar = new androidx.compose.foundation.layout.h(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, true, new androidx.appcompat.app.c0(false));
                    boolean zG2 = i0Var.g(bVar2) | i0Var.e(i3);
                    in.swiggy.android.widget.compose.factory.a aVar2 = this.b;
                    boolean zI = i0Var.i(aVar2) | zG2;
                    Object objU2 = i0Var.U();
                    if (zI || objU2 == w0Var) {
                        androidx.compose.material.g gVar = new androidx.compose.material.g(bVar2, i3, aVar2, k0Var, 1);
                        i0Var.t0(gVar);
                        objU2 = gVar;
                    }
                    in.swiggy.android.widget.grid.rxcards.view.di.b.c(aVar, qVarA, yVar, c2VarC, hVar, null, null, false, null, (Function1) objU2, i0Var, 196608, 976);
                } else {
                    i0Var.c0();
                }
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ za(pb pbVar, in.swiggy.android.widget.compose.factory.a aVar, androidx.compose.runtime.y2 y2Var, androidx.compose.runtime.y2 y2Var2, androidx.compose.runtime.y2 y2Var3) {
        this.f36000c = pbVar;
        this.b = aVar;
        this.f36001d = y2Var;
        this.f36002e = y2Var2;
        this.f36003f = y2Var3;
    }
}
