package in.swiggy.android.commonapp.search.compose.result;

import in.swiggy.android.repositories.cart.services.CartServiceProviderExtensionsKt;
import in.swiggy.android.repositories.cart.services.ICartServiceProvider;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class l implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ v f31583a;
    public final /* synthetic */ in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Restaurant f31584c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MenuItem f31585d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.widget.dish.compose.kit.r f31586e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f31587f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f31588g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ o f31589h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.tejas.commons.feature.dishfirst.a f31590i;

    public /* synthetic */ l(v vVar, in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a aVar, Restaurant restaurant, MenuItem menuItem, in.swiggy.android.widget.dish.compose.kit.r rVar, int i2, int i3, o oVar, in.swiggy.android.tejas.commons.feature.dishfirst.a aVar2) {
        this.f31583a = vVar;
        this.b = aVar;
        this.f31584c = restaurant;
        this.f31585d = menuItem;
        this.f31586e = rVar;
        this.f31587f = i2;
        this.f31588g = i3;
        this.f31589h = oVar;
        this.f31590i = aVar2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        List<String> list;
        in.swiggy.android.listingkit.interfaces.x xVarM;
        v vVar = this.f31583a;
        if (!((Boolean) vVar.invoke()).booleanValue()) {
            return Unit.f87273a;
        }
        in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a aVar = this.b;
        ICartServiceProvider iCartServiceProvider = (ICartServiceProvider) aVar.f73383c;
        Restaurant restaurant = this.f31584c;
        String str = restaurant.mId;
        if (str == null) {
            str = "";
        }
        int iC0 = CartServiceProviderExtensionsKt.getCartServiceForRestaurant(iCartServiceProvider, str).getCart().c0(this.f31585d);
        in.swiggy.android.widget.dish.compose.kit.r rVar = this.f31586e;
        rVar.f70945g.invoke();
        if (iC0 <= this.f31587f) {
            return Unit.f87273a;
        }
        if (rVar.f70942d && (list = restaurant.requestContexts) != null) {
            if (list.isEmpty()) {
                list = null;
            }
            if (list != null && (xVarM = ((t) aVar.b).m()) != null) {
                xVarM.b(list);
            }
        }
        rVar.f70946h.invoke(Integer.valueOf(this.f31588g));
        if (!((Boolean) vVar.invoke()).booleanValue()) {
            return Unit.f87273a;
        }
        this.f31589h.Q0(((in.swiggy.android.mxn.feature.dineout.entityTile.ui.g) aVar.f73384d).h(this.f31590i));
        return Unit.f87273a;
    }
}
