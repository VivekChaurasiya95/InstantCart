package in.swiggy.android.compose.search.result;

import in.swiggy.android.widget.compose.kit.a2;
import in.swiggy.android.widget.compose.kit.l1;
import kotlin.Unit;

/* JADX INFO: loaded from: classes5.dex */
public final class m0 implements kotlinx.coroutines.flow.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f36928a;
    public final /* synthetic */ n0 b;

    public /* synthetic */ m0(n0 n0Var, int i2) {
        this.f36928a = i2;
        this.b = n0Var;
    }

    @Override // kotlinx.coroutines.flow.h
    public final Object emit(Object obj, kotlin.coroutines.d dVar) throws Throwable {
        int i2 = this.f36928a;
        n0 n0Var = this.b;
        switch (i2) {
            case 0:
                a2 a2Var = (a2) obj;
                if (a2Var instanceof l1) {
                    n0Var.w.v((l1) a2Var);
                }
                break;
            default:
                in.swiggy.android.compose.search.contract.n nVar = (in.swiggy.android.compose.search.contract.n) obj;
                if (n0Var.T3()) {
                    n0Var.w.z(nVar);
                }
                break;
        }
        return Unit.f87273a;
    }
}
