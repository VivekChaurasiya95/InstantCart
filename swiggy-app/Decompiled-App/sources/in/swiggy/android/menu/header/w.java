package in.swiggy.android.menu.header;

import androidx.databinding.ObservableFloat;
import androidx.databinding.ObservableInt;
import com.payu.threedsui.constants.UIConstant;
import in.swiggy.android.instamart.discovery.landing.compose.screen.r1;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.RestaurantEntity;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import io.reactivex.internal.subscribers.LambdaSubscriber;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class w implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f56018a;
    public final /* synthetic */ a0 b;

    public /* synthetic */ w(a0 a0Var, int i2) {
        this.f56018a = i2;
        this.b = a0Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String requestId;
        int i2 = this.f56018a;
        int i3 = 0;
        a0 a0Var = this.b;
        switch (i2) {
            case 0:
                return new m(a0Var.f55820a, a0Var.b, a0Var.f55821c, a0Var.f55825g, a0Var.f55823e, a0Var.f55829k, a0Var.n);
            case 1:
                in.swiggy.android.analytics.interfaces.a aVar = a0Var.f55825g;
                aVar.d(aVar.i("menu", "click-reviews", a0Var.f55830l.mId, "9999", a0Var.C, (Map) a0Var.a0.getF87262a()));
                a0Var.f55823e.c(a0Var.C);
                return Unit.f87273a;
            case 2:
                in.swiggy.android.analytics.interfaces.a aVar2 = a0Var.f55825g;
                if (a0Var.V.b) {
                    aVar2.d(aVar2.q("menu", "click-info-rating", a0Var.f55830l.mId, "9999", ""));
                }
                return Unit.f87273a;
            case 3:
                in.swiggy.android.analytics.interfaces.a aVar3 = a0Var.f55825g;
                in.swiggy.android.repositories.interfaces.a aVar4 = a0Var.f55824f;
                ObservableFloat observableFloat = a0Var.v;
                if (((in.swiggy.android.repositories.saveablecontexts.f) aVar4).T()) {
                    boolean zD = a0Var.d();
                    ObservableInt observableInt = a0Var.x;
                    if (zD) {
                        observableInt.f(in.swiggy.android.menu.d.ic_heart_unselected);
                    } else {
                        observableInt.f(in.swiggy.android.menu.d.ic_heart_selected);
                        observableFloat.f(1.5f);
                        a0Var.w.f(true);
                        observableFloat.b();
                    }
                    aVar3.d(aVar3.v(9999, "menu", "click-favourite", String.valueOf(a0Var.d()), (Map) a0Var.a0.getF87262a()));
                    a0Var.J = a0Var.d() ? MenuHeaderViewModelV4$MenuHeaderActions.ADD_TO_FAVOURITE_ICON_CLICKED : MenuHeaderViewModelV4$MenuHeaderActions.REMOVE_FROM_FAVOURITE_ICON_CLICKED;
                    a0Var.K = a0Var.d() ? MenuHeaderViewModelV5$MenuHeaderActions.ADD_TO_FAVOURITE_ICON_CLICKED : MenuHeaderViewModelV5$MenuHeaderActions.REMOVE_FROM_FAVOURITE_ICON_CLICKED;
                    in.swiggy.android.listingkit.handlers.a aVar5 = a0Var.f55822d;
                    if (aVar5 != null) {
                        aVar5.Q0(a0Var.f55820a);
                    }
                } else {
                    LambdaSubscriber lambdaSubscriber = (LambdaSubscriber) ((in.swiggy.android.repositories.saveablecontexts.f) aVar4).O.i(a0Var.U).l(new i(3, new x(a0Var, 2)), new i(4, new r1(16)));
                    a0Var.T = lambdaSubscriber;
                    in.swiggy.android.widget.instamart.item.kit.marker.c.g(lambdaSubscriber, a0Var.f55826h);
                    a0Var.f55823e.m();
                    a0Var.f55827i.f77252l = "0";
                    in.swiggy.android.commons.utils.p.b(a0Var.S, new x(a0Var, 1));
                }
                a0Var.c();
                return Unit.f87273a;
            case 4:
                boolean z = a0Var.g0;
                in.swiggy.android.mvvm.services.k kVar = a0Var.b;
                if (z) {
                    return in.swiggy.android.commons.utils.contextservice.c.l(a0Var.f55821c, kVar.n(in.swiggy.android.commonsui.ui.g.dimen_20dp), kVar.n(in.swiggy.android.commonsui.ui.g.dimen_20dp), a0Var.f55830l.rxPersonalisationMarker.getLeftIconId(), null, 56);
                }
                return null;
            case 5:
                boolean z2 = a0Var.g0;
                in.swiggy.android.mvvm.services.k kVar2 = a0Var.b;
                if (z2) {
                    return in.swiggy.android.commons.utils.contextservice.c.l(a0Var.f55821c, kVar2.n(in.swiggy.android.commonsui.ui.g.dimen_16dp), kVar2.n(in.swiggy.android.commonsui.ui.g.dimen_16dp), a0Var.f55830l.rxPersonalisationMarker.getInfoIconId(), null, 56);
                }
                return null;
            case 6:
                Restaurant restaurant = a0Var.f55830l;
                in.swiggy.android.mvvm.services.k kVar3 = a0Var.b;
                String lottieUrl = restaurant.rxPersonalisationMarker.getLottieUrl();
                if (!a0Var.g0 || lottieUrl == null || StringsKt.T(lottieUrl)) {
                    return null;
                }
                if (kotlin.text.x.x(lottieUrl, "http", false)) {
                    return lottieUrl;
                }
                String strL = in.swiggy.android.commons.utils.contextservice.c.l(a0Var.f55821c, kVar3.n(in.swiggy.android.commonsui.ui.g.dimen_44dp), kVar3.n(in.swiggy.android.menu.c.menu_social_marker_lottie_width), lottieUrl, null, 56);
                if (StringsKt.T(strL)) {
                    return null;
                }
                return strL;
            case 7:
                String deeplink = a0Var.f55830l.rxPersonalisationMarker.getDeeplink();
                if (deeplink != null) {
                    requestId = StringsKt.T(deeplink) ? null : deeplink;
                    if (requestId != null) {
                        a0Var.f55823e.c(requestId);
                    }
                }
                return Unit.f87273a;
            case 8:
                Lazy lazy = a0Var.a0;
                boolean z3 = a0Var.L;
                in.swiggy.android.analytics.interfaces.a aVar6 = a0Var.f55825g;
                Restaurant restaurant2 = a0Var.f55830l;
                if (z3) {
                    String strD = defpackage.w.D("https://www.swiggy.com/menu/", restaurant2.mId, "?source=sharing");
                    String str = restaurant2.mName;
                    String strB = restaurant2.b();
                    String str2 = restaurant2.mCity;
                    if (str2 == null) {
                        str2 = "";
                    }
                    String strN = com.airbnb.lottie.compose.a.n(str, " | ", strB, ", ", str2);
                    Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
                    ref$ObjectRef.f87429a = "";
                    in.swiggy.android.menu.impl.a aVar7 = a0Var.f55823e;
                    String strD2 = a0Var.b.d(in.swiggy.android.menu.h.menu_share_link_msg_s, strN, strD);
                    String str3 = restaurant2.mId;
                    str3.getClass();
                    y yVar = new y(ref$ObjectRef, 0);
                    strD2.getClass();
                    aVar7.f56022a.setValue(new in.swiggy.android.commons.utils.l(new in.swiggy.android.menucommons.datamodel.q0(strD2, str3, yVar)));
                    aVar6.d(aVar6.l("menu", "click-share-button", restaurant2.mId, "", (Map) lazy.getF87262a()));
                    a0Var.L = false;
                    aVar6.a(aVar6.i("menu", "impression-share-source", restaurant2.mId, "", (String) ref$ObjectRef.f87429a, (Map) lazy.getF87262a()));
                    com.facebook.internal.x.L(new z(a0Var, i3), UIConstant.DOUBLE_CLICK_TIME_INTERVAL, TimeUnit.MILLISECONDS, io.reactivex.android.schedulers.b.a());
                }
                return Unit.f87273a;
            case 9:
                in.swiggy.android.mvvm.services.k kVar4 = a0Var.b;
                String str4 = a0Var.f55830l.externalRatingsImageUrl;
                return kVar4.f((str4 == null || StringsKt.T(str4)) ? in.swiggy.android.commonsui.ui.f.transparent : in.swiggy.android.menu.d.external_rating_gadient_bg);
            case 10:
                Restaurant restaurant3 = a0Var.f55830l;
                return new in.swiggy.dls.componentkit.menuitem.z(com.facebook.appevents.j.R(-1.0f, restaurant3.l()), null, false, true, restaurant3.l(), null, 0, null, null, null, 0, 4064);
            case 11:
                Restaurant restaurant4 = a0Var.f55830l;
                float fR = com.facebook.appevents.j.R(-1.0f, restaurant4.l());
                String strL2 = restaurant4.l();
                int i4 = in.swiggy.dls.componentkit.d.dls_ck_toing_dish_rating_text_color_0_3;
                if (3.0f <= fR && fR < 4.0f) {
                    i4 = in.swiggy.dls.componentkit.d.dls_ck_toing_dish_rating_text_color_3_4;
                } else if (fR >= 4.0f) {
                    i4 = in.swiggy.dls.componentkit.d.dls_ck_toing_dish_rating_text_color_4_5;
                }
                return new in.swiggy.dls.componentkit.menuitem.z(fR, null, false, false, strL2, null, i4, Integer.valueOf(in.swiggy.android.dls.f.textAppearanceDiscountSubtext), null, null, in.swiggy.dls.componentkit.e.dls_ck_dimen_1dp, 800);
            case 12:
                in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar8 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                RestaurantEntity restaurantEntity = a0Var.f55820a;
                RequestContextMetadata contextMetadata = restaurantEntity.getContextMetadata();
                requestId = contextMetadata != null ? contextMetadata.getRequestId() : null;
                String widgetId = restaurantEntity.getWidgetId();
                aVar8.getClass();
                return in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId, widgetId);
            default:
                if (((in.swiggy.android.commons.utils.contextservice.b) a0Var.f55821c).H()) {
                    a0Var.e0.invoke();
                }
                return Unit.f87273a;
        }
    }
}
