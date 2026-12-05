package in.swiggy.android.menu.header;

import android.text.Html;
import android.text.SpannableString;
import android.text.Spanned;
import androidx.appcompat.widget.a1;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.ViewModelKt;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import in.juspay.hyper.constants.LogSubCategory;
import in.swiggy.android.dls.icon.IconColor;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyle;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.menucommons.datamodel.h1;
import in.swiggy.android.nudgeFramework.Nudge;
import in.swiggy.android.nudgeFramework.NudgeTargetScreen;
import in.swiggy.android.nudgeFramework.NudgeType;
import in.swiggy.android.repositories.cart.services.ICartOperationsService;
import in.swiggy.android.repositories.cart.services.ICartService;
import in.swiggy.android.repositories.cart.services.IMroCartService;
import in.swiggy.android.tejas.commons.feature.menu.header.model.FasterOutletBanner;
import in.swiggy.android.tejas.commons.feature.menu.orderability.model.OrderabilityCommunication;
import in.swiggy.android.tejas.commons.feature.menu.orderability.model.TextMessage;
import in.swiggy.android.tejas.commons.feature.menu.swiggyone.SwiggyOneInfo;
import in.swiggy.android.tejas.commons.oldapi.models.menu.FastestOutletViewType;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.CartOrderabilityNudgeBanner;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.ExpectationNotifier;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.IconData;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.IconType;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.RestaurantSla;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.TrainOrderDetailsData;
import in.swiggy.android.tejas.feature.menu.header.model.FasterOutletNudgeBundle;
import java.text.SimpleDateFormat;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.u1;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public final class t extends in.swiggy.android.mvvm.aarch.a {
    public final boolean A;
    public final boolean A0;
    public final ObservableField A1;
    public final FasterOutletBanner B;
    public final ObservableBoolean C;
    public final ObservableField C0;
    public final ObservableField C1;
    public final ObservableBoolean D;
    public final ObservableInt E;
    public final ObservableInt F;
    public final ObservableBoolean G;
    public final ObservableInt H;
    public final ObservableBoolean I;
    public final ObservableBoolean J;
    public final boolean K;
    public boolean L;
    public boolean M;
    public final ObservableBoolean N;
    public final ObservableBoolean O;
    public final String P;
    public final ObservableField Q;
    public final ObservableField R;
    public final ObservableField S;
    public final ObservableField T;
    public final ObservableBoolean T1;
    public final ObservableBoolean U;
    public in.swiggy.android.mvvm.services.k U1;
    public final ObservableBoolean V;
    public IMroCartService V1;
    public final ObservableBoolean W;
    public ICartOperationsService W1;
    public u1 X;
    public ICartService X1;
    public final ObservableField Y;
    public in.swiggy.android.repositories.interfaces.b Y1;
    public in.swiggy.koordinates.core.e Z;
    public in.swiggy.android.analytics.interfaces.a Z1;
    public in.swiggy.android.commons.utils.contextservice.c a2;
    public in.swiggy.koordinates.compass.core.b b2;
    public Nudge c0;
    public final boolean c1;
    public in.swiggy.android.repositories.interfaces.a c2;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Restaurant f55997d;
    public in.swiggy.android.discovery.pageskeleton.datamanager.b d2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Map f55998e;
    public final Spanned e1;
    public in.swiggy.android.menu.impl.a e2;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f55999f;
    public in.swiggy.android.swiggylocation.reverseGeocode.a f2;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.grouporder.a f56000g;
    public final ObservableBoolean g1;
    public h1 g2;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f56001h;
    public in.swiggy.android.nudgeFramework.d h2;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f56002i;
    public in.swiggy.android.swiggylocation.base.a i2;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ObservableField f56003j;
    public IconColor j2;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ObservableField f56004k;
    public TextColor k2;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ObservableField f56005l;
    public TextStyleV2 l2;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ObservableField f56006m;
    public final r m2;
    public final ObservableBoolean n;
    public final in.swiggy.android.dochatbot.databinding.b n2;
    public final boolean o;
    public final r o2;
    public final ObservableField p;
    public final String p0;
    public final Lazy p1;
    public final r p2;
    public final ObservableField q;
    public final r q2;
    public final ObservableField r;
    public final r r2;
    public final ObservableField s;
    public final r s2;
    public final ObservableField t;
    public final r t2;
    public final ObservableField u;
    public final r u2;
    public final ObservableBoolean v;
    public final androidx.swiperefreshlayout.widget.i v2;
    public final ObservableField w;
    public final ObservableField x;
    public final ObservableField x1;
    public final ObservableField y;
    public final ObservableBoolean y1;
    public final ObservableBoolean z;

    /* JADX WARN: Type inference failed for: r7v10, types: [in.swiggy.android.menu.header.r] */
    /* JADX WARN: Type inference failed for: r7v11, types: [in.swiggy.android.menu.header.r] */
    /* JADX WARN: Type inference failed for: r7v12, types: [in.swiggy.android.menu.header.r] */
    /* JADX WARN: Type inference failed for: r7v13, types: [in.swiggy.android.menu.header.r] */
    /* JADX WARN: Type inference failed for: r7v14, types: [in.swiggy.android.menu.header.r] */
    /* JADX WARN: Type inference failed for: r7v6, types: [in.swiggy.android.menu.header.r] */
    /* JADX WARN: Type inference failed for: r7v8, types: [in.swiggy.android.menu.header.r] */
    /* JADX WARN: Type inference failed for: r7v9, types: [in.swiggy.android.menu.header.r] */
    public t(Restaurant restaurant, Map map, boolean z, in.swiggy.grouporder.a aVar, boolean z2, boolean z3) {
        Spanned spannableString;
        String message;
        Long value;
        TextMessage subTitle;
        String text;
        TextMessage title;
        String text2;
        restaurant.getClass();
        aVar.getClass();
        this.f55997d = restaurant;
        this.f55998e = map;
        this.f55999f = z;
        this.f56000g = aVar;
        this.f56001h = z2;
        this.f56002i = z3;
        this.f56003j = new ObservableField("");
        this.f56004k = new ObservableField("");
        this.f56005l = new ObservableField(TextColor.COLOR_HIGHLIGHT);
        this.f56006m = new ObservableField("");
        final int i2 = 0;
        this.n = new ObservableBoolean(false);
        this.o = restaurant.multiOutlet;
        this.p = new ObservableField();
        this.q = new ObservableField("");
        this.r = new ObservableField(Boolean.FALSE);
        this.s = new ObservableField("");
        this.t = new ObservableField("");
        this.u = new ObservableField();
        this.v = new ObservableBoolean(false);
        this.w = new ObservableField();
        this.x = new ObservableField();
        this.y = new ObservableField();
        this.z = new ObservableBoolean(false);
        this.A = restaurant.q();
        FasterOutletBanner fasterOutletBanner = restaurant.fasterOutletBanner;
        this.B = fasterOutletBanner;
        this.C = new ObservableBoolean(false);
        this.D = new ObservableBoolean(false);
        this.E = new ObservableInt();
        this.F = new ObservableInt();
        this.G = new ObservableBoolean(false);
        this.H = new ObservableInt();
        this.I = new ObservableBoolean(false);
        this.J = new ObservableBoolean(false);
        final int i3 = 1;
        this.K = (fasterOutletBanner != null ? fasterOutletBanner.getFastestOutletViewType() : null) == FastestOutletViewType.FASTEST_OUTLET_VIEW_TYPE_HALF_CARD;
        this.N = new ObservableBoolean(false);
        this.O = new ObservableBoolean(false);
        this.P = (fasterOutletBanner == null || (title = fasterOutletBanner.getTitle()) == null || (text2 = title.getText()) == null) ? "" : text2;
        this.Q = new ObservableField((fasterOutletBanner == null || (subTitle = fasterOutletBanner.getSubTitle()) == null || (text = subTitle.getText()) == null) ? "" : text);
        this.R = new ObservableField();
        this.S = new ObservableField();
        this.T = new ObservableField();
        this.U = new ObservableBoolean(false);
        this.V = new ObservableBoolean(false);
        this.W = new ObservableBoolean(false);
        this.Y = new ObservableField("");
        String str = restaurant.restaurantDescription;
        this.p0 = str;
        this.A0 = !(str == null || StringsKt.T(str));
        this.C0 = new ObservableField("");
        CartOrderabilityNudgeBanner cartOrderabilityNudgeBanner = restaurant.cartOrderabilityNudge;
        this.c1 = ((cartOrderabilityNudgeBanner == null || (value = cartOrderabilityNudgeBanner.getValue()) == null) ? 0L : value.longValue()) > 0;
        CartOrderabilityNudgeBanner cartOrderabilityNudgeBanner2 = restaurant.cartOrderabilityNudge;
        String message2 = cartOrderabilityNudgeBanner2 != null ? cartOrderabilityNudgeBanner2.getMessage() : null;
        if (message2 == null || StringsKt.T(message2)) {
            spannableString = new SpannableString("");
        } else {
            CartOrderabilityNudgeBanner cartOrderabilityNudgeBanner3 = restaurant.cartOrderabilityNudge;
            spannableString = Html.fromHtml((cartOrderabilityNudgeBanner3 == null || (message = cartOrderabilityNudgeBanner3.getMessage()) == null) ? "" : message);
            spannableString.getClass();
        }
        this.e1 = spannableString;
        this.g1 = new ObservableBoolean(true);
        this.p1 = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.menu.header.r
            public final /* synthetic */ t b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                List<ExpectationNotifier> list;
                String siblingOutletId;
                String str2;
                NudgeTargetScreen nudgeTargetScreen;
                String strName;
                String str3;
                int i4 = i2;
                String str4 = "";
                t tVar = this.b;
                switch (i4) {
                    case 0:
                        return tVar.Y3().f(com.bumptech.glide.d.Q());
                    case 1:
                        Restaurant restaurant2 = tVar.f55997d;
                        if (restaurant2.multiOutlet && !tVar.f56000g.b.b) {
                            in.swiggy.android.menu.impl.a aVarW3 = tVar.W3();
                            in.swiggy.koordinates.core.e eVar = ((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) tVar.V3()).f85010f.getValue()).f84864a;
                            in.swiggy.android.dochatbot.databinding.b bVar = tVar.n2;
                            Map map2 = tVar.f55998e;
                            restaurant2.getClass();
                            eVar.getClass();
                            bVar.getClass();
                            aVarW3.f56022a.setValue(new in.swiggy.android.commons.utils.l(new in.swiggy.android.menucommons.datamodel.z(restaurant2, eVar, bVar, map2)));
                        }
                        return Unit.f87273a;
                    case 2:
                        tVar.W3().f56022a.setValue(new in.swiggy.android.commons.utils.l(in.swiggy.android.menucommons.datamodel.e0.f56053a));
                        return Unit.f87273a;
                    case 3:
                        Restaurant restaurant3 = tVar.f55997d;
                        if (tVar.R3(restaurant3) && (list = restaurant3.expectationNotifiers) != null && !list.isEmpty()) {
                            list.get(0).getClass();
                            String enrichedText = list.get(0).getEnrichedText();
                            str4 = enrichedText != null ? enrichedText : "";
                            IconData icon = list.get(0).getIcon();
                            String imageId = icon != null ? icon.getImageId() : null;
                            in.swiggy.android.analytics.interfaces.a aVarK = tVar.k();
                            in.swiggy.android.analytics.interfaces.a aVarK2 = tVar.k();
                            String str5 = restaurant3.mId;
                            RestaurantSla restaurantSla = restaurant3.sla;
                            String strValueOf = String.valueOf(restaurantSla != null ? Integer.valueOf(restaurantSla.deliveryTime) : null);
                            RestaurantSla restaurantSla2 = restaurant3.sla;
                            aVarK.d(aVarK2.q("menu", "click-pricing-comms", str5, "", t.S3(str4, strValueOf, String.valueOf(restaurantSla2 != null ? restaurantSla2.lastMileTravel : null), imageId)));
                            tVar.W3().f56022a.setValue(new in.swiggy.android.commons.utils.l(new in.swiggy.android.menucommons.datamodel.u(restaurant3)));
                        }
                        return Unit.f87273a;
                    case 4:
                        FasterOutletBanner fasterOutletBanner2 = tVar.B;
                        if (fasterOutletBanner2 != null && (siblingOutletId = fasterOutletBanner2.getSiblingOutletId()) != null && !tVar.D.b) {
                            tVar.a4(siblingOutletId, null);
                            tVar.k().d(tVar.k().q("menu", "click-nudge-change-outlet", tVar.f55997d.mId, "-", tVar.U3()));
                        }
                        return Unit.f87273a;
                    case 5:
                        in.swiggy.android.analytics.interfaces.a aVarK3 = tVar.k();
                        Nudge nudge = tVar.c0;
                        String str6 = (nudge == null || (str3 = nudge.f60502h) == null) ? "" : str3;
                        in.swiggy.android.commons.utils.gson.d dVarA = in.swiggy.android.tejas.commons.utils.a.a();
                        Nudge nudge2 = tVar.c0;
                        if (nudge2 == null || (str2 = nudge2.f60499e) == null) {
                            str2 = "";
                        }
                        if (nudge2 != null && (nudgeTargetScreen = nudge2.f60501g) != null && (strName = nudgeTargetScreen.name()) != null) {
                            str4 = strName;
                        }
                        aVarK3.d(aVarK3.f(9999, "menu", "click-cta-smart-nudge-subtle", str6, dVarA.c(new in.swiggy.android.apputils.models.g(str2, str4))));
                        Nudge nudge3 = tVar.c0;
                        if (nudge3 != null) {
                            tVar.W3().f56022a.setValue(new in.swiggy.android.commons.utils.l(new in.swiggy.android.menucommons.datamodel.i(nudge3)));
                        }
                        return Unit.f87273a;
                    case 6:
                        tVar.U.f(false);
                        kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(tVar), com.google.android.gms.internal.mlkit_genai_prompt.a.q(in.swiggy.android.commons.utils.f.c()), null, new MenuHeaderDeliveryInfoViewModel$sliceUpAnimationListener$lambda$0$$inlined$delayOnUiThread$default$1(tVar, null), 2);
                        return Unit.f87273a;
                    case 7:
                        tVar.V.f(false);
                        return Unit.f87273a;
                    default:
                        tVar.O.f(false);
                        kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(tVar), com.google.android.gms.internal.mlkit_genai_prompt.a.q(in.swiggy.android.commons.utils.f.c()), null, new MenuHeaderDeliveryInfoViewModel$horizontalAnimCubicListener$lambda$0$$inlined$delayOnUiThread$default$1(tVar, null), 2);
                        return Unit.f87273a;
                }
            }
        });
        this.x1 = new ObservableField("");
        this.y1 = new ObservableBoolean(false);
        this.A1 = new ObservableField("");
        this.C1 = new ObservableField("");
        OrderabilityCommunication orderabilityCommunication = restaurant.orderabilityCommunication;
        if (orderabilityCommunication != null) {
            orderabilityCommunication.getCommsStyling();
        }
        this.T1 = new ObservableBoolean(false);
        this.j2 = IconColor.TEXT_COLOR_HIGHEST_EMPHASIS;
        this.k2 = TextColor.TEXT_COLOR_HIGHEST_EMPHASIS;
        this.l2 = TextStyleV2.BODY2_NEUTRAL_MEDIUM;
        this.m2 = new Function0(this) { // from class: in.swiggy.android.menu.header.r
            public final /* synthetic */ t b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                List<ExpectationNotifier> list;
                String siblingOutletId;
                String str2;
                NudgeTargetScreen nudgeTargetScreen;
                String strName;
                String str3;
                int i4 = i3;
                String str4 = "";
                t tVar = this.b;
                switch (i4) {
                    case 0:
                        return tVar.Y3().f(com.bumptech.glide.d.Q());
                    case 1:
                        Restaurant restaurant2 = tVar.f55997d;
                        if (restaurant2.multiOutlet && !tVar.f56000g.b.b) {
                            in.swiggy.android.menu.impl.a aVarW3 = tVar.W3();
                            in.swiggy.koordinates.core.e eVar = ((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) tVar.V3()).f85010f.getValue()).f84864a;
                            in.swiggy.android.dochatbot.databinding.b bVar = tVar.n2;
                            Map map2 = tVar.f55998e;
                            restaurant2.getClass();
                            eVar.getClass();
                            bVar.getClass();
                            aVarW3.f56022a.setValue(new in.swiggy.android.commons.utils.l(new in.swiggy.android.menucommons.datamodel.z(restaurant2, eVar, bVar, map2)));
                        }
                        return Unit.f87273a;
                    case 2:
                        tVar.W3().f56022a.setValue(new in.swiggy.android.commons.utils.l(in.swiggy.android.menucommons.datamodel.e0.f56053a));
                        return Unit.f87273a;
                    case 3:
                        Restaurant restaurant3 = tVar.f55997d;
                        if (tVar.R3(restaurant3) && (list = restaurant3.expectationNotifiers) != null && !list.isEmpty()) {
                            list.get(0).getClass();
                            String enrichedText = list.get(0).getEnrichedText();
                            str4 = enrichedText != null ? enrichedText : "";
                            IconData icon = list.get(0).getIcon();
                            String imageId = icon != null ? icon.getImageId() : null;
                            in.swiggy.android.analytics.interfaces.a aVarK = tVar.k();
                            in.swiggy.android.analytics.interfaces.a aVarK2 = tVar.k();
                            String str5 = restaurant3.mId;
                            RestaurantSla restaurantSla = restaurant3.sla;
                            String strValueOf = String.valueOf(restaurantSla != null ? Integer.valueOf(restaurantSla.deliveryTime) : null);
                            RestaurantSla restaurantSla2 = restaurant3.sla;
                            aVarK.d(aVarK2.q("menu", "click-pricing-comms", str5, "", t.S3(str4, strValueOf, String.valueOf(restaurantSla2 != null ? restaurantSla2.lastMileTravel : null), imageId)));
                            tVar.W3().f56022a.setValue(new in.swiggy.android.commons.utils.l(new in.swiggy.android.menucommons.datamodel.u(restaurant3)));
                        }
                        return Unit.f87273a;
                    case 4:
                        FasterOutletBanner fasterOutletBanner2 = tVar.B;
                        if (fasterOutletBanner2 != null && (siblingOutletId = fasterOutletBanner2.getSiblingOutletId()) != null && !tVar.D.b) {
                            tVar.a4(siblingOutletId, null);
                            tVar.k().d(tVar.k().q("menu", "click-nudge-change-outlet", tVar.f55997d.mId, "-", tVar.U3()));
                        }
                        return Unit.f87273a;
                    case 5:
                        in.swiggy.android.analytics.interfaces.a aVarK3 = tVar.k();
                        Nudge nudge = tVar.c0;
                        String str6 = (nudge == null || (str3 = nudge.f60502h) == null) ? "" : str3;
                        in.swiggy.android.commons.utils.gson.d dVarA = in.swiggy.android.tejas.commons.utils.a.a();
                        Nudge nudge2 = tVar.c0;
                        if (nudge2 == null || (str2 = nudge2.f60499e) == null) {
                            str2 = "";
                        }
                        if (nudge2 != null && (nudgeTargetScreen = nudge2.f60501g) != null && (strName = nudgeTargetScreen.name()) != null) {
                            str4 = strName;
                        }
                        aVarK3.d(aVarK3.f(9999, "menu", "click-cta-smart-nudge-subtle", str6, dVarA.c(new in.swiggy.android.apputils.models.g(str2, str4))));
                        Nudge nudge3 = tVar.c0;
                        if (nudge3 != null) {
                            tVar.W3().f56022a.setValue(new in.swiggy.android.commons.utils.l(new in.swiggy.android.menucommons.datamodel.i(nudge3)));
                        }
                        return Unit.f87273a;
                    case 6:
                        tVar.U.f(false);
                        kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(tVar), com.google.android.gms.internal.mlkit_genai_prompt.a.q(in.swiggy.android.commons.utils.f.c()), null, new MenuHeaderDeliveryInfoViewModel$sliceUpAnimationListener$lambda$0$$inlined$delayOnUiThread$default$1(tVar, null), 2);
                        return Unit.f87273a;
                    case 7:
                        tVar.V.f(false);
                        return Unit.f87273a;
                    default:
                        tVar.O.f(false);
                        kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(tVar), com.google.android.gms.internal.mlkit_genai_prompt.a.q(in.swiggy.android.commons.utils.f.c()), null, new MenuHeaderDeliveryInfoViewModel$horizontalAnimCubicListener$lambda$0$$inlined$delayOnUiThread$default$1(tVar, null), 2);
                        return Unit.f87273a;
                }
            }
        };
        final int i4 = 7;
        this.n2 = new in.swiggy.android.dochatbot.databinding.b(this, 7);
        final int i5 = 2;
        this.o2 = new Function0(this) { // from class: in.swiggy.android.menu.header.r
            public final /* synthetic */ t b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                List<ExpectationNotifier> list;
                String siblingOutletId;
                String str2;
                NudgeTargetScreen nudgeTargetScreen;
                String strName;
                String str3;
                int i6 = i5;
                String str4 = "";
                t tVar = this.b;
                switch (i6) {
                    case 0:
                        return tVar.Y3().f(com.bumptech.glide.d.Q());
                    case 1:
                        Restaurant restaurant2 = tVar.f55997d;
                        if (restaurant2.multiOutlet && !tVar.f56000g.b.b) {
                            in.swiggy.android.menu.impl.a aVarW3 = tVar.W3();
                            in.swiggy.koordinates.core.e eVar = ((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) tVar.V3()).f85010f.getValue()).f84864a;
                            in.swiggy.android.dochatbot.databinding.b bVar = tVar.n2;
                            Map map2 = tVar.f55998e;
                            restaurant2.getClass();
                            eVar.getClass();
                            bVar.getClass();
                            aVarW3.f56022a.setValue(new in.swiggy.android.commons.utils.l(new in.swiggy.android.menucommons.datamodel.z(restaurant2, eVar, bVar, map2)));
                        }
                        return Unit.f87273a;
                    case 2:
                        tVar.W3().f56022a.setValue(new in.swiggy.android.commons.utils.l(in.swiggy.android.menucommons.datamodel.e0.f56053a));
                        return Unit.f87273a;
                    case 3:
                        Restaurant restaurant3 = tVar.f55997d;
                        if (tVar.R3(restaurant3) && (list = restaurant3.expectationNotifiers) != null && !list.isEmpty()) {
                            list.get(0).getClass();
                            String enrichedText = list.get(0).getEnrichedText();
                            str4 = enrichedText != null ? enrichedText : "";
                            IconData icon = list.get(0).getIcon();
                            String imageId = icon != null ? icon.getImageId() : null;
                            in.swiggy.android.analytics.interfaces.a aVarK = tVar.k();
                            in.swiggy.android.analytics.interfaces.a aVarK2 = tVar.k();
                            String str5 = restaurant3.mId;
                            RestaurantSla restaurantSla = restaurant3.sla;
                            String strValueOf = String.valueOf(restaurantSla != null ? Integer.valueOf(restaurantSla.deliveryTime) : null);
                            RestaurantSla restaurantSla2 = restaurant3.sla;
                            aVarK.d(aVarK2.q("menu", "click-pricing-comms", str5, "", t.S3(str4, strValueOf, String.valueOf(restaurantSla2 != null ? restaurantSla2.lastMileTravel : null), imageId)));
                            tVar.W3().f56022a.setValue(new in.swiggy.android.commons.utils.l(new in.swiggy.android.menucommons.datamodel.u(restaurant3)));
                        }
                        return Unit.f87273a;
                    case 4:
                        FasterOutletBanner fasterOutletBanner2 = tVar.B;
                        if (fasterOutletBanner2 != null && (siblingOutletId = fasterOutletBanner2.getSiblingOutletId()) != null && !tVar.D.b) {
                            tVar.a4(siblingOutletId, null);
                            tVar.k().d(tVar.k().q("menu", "click-nudge-change-outlet", tVar.f55997d.mId, "-", tVar.U3()));
                        }
                        return Unit.f87273a;
                    case 5:
                        in.swiggy.android.analytics.interfaces.a aVarK3 = tVar.k();
                        Nudge nudge = tVar.c0;
                        String str6 = (nudge == null || (str3 = nudge.f60502h) == null) ? "" : str3;
                        in.swiggy.android.commons.utils.gson.d dVarA = in.swiggy.android.tejas.commons.utils.a.a();
                        Nudge nudge2 = tVar.c0;
                        if (nudge2 == null || (str2 = nudge2.f60499e) == null) {
                            str2 = "";
                        }
                        if (nudge2 != null && (nudgeTargetScreen = nudge2.f60501g) != null && (strName = nudgeTargetScreen.name()) != null) {
                            str4 = strName;
                        }
                        aVarK3.d(aVarK3.f(9999, "menu", "click-cta-smart-nudge-subtle", str6, dVarA.c(new in.swiggy.android.apputils.models.g(str2, str4))));
                        Nudge nudge3 = tVar.c0;
                        if (nudge3 != null) {
                            tVar.W3().f56022a.setValue(new in.swiggy.android.commons.utils.l(new in.swiggy.android.menucommons.datamodel.i(nudge3)));
                        }
                        return Unit.f87273a;
                    case 6:
                        tVar.U.f(false);
                        kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(tVar), com.google.android.gms.internal.mlkit_genai_prompt.a.q(in.swiggy.android.commons.utils.f.c()), null, new MenuHeaderDeliveryInfoViewModel$sliceUpAnimationListener$lambda$0$$inlined$delayOnUiThread$default$1(tVar, null), 2);
                        return Unit.f87273a;
                    case 7:
                        tVar.V.f(false);
                        return Unit.f87273a;
                    default:
                        tVar.O.f(false);
                        kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(tVar), com.google.android.gms.internal.mlkit_genai_prompt.a.q(in.swiggy.android.commons.utils.f.c()), null, new MenuHeaderDeliveryInfoViewModel$horizontalAnimCubicListener$lambda$0$$inlined$delayOnUiThread$default$1(tVar, null), 2);
                        return Unit.f87273a;
                }
            }
        };
        final int i6 = 3;
        this.p2 = new Function0(this) { // from class: in.swiggy.android.menu.header.r
            public final /* synthetic */ t b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                List<ExpectationNotifier> list;
                String siblingOutletId;
                String str2;
                NudgeTargetScreen nudgeTargetScreen;
                String strName;
                String str3;
                int i7 = i6;
                String str4 = "";
                t tVar = this.b;
                switch (i7) {
                    case 0:
                        return tVar.Y3().f(com.bumptech.glide.d.Q());
                    case 1:
                        Restaurant restaurant2 = tVar.f55997d;
                        if (restaurant2.multiOutlet && !tVar.f56000g.b.b) {
                            in.swiggy.android.menu.impl.a aVarW3 = tVar.W3();
                            in.swiggy.koordinates.core.e eVar = ((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) tVar.V3()).f85010f.getValue()).f84864a;
                            in.swiggy.android.dochatbot.databinding.b bVar = tVar.n2;
                            Map map2 = tVar.f55998e;
                            restaurant2.getClass();
                            eVar.getClass();
                            bVar.getClass();
                            aVarW3.f56022a.setValue(new in.swiggy.android.commons.utils.l(new in.swiggy.android.menucommons.datamodel.z(restaurant2, eVar, bVar, map2)));
                        }
                        return Unit.f87273a;
                    case 2:
                        tVar.W3().f56022a.setValue(new in.swiggy.android.commons.utils.l(in.swiggy.android.menucommons.datamodel.e0.f56053a));
                        return Unit.f87273a;
                    case 3:
                        Restaurant restaurant3 = tVar.f55997d;
                        if (tVar.R3(restaurant3) && (list = restaurant3.expectationNotifiers) != null && !list.isEmpty()) {
                            list.get(0).getClass();
                            String enrichedText = list.get(0).getEnrichedText();
                            str4 = enrichedText != null ? enrichedText : "";
                            IconData icon = list.get(0).getIcon();
                            String imageId = icon != null ? icon.getImageId() : null;
                            in.swiggy.android.analytics.interfaces.a aVarK = tVar.k();
                            in.swiggy.android.analytics.interfaces.a aVarK2 = tVar.k();
                            String str5 = restaurant3.mId;
                            RestaurantSla restaurantSla = restaurant3.sla;
                            String strValueOf = String.valueOf(restaurantSla != null ? Integer.valueOf(restaurantSla.deliveryTime) : null);
                            RestaurantSla restaurantSla2 = restaurant3.sla;
                            aVarK.d(aVarK2.q("menu", "click-pricing-comms", str5, "", t.S3(str4, strValueOf, String.valueOf(restaurantSla2 != null ? restaurantSla2.lastMileTravel : null), imageId)));
                            tVar.W3().f56022a.setValue(new in.swiggy.android.commons.utils.l(new in.swiggy.android.menucommons.datamodel.u(restaurant3)));
                        }
                        return Unit.f87273a;
                    case 4:
                        FasterOutletBanner fasterOutletBanner2 = tVar.B;
                        if (fasterOutletBanner2 != null && (siblingOutletId = fasterOutletBanner2.getSiblingOutletId()) != null && !tVar.D.b) {
                            tVar.a4(siblingOutletId, null);
                            tVar.k().d(tVar.k().q("menu", "click-nudge-change-outlet", tVar.f55997d.mId, "-", tVar.U3()));
                        }
                        return Unit.f87273a;
                    case 5:
                        in.swiggy.android.analytics.interfaces.a aVarK3 = tVar.k();
                        Nudge nudge = tVar.c0;
                        String str6 = (nudge == null || (str3 = nudge.f60502h) == null) ? "" : str3;
                        in.swiggy.android.commons.utils.gson.d dVarA = in.swiggy.android.tejas.commons.utils.a.a();
                        Nudge nudge2 = tVar.c0;
                        if (nudge2 == null || (str2 = nudge2.f60499e) == null) {
                            str2 = "";
                        }
                        if (nudge2 != null && (nudgeTargetScreen = nudge2.f60501g) != null && (strName = nudgeTargetScreen.name()) != null) {
                            str4 = strName;
                        }
                        aVarK3.d(aVarK3.f(9999, "menu", "click-cta-smart-nudge-subtle", str6, dVarA.c(new in.swiggy.android.apputils.models.g(str2, str4))));
                        Nudge nudge3 = tVar.c0;
                        if (nudge3 != null) {
                            tVar.W3().f56022a.setValue(new in.swiggy.android.commons.utils.l(new in.swiggy.android.menucommons.datamodel.i(nudge3)));
                        }
                        return Unit.f87273a;
                    case 6:
                        tVar.U.f(false);
                        kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(tVar), com.google.android.gms.internal.mlkit_genai_prompt.a.q(in.swiggy.android.commons.utils.f.c()), null, new MenuHeaderDeliveryInfoViewModel$sliceUpAnimationListener$lambda$0$$inlined$delayOnUiThread$default$1(tVar, null), 2);
                        return Unit.f87273a;
                    case 7:
                        tVar.V.f(false);
                        return Unit.f87273a;
                    default:
                        tVar.O.f(false);
                        kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(tVar), com.google.android.gms.internal.mlkit_genai_prompt.a.q(in.swiggy.android.commons.utils.f.c()), null, new MenuHeaderDeliveryInfoViewModel$horizontalAnimCubicListener$lambda$0$$inlined$delayOnUiThread$default$1(tVar, null), 2);
                        return Unit.f87273a;
                }
            }
        };
        final int i7 = 4;
        this.q2 = new Function0(this) { // from class: in.swiggy.android.menu.header.r
            public final /* synthetic */ t b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                List<ExpectationNotifier> list;
                String siblingOutletId;
                String str2;
                NudgeTargetScreen nudgeTargetScreen;
                String strName;
                String str3;
                int i8 = i7;
                String str4 = "";
                t tVar = this.b;
                switch (i8) {
                    case 0:
                        return tVar.Y3().f(com.bumptech.glide.d.Q());
                    case 1:
                        Restaurant restaurant2 = tVar.f55997d;
                        if (restaurant2.multiOutlet && !tVar.f56000g.b.b) {
                            in.swiggy.android.menu.impl.a aVarW3 = tVar.W3();
                            in.swiggy.koordinates.core.e eVar = ((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) tVar.V3()).f85010f.getValue()).f84864a;
                            in.swiggy.android.dochatbot.databinding.b bVar = tVar.n2;
                            Map map2 = tVar.f55998e;
                            restaurant2.getClass();
                            eVar.getClass();
                            bVar.getClass();
                            aVarW3.f56022a.setValue(new in.swiggy.android.commons.utils.l(new in.swiggy.android.menucommons.datamodel.z(restaurant2, eVar, bVar, map2)));
                        }
                        return Unit.f87273a;
                    case 2:
                        tVar.W3().f56022a.setValue(new in.swiggy.android.commons.utils.l(in.swiggy.android.menucommons.datamodel.e0.f56053a));
                        return Unit.f87273a;
                    case 3:
                        Restaurant restaurant3 = tVar.f55997d;
                        if (tVar.R3(restaurant3) && (list = restaurant3.expectationNotifiers) != null && !list.isEmpty()) {
                            list.get(0).getClass();
                            String enrichedText = list.get(0).getEnrichedText();
                            str4 = enrichedText != null ? enrichedText : "";
                            IconData icon = list.get(0).getIcon();
                            String imageId = icon != null ? icon.getImageId() : null;
                            in.swiggy.android.analytics.interfaces.a aVarK = tVar.k();
                            in.swiggy.android.analytics.interfaces.a aVarK2 = tVar.k();
                            String str5 = restaurant3.mId;
                            RestaurantSla restaurantSla = restaurant3.sla;
                            String strValueOf = String.valueOf(restaurantSla != null ? Integer.valueOf(restaurantSla.deliveryTime) : null);
                            RestaurantSla restaurantSla2 = restaurant3.sla;
                            aVarK.d(aVarK2.q("menu", "click-pricing-comms", str5, "", t.S3(str4, strValueOf, String.valueOf(restaurantSla2 != null ? restaurantSla2.lastMileTravel : null), imageId)));
                            tVar.W3().f56022a.setValue(new in.swiggy.android.commons.utils.l(new in.swiggy.android.menucommons.datamodel.u(restaurant3)));
                        }
                        return Unit.f87273a;
                    case 4:
                        FasterOutletBanner fasterOutletBanner2 = tVar.B;
                        if (fasterOutletBanner2 != null && (siblingOutletId = fasterOutletBanner2.getSiblingOutletId()) != null && !tVar.D.b) {
                            tVar.a4(siblingOutletId, null);
                            tVar.k().d(tVar.k().q("menu", "click-nudge-change-outlet", tVar.f55997d.mId, "-", tVar.U3()));
                        }
                        return Unit.f87273a;
                    case 5:
                        in.swiggy.android.analytics.interfaces.a aVarK3 = tVar.k();
                        Nudge nudge = tVar.c0;
                        String str6 = (nudge == null || (str3 = nudge.f60502h) == null) ? "" : str3;
                        in.swiggy.android.commons.utils.gson.d dVarA = in.swiggy.android.tejas.commons.utils.a.a();
                        Nudge nudge2 = tVar.c0;
                        if (nudge2 == null || (str2 = nudge2.f60499e) == null) {
                            str2 = "";
                        }
                        if (nudge2 != null && (nudgeTargetScreen = nudge2.f60501g) != null && (strName = nudgeTargetScreen.name()) != null) {
                            str4 = strName;
                        }
                        aVarK3.d(aVarK3.f(9999, "menu", "click-cta-smart-nudge-subtle", str6, dVarA.c(new in.swiggy.android.apputils.models.g(str2, str4))));
                        Nudge nudge3 = tVar.c0;
                        if (nudge3 != null) {
                            tVar.W3().f56022a.setValue(new in.swiggy.android.commons.utils.l(new in.swiggy.android.menucommons.datamodel.i(nudge3)));
                        }
                        return Unit.f87273a;
                    case 6:
                        tVar.U.f(false);
                        kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(tVar), com.google.android.gms.internal.mlkit_genai_prompt.a.q(in.swiggy.android.commons.utils.f.c()), null, new MenuHeaderDeliveryInfoViewModel$sliceUpAnimationListener$lambda$0$$inlined$delayOnUiThread$default$1(tVar, null), 2);
                        return Unit.f87273a;
                    case 7:
                        tVar.V.f(false);
                        return Unit.f87273a;
                    default:
                        tVar.O.f(false);
                        kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(tVar), com.google.android.gms.internal.mlkit_genai_prompt.a.q(in.swiggy.android.commons.utils.f.c()), null, new MenuHeaderDeliveryInfoViewModel$horizontalAnimCubicListener$lambda$0$$inlined$delayOnUiThread$default$1(tVar, null), 2);
                        return Unit.f87273a;
                }
            }
        };
        final int i8 = 5;
        this.r2 = new Function0(this) { // from class: in.swiggy.android.menu.header.r
            public final /* synthetic */ t b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                List<ExpectationNotifier> list;
                String siblingOutletId;
                String str2;
                NudgeTargetScreen nudgeTargetScreen;
                String strName;
                String str3;
                int i9 = i8;
                String str4 = "";
                t tVar = this.b;
                switch (i9) {
                    case 0:
                        return tVar.Y3().f(com.bumptech.glide.d.Q());
                    case 1:
                        Restaurant restaurant2 = tVar.f55997d;
                        if (restaurant2.multiOutlet && !tVar.f56000g.b.b) {
                            in.swiggy.android.menu.impl.a aVarW3 = tVar.W3();
                            in.swiggy.koordinates.core.e eVar = ((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) tVar.V3()).f85010f.getValue()).f84864a;
                            in.swiggy.android.dochatbot.databinding.b bVar = tVar.n2;
                            Map map2 = tVar.f55998e;
                            restaurant2.getClass();
                            eVar.getClass();
                            bVar.getClass();
                            aVarW3.f56022a.setValue(new in.swiggy.android.commons.utils.l(new in.swiggy.android.menucommons.datamodel.z(restaurant2, eVar, bVar, map2)));
                        }
                        return Unit.f87273a;
                    case 2:
                        tVar.W3().f56022a.setValue(new in.swiggy.android.commons.utils.l(in.swiggy.android.menucommons.datamodel.e0.f56053a));
                        return Unit.f87273a;
                    case 3:
                        Restaurant restaurant3 = tVar.f55997d;
                        if (tVar.R3(restaurant3) && (list = restaurant3.expectationNotifiers) != null && !list.isEmpty()) {
                            list.get(0).getClass();
                            String enrichedText = list.get(0).getEnrichedText();
                            str4 = enrichedText != null ? enrichedText : "";
                            IconData icon = list.get(0).getIcon();
                            String imageId = icon != null ? icon.getImageId() : null;
                            in.swiggy.android.analytics.interfaces.a aVarK = tVar.k();
                            in.swiggy.android.analytics.interfaces.a aVarK2 = tVar.k();
                            String str5 = restaurant3.mId;
                            RestaurantSla restaurantSla = restaurant3.sla;
                            String strValueOf = String.valueOf(restaurantSla != null ? Integer.valueOf(restaurantSla.deliveryTime) : null);
                            RestaurantSla restaurantSla2 = restaurant3.sla;
                            aVarK.d(aVarK2.q("menu", "click-pricing-comms", str5, "", t.S3(str4, strValueOf, String.valueOf(restaurantSla2 != null ? restaurantSla2.lastMileTravel : null), imageId)));
                            tVar.W3().f56022a.setValue(new in.swiggy.android.commons.utils.l(new in.swiggy.android.menucommons.datamodel.u(restaurant3)));
                        }
                        return Unit.f87273a;
                    case 4:
                        FasterOutletBanner fasterOutletBanner2 = tVar.B;
                        if (fasterOutletBanner2 != null && (siblingOutletId = fasterOutletBanner2.getSiblingOutletId()) != null && !tVar.D.b) {
                            tVar.a4(siblingOutletId, null);
                            tVar.k().d(tVar.k().q("menu", "click-nudge-change-outlet", tVar.f55997d.mId, "-", tVar.U3()));
                        }
                        return Unit.f87273a;
                    case 5:
                        in.swiggy.android.analytics.interfaces.a aVarK3 = tVar.k();
                        Nudge nudge = tVar.c0;
                        String str6 = (nudge == null || (str3 = nudge.f60502h) == null) ? "" : str3;
                        in.swiggy.android.commons.utils.gson.d dVarA = in.swiggy.android.tejas.commons.utils.a.a();
                        Nudge nudge2 = tVar.c0;
                        if (nudge2 == null || (str2 = nudge2.f60499e) == null) {
                            str2 = "";
                        }
                        if (nudge2 != null && (nudgeTargetScreen = nudge2.f60501g) != null && (strName = nudgeTargetScreen.name()) != null) {
                            str4 = strName;
                        }
                        aVarK3.d(aVarK3.f(9999, "menu", "click-cta-smart-nudge-subtle", str6, dVarA.c(new in.swiggy.android.apputils.models.g(str2, str4))));
                        Nudge nudge3 = tVar.c0;
                        if (nudge3 != null) {
                            tVar.W3().f56022a.setValue(new in.swiggy.android.commons.utils.l(new in.swiggy.android.menucommons.datamodel.i(nudge3)));
                        }
                        return Unit.f87273a;
                    case 6:
                        tVar.U.f(false);
                        kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(tVar), com.google.android.gms.internal.mlkit_genai_prompt.a.q(in.swiggy.android.commons.utils.f.c()), null, new MenuHeaderDeliveryInfoViewModel$sliceUpAnimationListener$lambda$0$$inlined$delayOnUiThread$default$1(tVar, null), 2);
                        return Unit.f87273a;
                    case 7:
                        tVar.V.f(false);
                        return Unit.f87273a;
                    default:
                        tVar.O.f(false);
                        kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(tVar), com.google.android.gms.internal.mlkit_genai_prompt.a.q(in.swiggy.android.commons.utils.f.c()), null, new MenuHeaderDeliveryInfoViewModel$horizontalAnimCubicListener$lambda$0$$inlined$delayOnUiThread$default$1(tVar, null), 2);
                        return Unit.f87273a;
                }
            }
        };
        final int i9 = 6;
        this.s2 = new Function0(this) { // from class: in.swiggy.android.menu.header.r
            public final /* synthetic */ t b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                List<ExpectationNotifier> list;
                String siblingOutletId;
                String str2;
                NudgeTargetScreen nudgeTargetScreen;
                String strName;
                String str3;
                int i10 = i9;
                String str4 = "";
                t tVar = this.b;
                switch (i10) {
                    case 0:
                        return tVar.Y3().f(com.bumptech.glide.d.Q());
                    case 1:
                        Restaurant restaurant2 = tVar.f55997d;
                        if (restaurant2.multiOutlet && !tVar.f56000g.b.b) {
                            in.swiggy.android.menu.impl.a aVarW3 = tVar.W3();
                            in.swiggy.koordinates.core.e eVar = ((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) tVar.V3()).f85010f.getValue()).f84864a;
                            in.swiggy.android.dochatbot.databinding.b bVar = tVar.n2;
                            Map map2 = tVar.f55998e;
                            restaurant2.getClass();
                            eVar.getClass();
                            bVar.getClass();
                            aVarW3.f56022a.setValue(new in.swiggy.android.commons.utils.l(new in.swiggy.android.menucommons.datamodel.z(restaurant2, eVar, bVar, map2)));
                        }
                        return Unit.f87273a;
                    case 2:
                        tVar.W3().f56022a.setValue(new in.swiggy.android.commons.utils.l(in.swiggy.android.menucommons.datamodel.e0.f56053a));
                        return Unit.f87273a;
                    case 3:
                        Restaurant restaurant3 = tVar.f55997d;
                        if (tVar.R3(restaurant3) && (list = restaurant3.expectationNotifiers) != null && !list.isEmpty()) {
                            list.get(0).getClass();
                            String enrichedText = list.get(0).getEnrichedText();
                            str4 = enrichedText != null ? enrichedText : "";
                            IconData icon = list.get(0).getIcon();
                            String imageId = icon != null ? icon.getImageId() : null;
                            in.swiggy.android.analytics.interfaces.a aVarK = tVar.k();
                            in.swiggy.android.analytics.interfaces.a aVarK2 = tVar.k();
                            String str5 = restaurant3.mId;
                            RestaurantSla restaurantSla = restaurant3.sla;
                            String strValueOf = String.valueOf(restaurantSla != null ? Integer.valueOf(restaurantSla.deliveryTime) : null);
                            RestaurantSla restaurantSla2 = restaurant3.sla;
                            aVarK.d(aVarK2.q("menu", "click-pricing-comms", str5, "", t.S3(str4, strValueOf, String.valueOf(restaurantSla2 != null ? restaurantSla2.lastMileTravel : null), imageId)));
                            tVar.W3().f56022a.setValue(new in.swiggy.android.commons.utils.l(new in.swiggy.android.menucommons.datamodel.u(restaurant3)));
                        }
                        return Unit.f87273a;
                    case 4:
                        FasterOutletBanner fasterOutletBanner2 = tVar.B;
                        if (fasterOutletBanner2 != null && (siblingOutletId = fasterOutletBanner2.getSiblingOutletId()) != null && !tVar.D.b) {
                            tVar.a4(siblingOutletId, null);
                            tVar.k().d(tVar.k().q("menu", "click-nudge-change-outlet", tVar.f55997d.mId, "-", tVar.U3()));
                        }
                        return Unit.f87273a;
                    case 5:
                        in.swiggy.android.analytics.interfaces.a aVarK3 = tVar.k();
                        Nudge nudge = tVar.c0;
                        String str6 = (nudge == null || (str3 = nudge.f60502h) == null) ? "" : str3;
                        in.swiggy.android.commons.utils.gson.d dVarA = in.swiggy.android.tejas.commons.utils.a.a();
                        Nudge nudge2 = tVar.c0;
                        if (nudge2 == null || (str2 = nudge2.f60499e) == null) {
                            str2 = "";
                        }
                        if (nudge2 != null && (nudgeTargetScreen = nudge2.f60501g) != null && (strName = nudgeTargetScreen.name()) != null) {
                            str4 = strName;
                        }
                        aVarK3.d(aVarK3.f(9999, "menu", "click-cta-smart-nudge-subtle", str6, dVarA.c(new in.swiggy.android.apputils.models.g(str2, str4))));
                        Nudge nudge3 = tVar.c0;
                        if (nudge3 != null) {
                            tVar.W3().f56022a.setValue(new in.swiggy.android.commons.utils.l(new in.swiggy.android.menucommons.datamodel.i(nudge3)));
                        }
                        return Unit.f87273a;
                    case 6:
                        tVar.U.f(false);
                        kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(tVar), com.google.android.gms.internal.mlkit_genai_prompt.a.q(in.swiggy.android.commons.utils.f.c()), null, new MenuHeaderDeliveryInfoViewModel$sliceUpAnimationListener$lambda$0$$inlined$delayOnUiThread$default$1(tVar, null), 2);
                        return Unit.f87273a;
                    case 7:
                        tVar.V.f(false);
                        return Unit.f87273a;
                    default:
                        tVar.O.f(false);
                        kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(tVar), com.google.android.gms.internal.mlkit_genai_prompt.a.q(in.swiggy.android.commons.utils.f.c()), null, new MenuHeaderDeliveryInfoViewModel$horizontalAnimCubicListener$lambda$0$$inlined$delayOnUiThread$default$1(tVar, null), 2);
                        return Unit.f87273a;
                }
            }
        };
        this.t2 = new Function0(this) { // from class: in.swiggy.android.menu.header.r
            public final /* synthetic */ t b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                List<ExpectationNotifier> list;
                String siblingOutletId;
                String str2;
                NudgeTargetScreen nudgeTargetScreen;
                String strName;
                String str3;
                int i10 = i4;
                String str4 = "";
                t tVar = this.b;
                switch (i10) {
                    case 0:
                        return tVar.Y3().f(com.bumptech.glide.d.Q());
                    case 1:
                        Restaurant restaurant2 = tVar.f55997d;
                        if (restaurant2.multiOutlet && !tVar.f56000g.b.b) {
                            in.swiggy.android.menu.impl.a aVarW3 = tVar.W3();
                            in.swiggy.koordinates.core.e eVar = ((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) tVar.V3()).f85010f.getValue()).f84864a;
                            in.swiggy.android.dochatbot.databinding.b bVar = tVar.n2;
                            Map map2 = tVar.f55998e;
                            restaurant2.getClass();
                            eVar.getClass();
                            bVar.getClass();
                            aVarW3.f56022a.setValue(new in.swiggy.android.commons.utils.l(new in.swiggy.android.menucommons.datamodel.z(restaurant2, eVar, bVar, map2)));
                        }
                        return Unit.f87273a;
                    case 2:
                        tVar.W3().f56022a.setValue(new in.swiggy.android.commons.utils.l(in.swiggy.android.menucommons.datamodel.e0.f56053a));
                        return Unit.f87273a;
                    case 3:
                        Restaurant restaurant3 = tVar.f55997d;
                        if (tVar.R3(restaurant3) && (list = restaurant3.expectationNotifiers) != null && !list.isEmpty()) {
                            list.get(0).getClass();
                            String enrichedText = list.get(0).getEnrichedText();
                            str4 = enrichedText != null ? enrichedText : "";
                            IconData icon = list.get(0).getIcon();
                            String imageId = icon != null ? icon.getImageId() : null;
                            in.swiggy.android.analytics.interfaces.a aVarK = tVar.k();
                            in.swiggy.android.analytics.interfaces.a aVarK2 = tVar.k();
                            String str5 = restaurant3.mId;
                            RestaurantSla restaurantSla = restaurant3.sla;
                            String strValueOf = String.valueOf(restaurantSla != null ? Integer.valueOf(restaurantSla.deliveryTime) : null);
                            RestaurantSla restaurantSla2 = restaurant3.sla;
                            aVarK.d(aVarK2.q("menu", "click-pricing-comms", str5, "", t.S3(str4, strValueOf, String.valueOf(restaurantSla2 != null ? restaurantSla2.lastMileTravel : null), imageId)));
                            tVar.W3().f56022a.setValue(new in.swiggy.android.commons.utils.l(new in.swiggy.android.menucommons.datamodel.u(restaurant3)));
                        }
                        return Unit.f87273a;
                    case 4:
                        FasterOutletBanner fasterOutletBanner2 = tVar.B;
                        if (fasterOutletBanner2 != null && (siblingOutletId = fasterOutletBanner2.getSiblingOutletId()) != null && !tVar.D.b) {
                            tVar.a4(siblingOutletId, null);
                            tVar.k().d(tVar.k().q("menu", "click-nudge-change-outlet", tVar.f55997d.mId, "-", tVar.U3()));
                        }
                        return Unit.f87273a;
                    case 5:
                        in.swiggy.android.analytics.interfaces.a aVarK3 = tVar.k();
                        Nudge nudge = tVar.c0;
                        String str6 = (nudge == null || (str3 = nudge.f60502h) == null) ? "" : str3;
                        in.swiggy.android.commons.utils.gson.d dVarA = in.swiggy.android.tejas.commons.utils.a.a();
                        Nudge nudge2 = tVar.c0;
                        if (nudge2 == null || (str2 = nudge2.f60499e) == null) {
                            str2 = "";
                        }
                        if (nudge2 != null && (nudgeTargetScreen = nudge2.f60501g) != null && (strName = nudgeTargetScreen.name()) != null) {
                            str4 = strName;
                        }
                        aVarK3.d(aVarK3.f(9999, "menu", "click-cta-smart-nudge-subtle", str6, dVarA.c(new in.swiggy.android.apputils.models.g(str2, str4))));
                        Nudge nudge3 = tVar.c0;
                        if (nudge3 != null) {
                            tVar.W3().f56022a.setValue(new in.swiggy.android.commons.utils.l(new in.swiggy.android.menucommons.datamodel.i(nudge3)));
                        }
                        return Unit.f87273a;
                    case 6:
                        tVar.U.f(false);
                        kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(tVar), com.google.android.gms.internal.mlkit_genai_prompt.a.q(in.swiggy.android.commons.utils.f.c()), null, new MenuHeaderDeliveryInfoViewModel$sliceUpAnimationListener$lambda$0$$inlined$delayOnUiThread$default$1(tVar, null), 2);
                        return Unit.f87273a;
                    case 7:
                        tVar.V.f(false);
                        return Unit.f87273a;
                    default:
                        tVar.O.f(false);
                        kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(tVar), com.google.android.gms.internal.mlkit_genai_prompt.a.q(in.swiggy.android.commons.utils.f.c()), null, new MenuHeaderDeliveryInfoViewModel$horizontalAnimCubicListener$lambda$0$$inlined$delayOnUiThread$default$1(tVar, null), 2);
                        return Unit.f87273a;
                }
            }
        };
        final int i10 = 8;
        this.u2 = new Function0(this) { // from class: in.swiggy.android.menu.header.r
            public final /* synthetic */ t b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                List<ExpectationNotifier> list;
                String siblingOutletId;
                String str2;
                NudgeTargetScreen nudgeTargetScreen;
                String strName;
                String str3;
                int i11 = i10;
                String str4 = "";
                t tVar = this.b;
                switch (i11) {
                    case 0:
                        return tVar.Y3().f(com.bumptech.glide.d.Q());
                    case 1:
                        Restaurant restaurant2 = tVar.f55997d;
                        if (restaurant2.multiOutlet && !tVar.f56000g.b.b) {
                            in.swiggy.android.menu.impl.a aVarW3 = tVar.W3();
                            in.swiggy.koordinates.core.e eVar = ((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) tVar.V3()).f85010f.getValue()).f84864a;
                            in.swiggy.android.dochatbot.databinding.b bVar = tVar.n2;
                            Map map2 = tVar.f55998e;
                            restaurant2.getClass();
                            eVar.getClass();
                            bVar.getClass();
                            aVarW3.f56022a.setValue(new in.swiggy.android.commons.utils.l(new in.swiggy.android.menucommons.datamodel.z(restaurant2, eVar, bVar, map2)));
                        }
                        return Unit.f87273a;
                    case 2:
                        tVar.W3().f56022a.setValue(new in.swiggy.android.commons.utils.l(in.swiggy.android.menucommons.datamodel.e0.f56053a));
                        return Unit.f87273a;
                    case 3:
                        Restaurant restaurant3 = tVar.f55997d;
                        if (tVar.R3(restaurant3) && (list = restaurant3.expectationNotifiers) != null && !list.isEmpty()) {
                            list.get(0).getClass();
                            String enrichedText = list.get(0).getEnrichedText();
                            str4 = enrichedText != null ? enrichedText : "";
                            IconData icon = list.get(0).getIcon();
                            String imageId = icon != null ? icon.getImageId() : null;
                            in.swiggy.android.analytics.interfaces.a aVarK = tVar.k();
                            in.swiggy.android.analytics.interfaces.a aVarK2 = tVar.k();
                            String str5 = restaurant3.mId;
                            RestaurantSla restaurantSla = restaurant3.sla;
                            String strValueOf = String.valueOf(restaurantSla != null ? Integer.valueOf(restaurantSla.deliveryTime) : null);
                            RestaurantSla restaurantSla2 = restaurant3.sla;
                            aVarK.d(aVarK2.q("menu", "click-pricing-comms", str5, "", t.S3(str4, strValueOf, String.valueOf(restaurantSla2 != null ? restaurantSla2.lastMileTravel : null), imageId)));
                            tVar.W3().f56022a.setValue(new in.swiggy.android.commons.utils.l(new in.swiggy.android.menucommons.datamodel.u(restaurant3)));
                        }
                        return Unit.f87273a;
                    case 4:
                        FasterOutletBanner fasterOutletBanner2 = tVar.B;
                        if (fasterOutletBanner2 != null && (siblingOutletId = fasterOutletBanner2.getSiblingOutletId()) != null && !tVar.D.b) {
                            tVar.a4(siblingOutletId, null);
                            tVar.k().d(tVar.k().q("menu", "click-nudge-change-outlet", tVar.f55997d.mId, "-", tVar.U3()));
                        }
                        return Unit.f87273a;
                    case 5:
                        in.swiggy.android.analytics.interfaces.a aVarK3 = tVar.k();
                        Nudge nudge = tVar.c0;
                        String str6 = (nudge == null || (str3 = nudge.f60502h) == null) ? "" : str3;
                        in.swiggy.android.commons.utils.gson.d dVarA = in.swiggy.android.tejas.commons.utils.a.a();
                        Nudge nudge2 = tVar.c0;
                        if (nudge2 == null || (str2 = nudge2.f60499e) == null) {
                            str2 = "";
                        }
                        if (nudge2 != null && (nudgeTargetScreen = nudge2.f60501g) != null && (strName = nudgeTargetScreen.name()) != null) {
                            str4 = strName;
                        }
                        aVarK3.d(aVarK3.f(9999, "menu", "click-cta-smart-nudge-subtle", str6, dVarA.c(new in.swiggy.android.apputils.models.g(str2, str4))));
                        Nudge nudge3 = tVar.c0;
                        if (nudge3 != null) {
                            tVar.W3().f56022a.setValue(new in.swiggy.android.commons.utils.l(new in.swiggy.android.menucommons.datamodel.i(nudge3)));
                        }
                        return Unit.f87273a;
                    case 6:
                        tVar.U.f(false);
                        kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(tVar), com.google.android.gms.internal.mlkit_genai_prompt.a.q(in.swiggy.android.commons.utils.f.c()), null, new MenuHeaderDeliveryInfoViewModel$sliceUpAnimationListener$lambda$0$$inlined$delayOnUiThread$default$1(tVar, null), 2);
                        return Unit.f87273a;
                    case 7:
                        tVar.V.f(false);
                        return Unit.f87273a;
                    default:
                        tVar.O.f(false);
                        kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(tVar), com.google.android.gms.internal.mlkit_genai_prompt.a.q(in.swiggy.android.commons.utils.f.c()), null, new MenuHeaderDeliveryInfoViewModel$horizontalAnimCubicListener$lambda$0$$inlined$delayOnUiThread$default$1(tVar, null), 2);
                        return Unit.f87273a;
                }
            }
        };
        this.v2 = new androidx.swiperefreshlayout.widget.i(this, 7);
    }

    public static String S3(String str, String str2, String str3, String str4) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("message", str);
        jSONObject.put("SLA", str2);
        jSONObject.put("LM_Distance", str3);
        return a1.o(jSONObject, jSONObject, "icon_id", str4);
    }

    public final boolean R3(Restaurant restaurant) {
        ExpectationNotifier expectationNotifier;
        IconData icon;
        List<ExpectationNotifier> list = restaurant.expectationNotifiers;
        if ((list != null ? list.size() : 0) != 0) {
            List<ExpectationNotifier> list2 = restaurant.expectationNotifiers;
            if (((list2 == null || (expectationNotifier = list2.get(0)) == null || (icon = expectationNotifier.getIcon()) == null) ? false : icon.getClickable()) && !this.K) {
                return true;
            }
        }
        return false;
    }

    public final in.swiggy.android.commons.utils.contextservice.c T3() {
        in.swiggy.android.commons.utils.contextservice.c cVar = this.a2;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.l("contextService");
        throw null;
    }

    public final String U3() {
        String siblingOutletId;
        String str;
        Float f2;
        String str2 = "-";
        FasterOutletBanner fasterOutletBanner = this.B;
        if (fasterOutletBanner == null || (siblingOutletId = fasterOutletBanner.getSiblingOutletId()) == null) {
            siblingOutletId = "-";
        }
        String strK = androidx.camera.core.impl.utils.executor.i.k("{}", "nudge_restaurant_id", siblingOutletId);
        Restaurant restaurant = this.f55997d;
        RestaurantSla restaurantSla = restaurant.sla;
        String strM = androidx.camera.core.impl.utils.executor.i.m(strK, "faster_outlet_sla_diff", String.valueOf((restaurantSla != null ? restaurantSla.deliveryTime : 0) - (fasterOutletBanner != null ? fasterOutletBanner.getDeliveryTime() : 0)));
        RestaurantSla restaurantSla2 = restaurant.sla;
        float lm_distance = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        float fFloatValue = (restaurantSla2 == null || (f2 = restaurantSla2.lastMileTravel) == null) ? 0.0f : f2.floatValue();
        if (fasterOutletBanner != null) {
            lm_distance = fasterOutletBanner.getLm_distance();
        }
        String strM2 = androidx.camera.core.impl.utils.executor.i.m(strM, "faster_outlet_lm_distance_diff", String.valueOf(fFloatValue - lm_distance));
        RestaurantSla restaurantSla3 = restaurant.sla;
        if (restaurantSla3 != null && (str = restaurantSla3.serviceability) != null) {
            str2 = str;
        }
        return androidx.camera.core.impl.utils.executor.i.m(androidx.camera.core.impl.utils.executor.i.m(strM2, "restaurant_serviceability", str2), "restaurant_availability", String.valueOf(restaurant.q()));
    }

    public final in.swiggy.koordinates.compass.core.b V3() {
        in.swiggy.koordinates.compass.core.b bVar = this.b2;
        if (bVar != null) {
            return bVar;
        }
        Intrinsics.l("locationContext");
        throw null;
    }

    public final in.swiggy.android.menu.impl.a W3() {
        in.swiggy.android.menu.impl.a aVar = this.e2;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("menuClickNavigationService");
        throw null;
    }

    public final String X3(boolean z) {
        String str;
        in.swiggy.android.repositories.interfaces.b bVar = this.Y1;
        if (bVar == null) {
            Intrinsics.l("xpExperimentContext");
            throw null;
        }
        int i2 = 0;
        boolean zO = com.facebook.appevents.j.O(((in.swiggy.android.repositories.saveablecontexts.h) bVar).b("ntr_description", "true"), com.facebook.appevents.j.O("true", false));
        String str2 = "{}";
        if (z) {
            String strValueOf = String.valueOf(this.o);
            strValueOf.getClass();
            try {
                JSONObject jSONObject = new JSONObject("{}");
                jSONObject.put("dropdown_shown", strValueOf);
                String string = JSONObjectInstrumentation.toString(jSONObject);
                string.getClass();
                str2 = string;
            } catch (JSONException e2) {
                in.swiggy.android.commons.utils.w.l("DishUtils", e2);
            }
        }
        Restaurant restaurant = this.f55997d;
        RestaurantSla restaurantSla = restaurant.sla;
        if (restaurantSla == null || (str = restaurantSla.serviceability) == null) {
            str = "-";
        }
        String strM = androidx.camera.core.impl.utils.executor.i.m(androidx.camera.core.impl.utils.executor.i.k(str2, "restaurant_serviceability", str), "restaurant_availability", String.valueOf(restaurant.q()));
        SimpleDateFormat simpleDateFormat = j.T;
        long jT = in.swiggy.android.accounts.utils.b.t(restaurant.availability.nextCloseTime);
        h1 h1Var = this.g2;
        if (h1Var == null) {
            Intrinsics.l("menuItemRestaurant");
            throw null;
        }
        Long l2 = h1Var.f56066d;
        String strL = androidx.camera.core.impl.utils.executor.i.l((int) (jT - (l2 != null ? l2.longValue() : 0L)), strM, "outlet_closes_in_seconds");
        h1 h1Var2 = this.g2;
        if (h1Var2 == null) {
            Intrinsics.l("menuItemRestaurant");
            throw null;
        }
        if (h1Var2.f56068f && zO) {
            i2 = 1;
        }
        return androidx.camera.core.impl.utils.executor.i.l(i2, strL, "item_info_expanded");
    }

    public final in.swiggy.android.mvvm.services.k Y3() {
        in.swiggy.android.mvvm.services.k kVar = this.U1;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.l("resourceService");
        throw null;
    }

    public final void Z3(in.swiggy.koordinates.core.c cVar) {
        final int i2 = 1;
        this.z.f(true);
        this.v.f(true);
        Restaurant restaurant = this.f55997d;
        boolean zQ = restaurant.q();
        String strK = "";
        ObservableField observableField = this.f56004k;
        if (zQ) {
            in.swiggy.android.discovery.pageskeleton.datamanager.b bVar = this.d2;
            if (bVar == null) {
                Intrinsics.l("iPageSkeletonDataManager");
                throw null;
            }
            String str = restaurant.mId;
            str.getClass();
            String strF = ((in.swiggy.android.discovery.datamanager.c) bVar).f(str);
            if (strF == null || strF.length() == 0) {
                if (this.f56002i) {
                    strK = restaurant.k();
                } else {
                    String strO = restaurant.o();
                    if (strO != null) {
                        strK = strO;
                    }
                }
                observableField.f(strK);
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("SLA", restaurant.o());
                jSONObject.put("LM_Distance", restaurant.h());
                RestaurantSla restaurantSla = restaurant.sla;
                if ((restaurantSla != null ? restaurantSla.iconType : null) == IconType.ICON_TYPE_EXPRESS) {
                    jSONObject.put(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.SLA_TYPE, "express");
                    k().a(k().q("menu", "impression-sla", restaurant.mId, "-", JSONObjectInstrumentation.toString(jSONObject)));
                }
                if (this.f56001h) {
                    k().a(k().i("menu", "impression-sla", restaurant.mId, "-", JSONObjectInstrumentation.toString(jSONObject), this.f55998e));
                }
            } else {
                observableField.f(strF);
            }
            c4(Y3().getString(in.swiggy.android.menu.h.delivery_to_text), cVar);
            final int i3 = 0;
            androidx.transition.h.L(restaurant.availabilityServiceabilityMessage, new Function1(this) { // from class: in.swiggy.android.menu.header.q
                public final /* synthetic */ t b;

                {
                    this.b = this;
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    int i4 = i3;
                    t tVar = this.b;
                    String str2 = (String) obj;
                    switch (i4) {
                        case 0:
                            str2.getClass();
                            tVar.f56006m.f(str2);
                            tVar.n.f(true);
                            tVar.f56005l.f(TextColor.COLOR_HIGHLIGHT);
                            break;
                        default:
                            str2.getClass();
                            tVar.f56006m.f(str2);
                            tVar.n.f(true);
                            tVar.f56005l.f(TextColor.COLOR_HIGHLIGHT);
                            break;
                    }
                    return Unit.f87273a;
                }
            });
        } else {
            String string = this.M ? "" : Y3().getString(in.swiggy.android.menu.h.to_text);
            RestaurantSla restaurantSla2 = restaurant.sla;
            if (restaurantSla2 != null && restaurantSla2.serviceability.equalsIgnoreCase(RestaurantSla.SERVICEABLE_WITH_BANNER)) {
                observableField.f(Y3().getString(in.swiggy.android.menu.h.rest_permanent_unserviceable_title));
                c4(string, cVar);
            }
            RestaurantSla restaurantSla3 = restaurant.sla;
            if (restaurantSla3 != null && restaurantSla3.serviceability.equalsIgnoreCase(RestaurantSla.NOT_SERVICEABLE)) {
                observableField.f(Y3().getString(in.swiggy.android.menu.h.rest_unserviceable_title));
                c4(string, cVar);
            }
            if (!restaurant.mIsOpen) {
                observableField.f(Y3().getString(in.swiggy.android.menu.h.rest_close_state_title));
                c4(string, cVar);
            }
            if (this.M) {
                observableField.f("");
            }
            androidx.transition.h.L(restaurant.availabilityServiceabilityMessage, new Function1(this) { // from class: in.swiggy.android.menu.header.q
                public final /* synthetic */ t b;

                {
                    this.b = this;
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    int i4 = i2;
                    t tVar = this.b;
                    String str2 = (String) obj;
                    switch (i4) {
                        case 0:
                            str2.getClass();
                            tVar.f56006m.f(str2);
                            tVar.n.f(true);
                            tVar.f56005l.f(TextColor.COLOR_HIGHLIGHT);
                            break;
                        default:
                            str2.getClass();
                            tVar.f56006m.f(str2);
                            tVar.n.f(true);
                            tVar.f56005l.f(TextColor.COLOR_HIGHLIGHT);
                            break;
                    }
                    return Unit.f87273a;
                }
            });
        }
        String strB = restaurant.b();
        ObservableField observableField2 = this.f56003j;
        observableField2.f(strB);
        this.y.f(Y3().getString(in.swiggy.android.menu.h.selected_outlet_is) + " " + observableField2.b);
    }

    public final void a4(String str, String str2) {
        u1 u1Var = this.X;
        if (u1Var != null) {
            u1Var.e(null);
        }
        in.swiggy.android.menu.impl.a aVarW3 = W3();
        str.getClass();
        aVarW3.f56022a.setValue(new in.swiggy.android.commons.utils.l(new in.swiggy.android.menucommons.datamodel.h(str, str2)));
    }

    public final void b4(String str, String str2) {
        this.w.f(Y3().d(in.swiggy.android.menu.h.delivery_to_address, str, str2));
        this.x.f(Y3().getString(in.swiggy.android.menu.h.order_delivery_content_description) + " " + str2);
    }

    public final void c4(String str, in.swiggy.koordinates.core.c cVar) {
        in.swiggy.koordinates.compass.core.b bVarV3 = V3();
        in.swiggy.android.repositories.interfaces.a aVar = this.c2;
        if (aVar == null) {
            Intrinsics.l(LogSubCategory.Action.USER);
            throw null;
        }
        List listP = ((in.swiggy.android.repositories.saveablecontexts.f) aVar).p();
        listP.getClass();
        in.swiggy.android.swiggylocation.base.a aVar2 = this.i2;
        if (aVar2 == null) {
            Intrinsics.l("addressPresentation");
            throw null;
        }
        in.swiggy.android.swiggylocation.helpers.a aVarM = in.swiggy.android.utils.toolargetool.d.m(bVarV3, listP, aVar2);
        String str2 = aVarM != null ? aVarM.f64732a : null;
        if (str2 != null && str2.length() != 0) {
            b4(str, str2);
            return;
        }
        if (cVar == null) {
            b4(str, Y3().getString(in.swiggy.android.apputils.w.listing_toolbar_default_title));
            kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new MenuHeaderDeliveryInfoViewModel$getGpsLocationDetails$1(this, ((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) V3()).f85010f.getValue()).f84864a, new MenuHeaderDeliveryInfoViewModel$setLocationAnnotation$1(1, this, t.class, "onGeocodeRequestSucceeded", "onGeocodeRequestSucceeded(Lin/swiggy/koordinates/core/GeocodedAddress;)V", 0), null), 3);
            return;
        }
        String str3 = cVar.f85048c;
        if (StringsKt.T(str3)) {
            b4(str, Y3().getString(in.swiggy.android.commonsui.ui.n.other));
        } else {
            b4(str, str3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:125:0x020a  */
    /* JADX WARN: Code duplicated, block: B:24:0x006e  */
    /* JADX WARN: Code duplicated, block: B:25:0x0070  */
    /* JADX WARN: Code duplicated, block: B:28:0x007b  */
    /* JADX WARN: Code duplicated, block: B:30:0x007e  */
    /* JADX WARN: Code duplicated, block: B:32:0x0084 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:33:0x0086  */
    /* JADX WARN: Code duplicated, block: B:36:0x0091  */
    /* JADX WARN: Code duplicated, block: B:38:0x0094  */
    /* JADX WARN: Code duplicated, block: B:42:0x009d  */
    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        String text;
        String text2;
        TextMessage subTitle;
        boolean z;
        TextMessage title;
        String str;
        boolean z2;
        Integer badgeType;
        String icon;
        Object next;
        String str2;
        TextMessage title2;
        String imageId;
        String imageId2;
        TextMessage message;
        String text3;
        this.Z = ((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) V3()).f85010f.getValue()).f84864a;
        in.swiggy.android.repositories.interfaces.b bVar = this.Y1;
        if (bVar == null) {
            Intrinsics.l("xpExperimentContext");
            throw null;
        }
        this.L = !((in.swiggy.android.repositories.saveablecontexts.h) bVar).b("menu_header_ntr_rtr", "v3").equals("v3");
        in.swiggy.android.repositories.interfaces.b bVar2 = this.Y1;
        if (bVar2 == null) {
            Intrinsics.l("xpExperimentContext");
            throw null;
        }
        this.M = ((in.swiggy.android.repositories.saveablecontexts.h) bVar2).b("menu_header_ntr_rtr", "v3").equals("v1");
        Restaurant restaurant = this.f55997d;
        FasterOutletBanner fasterOutletBanner = restaurant.fasterOutletBanner;
        FastestOutletViewType fastestOutletViewType = fasterOutletBanner != null ? fasterOutletBanner.getFastestOutletViewType() : null;
        FastestOutletViewType fastestOutletViewType2 = FastestOutletViewType.FASTEST_OUTLET_VIEW_TYPE_NUDGE;
        FasterOutletBanner fasterOutletBanner2 = this.B;
        if (fastestOutletViewType == fastestOutletViewType2) {
            if (fasterOutletBanner2 != null || (title = fasterOutletBanner2.getTitle()) == null) {
                text = null;
            } else {
                text = title.getText();
            }
            if (text != null || text.length() == 0) {
                if (fasterOutletBanner2 != null || (subTitle = fasterOutletBanner2.getSubTitle()) == null) {
                    text2 = null;
                } else {
                    text2 = subTitle.getText();
                }
                if (text2 != null || text2.length() == 0) {
                    z = false;
                }
            }
            z = true;
        } else {
            FasterOutletBanner fasterOutletBanner3 = restaurant.fasterOutletBanner;
            if ((fasterOutletBanner3 != null ? fasterOutletBanner3.getFastestOutletViewType() : null) == FastestOutletViewType.FASTEST_OUTLET_VIEW_TYPE_HAPTIC_NUDGE) {
                if (fasterOutletBanner2 != null) {
                    text = null;
                } else {
                    text = null;
                }
                if (text != null) {
                    if (fasterOutletBanner2 != null) {
                        text2 = null;
                    } else {
                        text2 = null;
                    }
                    if (text2 != null) {
                    }
                    z = false;
                } else {
                    if (fasterOutletBanner2 != null) {
                        text2 = null;
                    } else {
                        text2 = null;
                    }
                    if (text2 != null) {
                    }
                    z = false;
                }
            } else {
                FasterOutletBanner fasterOutletBanner4 = restaurant.fasterOutletBanner;
                if ((fasterOutletBanner4 != null ? fasterOutletBanner4.getFastestOutletViewType() : null) == FastestOutletViewType.FASTEST_OUTLET_VIEW_TYPE_AUTO_TRANSITION) {
                    if (fasterOutletBanner2 != null) {
                        text = null;
                    } else {
                        text = null;
                    }
                    if (text != null) {
                        if (fasterOutletBanner2 != null) {
                            text2 = null;
                        } else {
                            text2 = null;
                        }
                        if (text2 != null) {
                        }
                        z = false;
                    } else {
                        if (fasterOutletBanner2 != null) {
                            text2 = null;
                        } else {
                            text2 = null;
                        }
                        if (text2 != null) {
                        }
                        z = false;
                    }
                } else {
                    z = false;
                }
            }
        }
        ObservableBoolean observableBoolean = this.I;
        observableBoolean.f(z);
        OrderabilityCommunication orderabilityCommunication = restaurant.orderabilityCommunication;
        boolean z3 = (orderabilityCommunication == null || (message = orderabilityCommunication.getMessage()) == null || (text3 = message.getText()) == null || !com.google.android.play.core.appupdate.b.v0(text3)) ? false : true;
        ObservableBoolean observableBoolean2 = this.C;
        observableBoolean2.f(z3);
        FasterOutletBanner fasterOutletBanner5 = restaurant.fasterOutletBanner;
        FastestOutletViewType fastestOutletViewType3 = fasterOutletBanner5 != null ? fasterOutletBanner5.getFastestOutletViewType() : null;
        FastestOutletViewType fastestOutletViewType4 = FastestOutletViewType.FASTEST_OUTLET_VIEW_TYPE_AUTO_TRANSITION;
        boolean z4 = fastestOutletViewType3 == fastestOutletViewType4;
        ObservableBoolean observableBoolean3 = this.D;
        observableBoolean3.f(z4);
        boolean z5 = !observableBoolean.b || observableBoolean2.b;
        ObservableBoolean observableBoolean4 = this.J;
        observableBoolean4.f(z5);
        if (this.L) {
            h1 h1Var = this.g2;
            if (h1Var == null) {
                Intrinsics.l("menuItemRestaurant");
                throw null;
            }
            observableBoolean4.f(h1Var.f56068f);
        }
        FasterOutletBanner fasterOutletBanner6 = restaurant.fasterOutletBanner;
        FastestOutletViewType fastestOutletViewType5 = fasterOutletBanner6 != null ? fasterOutletBanner6.getFastestOutletViewType() : null;
        this.N.f(fastestOutletViewType5 == FastestOutletViewType.FASTEST_OUTLET_VIEW_TYPE_HAPTIC_NUDGE);
        this.O.f(fastestOutletViewType5 == fastestOutletViewType4);
        Z3(null);
        RestaurantSla restaurantSla = restaurant.sla;
        if (restaurantSla == null || (str = restaurantSla.lastMileDistanceString) == null) {
            str = "";
        }
        this.q.f(str);
        List<ExpectationNotifier> list = restaurant.expectationNotifiers;
        if (list != null && !list.isEmpty()) {
            androidx.transition.h.L(list.get(0).getEnrichedText(), new in.swiggy.android.dls.span.d(22, this, list));
            IconData icon2 = list.get(0).getIcon();
            if (icon2 != null && (imageId2 = icon2.getImageId()) != null && !StringsKt.T(imageId2)) {
                this.s.f(in.swiggy.android.commons.utils.contextservice.c.l(T3(), Y3().n(in.swiggy.android.commonsui.ui.g.dimen_20dp), Y3().n(in.swiggy.android.commonsui.ui.g.dimen_20dp), imageId2, null, 56));
            }
            IconData trailingIcon = list.get(0).getTrailingIcon();
            if (trailingIcon != null && (imageId = trailingIcon.getImageId()) != null && !StringsKt.T(imageId)) {
                in.swiggy.android.commons.utils.contextservice.c cVarT3 = T3();
                this.t.f(((in.swiggy.android.commons.utils.contextservice.b) cVarT3).A(((in.swiggy.android.commons.utils.contextservice.b) cVarT3).r(), imageId));
            }
        }
        this.u.f(this.f56004k.b + " " + this.f56003j.b + " " + this.f56006m.b + " " + this.p.b);
        boolean z6 = observableBoolean2.b;
        boolean z7 = observableBoolean3.b;
        if (z6) {
            z2 = false;
        } else {
            FasterOutletBanner fasterOutletBanner7 = restaurant.fasterOutletBanner;
            String text4 = (fasterOutletBanner7 == null || (title2 = fasterOutletBanner7.getTitle()) == null) ? null : title2.getText();
            if (text4 == null || text4.length() == 0) {
                z2 = false;
            } else {
                z2 = true;
            }
        }
        this.G.f(z2);
        this.H.f(z7 ? in.swiggy.android.menu.b.color_6541E4 : in.swiggy.android.dls.g.green1);
        this.F.f(z7 ? Y3().n(in.swiggy.android.commonsui.ui.g.dimen_44dp) : Y3().n(in.swiggy.android.commonsui.ui.g.dimen_40dp));
        ObservableInt observableInt = this.E;
        ObservableField observableField = this.S;
        ObservableField observableField2 = this.R;
        ObservableField observableField3 = this.T;
        if (z6) {
            observableField2.f(in.swiggy.android.dlsutils.e.g(in.swiggy.android.dlsutils.e.f("color_primary", "button_background_primary"), TextColor.TEXT_COLOR_HIGH_EMPHASIS));
            observableField.f(TextStyle.BODY2_BOLD);
            observableField3.f(TextStyle.DISCOUNT_HEADER4);
            observableInt.f(in.swiggy.android.menu.d.rounded_corners_with_unorderable_color);
        } else {
            if (z7) {
                observableInt.f(in.swiggy.android.menu.d.rounded_nearest_outlet_banner_16dp);
                observableField3.f(TextStyle.DISCOUNT_SUBHEADER1);
            } else {
                observableInt.f(in.swiggy.android.menu.d.rounded_nearest_outlet_banner);
                observableField3.f(TextStyle.DISCOUNT_HEADER4);
            }
            observableField2.f(in.swiggy.android.dlsutils.e.g(in.swiggy.android.dlsutils.e.f("text_color_high_emphasis", "button_background_primary"), TextColor.TEXT_COLOR_HIGH_EMPHASIS));
            observableField.f(TextStyle.BODY3_REGULAR);
        }
        if (this.K && fasterOutletBanner2 != null) {
            in.swiggy.android.menu.impl.a aVarW3 = W3();
            FasterOutletNudgeBundle fasterOutletNudgeBundle = new FasterOutletNudgeBundle(restaurant, fasterOutletBanner2);
            in.swiggy.android.dochatbot.databinding.b bVar3 = this.n2;
            bVar3.getClass();
            aVarW3.f56022a.setValue(new in.swiggy.android.commons.utils.l(new in.swiggy.android.menucommons.datamodel.v(fasterOutletNudgeBundle, bVar3)));
        }
        u1 u1Var = this.X;
        if (u1Var != null) {
            u1Var.e(null);
        }
        this.X = kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), in.swiggy.android.commons.utils.f.b().w2().plus(in.swiggy.android.commons.utils.f.b().L1()), null, new MenuHeaderDeliveryInfoViewModel$subscribeForCartItemChanges$1(this, null), 2);
        if (observableBoolean.b && !observableBoolean3.b) {
            k().a(k().q("menu", "impression-nudge-change-outlet", restaurant.mId, "", U3()));
        }
        if (R3(restaurant) && !com.facebook.appevents.f.b && ((str2 = this.f56000g.f84377f) == null || str2.length() == 0)) {
            W3().f56022a.setValue(new in.swiggy.android.commons.utils.l(new in.swiggy.android.menucommons.datamodel.u(restaurant)));
        }
        k().a(k().i("menu", "impression-outlet-dropdown", restaurant.mId, "", X3(true), this.f55998e));
        in.swiggy.android.nudgeFramework.d dVar = this.h2;
        if (dVar == null) {
            Intrinsics.l("nudgesManager");
            throw null;
        }
        in.swiggy.android.nudgeFramework.e eVar = (in.swiggy.android.nudgeFramework.e) dVar.f60517f.getValue();
        boolean z8 = eVar instanceof in.swiggy.android.nudgeFramework.b;
        ObservableBoolean observableBoolean5 = this.W;
        if (z8) {
            Iterator it = ((in.swiggy.android.nudgeFramework.b) eVar).f60507a.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                Nudge nudge = (Nudge) next;
                in.swiggy.koordinates.compass.core.dataModels.q qVar = ((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) V3()).f85010f.getValue()).b;
                if (nudge.f60501g == NudgeTargetScreen.MENU_SCREEN && nudge.f60500f == NudgeType.SUBTLE && (qVar instanceof in.swiggy.koordinates.compass.core.dataModels.l) && Intrinsics.e(((in.swiggy.koordinates.compass.core.dataModels.l) qVar).f84868a, nudge.f60499e)) {
                    break;
                }
            }
            Nudge nudge2 = (Nudge) next;
            if (nudge2 != null) {
                this.c0 = nudge2;
                String str3 = nudge2.f60498d;
                if (str3 != null) {
                    this.Y.f(str3);
                }
                observableBoolean5.f(true);
                in.swiggy.android.analytics.interfaces.a aVarK = k();
                String str4 = nudge2.f60502h;
                in.swiggy.android.commons.utils.gson.d dVarA = in.swiggy.android.tejas.commons.utils.a.a();
                String str5 = nudge2.f60499e;
                aVarK.a(aVarK.f(9999, "menu", "impression-smart-nudge-subtle", str4, dVarA.c(new in.swiggy.android.apputils.models.g(str5 != null ? str5 : "", nudge2.f60501g.name()))));
                in.swiggy.android.nudgeFramework.d dVar2 = this.h2;
                if (dVar2 == null) {
                    Intrinsics.l("nudgesManager");
                    throw null;
                }
                dVar2.d(nudge2.f60496a);
            } else {
                observableBoolean5.f(false);
            }
        } else {
            if (!Intrinsics.e(eVar, in.swiggy.android.nudgeFramework.a.f60506a)) {
                androidx.work.impl.model.p.j();
                return;
            }
            observableBoolean5.f(false);
        }
        CartOrderabilityNudgeBanner cartOrderabilityNudgeBanner = restaurant.cartOrderabilityNudge;
        if (cartOrderabilityNudgeBanner != null && (icon = cartOrderabilityNudgeBanner.getIcon()) != null) {
            this.C0.f(in.swiggy.android.commons.utils.contextservice.c.l(T3(), Y3().n(in.swiggy.android.commonsui.ui.g.dimen_20dp), Y3().n(in.swiggy.android.commonsui.ui.g.dimen_20dp), icon, null, 56));
        }
        TrainOrderDetailsData trainOrderDetailsData = restaurant.trainOrderDetails;
        ObservableBoolean observableBoolean6 = this.y1;
        if (trainOrderDetailsData != null) {
            observableBoolean6.f(com.google.android.play.core.appupdate.b.v0(trainOrderDetailsData.getTitle()));
            if (com.google.android.play.core.appupdate.b.v0(restaurant.trainOrderDetails.getIconId())) {
                this.x1.f(in.swiggy.android.commons.utils.contextservice.c.l(T3(), Y3().n(in.swiggy.android.commonsui.ui.g.dimen_20dp), Y3().n(in.swiggy.android.commonsui.ui.g.dimen_20dp), restaurant.trainOrderDetails.getIconId(), null, 56));
            }
            String title3 = restaurant.trainOrderDetails.getTitle();
            ObservableField observableField4 = this.A1;
            observableField4.f(title3);
            this.C1.f(restaurant.trainOrderDetails.getSubtitle());
            k().a(k().q("menu", "rx_title_card_irctc", restaurant.mId, "", (String) observableField4.b));
        }
        boolean z9 = this.f56001h;
        if (z9) {
            this.k2 = TextColor.TEXT_COLOR_LOW_EMPHASIS;
        }
        RestaurantSla restaurantSla2 = restaurant.sla;
        if ((restaurantSla2 != null ? restaurantSla2.iconType : null) == IconType.ICON_TYPE_EXPRESS) {
            SwiggyOneInfo swiggyOneInfo = restaurant.swiggyOneInfo;
            if (swiggyOneInfo != null && (badgeType = swiggyOneInfo.getBadgeType()) != null && badgeType.intValue() == 4) {
                this.j2 = IconColor.COLOR_SECONDARY_ONE_BLCK;
                this.k2 = TextColor.COLOR_SECONDARY_ONE_BLCK;
            }
            if (z9) {
                this.l2 = TextStyleV2.BODY2_NEUTRAL_BOLD;
            }
            this.T1.f(restaurant.q());
        }
        this.g1.f((this.f55999f || observableBoolean6.b) ? false : true);
    }

    public final in.swiggy.android.analytics.interfaces.a k() {
        in.swiggy.android.analytics.interfaces.a aVar = this.Z1;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("eventHandler");
        throw null;
    }
}
