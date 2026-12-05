package in.swiggy.android.menu.header;

import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableFloat;
import androidx.databinding.ObservableInt;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import in.swiggy.android.deeplinks.processor.DineoutDigitalMenuDeeplinkProcessor;
import in.swiggy.android.dls.icon.IconColor;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.instamart.discovery.landing.compose.screen.r1;
import in.swiggy.android.repositories.cart.services.IMroCartService;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.RestaurantEntity;
import in.swiggy.android.tejas.commons.feature.menu.orderability.model.CustomIcon;
import in.swiggy.android.tejas.commons.feature.menu.orderability.model.OrderabilityCommunication;
import in.swiggy.android.tejas.commons.feature.menu.orderability.model.TextMessage;
import in.swiggy.android.tejas.commons.gradient.LinearGradientWithOrientation;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.MenuType;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.RestaurantBackgroundOverlay;
import in.swiggy.android.viewmodelfactoryutils.model.WidgetVariant;
import io.reactivex.internal.subscribers.LambdaSubscriber;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public class d0 extends in.swiggy.android.mvvm.aarch.a {
    public final ObservableField A;
    public final boolean A0;
    public final ObservableBoolean A1;
    public final ObservableBoolean B;
    public final ObservableInt C;
    public final boolean C0;
    public final ObservableBoolean C1;
    public final ObservableInt D;
    public final ObservableBoolean E;
    public final ObservableField F;
    public final ObservableInt G;
    public final ObservableField H;
    public final ObservableBoolean I;
    public final ObservableField J;
    public final boolean K;
    public IMroCartService L;
    public boolean M;
    public final ObservableInt N;
    public LambdaSubscriber O;
    public final io.reactivex.android.schedulers.e P;
    public final ObservableBoolean Q;
    public final ObservableFloat R;
    public final ObservableBoolean S;
    public MenuHeaderViewModelV4$MenuHeaderActions T;
    public final ObservableBoolean T1;
    public MenuHeaderViewModelV5$MenuHeaderActions U;
    public final ObservableBoolean U1;
    public final ObservableInt V;
    public final b0 V1;
    public final ObservableInt W;
    public final b0 W1;
    public final ObservableInt X;
    public final ObservableInt Y;
    public final ObservableInt Z;
    public final ObservableInt c0;
    public final Lazy c1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final RestaurantEntity f55849d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final WidgetVariant f55850e;
    public final Lazy e1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Function0 f55851f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.mvvm.services.k f55852g;
    public final b0 g1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.contextservice.c f55853h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.menu.impl.a f55854i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f55855j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final in.swiggy.android.repositories.interfaces.a f55856k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final io.reactivex.internal.disposables.a f55857l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final in.swiggy.android.widget.restaurant.commons.services.i f55858m;
    public final in.swiggy.android.listingkit.handlers.a n;
    public final in.swiggy.grouporder.m o;
    public final in.swiggy.grouporder.a p;
    public final boolean p0;
    public final b0 p1;
    public final in.swiggy.grouporder.analytics.a q;
    public final boolean r;
    public final boolean s;
    public final in.swiggy.android.tejas.feature.menu.header.model.f t;
    public final dagger.a u;
    public final b0 v;
    public final Restaurant w;
    public final ObservableField x;
    public final ObservableBoolean x1;
    public final ObservableField y;
    public final ObservableBoolean y1;
    public final ObservableField z;

    public d0(RestaurantEntity restaurantEntity, WidgetVariant widgetVariant, Function0 function0, in.swiggy.android.mvvm.services.k kVar, in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.menu.impl.a aVar, in.swiggy.android.analytics.interfaces.a aVar2, in.swiggy.android.repositories.interfaces.a aVar3, io.reactivex.internal.disposables.a aVar4, in.swiggy.android.widget.restaurant.commons.services.i iVar, in.swiggy.android.listingkit.handlers.a aVar5, in.swiggy.grouporder.m mVar, in.swiggy.grouporder.a aVar6, in.swiggy.grouporder.analytics.a aVar7, boolean z, boolean z2, in.swiggy.android.tejas.feature.menu.header.model.f fVar, dagger.a aVar8) {
        String str;
        restaurantEntity.getClass();
        widgetVariant.getClass();
        function0.getClass();
        aVar4.getClass();
        mVar.getClass();
        aVar6.getClass();
        aVar7.getClass();
        aVar8.getClass();
        this.f55849d = restaurantEntity;
        this.f55850e = widgetVariant;
        this.f55851f = function0;
        this.f55852g = kVar;
        this.f55853h = cVar;
        this.f55854i = aVar;
        this.f55855j = aVar2;
        this.f55856k = aVar3;
        this.f55857l = aVar4;
        this.f55858m = iVar;
        this.n = aVar5;
        this.o = mVar;
        this.p = aVar6;
        this.q = aVar7;
        this.r = z;
        this.s = z2;
        this.t = fVar;
        this.u = aVar8;
        this.v = new b0(this, 0);
        Restaurant data = restaurantEntity.getData();
        this.w = data;
        this.x = new ObservableField("");
        this.y = new ObservableField();
        this.z = new ObservableField(TextColor.TEXT_COLOR_HIGH_EMPHASIS);
        this.A = new ObservableField(IconColor.TEXT_COLOR_HIGH_EMPHASIS);
        this.B = new ObservableBoolean(false);
        int i2 = 8;
        this.C = new ObservableInt(8);
        this.D = new ObservableInt(8);
        this.E = new ObservableBoolean(false);
        this.F = new ObservableField(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO));
        this.G = new ObservableInt(8);
        String str2 = data.brandHeaderText;
        this.H = new ObservableField(str2);
        this.I = new ObservableBoolean(!(str2 == null || str2.length() == 0));
        this.J = new ObservableField("https://media-assets.swiggy.com/android/static-assets/others/lottie-migration/pull_down_arrow.lottie");
        this.K = data.p();
        this.M = true;
        this.N = new ObservableInt(in.swiggy.android.menu.d.ic_heart_unselected);
        io.reactivex.android.schedulers.e eVarA = io.reactivex.android.schedulers.b.a();
        this.P = eVarA;
        io.reactivex.s sVar = io.reactivex.schedulers.f.f86927c;
        sVar.getClass();
        this.Q = new ObservableBoolean(false);
        this.R = new ObservableFloat(1.0f);
        this.S = new ObservableBoolean(false);
        this.T = MenuHeaderViewModelV4$MenuHeaderActions.INVALID;
        this.U = MenuHeaderViewModelV5$MenuHeaderActions.INVALID;
        this.V = new ObservableInt();
        this.W = new ObservableInt();
        this.X = new ObservableInt(in.swiggy.android.menu.d.icon_more_background);
        this.Y = new ObservableInt(in.swiggy.android.menu.d.icon_more_background_focused);
        this.Z = new ObservableInt(in.swiggy.android.menu.d.icon_back_background);
        this.c0 = new ObservableInt(in.swiggy.android.menu.d.icon_back_background_focused);
        this.p0 = (widgetVariant == WidgetVariant.VARIANT_V3_BRAND_PAGES || !((str = data.backgroundImage) == null || str.length() == 0)) && (Intrinsics.e(data.hideGroupOrder, Boolean.TRUE) || !mVar.b());
        MenuType menuType = data.menuType;
        this.A0 = menuType == MenuType.HOMESTYLE_FOOD;
        this.C0 = menuType == MenuType.CAFE;
        this.c1 = LazyKt.lazy(new b0(this, 4));
        this.e1 = LazyKt.lazy(new b0(this, 6));
        this.g1 = new b0(this, 7);
        this.p1 = new b0(this, i2);
        this.x1 = new ObservableBoolean(false);
        this.y1 = new ObservableBoolean(false);
        this.A1 = new ObservableBoolean(true);
        this.C1 = new ObservableBoolean(true);
        this.T1 = new ObservableBoolean(true);
        this.U1 = new ObservableBoolean(true);
        aVar4.b(iVar.f77246f.subscribeOn(sVar).observeOn(eVarA).subscribe(new i(i2, new c0(this, 2)), new i(5, new r1(18))));
        this.V1 = new b0(this, 9);
        this.W1 = new b0(this, 10);
    }

    public ObservableBoolean R3() {
        return this.x1;
    }

    public ObservableBoolean S3() {
        return this.A1;
    }

    public ObservableBoolean T3() {
        return this.U1;
    }

    public ObservableBoolean U3() {
        return this.T1;
    }

    public ObservableBoolean V3() {
        return this.B;
    }

    public ObservableBoolean W3() {
        return this.y1;
    }

    public ObservableBoolean X3() {
        return this.C1;
    }

    public String Y3() {
        return defpackage.w.D("https://www.swiggy.com/menu/", this.w.mId, "?source=sharing");
    }

    public void Z3() {
        OrderabilityCommunication orderabilityCommunication;
        CustomIcon bgInfo;
        OrderabilityCommunication orderabilityCommunication2;
        CustomIcon bgInfo2;
        String text;
        TextMessage subTitle;
        String text2;
        TextMessage title;
        Restaurant restaurant = this.w;
        if (restaurant == null || (orderabilityCommunication = restaurant.orderabilityCommunication) == null || (bgInfo = orderabilityCommunication.getBgInfo()) == null || bgInfo.getStartColor() == null || (orderabilityCommunication2 = restaurant.orderabilityCommunication) == null || (bgInfo2 = orderabilityCommunication2.getBgInfo()) == null || bgInfo2.getEndColor() == null) {
            return;
        }
        OrderabilityCommunication orderabilityCommunication3 = restaurant.orderabilityCommunication;
        String str = "";
        if (orderabilityCommunication3 == null || (title = orderabilityCommunication3.getTitle()) == null || (text = title.getText()) == null) {
            text = "";
        }
        OrderabilityCommunication orderabilityCommunication4 = restaurant.orderabilityCommunication;
        if (orderabilityCommunication4 != null && (subTitle = orderabilityCommunication4.getSubTitle()) != null && (text2 = subTitle.getText()) != null) {
            str = text2;
        }
        V3().f(com.google.android.play.core.appupdate.b.z0(text) || com.google.android.play.core.appupdate.b.z0(str));
    }

    public final boolean a4() {
        return this.N.b == in.swiggy.android.menu.d.ic_heart_selected;
    }

    public final void b4(in.swiggy.android.apputils.models.d dVar) {
        if (!Intrinsics.e(dVar.f30364a, this.w.mId) || dVar.b == a4()) {
            return;
        }
        boolean zA4 = a4();
        ObservableInt observableInt = this.N;
        if (zA4) {
            if (this.p0) {
                observableInt.f(in.swiggy.android.menu.d.ic_ntr_rtr_favourite);
                return;
            } else {
                observableInt.f(in.swiggy.android.menu.d.ic_heart_unselected);
                return;
            }
        }
        observableInt.f(in.swiggy.android.menu.d.ic_heart_selected);
        ObservableFloat observableFloat = this.R;
        observableFloat.f(1.5f);
        this.S.f(true);
        observableFloat.b();
    }

    /* JADX WARN: Code duplicated, block: B:145:0x0291  */
    /* JADX WARN: Code duplicated, block: B:42:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:43:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:45:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:49:0x0118  */
    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        String str;
        List colors;
        LinearGradientWithOrientation linearGradientWithOrientationA;
        List colors2;
        boolean z;
        LinearGradientWithOrientation linearGradientWithOrientationA2;
        List colors3;
        LinearGradientWithOrientation linearGradientWithOrientationA3;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        Pair pair = new Pair("widgetId", this.f55849d.getWidgetId());
        Restaurant restaurant = this.w;
        HashMap mapE = kotlin.collections.p0.e(pair, new Pair(DineoutDigitalMenuDeeplinkProcessor.EXTRA_RESTAURANT_ID, restaurant.mId));
        String str8 = restaurant.mLogo;
        in.swiggy.android.mvvm.services.k kVar = this.f55852g;
        if (str8 != null && !StringsKt.T(str8)) {
            this.x.f(in.swiggy.android.commons.utils.contextservice.c.f(this.f55853h, kVar.n(in.swiggy.android.commonsui.ui.g.dimen_48dp), kVar.n(in.swiggy.android.commonsui.ui.g.dimen_48dp), str8, null, mapE, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE));
            this.G.f(0);
        }
        boolean z2 = this.A0;
        WidgetVariant widgetVariant = this.f55850e;
        boolean z3 = this.s;
        in.swiggy.android.menu.impl.a aVar = this.f55854i;
        ObservableField observableField = this.y;
        ObservableField observableField2 = this.A;
        ObservableField observableField3 = this.z;
        if (z2 && !z3) {
            observableField3.f(TextColor.TEXT_COLOR_HIGH_EMPHASIS);
            observableField2.f(IconColor.TEXT_COLOR_HIGH_EMPHASIS);
            observableField.f(Integer.valueOf(kVar.a(in.swiggy.android.dls.g.slateAlpha92)));
            aVar.i();
        } else if (widgetVariant != WidgetVariant.VARIANT_V3_BRAND_PAGES && ((str = restaurant.backgroundImage) == null || str.length() == 0)) {
            RestaurantBackgroundOverlay restaurantBackgroundOverlay = restaurant.restaurantBackgroundOverlay;
            if (restaurantBackgroundOverlay == null || (linearGradientWithOrientationA = restaurantBackgroundOverlay.getLinearGradient()) == null || (colors = linearGradientWithOrientationA.getColors()) == null) {
                colors = EmptyList.f87280a;
            }
            colors.getClass();
            List list = colors;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator it = list.iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (((String) it.next()).length() != 0) {
                            if (colors.size() >= 2) {
                                if (Intrinsics.e(restaurant.hideGroupOrder, Boolean.TRUE)) {
                                    observableField3.f(TextColor.COLOR_BACKGROUND_PRIMARY);
                                    observableField2.f(IconColor.COLOR_BACKGROUND_PRIMARY);
                                    observableField.f(Integer.valueOf(kVar.a(in.swiggy.android.commonsui.ui.f.white)));
                                    aVar.j();
                                } else {
                                    observableField3.f(TextColor.COLOR_BACKGROUND_PRIMARY);
                                    observableField2.f(IconColor.COLOR_BACKGROUND_PRIMARY);
                                    observableField.f(Integer.valueOf(kVar.a(in.swiggy.android.commonsui.ui.f.white)));
                                    aVar.j();
                                }
                            }
                        }
                    }
                    if (z3) {
                        observableField3.f(TextColor.TEXT_COLOR_HIGH_EMPHASIS);
                        observableField2.f(IconColor.TEXT_COLOR_HIGH_EMPHASIS);
                        observableField.f(Integer.valueOf(kVar.a(in.swiggy.android.dls.g.slateAlpha75)));
                    } else if (Intrinsics.e(restaurant.hideGroupOrder, Boolean.TRUE)) {
                        observableField3.f(TextColor.COLOR_BACKGROUND_PRIMARY);
                        observableField2.f(IconColor.COLOR_BACKGROUND_PRIMARY);
                        observableField.f(Integer.valueOf(kVar.a(in.swiggy.android.commonsui.ui.f.white)));
                        aVar.j();
                    } else {
                        observableField3.f(TextColor.COLOR_BACKGROUND_PRIMARY);
                        observableField2.f(IconColor.COLOR_BACKGROUND_PRIMARY);
                        observableField.f(Integer.valueOf(kVar.a(in.swiggy.android.commonsui.ui.f.white)));
                        aVar.j();
                    }
                }
            } else if (z3) {
                observableField3.f(TextColor.TEXT_COLOR_HIGH_EMPHASIS);
                observableField2.f(IconColor.TEXT_COLOR_HIGH_EMPHASIS);
                observableField.f(Integer.valueOf(kVar.a(in.swiggy.android.dls.g.slateAlpha75)));
            } else if (Intrinsics.e(restaurant.hideGroupOrder, Boolean.TRUE)) {
                observableField3.f(TextColor.COLOR_BACKGROUND_PRIMARY);
                observableField2.f(IconColor.COLOR_BACKGROUND_PRIMARY);
                observableField.f(Integer.valueOf(kVar.a(in.swiggy.android.commonsui.ui.f.white)));
                aVar.j();
            } else {
                observableField3.f(TextColor.COLOR_BACKGROUND_PRIMARY);
                observableField2.f(IconColor.COLOR_BACKGROUND_PRIMARY);
                observableField.f(Integer.valueOf(kVar.a(in.swiggy.android.commonsui.ui.f.white)));
                aVar.j();
            }
        } else if (Intrinsics.e(restaurant.hideGroupOrder, Boolean.TRUE) || !this.o.b()) {
            observableField3.f(TextColor.COLOR_BACKGROUND_PRIMARY);
            observableField2.f(IconColor.COLOR_BACKGROUND_PRIMARY);
            observableField.f(Integer.valueOf(kVar.a(in.swiggy.android.commonsui.ui.f.white)));
            aVar.j();
        } else {
            observableField3.f(TextColor.TEXT_COLOR_HIGH_EMPHASIS);
            observableField2.f(IconColor.TEXT_COLOR_HIGH_EMPHASIS);
            observableField.f(Integer.valueOf(kVar.a(in.swiggy.android.dls.g.slateAlpha92)));
            aVar.i();
        }
        this.F.f(Float.valueOf(1.0f));
        boolean z4 = this.C0;
        boolean z5 = this.p0;
        ObservableInt observableInt = this.W;
        ObservableInt observableInt2 = this.V;
        if (z4) {
            observableInt2.f(in.swiggy.android.menu.d.group_order_create_bt_bg_cafe);
            observableInt.f(in.swiggy.android.menu.d.group_order_create_bt_bg_cafe_focused);
        } else {
            RestaurantBackgroundOverlay restaurantBackgroundOverlay2 = restaurant.restaurantBackgroundOverlay;
            if (restaurantBackgroundOverlay2 == null || (linearGradientWithOrientationA2 = restaurantBackgroundOverlay2.getLinearGradient()) == null || (colors2 = linearGradientWithOrientationA2.getColors()) == null) {
                colors2 = EmptyList.f87280a;
            }
            colors2.getClass();
            List list2 = colors2;
            if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                Iterator it2 = list2.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        if (((String) it2.next()).length() != 0) {
                            if (colors2.size() >= 2) {
                                z = true;
                                break;
                            }
                        }
                    }
                    z = false;
                    break;
                }
            }
            z = false;
            break;
            if (z3 || z5 || z) {
                observableInt2.f(in.swiggy.android.menu.d.group_order_create_bt_bg_inversed);
                observableInt.f(in.swiggy.android.menu.d.group_order_create_bt_bg_inversed_focused);
            } else {
                observableInt2.f(in.swiggy.android.menu.d.group_order_create_bt_bg);
                observableInt.f(in.swiggy.android.menu.d.group_order_create_bt_bg_focused);
            }
        }
        if (widgetVariant == WidgetVariant.VARIANT_V3_BRAND_PAGES) {
            Boolean boolValueOf = Boolean.valueOf(restaurant.q());
            Boolean bool = Boolean.TRUE;
            boolean zE = Intrinsics.e(boolValueOf, bool);
            ObservableInt observableInt3 = this.C;
            if (zE && (((str6 = restaurant.brandHeaderText) == null || StringsKt.T(str6)) && ((str7 = restaurant.mLogo) == null || StringsKt.T(str7)))) {
                observableInt3.f(0);
                this.D.f(0);
            } else if (Intrinsics.e(Boolean.valueOf(restaurant.q()), bool) && (str4 = restaurant.brandHeaderText) != null && !StringsKt.T(str4) && ((str5 = restaurant.mLogo) == null || StringsKt.T(str5))) {
                observableInt3.f(0);
            } else if (Intrinsics.e(Boolean.valueOf(restaurant.q()), bool) && (((str2 = restaurant.brandHeaderText) == null || StringsKt.T(str2)) && (str3 = restaurant.mLogo) != null && !StringsKt.T(str3))) {
                this.E.f(true);
            }
        }
        boolean z6 = restaurant.isFavourite;
        ObservableInt observableInt4 = this.N;
        if (z6) {
            observableInt4.f(in.swiggy.android.menu.d.ic_heart_selected);
        } else if (z3 || z5) {
            observableInt4.f(in.swiggy.android.menu.d.ic_ntr_rtr_favourite);
        } else {
            RestaurantBackgroundOverlay restaurantBackgroundOverlay3 = restaurant.restaurantBackgroundOverlay;
            if (restaurantBackgroundOverlay3 == null || (linearGradientWithOrientationA3 = restaurantBackgroundOverlay3.getLinearGradient()) == null || (colors3 = linearGradientWithOrientationA3.getColors()) == null) {
                colors3 = EmptyList.f87280a;
            }
            colors3.getClass();
            List list3 = colors3;
            if (!(list3 instanceof Collection) || !list3.isEmpty()) {
                Iterator it3 = list3.iterator();
                while (true) {
                    if (it3.hasNext()) {
                        if (((String) it3.next()).length() != 0) {
                            if (colors3.size() >= 2) {
                                observableInt4.f(in.swiggy.android.menu.d.ic_ntr_rtr_favourite);
                            }
                        }
                    }
                }
            }
            observableInt4.f(in.swiggy.android.menu.d.ic_heart_unselected);
        }
        Z3();
        if (((Boolean) this.c1.getF87262a()).booleanValue()) {
            String str9 = restaurant.mId;
            str9.getClass();
            in.swiggy.grouporder.analytics.a aVar2 = this.q;
            aVar2.getClass();
            in.swiggy.android.analytics.interfaces.a aVar3 = aVar2.f84381a;
            aVar3.a(aVar3.q("menu", "impression-grp-order", "grp-order-button", "-", in.swiggy.grouporder.analytics.a.b(aVar2, str9)));
        }
    }
}
