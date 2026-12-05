package in.swiggy.android.discovery.usecases;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class e1 implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f42815a;
    public final /* synthetic */ h1 b;

    public /* synthetic */ e1(h1 h1Var, int i2) {
        this.f42815a = i2;
        this.b = h1Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f42815a;
        h1 h1Var = this.b;
        switch (i2) {
            case 0:
                in.swiggy.android.imCart.crouton.c cVar = h1Var.a().s;
                cVar.b.f("");
                cVar.f52048a.f(false);
                break;
            default:
                String str = (String) obj;
                in.swiggy.android.listingkit.interfaces.k kVar = h1Var.f42833e;
                in.swiggy.android.feature.search.n nVar = h1Var.E;
                in.swiggy.android.listingkit.interfaces.k.q(kVar, "deeplink", str, null, nVar != null ? nVar.b.w3 : null, 4);
                break;
        }
        return Unit.f87273a;
    }
}
