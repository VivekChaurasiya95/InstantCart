package in.swiggy.android.compose.screen.host;

import kotlin.Unit;

/* JADX INFO: loaded from: classes5.dex */
public final class g6 implements kotlinx.coroutines.flow.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34957a;
    public final /* synthetic */ l6 b;

    public /* synthetic */ g6(l6 l6Var, int i2) {
        this.f34957a = i2;
        this.b = l6Var;
    }

    @Override // kotlinx.coroutines.flow.h
    public final Object emit(Object obj, kotlin.coroutines.d dVar) {
        int i2 = this.f34957a;
        l6 l6Var = this.b;
        switch (i2) {
            case 0:
                in.swiggy.android.widget.dish.compose.kit.q0 q0Var = (in.swiggy.android.widget.dish.compose.kit.q0) obj;
                l6Var.q.a(q0Var.f70939a, q0Var.b);
                break;
            default:
                in.swiggy.android.widget.dish.compose.kit.n0 n0Var = (in.swiggy.android.widget.dish.compose.kit.n0) obj;
                l6Var.r.a(n0Var.f70929a, n0Var.b, n0Var.f70930c, new r1(11));
                break;
        }
        return Unit.f87273a;
    }
}
