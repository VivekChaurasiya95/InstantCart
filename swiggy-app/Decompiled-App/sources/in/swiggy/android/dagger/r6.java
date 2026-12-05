package in.swiggy.android.dagger;

import in.swiggy.android.repositories.cart.services.CartServiceProviderExtensionsKt;
import in.swiggy.android.repositories.cart.services.ICartServiceProvider;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class r6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ICartServiceProvider f40242a;
    public final /* synthetic */ Set b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.cartkit.interfaces.a f40243c;

    public /* synthetic */ r6(in.swiggy.android.cartkit.interfaces.a aVar, ICartServiceProvider iCartServiceProvider, Set set) {
        this.f40242a = iCartServiceProvider;
        this.b = set;
        this.f40243c = aVar;
    }

    public final in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a a(String str) {
        if (str == null) {
            str = "";
        }
        boolean z = false;
        return new in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a(CartServiceProviderExtensionsKt.getCartServiceForRestaurant(this.f40242a, str), this.b, this.f40243c, z, 23);
    }
}
