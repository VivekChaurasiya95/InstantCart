package in.swiggy.android.itemcollection.quicks.viewmodel;

import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import defpackage.w;
import in.swiggy.android.dls.i;
import in.swiggy.android.instamart.discovery.landing.compose.screen.r1;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.repositories.cart.services.ICartService;
import in.swiggy.android.repositories.cart.services.ICartServiceProvider;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.ListingMenuItem;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.MenuItemV2Entity;
import in.swiggy.android.tejas.commons.feature.tracking.cards.model.CTA;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.dls.componentkit.menuitem.i0;
import io.reactivex.internal.operators.flowable.a0;
import io.reactivex.internal.subscribers.LambdaSubscriber;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class d extends in.swiggy.android.mvvm.aarch.a implements in.swiggy.android.repositories.cart.interfaces.a {
    public final int A;
    public MenuItemV2Entity B;
    public LambdaSubscriber C;
    public final Lazy D;
    public final Lazy E;
    public final Lazy F;
    public final Lazy G;
    public final ObservableField H;
    public final Lazy I;
    public final Lazy J;
    public final Lazy K;
    public final Lazy L;
    public final Lazy M;
    public final c N;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Restaurant f55344d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final MenuItem f55345e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f55346f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f55347g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f55348h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f55349i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final in.swiggy.android.itemcollection.quicks.analytics.a f55350j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final io.reactivex.internal.disposables.a f55351k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final in.swiggy.android.listingkit.handlers.a f55352l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f55353m;
    public final boolean n;
    public final String o;
    public final in.swiggy.android.analytics.attribution.b p;
    public dagger.a q;
    public k r;
    public ICartServiceProvider s;
    public final Lazy t;
    public in.swiggy.android.analytics.interfaces.a u;
    public in.swiggy.android.dish.impl.a v;
    public in.swiggy.android.dishkit.interfaces.a w;
    public final ObservableField x;
    public final ObservableBoolean y;
    public final ObservableField z;

    public d(Restaurant restaurant, MenuItem menuItem, int i2, int i3, String str, String str2, in.swiggy.android.itemcollection.quicks.analytics.a aVar, io.reactivex.internal.disposables.a aVar2, in.swiggy.android.listingkit.handlers.a aVar3, boolean z, boolean z2, String str3, in.swiggy.android.analytics.attribution.b bVar) {
        restaurant.getClass();
        menuItem.getClass();
        str3.getClass();
        this.f55344d = restaurant;
        this.f55345e = menuItem;
        this.f55346f = i2;
        this.f55347g = i3;
        this.f55348h = str;
        this.f55349i = str2;
        this.f55350j = aVar;
        this.f55351k = aVar2;
        this.f55352l = aVar3;
        this.f55353m = z;
        this.n = z2;
        this.o = str3;
        this.p = bVar;
        this.t = LazyKt.lazy(new c(this, 1));
        int i4 = 0;
        this.x = new ObservableField(new i0(0, false));
        this.y = new ObservableBoolean(false);
        this.z = new ObservableField();
        int i5 = 2;
        this.A = z ? 1 : 2;
        this.D = LazyKt.lazy(new c(this, 6));
        this.E = LazyKt.lazy(new c(this, 7));
        this.F = LazyKt.lazy(new c(this, 8));
        this.G = LazyKt.lazy(new c(this, 9));
        this.H = new ObservableField();
        this.I = LazyKt.lazy(new c(this, 10));
        this.J = LazyKt.lazy(new c(this, i4));
        this.K = LazyKt.lazy(new c(this, 11));
        this.L = LazyKt.lazy(new c(this, 12));
        this.M = LazyKt.lazy(new c(this, i5));
        this.N = new c(this, 5);
    }

    public final ICartService R3() {
        return (ICartService) this.t.getF87262a();
    }

    public final k S3() {
        k kVar = this.r;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.l("resourcesService");
        throw null;
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        String type;
        String link;
        R3().setOnCartChangedListener(this);
        MenuItemV2Entity menuItemV2Entity = new MenuItemV2Entity(new ListingMenuItem(this.f55345e, this.f55344d, null, null, null, 28, null), null, true, null, null, null, null, 96, null);
        Restaurant restaurant = this.f55344d;
        CTA cta = restaurant.cta;
        if (cta == null || (type = cta.getType()) == null) {
            type = "deeplink";
        }
        if (type.equalsIgnoreCase("deeplink")) {
            link = w.D("swiggy://menu?restaurant_id=", restaurant.mId, "&isFromReorderWidget=true");
        } else {
            link = cta != null ? cta.getLink() : null;
        }
        if (link == null) {
            link = "";
        }
        menuItemV2Entity.setDeeplink(link);
        this.B = menuItemV2Entity;
        in.swiggy.android.repositories.cart.interfaces.cart.a cart = R3().getCart();
        MenuItem menuItem = this.f55345e;
        final int i2 = 0;
        this.x.f(new i0(cart.c0(menuItem), false));
        boolean zE = Intrinsics.e(menuItem.r(), MenuItem.VEG);
        ObservableField observableField = this.z;
        if (zE) {
            observableField.f(S3().f(i.dls_ic_veg_12dp));
        } else {
            observableField.f(S3().f(i.dls_ic_non_veg_12dp));
        }
        if (this.f55353m) {
            in.swiggy.android.widget.instamart.item.kit.marker.c.k(this.C);
            a0 a0VarI = R3().subscribeMenuItemChanged(menuItem.mId).i(io.reactivex.android.schedulers.b.a());
            final a aVar = new a(this);
            io.reactivex.functions.b bVar = new io.reactivex.functions.b() { // from class: in.swiggy.android.itemcollection.quicks.viewmodel.b
                @Override // io.reactivex.functions.b
                public final void accept(Object obj) {
                    int i3 = i2;
                    Function1 function1 = aVar;
                    switch (i3) {
                        case 0:
                            ((a) function1).invoke(obj);
                            break;
                        default:
                            ((r1) function1).invoke(obj);
                            break;
                    }
                }
            };
            final r1 r1Var = new r1(13);
            final int i3 = 1;
            LambdaSubscriber lambdaSubscriber = (LambdaSubscriber) a0VarI.l(bVar, new io.reactivex.functions.b() { // from class: in.swiggy.android.itemcollection.quicks.viewmodel.b
                @Override // io.reactivex.functions.b
                public final void accept(Object obj) {
                    int i4 = i3;
                    Function1 function1 = r1Var;
                    switch (i4) {
                        case 0:
                            ((a) function1).invoke(obj);
                            break;
                        default:
                            ((r1) function1).invoke(obj);
                            break;
                    }
                }
            });
            this.C = lambdaSubscriber;
            in.swiggy.android.widget.instamart.item.kit.marker.c.g(lambdaSubscriber, this.f55351k);
        }
    }

    @Override // in.swiggy.android.repositories.cart.interfaces.a
    public final void onCartChanged() {
        int iC0 = R3().getCart().c0(this.f55345e);
        ObservableField observableField = this.x;
        i0 i0Var = (i0) observableField.b;
        if (i0Var == null || iC0 != i0Var.f81074a) {
            observableField.f(new i0(iC0, true));
        }
    }

    @Override // in.swiggy.android.mvvm.aarch.a
    public final void onDestroy() {
        R3().removeOnCartChangedListener(this);
        LambdaSubscriber lambdaSubscriber = this.C;
        if (lambdaSubscriber != null) {
            SubscriptionHelper.cancel(lambdaSubscriber);
        }
    }
}
