package in.swiggy.android.compose.screen.host;

import in.swiggy.android.repositories.cart.services.ICartService;
import in.swiggy.android.repositories.cart.services.ICartServiceProvider;
import kotlin.Unit;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes5.dex */
public final class s9 implements kotlinx.coroutines.flow.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35566a;
    public final /* synthetic */ t9 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ICartService f35567c;

    public /* synthetic */ s9(t9 t9Var, ICartService iCartService, int i2) {
        this.f35566a = i2;
        this.b = t9Var;
        this.f35567c = iCartService;
    }

    @Override // kotlinx.coroutines.flow.h
    public final Object emit(Object obj, kotlin.coroutines.d dVar) {
        int i2 = this.f35566a;
        ICartService iCartService = this.f35567c;
        t9 t9Var = this.b;
        switch (i2) {
            case 0:
                in.swiggy.android.repositories.cart.interfaces.cart.a cart = iCartService.getCart();
                if (cart.S() <= 0) {
                    cart.F(null);
                    cart.R(null);
                } else {
                    cart.F(t9Var.f35614e);
                    cart.R(t9Var.f35615f);
                }
                if (t9Var.f35618i && !ICartServiceProvider.isMroCartSession$default(t9Var.b, null, 1, null) && iCartService.getCart().S() > 0 && ((in.swiggy.android.repositories.saveablecontexts.f) t9Var.f35612c).T() && !t9Var.f35611a.Q && !((Boolean) t9Var.f35621l.invoke()).booleanValue()) {
                    t9Var.f35613d.f40714a.h();
                }
                break;
            default:
                String str = t9Var.f35611a.f34500f;
                if (str != null) {
                    String str2 = StringsKt.T(str) ? null : str;
                    if (str2 != null) {
                        iCartService.getCart().g(str2);
                        iCartService.save();
                    }
                }
                break;
        }
        return Unit.f87273a;
    }
}
