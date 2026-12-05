package in.swiggy.android.compose.screen.host;

import android.content.SharedPreferences;
import in.swiggy.android.repositories.cart.services.CartServiceProviderContext;
import in.swiggy.android.repositories.cart.services.ICartService;
import in.swiggy.android.repositories.cart.services.ICartServiceProvider;
import in.swiggy.android.tejas.commons.oldapi.models.listing.cards.CTAData;
import in.swiggy.android.tejas.feature.menu.FlowContext;
import kotlin.Result;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SharedPreferences f34946a;
    public final ICartServiceProvider b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final i3 f34947c;

    public g0(SharedPreferences sharedPreferences, ICartServiceProvider iCartServiceProvider, i3 i3Var) {
        sharedPreferences.getClass();
        iCartServiceProvider.getClass();
        i3Var.getClass();
        this.f34946a = sharedPreferences;
        this.b = iCartServiceProvider;
        this.f34947c = i3Var;
    }

    public final void a(FlowContext flowContext, String str, boolean z) {
        if (!Intrinsics.e(flowContext != null ? flowContext.getType() : null, CTAData.TYPE_PREORDER) || Intrinsics.e(str, "GIFTING")) {
            return;
        }
        com.facebook.appevents.internal.e.P(this.f34946a, "is_custom_flow_cart", Boolean.valueOf(z));
        try {
            kotlin.k kVar = Result.b;
            if (b().getCart() != null) {
                b().wipe();
            } else {
                b().setOnCartChangedListener(new f0(this));
            }
        } catch (Throwable th) {
            kotlin.k kVar2 = Result.b;
            new Result.Failure(th);
        }
    }

    public final ICartService b() {
        String str = this.f34947c.B;
        if (str == null) {
            str = "";
        }
        return this.b.getCartService(new CartServiceProviderContext(str, null, 2, null));
    }
}
