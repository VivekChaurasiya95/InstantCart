package in.swiggy.android.dish.customisation.viewmodels;

import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItemInCart;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import io.reactivex.internal.subscribers.LambdaSubscriber;

/* JADX INFO: loaded from: classes6.dex */
public final class j extends in.swiggy.android.mvvm.aarch.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f43457d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.widget.horizontal.menu.item.compose.factory.a f43458e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final MenuItemInCart f43459f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f43460g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final io.reactivex.disposables.a f43461h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f43462i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final in.swiggy.android.mvvm.services.k f43463j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final IFeatureFlags f43464k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Restaurant f43465l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ObservableInt f43466m;
    public final ObservableField n;
    public final ObservableField o;
    public final String p;
    public final ObservableBoolean q;
    public LambdaSubscriber r;

    public j(boolean z, in.swiggy.android.widget.horizontal.menu.item.compose.factory.a aVar, MenuItemInCart menuItemInCart, String str, io.reactivex.disposables.a aVar2, boolean z2, in.swiggy.android.mvvm.services.k kVar, IFeatureFlags iFeatureFlags, Restaurant restaurant) {
        aVar.getClass();
        menuItemInCart.getClass();
        aVar2.getClass();
        kVar.getClass();
        iFeatureFlags.getClass();
        this.f43457d = z;
        this.f43458e = aVar;
        this.f43459f = menuItemInCart;
        this.f43460g = str;
        this.f43461h = aVar2;
        this.f43462i = z2;
        this.f43463j = kVar;
        this.f43464k = iFeatureFlags;
        this.f43465l = restaurant;
        this.f43466m = new ObservableInt();
        this.n = new ObservableField(kotlin.jvm.internal.m.Q(""));
        this.o = new ObservableField("");
        this.p = menuItemInCart.m().mName;
        this.q = new ObservableBoolean(!z2 && menuItemInCart.m().y());
    }

    public final void R3() {
        boolean zD0 = com.payu.otpparser.d.d0(this.f43464k);
        MenuItemInCart menuItemInCart = this.f43459f;
        this.n.f(zD0 ? kotlin.jvm.internal.m.Q(in.swiggy.android.dish.dishviewmodels.s.s(menuItemInCart.l())) : kotlin.jvm.internal.m.Q(in.swiggy.android.dish.dishviewmodels.s.q(menuItemInCart.l())));
        String strV = in.swiggy.android.widget.griddishfirst.view.di.a.v(menuItemInCart);
        if (strV.length() == 0) {
            boolean zY = menuItemInCart.m().y();
            in.swiggy.android.mvvm.services.k kVar = this.f43463j;
            strV = zY ? kVar.getString(in.swiggy.android.dish.j.basics_customisable_text) : kVar.getString(in.swiggy.android.dish.j.not_customisable_text);
        }
        this.o.f(strV);
        boolean z = menuItemInCart.m().mIsVeg;
        ObservableInt observableInt = this.f43466m;
        if (z && in.swiggy.android.widget.griddishfirst.view.di.a.D(menuItemInCart)) {
            observableInt.f(in.swiggy.android.dls.i.dls_ic_veg_12dp);
        } else {
            observableInt.f(in.swiggy.android.dls.i.dls_ic_non_veg_12dp);
        }
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        R3();
    }
}
