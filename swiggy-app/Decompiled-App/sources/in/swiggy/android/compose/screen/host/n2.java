package in.swiggy.android.compose.screen.host;

import android.app.Activity;
import in.swiggy.android.repositories.cart.services.CartServiceProviderContext;
import in.swiggy.android.repositories.cart.services.ICartServiceProvider;
import java.util.List;
import kotlin.Unit;

/* JADX INFO: loaded from: classes5.dex */
public final class n2 implements kotlinx.coroutines.flow.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35301a;
    public final /* synthetic */ Object b;

    public /* synthetic */ n2(Object obj, int i2) {
        this.f35301a = i2;
        this.b = obj;
    }

    @Override // kotlinx.coroutines.flow.h
    public final Object emit(Object obj, kotlin.coroutines.d dVar) {
        ComposeHostActivity composeHostActivity;
        int i2 = this.f35301a;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                Activity activity = (Activity) obj2;
                if (((Boolean) obj).booleanValue()) {
                    composeHostActivity = activity instanceof ComposeHostActivity ? (ComposeHostActivity) activity : null;
                    if (composeHostActivity != null) {
                        composeHostActivity.O0();
                    }
                } else {
                    composeHostActivity = activity instanceof ComposeHostActivity ? (ComposeHostActivity) activity : null;
                    if (composeHostActivity != null) {
                        composeHostActivity.N0(((ComposeHostActivity) activity).T0());
                    }
                }
                break;
            case 1:
                v5 v5Var = (v5) obj2;
                in.swiggy.android.repositories.cart.interfaces.cart.a cart = ((ICartServiceProvider) v5Var.f35778a).getCartService(new CartServiceProviderContext((String) v5Var.b, null, 2, null)).getCart();
                if (cart != null) {
                    cart.b((List) v5Var.f35779c);
                }
                break;
            default:
                ((Boolean) obj).booleanValue();
                androidx.compose.ui.platform.f2 f2Var = (androidx.compose.ui.platform.f2) obj2;
                if (f2Var != null) {
                    ((androidx.compose.ui.platform.j1) f2Var).a();
                }
                break;
        }
        return Unit.f87273a;
    }
}
