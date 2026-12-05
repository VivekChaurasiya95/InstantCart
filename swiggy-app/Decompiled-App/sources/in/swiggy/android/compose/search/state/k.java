package in.swiggy.android.compose.search.state;

import in.swiggy.android.compose.search.core.b1;
import in.swiggy.android.compose.search.core.c1;
import in.swiggy.android.compose.search.core.e1;
import in.swiggy.android.compose.search.core.f1;
import in.swiggy.android.compose.search.core.u0;
import in.swiggy.android.compose.search.result.f0;
import in.swiggy.android.compose.search.result.overlays.r0;
import in.swiggy.android.widget.compose.kit.a2;
import in.swiggy.android.widget.compose.kit.l1;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes5.dex */
public final class k implements kotlinx.coroutines.flow.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f37515a;
    public final /* synthetic */ l b;

    public /* synthetic */ k(l lVar, int i2) {
        this.f37515a = i2;
        this.b = lVar;
    }

    @Override // kotlinx.coroutines.flow.h
    public final Object emit(Object obj, kotlin.coroutines.d dVar) throws Throwable {
        int i2 = this.f37515a;
        l lVar = this.b;
        switch (i2) {
            case 0:
                if (Intrinsics.e(((f1) lVar.Z.getValue()).b, b1.f36082a)) {
                    lVar.C1.h();
                }
                return Unit.f87273a;
            case 1:
                e1 e1Var = (e1) obj;
                if (!lVar.x) {
                    lVar.p.k(e1Var);
                    in.swiggy.android.commonapp.search.compose.result.overlays.f fVar = lVar.n;
                    boolean zEquals = e1Var.equals(c1.f36085a);
                    if (!fVar.f31621f) {
                        if (!zEquals) {
                            fVar.a(false);
                        }
                        in.swiggy.android.searchresults.categories.b bVar = fVar.n;
                        bVar.j(zEquals ? bVar.n : null);
                    }
                }
                return Unit.f87273a;
            case 2:
                r0 r0Var = (r0) obj;
                q0 q0Var = lVar.J;
                r0 r0Var2 = (r0) q0Var.getValue();
                if (r0Var2 == null) {
                    return Unit.f87273a;
                }
                f0 f0Var = ((f1) lVar.Z.getValue()).f36101g;
                lVar.N = f0Var != null ? f0Var.f36592c : null;
                if (r0Var == null) {
                    r0Var = r0Var2.f37128c.isEmpty() ? r0Var2 : null;
                    if (r0Var == null) {
                        r0Var = new r0(r0Var2.f37127a, r0Var2.b, EmptyList.f87280a, r0Var2.f37129d);
                    }
                }
                q0Var.getClass();
                q0Var.l(null, r0Var);
                return Unit.f87273a;
            case 3:
                String str = (String) obj;
                if (lVar.x) {
                    return Unit.f87273a;
                }
                lVar.p0.g();
                Object objN = lVar.x1.n(new u0(str, lVar.t.f34590g), dVar);
                return objN == CoroutineSingletons.COROUTINE_SUSPENDED ? objN : Unit.f87273a;
            case 4:
                ((Boolean) obj).getClass();
                lVar.u4();
                return Unit.f87273a;
            default:
                a2 a2Var = (a2) obj;
                if (a2Var instanceof l1) {
                    lVar.p0.v((l1) a2Var);
                }
                return Unit.f87273a;
        }
    }
}
