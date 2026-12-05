package in.swiggy.android.compose.screen.host;

import in.swiggy.android.repositories.cart.services.CartServiceProviderContext;
import in.swiggy.android.repositories.cart.services.ICartService;
import in.swiggy.android.repositories.cart.services.ICartServiceProvider;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes5.dex */
public final class t9 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MenuRoute f35611a;
    public final ICartServiceProvider b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.repositories.interfaces.a f35612c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.dagger.z8 f35613d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f35614e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f35615f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f35616g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public kotlinx.coroutines.d0 f35617h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f35618i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public kotlinx.coroutines.u1 f35619j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public kotlinx.coroutines.u1 f35620k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Function0 f35621l;

    public t9(MenuRoute menuRoute, ICartServiceProvider iCartServiceProvider, in.swiggy.android.repositories.interfaces.a aVar, in.swiggy.android.dagger.z8 z8Var) {
        menuRoute.getClass();
        iCartServiceProvider.getClass();
        aVar.getClass();
        z8Var.getClass();
        this.f35611a = menuRoute;
        this.b = iCartServiceProvider;
        this.f35612c = aVar;
        this.f35613d = z8Var;
        this.f35614e = menuRoute.p;
        this.f35615f = menuRoute.q;
        String strD = s0.D(menuRoute);
        this.f35616g = strD == null ? "" : strD;
        this.f35621l = new in.swiggy.android.cappingsdk.periodic.module.b(15);
    }

    public final void a() {
        kotlinx.coroutines.d0 d0Var = this.f35617h;
        if (d0Var == null) {
            return;
        }
        ICartService cartService = this.b.getCartService(new CartServiceProviderContext(this.f35616g, null, 2, null));
        kotlinx.coroutines.u1 u1Var = this.f35619j;
        if (u1Var != null) {
            u1Var.e(null);
        }
        kotlinx.coroutines.u1 u1Var2 = this.f35620k;
        if (u1Var2 != null) {
            u1Var2.e(null);
        }
        this.f35619j = kotlinx.coroutines.n.w(d0Var, null, null, new MenuCartParityController$bindCartService$1(cartService, this, null), 3);
        this.f35620k = kotlinx.coroutines.n.w(d0Var, null, null, new MenuCartParityController$bindCartService$2(cartService, this, null), 3);
    }
}
