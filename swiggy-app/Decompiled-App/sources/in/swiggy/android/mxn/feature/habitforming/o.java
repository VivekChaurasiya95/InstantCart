package in.swiggy.android.mxn.feature.habitforming;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class o implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f58923a;
    public final /* synthetic */ p b;

    public /* synthetic */ o(p pVar, int i2) {
        this.f58923a = i2;
        this.b = pVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f58923a;
        p pVar = this.b;
        switch (i2) {
            case 0:
                return pVar.f58925c.f(pVar.f58926d);
            case 1:
                b bVar = pVar.b;
                u1 u1Var = bVar.s;
                if (u1Var != null) {
                    u1Var.e(null);
                }
                bVar.s = null;
                bVar.V3(pVar);
                return Unit.f87273a;
            case 2:
                pVar.p.f(0);
                return Unit.f87273a;
            default:
                pVar.p.f(4);
                return Unit.f87273a;
        }
    }
}
