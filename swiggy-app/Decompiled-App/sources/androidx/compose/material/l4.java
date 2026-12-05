package androidx.compose.material;

import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$IntRef;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class l4 implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5725a = 0;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ float f5726c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f5727d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f5728e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f5729f;

    public /* synthetic */ l4(float f2, androidx.compose.runtime.internal.f fVar, androidx.compose.runtime.internal.f fVar2, androidx.compose.runtime.internal.f fVar3, int i2) {
        this.f5726c = f2;
        this.f5727d = fVar;
        this.f5728e = fVar2;
        this.f5729f = fVar3;
        this.b = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f5725a;
        Object obj3 = this.f5729f;
        Object obj4 = this.f5728e;
        Object obj5 = this.f5727d;
        switch (i2) {
            case 0:
                final androidx.compose.runtime.internal.f fVar = (androidx.compose.runtime.internal.f) obj5;
                final androidx.compose.runtime.internal.f fVar2 = (androidx.compose.runtime.internal.f) obj4;
                final androidx.compose.runtime.internal.f fVar3 = (androidx.compose.runtime.internal.f) obj3;
                androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
                int iIntValue = ((Integer) obj2).intValue();
                androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    androidx.compose.foundation.l2 l2VarF = androidx.compose.foundation.f2.f(i0Var);
                    Object objU = i0Var.U();
                    androidx.compose.runtime.w0 w0Var = androidx.compose.runtime.l.f6605a;
                    if (objU == w0Var) {
                        objU = androidx.compose.runtime.j.l(EmptyCoroutineContext.f87364a, i0Var);
                        i0Var.t0(objU);
                    }
                    kotlinx.coroutines.d0 d0Var = (kotlinx.coroutines.d0) objU;
                    boolean zG = i0Var.g(l2VarF) | i0Var.g(d0Var);
                    Object objU2 = i0Var.U();
                    if (zG || objU2 == w0Var) {
                        objU2 = new j3(l2VarF, d0Var);
                        i0Var.t0(objU2);
                    }
                    final j3 j3Var = (j3) objU2;
                    androidx.compose.ui.q qVarB = androidx.compose.ui.draw.n.b(androidx.compose.ui.semantics.r.b(androidx.compose.foundation.f2.g(androidx.compose.foundation.layout.n2.y(androidx.compose.foundation.layout.n2.e(androidx.compose.ui.n.b, 1.0f), androidx.compose.ui.b.f6881d, 2), l2VarF, false), false, new androidx.compose.foundation.lazy.grid.o(8)));
                    final float f2 = this.f5726c;
                    boolean zD = i0Var.d(f2) | i0Var.g(fVar) | i0Var.g(fVar2) | i0Var.g(fVar3) | i0Var.i(j3Var);
                    final int i3 = this.b;
                    boolean zE = i0Var.e(i3) | zD;
                    Object objU3 = i0Var.U();
                    if (zE || objU3 == w0Var) {
                        Function2 function2 = new Function2() { // from class: androidx.compose.material.p4
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj6, Object obj7) {
                                androidx.compose.ui.layout.b2 b2Var = (androidx.compose.ui.layout.b2) obj6;
                                androidx.compose.ui.unit.b bVar = (androidx.compose.ui.unit.b) obj7;
                                int iS = b2Var.S(90.0f);
                                int iS2 = b2Var.S(f2);
                                long jB = androidx.compose.ui.unit.b.b(bVar.f8722a, iS, 0, 0, 0, 14);
                                List listN = b2Var.n(TabSlots.Tabs, fVar);
                                ArrayList arrayList = new ArrayList(listN.size());
                                int size = listN.size();
                                for (int i4 = 0; i4 < size; i4++) {
                                    arrayList.add(((androidx.compose.ui.layout.y0) listN.get(i4)).R(jB));
                                }
                                Ref$IntRef ref$IntRef = new Ref$IntRef();
                                ref$IntRef.f87427a = iS2 * 2;
                                Ref$IntRef ref$IntRef2 = new Ref$IntRef();
                                int size2 = arrayList.size();
                                for (int i5 = 0; i5 < size2; i5++) {
                                    androidx.compose.ui.layout.t1 t1Var = (androidx.compose.ui.layout.t1) arrayList.get(i5);
                                    ref$IntRef.f87427a += t1Var.f7711a;
                                    ref$IntRef2.f87427a = Math.max(ref$IntRef2.f87427a, t1Var.b);
                                }
                                return b2Var.c0(ref$IntRef.f87427a, ref$IntRef2.f87427a, kotlin.collections.p0.c(), new r4(iS2, arrayList, b2Var, fVar2, j3Var, i3, bVar, ref$IntRef, ref$IntRef2, fVar3));
                            }
                        };
                        i0Var.t0(function2);
                        objU3 = function2;
                    }
                    androidx.compose.ui.layout.f0.b(qVarB, (Function2) objU3, i0Var, 0, 0);
                } else {
                    i0Var.c0();
                }
                break;
            case 1:
                ((Integer) obj2).getClass();
                in.swiggy.android.instamart.discovery.landing.compose.screen.r.c((ArrayList) obj5, this.b, (Function1) obj4, (androidx.compose.ui.q) obj3, this.f5726c, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                break;
            default:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.deal.and.offer.compose.r.q((List) obj5, (in.swiggy.android.widget.deal.and.offer.compose.kit.s) obj4, this.f5726c, this.b, (Function1) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ l4(ArrayList arrayList, int i2, Function1 function1, androidx.compose.ui.q qVar, float f2, int i3) {
        this.f5727d = arrayList;
        this.b = i2;
        this.f5728e = function1;
        this.f5729f = qVar;
        this.f5726c = f2;
    }

    public /* synthetic */ l4(List list, in.swiggy.android.widget.deal.and.offer.compose.kit.s sVar, float f2, int i2, Function1 function1, int i3) {
        this.f5727d = list;
        this.f5728e = sVar;
        this.f5726c = f2;
        this.b = i2;
        this.f5729f = function1;
    }
}
