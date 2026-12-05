package in.swiggy.android.widgetitem.dishfirst;

import androidx.databinding.ObservableBoolean;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.dish.dishviewmodels.h0;
import in.swiggy.android.repositories.cart.services.ICartService;
import in.swiggy.android.repositories.cart.services.ICartServiceProvider;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.RestaurantItemNudge;
import kotlin.Lazy;
import kotlin.LazyKt;

/* JADX INFO: loaded from: classes8.dex */
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ICartServiceProvider f79508a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f79509c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final IFeatureFlags f79510d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ObservableBoolean f79511e = new ObservableBoolean(false);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Restaurant f79512f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Lazy f79513g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f79514h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f79515i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f79516j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f79517k;

    public v(in.swiggy.android.tejas.commons.feature.dishfirst.a aVar, in.swiggy.android.commonsui.utils.dls.i iVar, in.swiggy.android.commonsui.utils.dls.j jVar, ICartServiceProvider iCartServiceProvider, io.reactivex.internal.disposables.a aVar2, boolean z, boolean z2, IFeatureFlags iFeatureFlags) {
        this.f79508a = iCartServiceProvider;
        this.b = z;
        this.f79509c = z2;
        this.f79510d = iFeatureFlags;
        Restaurant restaurant = aVar.getMenuItem().getRestaurant();
        this.f79512f = restaurant;
        this.f79513g = LazyKt.lazy(new in.swiggy.android.widget_item_textbanner.c(this, 1));
        RestaurantItemNudge restaurantItemNudgeM = restaurant.m();
        this.f79514h = h0.c0(aVar.getMenuItem().getMenuItem(), restaurant);
        String lockedMessage = restaurantItemNudgeM != null ? restaurantItemNudgeM.getLockedMessage() : null;
        this.f79515i = lockedMessage == null ? "" : lockedMessage;
        String unlockedMessage = restaurantItemNudgeM != null ? restaurantItemNudgeM.getUnlockedMessage() : null;
        this.f79516j = unlockedMessage != null ? unlockedMessage : "";
        this.f79517k = aVar.getMenuItem().getMenuItem().j();
    }

    public final boolean a() {
        return h0.u(this.f79512f, (ICartService) this.f79513g.getF87262a(), this.f79510d);
    }
}
