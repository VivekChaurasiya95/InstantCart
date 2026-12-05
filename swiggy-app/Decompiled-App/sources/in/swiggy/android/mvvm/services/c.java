package in.swiggy.android.mvvm.services;

import in.swiggy.android.repositories.cart.services.ICartService;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.tejas.oldapi.models.cart.CartType;

/* JADX INFO: loaded from: classes6.dex */
public final class c implements in.swiggy.android.customisationsheets.utils.b, in.swiggy.android.commonsui.ui.fragment.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f57905a;
    public final /* synthetic */ g b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ICartService f57906c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MenuItem f57907d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Restaurant f57908e;

    public c(g gVar, ICartService iCartService, MenuItem menuItem, Restaurant restaurant) {
        this.f57905a = 1;
        this.b = gVar;
        this.f57906c = iCartService;
        this.f57907d = menuItem;
        this.f57908e = restaurant;
    }

    @Override // in.swiggy.android.customisationsheets.utils.b
    public void a() {
        int i2 = this.f57905a;
        ICartService iCartService = this.f57906c;
        Restaurant restaurant = this.f57908e;
        MenuItem menuItem = this.f57907d;
        g gVar = this.b;
        switch (i2) {
            case 0:
                in.swiggy.android.analytics.impl.a aVar = gVar.b;
                String str = restaurant.mId;
                aVar.t(menuItem, str != null ? str : "", iCartService.getCart() != null ? iCartService.getCart().K().getCartSourceFlowType() : null);
                break;
            default:
                String str2 = restaurant.mId;
                g.C(gVar, menuItem, str2 != null ? str2 : "", iCartService);
                break;
        }
    }

    @Override // in.swiggy.android.commonsui.ui.fragment.f
    public void c() {
        g gVar = this.b;
        gVar.r = false;
        in.swiggy.android.constants.f.f39056d.clear();
        ICartService iCartService = this.f57906c;
        iCartService.wipe();
        iCartService.subscribeToFlushCart().onNext(Boolean.TRUE);
        iCartService.switchCart(CartType.REGULAR);
        gVar.j(this.f57907d, this.f57908e, MenuItem.NON_VEG);
    }

    @Override // in.swiggy.android.commonsui.ui.fragment.f
    public void e() {
        this.b.r = false;
    }

    public /* synthetic */ c(g gVar, MenuItem menuItem, Restaurant restaurant, ICartService iCartService, int i2) {
        this.f57905a = i2;
        this.b = gVar;
        this.f57907d = menuItem;
        this.f57908e = restaurant;
        this.f57906c = iCartService;
    }
}
