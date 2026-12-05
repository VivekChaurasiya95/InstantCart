package in.swiggy.android.accounts.viewmodel;

import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class o0 implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29746a;
    public final /* synthetic */ p0 b;

    public /* synthetic */ o0(p0 p0Var, int i2) {
        this.f29746a = i2;
        this.b = p0Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f29746a;
        p0 p0Var = this.b;
        switch (i2) {
            case 0:
                return Integer.valueOf(((Boolean) p0Var.E3.getF87262a()).booleanValue() ? in.swiggy.android.accounts.h.account_controller__saved_lists_label : in.swiggy.android.accounts.h.account_controller__my_instamart_wishlist_label);
            case 1:
                in.swiggy.android.analytics.interfaces.a aVar = p0Var.D3;
                aVar.d(aVar.v(9999, p0Var.B, "click-wishlist-cta", "-", kotlin.collections.p0.e(new Pair("bl", "IM"))));
                in.swiggy.android.listingkit.interfaces.k.q(p0Var.I, "deeplink", ((Boolean) p0Var.E3.getF87262a()).booleanValue() ? "swiggy://stores/instamart/wishlist?showShoppingList=true" : "swiggy://stores/instamart/wishlist", null, kotlin.collections.a0.e(kotlin.collections.p0.e(new Pair("screenName", p0Var.B), new Pair("type", "cta"))), 4);
                return Unit.f87273a;
            default:
                in.swiggy.android.analytics.interfaces.a aVar2 = p0Var.D3;
                aVar2.d(aVar2.v(9999, p0Var.B, "click-e-gift-cards", "-", kotlin.collections.p0.e(new Pair("bl", "IM"))));
                in.swiggy.android.listingkit.interfaces.k.v(p0Var.I, "deeplink", "swiggy://giftcard-details", null, 4);
                return Unit.f87273a;
        }
    }
}
