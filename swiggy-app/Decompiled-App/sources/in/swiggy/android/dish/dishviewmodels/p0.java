package in.swiggy.android.dish.dishviewmodels;

import android.content.SharedPreferences;
import android.text.Spanned;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.repositories.cart.services.ICartService;
import in.swiggy.android.repositories.cart.services.ICartServiceProvider;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.ListingMenuItem;
import in.swiggy.android.tejas.commons.feature.menu.virtualcombos.model.MenuComboEntity;
import in.swiggy.android.tejas.commons.feature.menu.virtualcombos.model.MenuComboItem;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.Padding;
import in.swiggy.android.tejas.commons.listing.grid.model.SeparatorStyle;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import io.reactivex.internal.subscribers.LambdaSubscriber;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: loaded from: classes6.dex */
public final class p0 extends in.swiggy.android.mvvm.aarch.a {
    public final MenuComboItem A;
    public final String B;
    public final Restaurant C;
    public final ObservableField D;
    public final String E;
    public final boolean F;
    public final Lazy G;
    public final Lazy H;
    public final String I;
    public final Lazy J;
    public final Lazy K;
    public final boolean L;
    public final String M;
    public final boolean N;
    public final ObservableBoolean O;
    public final ObservableBoolean P;
    public String Q;
    public final Lazy R;
    public final ObservableField S;
    public final Lazy T;
    public final Lazy U;
    public in.swiggy.dls.componentkit.srp.d V;
    public final ObservableField W;
    public final ObservableBoolean X;
    public final ObservableBoolean Y;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final MenuComboEntity f43641d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AnalyticsData f43642e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final io.reactivex.internal.disposables.a f43643f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public in.swiggy.android.mvvm.services.k f43644g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public in.swiggy.android.commons.utils.contextservice.c f43645h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public in.swiggy.android.dish.impl.a f43646i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public SharedPreferences f43647j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ICartServiceProvider f43648k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Lazy f43649l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public in.swiggy.android.analytics.interfaces.a f43650m;
    public in.swiggy.android.commons.utils.a n;
    public in.swiggy.android.differentialapps.b o;
    public IFeatureFlags p;
    public in.swiggy.android.repositories.interfaces.a q;
    public SeparatorStyle r;
    public LambdaSubscriber s;
    public LambdaSubscriber t;
    public final ObservableField u;
    public final ObservableField v;
    public final ObservableField w;
    public final ObservableInt x;
    public final ObservableInt y;
    public final ObservableField z;

    /* JADX WARN: Code duplicated, block: B:18:0x00da  */
    public p0(MenuComboEntity menuComboEntity, AnalyticsData analyticsData, io.reactivex.internal.disposables.a aVar) {
        boolean z;
        menuComboEntity.getClass();
        aVar.getClass();
        this.f43641d = menuComboEntity;
        this.f43642e = analyticsData;
        this.f43643f = aVar;
        this.f43649l = LazyKt.lazy(new n0(this, 9));
        this.u = new ObservableField();
        this.v = new ObservableField();
        this.w = new ObservableField("");
        int i2 = 0;
        this.x = new ObservableInt(0);
        this.y = new ObservableInt();
        this.z = new ObservableField("");
        MenuComboItem data = menuComboEntity.getData();
        this.A = data;
        this.B = data.getName();
        ListingMenuItem listingMenuItem = (ListingMenuItem) CollectionsKt.firstOrNull(data.getItems());
        Restaurant restaurant = listingMenuItem != null ? listingMenuItem.getRestaurant() : null;
        this.C = restaurant;
        this.D = new ObservableField(kotlin.jvm.internal.m.Q(""));
        this.E = data.getStrikePrice();
        this.F = data.hasStrikePrice();
        this.G = LazyKt.lazy(new n0(this, 2));
        this.H = LazyKt.lazy(new n0(this, 3));
        this.I = data.getSavingText();
        this.J = LazyKt.lazy(new n0(this, 4));
        this.K = LazyKt.lazy(new n0(this, 5));
        this.L = data.isImageAvailable();
        String outOfStockMessage = data.getOutOfStockMessage();
        this.M = outOfStockMessage;
        int i3 = 1;
        if (restaurant != null ? restaurant.q() : false) {
            if (outOfStockMessage.length() > 0) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        this.N = z;
        this.O = new ObservableBoolean(true);
        this.P = new ObservableBoolean(data.hasBigCard());
        this.Q = "";
        this.R = LazyKt.lazy(new n0(this, 6));
        this.S = new ObservableField();
        this.T = LazyKt.lazy(new n0(this, i2));
        this.U = LazyKt.lazy(new n0(this, i3));
        this.W = new ObservableField();
        this.X = new ObservableBoolean();
        this.Y = new ObservableBoolean();
    }

    public static final void R3(p0 p0Var) {
        String str;
        p0Var.getClass();
        HashMap mapE = kotlin.collections.p0.e(new Pair("cartSource", "Accessibility"), new Pair("cartEntry", "Accessibility"));
        in.swiggy.android.analytics.interfaces.a aVarK = p0Var.k();
        in.swiggy.android.commons.utils.contextservice.c cVar = p0Var.f43645h;
        if (cVar == null) {
            Intrinsics.l("contextService");
            throw null;
        }
        p0Var.k().d(aVarK.t("dish-accessibility", "click-a11y-go-to-cart", String.valueOf(((in.swiggy.android.commons.utils.contextservice.b) cVar).H()), 9999));
        AnalyticsData analyticsData = p0Var.f43642e;
        if (analyticsData != null) {
            in.swiggy.android.analytics.interfaces.a aVarK2 = p0Var.k();
            String screenName = analyticsData.getScreenName();
            Restaurant restaurant = p0Var.C;
            if (restaurant == null || (str = restaurant.mId) == null) {
                str = "";
            }
            p0Var.k().d(aVarK2.f(9999, screenName, "click-cart-button", str, "item_list"));
        }
        p0Var.V3().f43725a.setValue(new in.swiggy.android.commons.utils.l(new in.swiggy.android.dishkit.t(mapE)));
    }

    public final ICartService S3() {
        return (ICartService) this.f43649l.getF87262a();
    }

    public final l0 T3() {
        return (l0) this.R.getF87262a();
    }

    public final String U3() {
        return (!this.f43641d.getData().isCustomisable() || com.facebook.appevents.j.O(W3().getValue("menu_customizable_label_remove"), false)) ? "" : X3().getString(in.swiggy.android.commonsui.ui.n.customization_available);
    }

    public final in.swiggy.android.dish.impl.a V3() {
        in.swiggy.android.dish.impl.a aVar = this.f43646i;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("dishClickNavigationService");
        throw null;
    }

    public final IFeatureFlags W3() {
        IFeatureFlags iFeatureFlags = this.p;
        if (iFeatureFlags != null) {
            return iFeatureFlags;
        }
        Intrinsics.l("featureFlags");
        throw null;
    }

    public final in.swiggy.android.mvvm.services.k X3() {
        in.swiggy.android.mvvm.services.k kVar = this.f43644g;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.l("resourcesService");
        throw null;
    }

    public final void Y3(boolean z) {
        int iN;
        int iN2;
        String strB;
        String strB2;
        String strB3;
        MenuComboItem menuComboItem = this.A;
        menuComboItem.setCardType(z);
        T3().f43615h = z;
        this.P.f(menuComboItem.hasBigCard());
        l0 l0VarT3 = T3();
        ObservableInt observableInt = l0VarT3.o;
        ObservableInt observableInt2 = l0VarT3.p;
        ObservableInt observableInt3 = l0VarT3.r;
        ObservableInt observableInt4 = l0VarT3.q;
        MenuComboItem menuComboItem2 = l0VarT3.f43618k;
        in.swiggy.android.commons.utils.contextservice.c cVar = l0VarT3.f43611d;
        float f2 = l0VarT3.t;
        in.swiggy.android.mvvm.services.k kVar = l0VarT3.f43612e;
        float f3 = l0VarT3.s;
        if (f3 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && f2 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            iN = (int) (((((in.swiggy.android.commons.utils.contextservice.b) cVar).b.d() - ((Number) l0VarT3.u.getF87262a()).intValue()) - ((Number) l0VarT3.v.getF87262a()).intValue()) * f3);
            iN2 = (int) (iN * f2);
            l0VarT3.f43617j = iN;
            l0VarT3.f43616i = iN2;
        } else if (l0VarT3.f43615h) {
            int iD = ((in.swiggy.android.commons.utils.contextservice.b) cVar).b.d();
            if (980 <= iD && iD < 1001) {
                iD = 1000;
            }
            iN = iD - (kVar.n(in.swiggy.android.dls.h.spacing_medium) * 2);
            iN2 = (int) (((double) iN) / 1.5d);
            l0VarT3.f43617j = iN;
            l0VarT3.f43616i = iN2;
        } else {
            iN = kVar.n(in.swiggy.android.commonsui.ui.g.dimen_156dp);
            iN2 = kVar.n(in.swiggy.android.commonsui.ui.g.dimen_144dp);
            l0VarT3.f43616i = kVar.n(in.swiggy.android.commonsui.ui.g.dimen_128dp);
            l0VarT3.f43617j = kVar.n(in.swiggy.android.commonsui.ui.g.dimen_128dp);
        }
        observableInt4.f(iN2);
        observableInt3.f(iN);
        observableInt2.f(iN / 2);
        observableInt.f(iN2);
        String imageUrl = menuComboItem2.getImageUrl(0);
        String str = "";
        if (com.google.android.play.core.appupdate.b.v0(imageUrl)) {
            strB = in.swiggy.android.commons.utils.contextservice.c.b(l0VarT3.f43616i, l0VarT3.f43617j, 224, l0VarT3.f43611d, null, imageUrl, !menuComboItem2.isServiceable(), true);
            String imageUrl2 = menuComboItem2.getImageUrl(1);
            if (com.google.android.play.core.appupdate.b.v0(imageUrl2)) {
                strB2 = in.swiggy.android.commons.utils.contextservice.c.b(l0VarT3.f43616i, l0VarT3.f43617j, 224, l0VarT3.f43611d, null, imageUrl2, !menuComboItem2.isServiceable(), true);
            } else {
                strB2 = "";
            }
        } else {
            String imageUrl3 = menuComboItem2.getImageUrl(1);
            if (com.google.android.play.core.appupdate.b.v0(imageUrl3)) {
                strB = in.swiggy.android.commons.utils.contextservice.c.b(l0VarT3.f43616i, l0VarT3.f43617j, 224, l0VarT3.f43611d, null, imageUrl3, !menuComboItem2.isServiceable(), true);
                strB2 = "";
            } else {
                strB = "";
                strB2 = strB;
            }
        }
        String imageUrl4 = menuComboItem2.getImageUrl(2);
        if (com.google.android.play.core.appupdate.b.v0(imageUrl4)) {
            strB3 = in.swiggy.android.commons.utils.contextservice.c.b(l0VarT3.f43616i, l0VarT3.f43617j, 224, l0VarT3.f43611d, null, imageUrl4, !menuComboItem2.isServiceable(), true);
            str = strB2;
        } else {
            strB3 = com.google.android.play.core.appupdate.b.z0(strB2) ? strB2 : strB;
            if (com.google.android.play.core.appupdate.b.U(strB2)) {
                strB = "";
            }
        }
        if (com.google.android.play.core.appupdate.b.v0(strB) && com.google.android.play.core.appupdate.b.v0(str)) {
            observableInt.f(observableInt4.b / 2);
        } else if (strB.length() == 0) {
            observableInt2.f(observableInt3.b);
        }
        l0VarT3.f43619l.f(strB);
        l0VarT3.f43620m.f(str);
        l0VarT3.n.f(strB3);
    }

    public final void Z3(String str) {
        ArrayList arrayList;
        String value;
        String context;
        MenuComboItem menuComboItem;
        Integer position;
        if (S3().getCart() != null) {
            in.swiggy.android.repositories.cart.interfaces.cart.a cart = S3().getCart();
            cart.getClass();
            arrayList = in.swiggy.android.listingkit.e.B(cart);
        } else {
            arrayList = new ArrayList();
        }
        AnalyticsData analyticsData = this.f43642e;
        String screenName = analyticsData != null ? analyticsData.getScreenName() : null;
        if (analyticsData == null || (value = analyticsData.getValue()) == null) {
            value = "-";
        }
        String str2 = value;
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        if (analyticsData == null || (context = analyticsData.getContext()) == null) {
            context = "{}";
        }
        ref$ObjectRef.f87429a = context;
        int iIntValue = (analyticsData == null || (position = analyticsData.getPosition()) == null) ? 9999 : position.intValue();
        String strO = androidx.camera.camera2.internal.l.o(analyticsData != null ? analyticsData.getClickObjectName() : null, str);
        ref$ObjectRef.f87429a = androidx.camera.core.impl.utils.executor.i.n((String) ref$ObjectRef.f87429a, arrayList);
        Ref$ObjectRef ref$ObjectRef2 = new Ref$ObjectRef();
        Restaurant restaurant = this.C;
        if (restaurant != null && (menuComboItem = this.A) != null) {
            ref$ObjectRef2.f87429a = h0.D(restaurant, new LinkedHashMap(), menuComboItem, S3(), W3());
        }
        if (screenName != null) {
            k().d(ref$ObjectRef2.f87429a != null ? k().s(screenName, strO, str2, iIntValue, (String) ref$ObjectRef.f87429a, (Map) ref$ObjectRef2.f87429a) : k().f(iIntValue, screenName, strO, str2, (String) ref$ObjectRef.f87429a));
        }
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        int i2;
        in.swiggy.android.repositories.cart.interfaces.cart.a cart;
        boolean zD0 = com.payu.otpparser.d.d0(W3());
        MenuComboItem menuComboItem = this.A;
        Spanned spannedQ = zD0 ? kotlin.jvm.internal.m.Q(menuComboItem.getComboPriceWithStrikethrough()) : kotlin.jvm.internal.m.Q(menuComboItem.getComboPrice());
        ObservableField observableField = this.D;
        observableField.f(spannedQ);
        SeparatorStyle separatorStyle = this.r;
        if (separatorStyle == null) {
            separatorStyle = new SeparatorStyle("#0D02060C", 1.0f, new Padding(16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO), null, 8, null);
        }
        in.swiggy.android.commons.utils.contextservice.c cVar = this.f43645h;
        if (cVar == null) {
            Intrinsics.l("contextService");
            throw null;
        }
        this.S.f(new in.swiggy.android.widget.commons.i(separatorStyle, cVar));
        this.P.f(menuComboItem.hasBigCard());
        T3().f43615h = menuComboItem.hasBigCard();
        MenuComboEntity menuComboEntity = this.f43641d;
        boolean zIsVeg = menuComboEntity.getData().isVeg();
        ObservableField observableField2 = this.v;
        ObservableField observableField3 = this.u;
        if (zIsVeg) {
            observableField3.f(X3().f(in.swiggy.android.dls.i.dls_ic_veg_16dp));
            observableField2.f(X3().getString(in.swiggy.android.dish.j.item_is_veg));
        } else {
            observableField3.f(X3().f(in.swiggy.android.dls.i.dls_ic_non_veg_16dp));
            observableField2.f(X3().getString(in.swiggy.android.dish.j.item_is_not_veg));
        }
        boolean zHasStrikePrice = menuComboEntity.getData().hasStrikePrice();
        ObservableField observableField4 = this.w;
        if (zHasStrikePrice) {
            observableField4.f(X3().d(in.swiggy.android.dish.j.menu_original_discount_price_description, this.E, observableField));
        } else {
            observableField4.f(X3().d(in.swiggy.android.dish.j.menu_price_content_description, observableField));
        }
        SharedPreferences sharedPreferences = this.f43647j;
        if (sharedPreferences == null) {
            Intrinsics.l("sharedPreferences");
            throw null;
        }
        this.z.f(sharedPreferences.getString("item_details_message", "More Details"));
        ICartService iCartServiceS3 = S3();
        int i3 = 0;
        this.x.f((iCartServiceS3 == null || (cart = iCartServiceS3.getCart()) == null) ? 0 : cart.k(menuComboItem));
        LambdaSubscriber lambdaSubscriber = this.s;
        if (lambdaSubscriber != null) {
            SubscriptionHelper.cancel(lambdaSubscriber);
        }
        LambdaSubscriber lambdaSubscriber2 = (LambdaSubscriber) S3().subscribeComboItemChanged(menuComboItem.getId()).i(io.reactivex.android.schedulers.b.a()).l(new b(12, new m0(this, i3)), new b(13, new f0(this, 2)));
        this.s = lambdaSubscriber2;
        io.reactivex.internal.disposables.a aVar = this.f43643f;
        in.swiggy.android.widget.instamart.item.kit.marker.c.g(lambdaSubscriber2, aVar);
        if (menuComboItem.isImageAvailable()) {
            i2 = menuComboEntity.getData().isCustomisable() ? in.swiggy.android.commonsui.ui.g.dimen_144dp : in.swiggy.android.commonsui.ui.g.dimen_140dp;
        } else {
            i2 = menuComboEntity.getData().isCustomisable() ? in.swiggy.android.commonsui.ui.g.dimen_36dp : in.swiggy.android.commonsui.ui.g.dimen_40dp;
        }
        this.y.f((!this.L || T3().s <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO || T3().t <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) ? X3().n(i2) : T3().f43616i);
        o0 o0Var = new o0(this);
        Restaurant restaurant = this.C;
        if (restaurant != null && menuComboItem != null) {
            o0Var.invoke(restaurant, menuComboItem);
        }
        if (this.V != null) {
            LambdaSubscriber lambdaSubscriber3 = this.t;
            if (lambdaSubscriber3 != null) {
                SubscriptionHelper.cancel(lambdaSubscriber3);
            }
            LambdaSubscriber lambdaSubscriber4 = (LambdaSubscriber) S3().subscribeToCartItemChanged().i(io.reactivex.android.schedulers.b.a()).l(new b(14, new m0(this, 1)), new b(15, new f0(this, 3)));
            this.t = lambdaSubscriber4;
            aVar.b(lambdaSubscriber4);
        }
    }

    public final in.swiggy.android.analytics.interfaces.a k() {
        in.swiggy.android.analytics.interfaces.a aVar = this.f43650m;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("eventHandler");
        throw null;
    }
}
