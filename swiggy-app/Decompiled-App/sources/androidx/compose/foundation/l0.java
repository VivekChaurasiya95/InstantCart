package androidx.compose.foundation;

import androidx.compose.runtime.y2;
import in.swiggy.android.widget.rig.compose.RigToingVisibilityPhase;
import in.swiggy.android.widget.rig.compose.kit.RigToingNestedImpressionPolicy;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$IntRef;
import org.mobilenativefoundation.store.store5.impl.RealStore$stream$1$invokeSuspend$$inlined$transform$2$1$1;

/* JADX INFO: loaded from: classes3.dex */
public final class l0 implements kotlinx.coroutines.flow.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3523a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f3524c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f3525d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f3526e;

    public /* synthetic */ l0(Object obj, Object obj2, Object obj3, Object obj4, int i2) {
        this.f3523a = i2;
        this.b = obj;
        this.f3524c = obj2;
        this.f3525d = obj3;
        this.f3526e = obj4;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0023  */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0091, code lost:
    
        if (r12.emit(r11, r0) == r1) goto L30;
     */
    @Override // kotlinx.coroutines.flow.h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object emit(Object obj, kotlin.coroutines.d dVar) {
        RealStore$stream$1$invokeSuspend$$inlined$transform$2$1$1 realStore$stream$1$invokeSuspend$$inlined$transform$2$1$1;
        kotlinx.coroutines.flow.h hVar;
        org.mobilenativefoundation.store.store5.m mVar;
        org.mobilenativefoundation.store.cache5.i iVar;
        Object objA;
        int i2 = this.f3523a;
        boolean z = false;
        boolean z2 = true;
        Object obj2 = this.f3526e;
        Object obj3 = this.f3525d;
        Object obj4 = this.f3524c;
        Object obj5 = this.b;
        switch (i2) {
            case 0:
                androidx.compose.foundation.interaction.k kVar = (androidx.compose.foundation.interaction.k) obj;
                Ref$IntRef ref$IntRef = (Ref$IntRef) obj3;
                Ref$IntRef ref$IntRef2 = (Ref$IntRef) obj4;
                Ref$IntRef ref$IntRef3 = (Ref$IntRef) obj5;
                if (kVar instanceof androidx.compose.foundation.interaction.n) {
                    ref$IntRef3.f87427a++;
                } else if ((kVar instanceof androidx.compose.foundation.interaction.o) || (kVar instanceof androidx.compose.foundation.interaction.m)) {
                    ref$IntRef3.f87427a--;
                } else if (kVar instanceof androidx.compose.foundation.interaction.i) {
                    ref$IntRef2.f87427a++;
                } else if (kVar instanceof androidx.compose.foundation.interaction.j) {
                    ref$IntRef2.f87427a--;
                } else if (kVar instanceof androidx.compose.foundation.interaction.f) {
                    ref$IntRef.f87427a++;
                } else if (kVar instanceof androidx.compose.foundation.interaction.g) {
                    ref$IntRef.f87427a--;
                }
                boolean z3 = ref$IntRef3.f87427a > 0;
                boolean z4 = ref$IntRef2.f87427a > 0;
                boolean z5 = ref$IntRef.f87427a > 0;
                m0 m0Var = (m0) obj2;
                if (m0Var.p != z3) {
                    m0Var.p = z3;
                    z = true;
                }
                if (m0Var.q != z4) {
                    m0Var.q = z4;
                    z = true;
                }
                if (m0Var.r != z5) {
                    m0Var.r = z5;
                } else {
                    z2 = z;
                }
                if (z2) {
                    androidx.compose.ui.node.k.f(m0Var);
                }
                return Unit.f87273a;
            case 1:
                in.swiggy.android.widget.compose.kit.a2 a2Var = (in.swiggy.android.widget.compose.kit.a2) obj;
                androidx.compose.runtime.h1 h1Var = (androidx.compose.runtime.h1) obj2;
                androidx.compose.runtime.h1 h1Var2 = (androidx.compose.runtime.h1) obj3;
                if (Intrinsics.e(((in.swiggy.android.compose.search.core.p0) h1Var2.getValue()).b, in.swiggy.android.compose.search.core.d1.f36088a) && Intrinsics.e(((in.swiggy.android.compose.search.core.p0) h1Var2.getValue()).f36132h, ((in.swiggy.android.compose.search.navigation.j) h1Var.getValue()).f36384a.f34590g)) {
                    in.swiggy.android.compose.search.navigation.e eVar = (in.swiggy.android.compose.search.navigation.e) obj4;
                    coil3.network.g.C(a2Var, (in.swiggy.android.compose.navigation.e) obj5, eVar.f36361e, eVar.f36360d, ((in.swiggy.android.compose.search.navigation.j) h1Var.getValue()).f36384a, true);
                }
                return Unit.f87273a;
            case 2:
                in.swiggy.android.widget.compose.kit.a2 a2Var2 = (in.swiggy.android.widget.compose.kit.a2) obj;
                if (Intrinsics.e(((in.swiggy.android.compose.search.core.p0) ((androidx.compose.runtime.h1) obj3).getValue()).b, in.swiggy.android.compose.search.core.b1.f36082a)) {
                    in.swiggy.android.compose.search.navigation.d0 d0Var = (in.swiggy.android.compose.search.navigation.d0) obj4;
                    coil3.network.g.C(a2Var2, (in.swiggy.android.compose.navigation.e) obj5, d0Var.f36357e, d0Var.f36356d, ((in.swiggy.android.compose.search.navigation.j) ((androidx.compose.runtime.h1) obj2).getValue()).f36384a, true);
                }
                return Unit.f87273a;
            case 3:
                in.swiggy.android.compose.search.result.e eVar2 = (in.swiggy.android.compose.search.result.e) obj;
                in.swiggy.android.compose.search.navigation.i0 i0Var = (in.swiggy.android.compose.search.navigation.i0) obj4;
                androidx.compose.runtime.h1 h1Var3 = (androidx.compose.runtime.h1) obj2;
                in.swiggy.android.compose.search.result.n0 n0Var = (in.swiggy.android.compose.search.result.n0) obj5;
                boolean zS3 = n0Var.S3(eVar2);
                in.swiggy.android.compose.search.result.m mVar2 = n0Var.w;
                if (!zS3 || !Intrinsics.e(eVar2.b(), ((in.swiggy.android.compose.search.navigation.j) h1Var3.getValue()).f36384a.f34590g)) {
                    return Unit.f87273a;
                }
                if (eVar2 instanceof in.swiggy.android.compose.search.result.d) {
                    in.swiggy.android.compose.search.result.d dVar2 = (in.swiggy.android.compose.search.result.d) eVar2;
                    ((in.swiggy.android.compose.search.navigation.j) h1Var3.getValue()).b.invoke(new in.swiggy.android.compose.search.core.a0(dVar2.f36586a, dVar2.b));
                } else if (!(eVar2 instanceof in.swiggy.android.compose.search.result.b)) {
                    if (!(eVar2 instanceof in.swiggy.android.compose.search.result.c)) {
                        androidx.work.impl.model.p.j();
                        return null;
                    }
                    if (i0Var.a()) {
                        in.swiggy.android.compose.search.result.c cVar = (in.swiggy.android.compose.search.result.c) eVar2;
                        in.swiggy.android.compose.search.result.b0 b0Var = cVar.f36572c;
                        in.swiggy.android.compose.search.result.a0 a0Var = cVar.f36573d;
                        if (n0Var.T3() && n0Var.S3(cVar) && mVar2.p(b0Var, a0Var)) {
                            in.swiggy.android.listingkit.interfaces.k.v(((in.swiggy.android.compose.search.navigation.j0) obj3).f36392h, a0Var.f36546a, a0Var.b, null, 4);
                            if (n0Var.S3(cVar) && mVar2.p(b0Var, a0Var)) {
                                mVar2.y = null;
                                mVar2.z = b0Var;
                            }
                        }
                    }
                } else if (i0Var.a()) {
                    ((in.swiggy.android.compose.search.navigation.j) h1Var3.getValue()).b.invoke(in.swiggy.android.compose.search.core.q.f36138a);
                }
                return Unit.f87273a;
            case 4:
                List list = (List) obj3;
                String str = (String) obj4;
                ((kotlinx.coroutines.flow.q0) obj5).l(null, ((Boolean) obj).booleanValue() ? new in.swiggy.android.widget.menu.reorder.compose.d0(str.concat("_footer")) : new in.swiggy.android.widget.menu.reorder.compose.m(str.concat("_footer"), list.size(), ((in.swiggy.android.widget.menu.reorder.compose.factory.d) obj2).f75767h.g(new Object[]{new Integer(list.size())}, in.swiggy.android.widget.menu.reorder.compose.e0.menu_reorder_view_more_dishes, list.size())));
                return Unit.f87273a;
            case 5:
                in.swiggy.android.widget.rig.compose.b1 b1Var = (in.swiggy.android.widget.rig.compose.b1) obj;
                in.swiggy.android.widget.rig.compose.a1 a1Var = (in.swiggy.android.widget.rig.compose.a1) obj4;
                if (b1Var == null || !((Boolean) ((y2) obj5).getValue()).booleanValue()) {
                    a1Var.c(EmptyList.f87280a, RigToingVisibilityPhase.INITIAL, System.currentTimeMillis());
                    return Unit.f87273a;
                }
                Ref$BooleanRef ref$BooleanRef = (Ref$BooleanRef) obj3;
                RigToingVisibilityPhase rigToingVisibilityPhase = ref$BooleanRef.f87424a ? RigToingVisibilityPhase.INITIAL : b1Var.b ? RigToingVisibilityPhase.SCROLLING : RigToingVisibilityPhase.IDLE;
                ref$BooleanRef.f87424a = false;
                Map map = (Map) obj2;
                for (in.swiggy.android.widget.rig.compose.j1 j1Var : a1Var.c(b1Var.f77434a, rigToingVisibilityPhase, System.currentTimeMillis())) {
                    in.swiggy.android.widget.rig.compose.kit.v1 v1Var = (in.swiggy.android.widget.rig.compose.kit.v1) map.get(j1Var.f77623a);
                    if (j1Var.f77624c != null) {
                        if ((v1Var != null ? v1Var.f77829d : null) == RigToingNestedImpressionPolicy.FORWARD) {
                            v1Var.f77828c.u.invoke();
                        }
                    }
                }
                return Unit.f87273a;
            case 6:
                in.swiggy.matchhours_kit.state.f fVar = (in.swiggy.matchhours_kit.state.f) obj;
                in.swiggy.matchhours.viewmodel.b bVar = (in.swiggy.matchhours.viewmodel.b) obj5;
                in.swiggy.android.commons.utils.w.e("MatchHourHandler", bVar.f85333c + " - New MatchState: " + fVar);
                boolean zBooleanValue = ((Boolean) ((Function1) obj4).invoke(fVar)).booleanValue();
                boolean zBooleanValue2 = ((Boolean) bVar.f85342l.invoke(in.swiggy.matchhours.utils.g.f85316a)).booleanValue();
                in.swiggy.matchhours.state.a aVar = bVar.s;
                boolean z6 = aVar != null ? ((in.swiggy.matchhours.state.b) aVar).f85146g : false;
                Function1 function1 = (Function1) obj3;
                if (function1 != null) {
                    if (zBooleanValue && zBooleanValue2 && !z6) {
                        z = true;
                    }
                    function1.invoke(Boolean.valueOf(z));
                }
                if (zBooleanValue && zBooleanValue2 && !z6) {
                    ((Function1) obj2).invoke(fVar);
                }
                return Unit.f87273a;
            default:
                if (dVar instanceof RealStore$stream$1$invokeSuspend$$inlined$transform$2$1$1) {
                    realStore$stream$1$invokeSuspend$$inlined$transform$2$1$1 = (RealStore$stream$1$invokeSuspend$$inlined$transform$2$1$1) dVar;
                    int i3 = realStore$stream$1$invokeSuspend$$inlined$transform$2$1$1.b;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        realStore$stream$1$invokeSuspend$$inlined$transform$2$1$1.b = i3 - Integer.MIN_VALUE;
                    } else {
                        realStore$stream$1$invokeSuspend$$inlined$transform$2$1$1 = new RealStore$stream$1$invokeSuspend$$inlined$transform$2$1$1(this, dVar);
                    }
                } else {
                    realStore$stream$1$invokeSuspend$$inlined$transform$2$1$1 = new RealStore$stream$1$invokeSuspend$$inlined$transform$2$1$1(this, dVar);
                }
                Object obj6 = realStore$stream$1$invokeSuspend$$inlined$transform$2$1$1.f90566a;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i4 = realStore$stream$1$invokeSuspend$$inlined$transform$2$1$1.b;
                if (i4 == 0) {
                    kotlin.l.b(obj6);
                    hVar = (kotlinx.coroutines.flow.h) obj5;
                    mVar = (org.mobilenativefoundation.store.store5.m) obj;
                    realStore$stream$1$invokeSuspend$$inlined$transform$2$1$1.f90568d = this;
                    realStore$stream$1$invokeSuspend$$inlined$transform$2$1$1.f90569e = mVar;
                    realStore$stream$1$invokeSuspend$$inlined$transform$2$1$1.f90570f = hVar;
                    realStore$stream$1$invokeSuspend$$inlined$transform$2$1$1.b = 1;
                    if (hVar.emit(mVar, realStore$stream$1$invokeSuspend$$inlined$transform$2$1$1) != coroutineSingletons) {
                    }
                    return coroutineSingletons;
                }
                if (i4 == 1) {
                    kotlinx.coroutines.flow.h hVar2 = realStore$stream$1$invokeSuspend$$inlined$transform$2$1$1.f90570f;
                    mVar = realStore$stream$1$invokeSuspend$$inlined$transform$2$1$1.f90569e;
                    l0 l0Var = realStore$stream$1$invokeSuspend$$inlined$transform$2$1$1.f90568d;
                    kotlin.l.b(obj6);
                    hVar = hVar2;
                    this = l0Var;
                } else {
                    if (i4 != 2) {
                        defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    kotlin.l.b(obj6);
                }
                return Unit.f87273a;
                if ((mVar instanceof org.mobilenativefoundation.store.store5.l) && this.f3524c == null && (iVar = ((org.mobilenativefoundation.store.store5.impl.c) this.f3525d).f90603a) != null && (objA = iVar.a(((org.mobilenativefoundation.store.store5.h) this.f3526e).f90517a)) != null) {
                    org.mobilenativefoundation.store.store5.i iVar2 = new org.mobilenativefoundation.store.store5.i(objA, org.mobilenativefoundation.store.store5.n.f90623a);
                    realStore$stream$1$invokeSuspend$$inlined$transform$2$1$1.f90568d = null;
                    realStore$stream$1$invokeSuspend$$inlined$transform$2$1$1.f90569e = null;
                    realStore$stream$1$invokeSuspend$$inlined$transform$2$1$1.f90570f = null;
                    realStore$stream$1$invokeSuspend$$inlined$transform$2$1$1.b = 2;
                    break;
                }
                return Unit.f87273a;
        }
    }
}
