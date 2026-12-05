package in.swiggy.android.accounts.instamart;

import androidx.lifecycle.ViewModelKt;
import in.swiggy.android.accounts.fragmentservices.impl.f;
import in.swiggy.android.accounts.h;
import in.swiggy.android.listingkit.interfaces.k;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.a0;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class b implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29626a;
    public final /* synthetic */ d b;

    public /* synthetic */ b(d dVar, int i2) {
        this.f29626a = i2;
        this.b = dVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f29626a;
        int i3 = 4;
        d dVar = this.b;
        switch (i2) {
            case 0:
                return Integer.valueOf(((Boolean) dVar.J3.getF87262a()).booleanValue() ? h.account_controller__saved_lists_label : h.account_controller__my_wishlist_label);
            case 1:
                in.swiggy.android.analytics.interfaces.a aVar = dVar.H3;
                aVar.d(aVar.v(9999, dVar.B, "click-wishlist-cta", "-", p0.e(new Pair("bl", "IM"))));
                k.q(dVar.I, "deeplink", ((Boolean) dVar.J3.getF87262a()).booleanValue() ? "swiggy://stores/instamart/wishlist?showShoppingList=true" : "swiggy://stores/instamart/wishlist", null, a0.e(p0.e(new Pair("screenName", dVar.B), new Pair("type", "cta"))), 4);
                return Unit.f87273a;
            case 2:
                dVar.G3.a().B();
                ((f) dVar.D3).U(ViewModelKt.getViewModelScope(dVar), new b(dVar, i3));
                return Unit.f87273a;
            case 3:
                in.swiggy.android.analytics.interfaces.a aVar2 = dVar.H3;
                aVar2.d(aVar2.v(9999, dVar.B, "click-e-gift-cards", "-", p0.e(new Pair("bl", "IM"))));
                k.v(dVar.I, "deeplink", "swiggy://giftcard-details", null, 4);
                return Unit.f87273a;
            default:
                dVar.S4();
                return Unit.f87273a;
        }
    }
}
