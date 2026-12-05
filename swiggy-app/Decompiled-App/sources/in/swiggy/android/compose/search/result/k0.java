package in.swiggy.android.compose.search.result;

import in.swiggy.android.compose.screen.host.SearchRoute;
import in.swiggy.android.compose.search.core.f1;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class k0 implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f36899a;
    public final /* synthetic */ n0 b;

    public /* synthetic */ k0(n0 n0Var, int i2) {
        this.f36899a = i2;
        this.b = n0Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f36899a;
        n0 n0Var = this.b;
        switch (i2) {
            case 0:
                y yVar = n0Var.f36936j;
                if (yVar != null) {
                    n0Var.q.g(new d(yVar.f37212a, yVar.b));
                }
                return Unit.f87273a;
            case 1:
                SearchRoute searchRoute = n0Var.f36935i;
                String str = searchRoute != null ? searchRoute.f34586c : null;
                return str == null ? "" : str;
            case 2:
                return ((f1) n0Var.o.getValue()).b;
            default:
                if (!n0Var.n) {
                    n0Var.w.I();
                }
                return Unit.f87273a;
        }
    }
}
