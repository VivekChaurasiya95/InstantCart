package in.swiggy.android.widget.grid.dish.first.compose.factory;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class i implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f71975a;
    public final /* synthetic */ boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.flow.c0 f71976c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.accounts.fragmentservices.impl.e f71977d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.tejas.commons.feature.dishfirst.a f71978e;

    public /* synthetic */ i(boolean z, kotlinx.coroutines.flow.c0 c0Var, in.swiggy.android.accounts.fragmentservices.impl.e eVar, in.swiggy.android.tejas.commons.feature.dishfirst.a aVar, int i2) {
        this.f71975a = i2;
        this.b = z;
        this.f71976c = c0Var;
        this.f71977d = eVar;
        this.f71978e = aVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f71975a;
        in.swiggy.android.tejas.commons.feature.dishfirst.a aVar = this.f71978e;
        in.swiggy.android.accounts.fragmentservices.impl.e eVar = this.f71977d;
        kotlinx.coroutines.flow.c0 c0Var = this.f71976c;
        boolean z = this.b;
        switch (i2) {
            case 0:
                if (z) {
                    Integer numValueOf = Integer.valueOf(eVar.N(aVar));
                    q0 q0Var = (q0) c0Var;
                    q0Var.getClass();
                    q0Var.l(null, numValueOf);
                }
                break;
            default:
                if (z) {
                    Integer numValueOf2 = Integer.valueOf(eVar.N(aVar));
                    q0 q0Var2 = (q0) c0Var;
                    q0Var2.getClass();
                    q0Var2.l(null, numValueOf2);
                }
                break;
        }
        return Unit.f87273a;
    }
}
