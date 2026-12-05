package in.swiggy.android.dish.search;

import android.content.SharedPreferences;
import android.graphics.drawable.Drawable;
import androidx.databinding.ObservableField;
import com.facebook.appevents.j;
import in.swiggy.android.commonsui.ui.g;
import in.swiggy.android.dash.timeline.list.viewModel.component.n;
import in.swiggy.android.dish.dishviewmodels.f0;
import in.swiggy.android.dls.i;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.repositories.cart.services.ICartService;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.MenuItemV2Entity;
import in.swiggy.android.tejas.commons.oldapi.models.menu.DishImageBadge;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import io.reactivex.internal.subscribers.LambdaSubscriber;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class b extends in.swiggy.android.mvvm.aarch.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final MenuItemV2Entity f43807d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final k f43808e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ICartService f43809f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.contextservice.c f43810g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final SharedPreferences f43811h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.menupage.provider.e f43812i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f43813j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f43814k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final MenuItem f43815l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Restaurant f43816m;
    public final String n;
    public final LambdaSubscriber o;
    public final ObservableField p;
    public final String q;
    public final Lazy r;
    public final Lazy s;
    public final Lazy t;
    public final Lazy u;
    public final Drawable v;

    public b(MenuItemV2Entity menuItemV2Entity, k kVar, ICartService iCartService, io.reactivex.internal.disposables.a aVar, in.swiggy.android.commons.utils.contextservice.c cVar, SharedPreferences sharedPreferences, in.swiggy.android.menupage.provider.e eVar, in.swiggy.android.analytics.interfaces.a aVar2) {
        menuItemV2Entity.getClass();
        iCartService.getClass();
        sharedPreferences.getClass();
        this.f43807d = menuItemV2Entity;
        this.f43808e = kVar;
        this.f43809f = iCartService;
        this.f43810g = cVar;
        this.f43811h = sharedPreferences;
        this.f43812i = eVar;
        this.f43813j = aVar2;
        final int i2 = 0;
        this.f43814k = false;
        MenuItem menuItem = menuItemV2Entity.getData().getMenuItem();
        this.f43815l = menuItem;
        this.f43816m = menuItemV2Entity.getData().getRestaurant();
        this.n = menuItem.mName;
        String strM = "";
        this.p = new ObservableField("");
        if (!menuItem.mIsInStock) {
            strM = menuItem.m();
            strM.getClass();
        }
        this.q = strM;
        this.r = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.dish.search.a
            public final /* synthetic */ b b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int iN;
                int iN2;
                int i3 = i2;
                b bVar = this.b;
                switch (i3) {
                    case 0:
                        boolean z = bVar.f43814k;
                        k kVar2 = bVar.f43808e;
                        if (z) {
                            iN = ((in.swiggy.android.commons.utils.contextservice.b) bVar.f43810g).b.d();
                            iN2 = (int) (((double) iN) / 1.519d);
                        } else {
                            iN = kVar2.n(g.dimen_128dp);
                            iN2 = kVar2.n(g.dimen_128dp);
                        }
                        return in.swiggy.android.commons.utils.contextservice.c.b(iN2, iN, 224, bVar.f43810g, null, bVar.f43815l.mImagePath, (bVar.f43816m.q() && StringsKt.T(bVar.q)) ? false : true, true);
                    case 1:
                        int i4 = in.swiggy.android.dish.e.dimen_175dp;
                        List<DishImageBadge> list = bVar.f43815l.imageBadges;
                        list.getClass();
                        DishImageBadge dishImageBadge = (DishImageBadge) CollectionsKt.firstOrNull(list);
                        return in.swiggy.android.commons.utils.contextservice.c.b(i4, i4, 224, bVar.f43810g, null, dishImageBadge != null ? dishImageBadge.getImageId() : null, (bVar.f43816m.q() && StringsKt.T(bVar.q)) ? false : true, true);
                    case 2:
                        SharedPreferences sharedPreferences2 = bVar.f43811h;
                        sharedPreferences2.getClass();
                        return Boolean.valueOf(!j.O(sharedPreferences2.getString("image_decoding_rgb_565_enabled", "true"), true));
                    default:
                        return in.swiggy.android.commons.utils.contextservice.c.k(bVar.f43810g, bVar.f43815l.mImagePath, (bVar.f43816m.q() && StringsKt.T(bVar.q)) ? false : true);
                }
            }
        });
        final int i3 = 1;
        this.s = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.dish.search.a
            public final /* synthetic */ b b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int iN;
                int iN2;
                int i4 = i3;
                b bVar = this.b;
                switch (i4) {
                    case 0:
                        boolean z = bVar.f43814k;
                        k kVar2 = bVar.f43808e;
                        if (z) {
                            iN = ((in.swiggy.android.commons.utils.contextservice.b) bVar.f43810g).b.d();
                            iN2 = (int) (((double) iN) / 1.519d);
                        } else {
                            iN = kVar2.n(g.dimen_128dp);
                            iN2 = kVar2.n(g.dimen_128dp);
                        }
                        return in.swiggy.android.commons.utils.contextservice.c.b(iN2, iN, 224, bVar.f43810g, null, bVar.f43815l.mImagePath, (bVar.f43816m.q() && StringsKt.T(bVar.q)) ? false : true, true);
                    case 1:
                        int i5 = in.swiggy.android.dish.e.dimen_175dp;
                        List<DishImageBadge> list = bVar.f43815l.imageBadges;
                        list.getClass();
                        DishImageBadge dishImageBadge = (DishImageBadge) CollectionsKt.firstOrNull(list);
                        return in.swiggy.android.commons.utils.contextservice.c.b(i5, i5, 224, bVar.f43810g, null, dishImageBadge != null ? dishImageBadge.getImageId() : null, (bVar.f43816m.q() && StringsKt.T(bVar.q)) ? false : true, true);
                    case 2:
                        SharedPreferences sharedPreferences2 = bVar.f43811h;
                        sharedPreferences2.getClass();
                        return Boolean.valueOf(!j.O(sharedPreferences2.getString("image_decoding_rgb_565_enabled", "true"), true));
                    default:
                        return in.swiggy.android.commons.utils.contextservice.c.k(bVar.f43810g, bVar.f43815l.mImagePath, (bVar.f43816m.q() && StringsKt.T(bVar.q)) ? false : true);
                }
            }
        });
        final int i4 = 2;
        this.t = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.dish.search.a
            public final /* synthetic */ b b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int iN;
                int iN2;
                int i5 = i4;
                b bVar = this.b;
                switch (i5) {
                    case 0:
                        boolean z = bVar.f43814k;
                        k kVar2 = bVar.f43808e;
                        if (z) {
                            iN = ((in.swiggy.android.commons.utils.contextservice.b) bVar.f43810g).b.d();
                            iN2 = (int) (((double) iN) / 1.519d);
                        } else {
                            iN = kVar2.n(g.dimen_128dp);
                            iN2 = kVar2.n(g.dimen_128dp);
                        }
                        return in.swiggy.android.commons.utils.contextservice.c.b(iN2, iN, 224, bVar.f43810g, null, bVar.f43815l.mImagePath, (bVar.f43816m.q() && StringsKt.T(bVar.q)) ? false : true, true);
                    case 1:
                        int i6 = in.swiggy.android.dish.e.dimen_175dp;
                        List<DishImageBadge> list = bVar.f43815l.imageBadges;
                        list.getClass();
                        DishImageBadge dishImageBadge = (DishImageBadge) CollectionsKt.firstOrNull(list);
                        return in.swiggy.android.commons.utils.contextservice.c.b(i6, i6, 224, bVar.f43810g, null, dishImageBadge != null ? dishImageBadge.getImageId() : null, (bVar.f43816m.q() && StringsKt.T(bVar.q)) ? false : true, true);
                    case 2:
                        SharedPreferences sharedPreferences2 = bVar.f43811h;
                        sharedPreferences2.getClass();
                        return Boolean.valueOf(!j.O(sharedPreferences2.getString("image_decoding_rgb_565_enabled", "true"), true));
                    default:
                        return in.swiggy.android.commons.utils.contextservice.c.k(bVar.f43810g, bVar.f43815l.mImagePath, (bVar.f43816m.q() && StringsKt.T(bVar.q)) ? false : true);
                }
            }
        });
        final int i5 = 3;
        this.u = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.dish.search.a
            public final /* synthetic */ b b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int iN;
                int iN2;
                int i6 = i5;
                b bVar = this.b;
                switch (i6) {
                    case 0:
                        boolean z = bVar.f43814k;
                        k kVar2 = bVar.f43808e;
                        if (z) {
                            iN = ((in.swiggy.android.commons.utils.contextservice.b) bVar.f43810g).b.d();
                            iN2 = (int) (((double) iN) / 1.519d);
                        } else {
                            iN = kVar2.n(g.dimen_128dp);
                            iN2 = kVar2.n(g.dimen_128dp);
                        }
                        return in.swiggy.android.commons.utils.contextservice.c.b(iN2, iN, 224, bVar.f43810g, null, bVar.f43815l.mImagePath, (bVar.f43816m.q() && StringsKt.T(bVar.q)) ? false : true, true);
                    case 1:
                        int i7 = in.swiggy.android.dish.e.dimen_175dp;
                        List<DishImageBadge> list = bVar.f43815l.imageBadges;
                        list.getClass();
                        DishImageBadge dishImageBadge = (DishImageBadge) CollectionsKt.firstOrNull(list);
                        return in.swiggy.android.commons.utils.contextservice.c.b(i7, i7, 224, bVar.f43810g, null, dishImageBadge != null ? dishImageBadge.getImageId() : null, (bVar.f43816m.q() && StringsKt.T(bVar.q)) ? false : true, true);
                    case 2:
                        SharedPreferences sharedPreferences2 = bVar.f43811h;
                        sharedPreferences2.getClass();
                        return Boolean.valueOf(!j.O(sharedPreferences2.getString("image_decoding_rgb_565_enabled", "true"), true));
                    default:
                        return in.swiggy.android.commons.utils.contextservice.c.k(bVar.f43810g, bVar.f43815l.mImagePath, (bVar.f43816m.q() && StringsKt.T(bVar.q)) ? false : true);
                }
            }
        });
        this.v = Intrinsics.e(menuItem.r(), MenuItem.VEG) ? kVar.f(i.dls_ic_veg_12dp) : kVar.f(i.dls_ic_non_veg_12dp);
        LambdaSubscriber lambdaSubscriber = this.o;
        if (lambdaSubscriber != null) {
            SubscriptionHelper.cancel(lambdaSubscriber);
        }
        LambdaSubscriber lambdaSubscriber2 = (LambdaSubscriber) iCartService.subscribeMenuItemChanged(menuItem.mId).i(io.reactivex.android.schedulers.b.a()).l(new n(new in.swiggy.android.dinersone.ui.scenes.a(this, 22), 14), new n(new f0(8), 15));
        this.o = lambdaSubscriber2;
        aVar.b(lambdaSubscriber2);
        R3();
    }

    public final void R3() {
        int iC0 = this.f43809f.getCart().c0(this.f43815l);
        ObservableField observableField = this.p;
        if (iC0 <= 0) {
            observableField.f("");
            return;
        }
        observableField.f(this.f43808e.d(in.swiggy.android.dish.j.added_item, Integer.valueOf(iC0)));
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
    }
}
