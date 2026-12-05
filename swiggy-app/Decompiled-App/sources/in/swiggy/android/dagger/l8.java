package in.swiggy.android.dagger;

import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import androidx.databinding.ObservableField;
import in.swiggy.android.compose.screen.host.MenuRoute;
import in.swiggy.android.foodcart.ViewCartLynxActivity;
import in.swiggy.android.repositories.cart.services.CartServiceProviderContext;
import in.swiggy.android.repositories.cart.services.ICartServiceProvider;
import in.swiggy.android.tejas.feature.menu.FlowContext;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes4.dex */
public final class l8 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ICartServiceProvider f39910a;
    public final /* synthetic */ MenuRoute b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ AppCompatActivity f39911c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.cartkit.interfaces.a f39912d;

    public l8(ICartServiceProvider iCartServiceProvider, MenuRoute menuRoute, AppCompatActivity appCompatActivity, in.swiggy.android.cartkit.interfaces.a aVar) {
        this.f39910a = iCartServiceProvider;
        this.b = menuRoute;
        this.f39911c = appCompatActivity;
        this.f39912d = aVar;
    }

    public final void a() {
        MenuRoute menuRoute = this.b;
        String strD = in.swiggy.android.compose.screen.host.s0.D(menuRoute);
        if (strD == null) {
            strD = "";
        }
        FlowContext flowContext = null;
        in.swiggy.android.repositories.cart.interfaces.cart.a cart = this.f39910a.getCartService(new CartServiceProviderContext(strD, null, 2, null)).getCart();
        String strG0 = cart != null ? cart.g0() : null;
        Intent intent = new Intent();
        String l2 = menuRoute.getL();
        if (l2 != null) {
            intent.putExtra("extra_mro_cart_scope", l2);
        }
        if (strG0 != null) {
            intent.putExtra("selected_restaurant_id", strG0);
        }
        ObservableField observableField = ViewCartLynxActivity.x1;
        String str = menuRoute.y;
        if (str != null) {
            String str2 = !StringsKt.T(str) ? str : null;
            if (str2 != null) {
                Long l3 = menuRoute.C;
                long jLongValue = l3 != null ? l3.longValue() : 0L;
                Long l4 = menuRoute.D;
                flowContext = new FlowContext(str2, jLongValue, l4 != null ? l4.longValue() : 0L, menuRoute.E);
            }
        }
        in.swiggy.android.foodcart.h.c(this.f39911c, "Menu", "Cart_Crouton_Menu", intent, flowContext);
    }
}
