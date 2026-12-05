package in.swiggy.android.compose.screen.host;

import in.swiggy.android.tejas.commons.listing.grid.model.ScrollAnchorBehaviourType;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class d1 implements kotlinx.coroutines.flow.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34786a;
    public final /* synthetic */ j1 b;

    public /* synthetic */ d1(j1 j1Var, int i2) {
        this.f34786a = i2;
        this.b = j1Var;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0083  */
    @Override // kotlinx.coroutines.flow.h
    public final Object emit(Object obj, kotlin.coroutines.d dVar) {
        i0 i0Var;
        in.swiggy.android.floatingcta.kit.a aVar;
        int i2 = this.f34786a;
        int i3 = 0;
        j1 j1Var = this.b;
        switch (i2) {
            case 0:
                kotlinx.collections.immutable.b bVar = (kotlinx.collections.immutable.b) obj;
                int i4 = j1.u3;
                in.swiggy.android.widget.list.paging.c0 c0Var = j1Var.f35956a;
                boolean z = c0Var.f74653j.f() || ((Boolean) c0Var.F.f87960a.getValue()).booleanValue() || !Intrinsics.e(((androidx.compose.runtime.w2) j1Var.d2).getValue(), n7.f35304a);
                boolean z2 = j1Var.n.f35040j;
                boolean z3 = j1Var.k2;
                int iU = kc.u(bVar);
                int i5 = bVar.isEmpty() ? -1 : 0;
                Iterator it = bVar.iterator();
                int i6 = 0;
                while (true) {
                    if (!it.hasNext()) {
                        i6 = -1;
                    } else if (!(((in.swiggy.android.widget.compose.kit.h0) it.next()).f69889a.getValue() instanceof in.swiggy.android.widget.discovery.facets.compose.kit.l)) {
                        i6++;
                    }
                }
                int i7 = j1Var.l2;
                int i8 = i6 >= 0 ? i6 : i7;
                int i9 = i6 >= 0 ? i6 : i7 != -1 ? i7 : -1;
                if (z) {
                    i0Var = new i0(i9, i8, false, false, i5 >= 0);
                } else {
                    if (!z2) {
                        iU = i5;
                    }
                    boolean z4 = (iU < 0) && (z2 || !z3);
                    i0Var = new i0(i9, i8, z2 && z4, !z2 && z4, !z4);
                }
                j1Var.l2 = i0Var.f35029e;
                j1Var.m2 = i0Var.f35028d;
                if (!z) {
                    kotlinx.coroutines.flow.q0 q0Var = j1Var.h2;
                    Boolean boolValueOf = Boolean.valueOf(i0Var.f35026a);
                    q0Var.getClass();
                    q0Var.l(null, boolValueOf);
                    j1Var.f4();
                    if (i0Var.b && !((Boolean) ((androidx.compose.runtime.w2) j1Var.e2).getValue()).booleanValue()) {
                        j1Var.a4();
                    }
                }
                return Unit.f87273a;
            case 1:
                in.swiggy.android.floatingcta.g gVarP3 = j1Var.P3();
                if (!(gVarP3 instanceof in.swiggy.android.floatingcta.g)) {
                    gVarP3 = null;
                }
                if (gVarP3 != null) {
                    Iterable iterable = (Iterable) j1Var.f35956a.A.f87960a.getValue();
                    ArrayList arrayList = new ArrayList();
                    for (Object obj2 : iterable) {
                        int i10 = i3 + 1;
                        if (i3 < 0) {
                            kotlin.collections.a0.p();
                            throw null;
                        }
                        in.swiggy.android.widget.compose.kit.v0 v0Var = ((in.swiggy.android.widget.compose.kit.h0) obj2).f69894g;
                        if (v0Var == null) {
                            aVar = null;
                        } else {
                            if (v0Var.f69976d != ScrollAnchorBehaviourType.MEAL) {
                                v0Var = null;
                            }
                            if (v0Var != null) {
                                aVar = new in.swiggy.android.floatingcta.kit.a(i3, v0Var.f69975c, v0Var.b, v0Var.f69974a);
                            } else {
                                aVar = null;
                            }
                        }
                        if (aVar != null) {
                            arrayList.add(aVar);
                        }
                        i3 = i10;
                    }
                    gVarP3.a(arrayList);
                }
                return Unit.f87273a;
            default:
                ((Boolean) obj).getClass();
                androidx.profileinstaller.a aVar2 = j1Var.A0;
                aVar2.f11310c = true;
                kotlinx.coroutines.flow.q0 q0Var2 = (kotlinx.coroutines.flow.q0) aVar2.f11314g;
                s5 s5Var = (s5) q0Var2.getValue();
                if (s5Var.b == LandingCollectionContextualTriggerPresentation.Expanded) {
                    q0Var2.l(null, s5.a(s5Var, LandingCollectionContextualTriggerPresentation.Collapsed));
                }
                return Unit.f87273a;
        }
    }
}
