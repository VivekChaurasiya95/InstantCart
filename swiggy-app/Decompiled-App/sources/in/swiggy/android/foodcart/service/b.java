package in.swiggy.android.foodcart.service;

import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.webkit.WebResourceRequest;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import com.appsflyer.AppsFlyerLib;
import com.facebook.shimmer.ShimmerFrameLayout;
import com.payu.crashlogger.e;
import com.swiggy.lynx.plugin.core.showheader.TitleAlignmentEnum;
import com.swiggy.lynx.plugin.core.showheader.i;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.commonsui.ui.f;
import in.swiggy.android.commonsui.ui.o;
import in.swiggy.android.commonsui.view.errorview.ErrorView;
import in.swiggy.android.commonsui.view.errorview.ErrorViewV2;
import in.swiggy.android.commonsui.view.toolbar.AdvancedToolbar;
import in.swiggy.android.dependencyconfig.d;
import in.swiggy.android.foodcart.fragments.CartLynxFragment;
import in.swiggy.android.instamart_base.store.StoreType;
import in.swiggy.android.repositories.cart.services.CartServiceProviderContext;
import in.swiggy.android.repositories.cart.services.CartServiceProviderExtensionsKt;
import in.swiggy.android.repositories.cart.services.CartServiceProviderModelsKt;
import in.swiggy.android.repositories.cart.services.ICartService;
import in.swiggy.android.repositories.cart.services.ICartServiceProvider;
import in.swiggy.android.repositories.cart.services.IFoodCartMetadataService;
import in.swiggy.android.repositories.saveablecontexts.g;
import in.swiggy.android.swiggylynx.plugin.SwiggyLynxPluginData;
import in.swiggy.android.swiggylynx.ui.LynxData;
import in.swiggy.android.swiggylynx.ui.SwiggyLynxWebView;
import in.swiggy.android.swiggylynx.ui.WhitelistedDeeplinkDomainConfig;
import in.swiggy.android.swiggylynx.utils.IllegalHostException;
import in.swiggy.android.tejas.feature.listing.v;
import io.reactivex.processors.c;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.u;
import kotlin.k;
import kotlin.text.StringsKt;
import kotlin.text.x;
import kotlinx.coroutines.n;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes6.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CartLynxFragment f51247a;
    public in.swiggy.android.analytics.interfaces.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public SharedPreferences f51248c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ICartServiceProvider f51249d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public IFoodCartMetadataService f51250e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public in.swiggy.android.commoninterfaces.a f51251f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public in.swiggy.android.menupage.navigator.a f51252g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public c f51253h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public c f51254i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public in.swiggy.android.feature.payment.services.interfaces.a f51255j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public in.swiggy.android.swiggylynx.state.b f51256k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public g f51257l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public in.swiggy.koordinates.compass.core.b f51258m;
    public in.swiggy.android.swiggylocation.utils.eventmanager.interfaces.a n;
    public in.swiggy.android.analytics.newrelic.b o;
    public in.swiggy.android.commons.utils.contextservice.c p;
    public final Lazy q = LazyKt.lazy(new a(this, 1));
    public View r;
    public View s;
    public ShimmerFrameLayout t;
    public View u;
    public View v;
    public View w;
    public u1 x;

    public b(CartLynxFragment cartLynxFragment) {
        this.f51247a = cartLynxFragment;
    }

    public static Map m(ArrayList arrayList, Map map) {
        arrayList.getClass();
        Map mapK = u.k(map);
        Iterator it = arrayList.iterator();
        it.getClass();
        while (it.hasNext()) {
            Object next = it.next();
            next.getClass();
            mapK.remove((String) next);
        }
        return mapK;
    }

    public final void a() {
        in.swiggy.android.foodcart.c cVarN = n();
        if (cVarN != null) {
            cVarN.M();
            return;
        }
        FragmentActivity activity = this.f51247a.getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    public final int b(int i2) {
        Resources resources;
        DisplayMetrics displayMetrics;
        View view = this.r;
        return (int) (i2 * ((view == null || (resources = view.getResources()) == null || (displayMetrics = resources.getDisplayMetrics()) == null) ? 1.0f : displayMetrics.density));
    }

    public final void c() {
        FragmentActivity activity = this.f51247a.getActivity();
        if (activity != null) {
            activity.onBackPressed();
        }
    }

    public final String d() {
        String string;
        String string2;
        CartLynxFragment cartLynxFragment = this.f51247a;
        Bundle arguments = cartLynxFragment.getArguments();
        String str = null;
        if (arguments != null && (string2 = arguments.getString("extra_mro_cart_scope")) != null) {
            if (StringsKt.T(string2)) {
                string2 = null;
            }
            if (string2 != null) {
                return string2;
            }
        }
        Bundle arguments2 = cartLynxFragment.getArguments();
        if (arguments2 != null && (string = arguments2.getString("extra_inherited_mro_cart_scope")) != null && !StringsKt.T(string)) {
            str = string;
        }
        return str == null ? CartServiceProviderModelsKt.DEFAULT_MRO_CART_SCOPE : str;
    }

    public final ICartService e() {
        String string;
        Bundle arguments = this.f51247a.getArguments();
        if (arguments == null || (string = arguments.getString("selected_restaurant_id")) == null || StringsKt.T(string)) {
            string = null;
        }
        if (string != null) {
            ICartServiceProvider iCartServiceProvider = this.f51249d;
            if (iCartServiceProvider == null) {
                Intrinsics.l("cartServiceProvider");
                throw null;
            }
            ICartService cartService = iCartServiceProvider.getCartService(new CartServiceProviderContext(string, d()));
            if (cartService != null) {
                return cartService;
            }
        }
        ICartServiceProvider iCartServiceProvider2 = this.f51249d;
        if (iCartServiceProvider2 == null) {
            Intrinsics.l("cartServiceProvider");
            throw null;
        }
        IFoodCartMetadataService iFoodCartMetadataService = this.f51250e;
        if (iFoodCartMetadataService != null) {
            return CartServiceProviderExtensionsKt.getLastInteractedCartService(iCartServiceProvider2, iFoodCartMetadataService, d());
        }
        Intrinsics.l("foodCartMetadataService");
        throw null;
    }

    public final in.swiggy.android.swiggylynx.state.b f() {
        in.swiggy.android.swiggylynx.state.b bVar = this.f51256k;
        if (bVar != null) {
            return bVar;
        }
        Intrinsics.l("stateManager");
        throw null;
    }

    public final HashMap g() {
        String str = this.f51247a.P2;
        if (str != null) {
            return androidx.compose.ui.unit.a.p("x-web-checkout-flow", str);
        }
        return null;
    }

    public final WhitelistedDeeplinkDomainConfig h() {
        Object failure;
        String value = this.f51247a.D1().getValue("whitelisted_deeplink_domains_allowed_in_app");
        if (value == null) {
            value = "{ \"whitelistedDomains\": [\"swiggy.com\", \"swig.gy\", \"d1.swiggyops.de\", \"u4.swiggyops.de\", \"staging-stores.swiggyops.de\", \"sf.swiggyops.de\", \"gifting-ui-ui-cont.uat.singapore.swig.gy\", \"ofo-service.u4.singapore.swig.gy\", \"social-ofo-mweb.sf.singapore.swig.gy\", \"social-ofo-mweb.u4.singapore.swig.gy\", \"social-ofo-mweb.uat.singapore.swig.gy\", \"nyee-mweb.uat.singapore.swig.gy\", \"staging.swiggy.com\", \"reviews.swiggy.com\", \"swiggy.scenes.social\", \"portal.stg.swiggyops.de\", \"sw-moments-new-onboard-loader-mweb.u4.singapore.swig.gy\", \"swiggy.cloud\", \"sw-moments-gifter-flow-mweb.u4.singapore.swig.gy\", \"surveymonkey.com\", \"dineout.co.in\", \"instamart.in\", \"joinplayroom.com\"],\"isFeatureEnabledV2\":\"false\" }";
        }
        try {
            k kVar = Result.b;
            kotlinx.serialization.json.a aVar = kotlinx.serialization.json.b.f88604d;
            aVar.getClass();
            failure = (WhitelistedDeeplinkDomainConfig) aVar.b(value, WhitelistedDeeplinkDomainConfig.INSTANCE.serializer());
        } catch (Throwable th) {
            k kVar2 = Result.b;
            failure = new Result.Failure(th);
        }
        kotlinx.serialization.json.a aVar2 = kotlinx.serialization.json.b.f88604d;
        aVar2.getClass();
        Object objB = aVar2.b("{ \"whitelistedDomains\": [\"swiggy.com\", \"swig.gy\", \"d1.swiggyops.de\", \"u4.swiggyops.de\", \"staging-stores.swiggyops.de\", \"sf.swiggyops.de\", \"gifting-ui-ui-cont.uat.singapore.swig.gy\", \"ofo-service.u4.singapore.swig.gy\", \"social-ofo-mweb.sf.singapore.swig.gy\", \"social-ofo-mweb.u4.singapore.swig.gy\", \"social-ofo-mweb.uat.singapore.swig.gy\", \"nyee-mweb.uat.singapore.swig.gy\", \"staging.swiggy.com\", \"reviews.swiggy.com\", \"swiggy.scenes.social\", \"portal.stg.swiggyops.de\", \"sw-moments-new-onboard-loader-mweb.u4.singapore.swig.gy\", \"swiggy.cloud\", \"sw-moments-gifter-flow-mweb.u4.singapore.swig.gy\", \"surveymonkey.com\", \"dineout.co.in\", \"instamart.in\", \"joinplayroom.com\"],\"isFeatureEnabledV2\":\"false\" }", WhitelistedDeeplinkDomainConfig.INSTANCE.serializer());
        if (failure instanceof Result.Failure) {
            failure = objB;
        }
        return (WhitelistedDeeplinkDomainConfig) failure;
    }

    public final void i() {
        ConstraintLayout constraintLayout = this.f51247a.w1().C;
        if (constraintLayout.getVisibility() == 0) {
            constraintLayout.setVisibility(8);
        }
    }

    public final void j() {
        HashMap mapG = g();
        in.swiggy.android.analytics.newrelic.b bVar = this.o;
        if (bVar != null) {
            bVar.a("web_cart", mapG);
        } else {
            Intrinsics.l("newrelicPerformanceUtils");
            throw null;
        }
    }

    public final void k(int i2, int i3, Intent intent) {
        CartLynxFragment cartLynxFragment = this.f51247a;
        SwiggyLynxWebView swiggyLynxWebView = cartLynxFragment.F2;
        if (swiggyLynxWebView != null) {
            swiggyLynxWebView.g(i2, i3, intent);
        } else {
            f().b = new in.swiggy.android.swiggylynx.utils.a(i2, i3, intent);
        }
        in.swiggy.android.analytics.newrelic.b bVar = this.o;
        if (bVar == null) {
            Intrinsics.l("newrelicPerformanceUtils");
            throw null;
        }
        in.swiggy.android.widget.grid.meals.view.di.a.w(bVar, cartLynxFragment.F2, i2, i3, "lynx_controller");
        in.swiggy.android.analytics.interfaces.a aVar = this.b;
        if (aVar == null) {
            Intrinsics.l("swiggyEventHandler");
            throw null;
        }
        in.swiggy.android.widget.grid.meals.view.di.a.v(aVar, cartLynxFragment.F2, i2, i3, "lynx_controller");
        if (cartLynxFragment.F2 == null) {
            w.l("lynx_controller", new Throwable());
        }
    }

    public final void l(Bundle bundle) {
        Map<String, String> headers;
        String name;
        LynxData lynxData = bundle != null ? (LynxData) bundle.getParcelable("lynxData") : null;
        if (lynxData != null) {
            String url = lynxData.getUrl();
            url.getClass();
            CartLynxFragment cartLynxFragment = this.f51247a;
            cartLynxFragment.O2 = url;
            Set<SwiggyLynxPluginData> pluginSet = lynxData.getPluginSet();
            pluginSet.getClass();
            cartLynxFragment.Q2 = pluginSet;
            cartLynxFragment.S2.a(cartLynxFragment, CartLynxFragment.k3[0], Integer.valueOf(lynxData.getRequestCode()));
            Map<String, String> headers2 = lynxData.getHeaders();
            headers2.getClass();
            cartLynxFragment.T2 = headers2;
            if (!cartLynxFragment.W2.isEmpty()) {
                Map map = cartLynxFragment.T2;
                if (map == null) {
                    Intrinsics.l("headersFromIntent");
                    throw null;
                }
                Map mapM = m(cartLynxFragment.W2, map);
                mapM.getClass();
                cartLynxFragment.T2 = mapM;
            }
            cartLynxFragment.U2 = lynxData.getAddDefaultHeaders();
            if (lynxData.getAddDefaultHeaders()) {
                Map<String, String> headers3 = lynxData.getHeaders();
                in.swiggy.android.swiggylynx.headers.b bVar = cartLynxFragment.Y;
                if (bVar == null) {
                    Intrinsics.l("defaultHeaders");
                    throw null;
                }
                headers = p0.k(headers3, in.swiggy.android.swiggylynx.headers.b.a(bVar, AppsFlyerLib.getInstance().getAppsFlyerUID(cartLynxFragment.requireContext()), null, d(), 2));
            } else {
                headers = lynxData.getHeaders();
            }
            headers.getClass();
            cartLynxFragment.R2 = headers;
            if (!cartLynxFragment.W2.isEmpty()) {
                Map mapM2 = m(cartLynxFragment.W2, cartLynxFragment.F1());
                mapM2.getClass();
                cartLynxFragment.R2 = mapM2;
                List list = h().f65939a;
                String strA = k.a.A(cartLynxFragment.S1());
                if (strA.equals("invalid")) {
                    if (CartLynxFragment.class.isAnonymousClass()) {
                        name = CartLynxFragment.class.getName();
                        if (name.length() > 23) {
                            name = name.substring(name.length() - 23, name.length());
                        }
                    } else {
                        name = "CartLynxFragment";
                    }
                    w.l(name, new IllegalHostException(cartLynxFragment.S1()));
                }
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    if (x.p(strA, (String) obj, false)) {
                        arrayList.add(obj);
                    }
                }
                if (!arrayList.isEmpty() && !strA.equals("invalid")) {
                    String strS1 = cartLynxFragment.S1();
                    in.swiggy.android.repositories.interfaces.a aVarT1 = cartLynxFragment.T1();
                    in.swiggy.android.commons.utils.contextservice.c cVarC1 = cartLynxFragment.C1();
                    in.swiggy.koordinates.compass.core.b bVarH1 = cartLynxFragment.H1();
                    String str = cartLynxFragment.P2;
                    String str2 = str == null ? "" : str;
                    in.swiggy.android.repositories.interfaces.b bVarU1 = cartLynxFragment.U1();
                    SharedPreferences sharedPreferencesQ1 = cartLynxFragment.Q1();
                    IFeatureFlags iFeatureFlagsD1 = cartLynxFragment.D1();
                    String cartAddressId$default = IFoodCartMetadataService.getCartAddressId$default(cartLynxFragment.E1(), null, 1, null);
                    SwiggyLynxWebView swiggyLynxWebView = cartLynxFragment.F2;
                    in.swiggy.android.commons.utils.a aVarV1 = cartLynxFragment.v1();
                    in.swiggy.android.feature.ozone.a aVar = cartLynxFragment.Y1;
                    if (aVar == null) {
                        Intrinsics.l("ozoneStorageManager");
                        throw null;
                    }
                    String strF = cartLynxFragment.R1().f(StoreType.PRIMARY);
                    CartLynxFragmentService$parseBundle$1$1$1 cartLynxFragmentService$parseBundle$1$1$1 = new CartLynxFragmentService$parseBundle$1$1$1(1, this, b.class, "getHeaderKeyValue", "getHeaderKeyValue(Ljava/lang/String;)Ljava/lang/String;", 0);
                    Set set = cartLynxFragment.Q2;
                    if (set == null) {
                        Intrinsics.l("plugins");
                        throw null;
                    }
                    Map mapD = in.swiggy.android.swiggylynx.ui.w.d(set);
                    String appsFlyerUID = AppsFlyerLib.getInstance().getAppsFlyerUID(cartLynxFragment.requireContext());
                    AppType appTypeA = ((d) cartLynxFragment.v1()).a();
                    in.swiggy.android.commons.remoteConfig.a aVar2 = cartLynxFragment.k2;
                    if (aVar2 == null) {
                        Intrinsics.l("remoteConfig");
                        throw null;
                    }
                    String strValueOf = String.valueOf(e.B(aVar2));
                    in.swiggy.android.searchresults.guidedsearch.d dVar = cartLynxFragment.m2;
                    if (dVar == null) {
                        Intrinsics.l("r1FinalAddressUtil");
                        throw null;
                    }
                    String strValueOf2 = String.valueOf(dVar.e());
                    in.swiggy.android.repositories.address.a aVar3 = cartLynxFragment.n2;
                    if (aVar3 == null) {
                        Intrinsics.l("addressStore");
                        throw null;
                    }
                    in.swiggy.android.swiggylocation.base.a aVar4 = cartLynxFragment.A2;
                    if (aVar4 == null) {
                        Intrinsics.l("addressPresentation");
                        throw null;
                    }
                    in.swiggy.android.swiggylynx.ui.w.b(strS1, aVarT1, cVarC1, bVarH1, str2, bVarU1, sharedPreferencesQ1, iFeatureFlagsD1, cartAddressId$default, swiggyLynxWebView, aVarV1, aVar, v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, strF, cartLynxFragmentService$parseBundle$1$1$1, mapD, appsFlyerUID, null, null, null, appTypeA, strValueOf, strValueOf2, aVar3, null, aVar4, null, cartLynxFragment.R1(), cartLynxFragment.y1(), cartLynxFragment.M1(), d(), 168034304);
                }
            }
            cartLynxFragment.P2 = cartLynxFragment.F1().containsKey("x-web-checkout-flow") ? String.valueOf(cartLynxFragment.F1().get("x-web-checkout-flow")) : "";
        }
    }

    public final in.swiggy.android.foodcart.c n() {
        CartLynxFragment cartLynxFragment = this.f51247a;
        LifecycleOwner parentFragment = cartLynxFragment.getParentFragment();
        in.swiggy.android.foodcart.c cVar = parentFragment instanceof in.swiggy.android.foodcart.c ? (in.swiggy.android.foodcart.c) parentFragment : null;
        if (cVar != null) {
            return cVar;
        }
        LayoutInflater.Factory activity = cartLynxFragment.getActivity();
        if (activity instanceof in.swiggy.android.foodcart.c) {
            return (in.swiggy.android.foodcart.c) activity;
        }
        return null;
    }

    public final void o() {
        in.swiggy.android.swiggylynx.state.b bVarF = f();
        CartLynxFragment cartLynxFragment = this.f51247a;
        if (bVarF.i(cartLynxFragment.getArguments())) {
            in.swiggy.android.analytics.newrelic.b bVar = this.o;
            if (bVar == null) {
                Intrinsics.l("newrelicPerformanceUtils");
                throw null;
            }
            in.swiggy.android.widget.grid.meals.view.di.a.y(bVar, f(), "lynx_controller");
            in.swiggy.android.analytics.interfaces.a aVar = this.b;
            if (aVar == null) {
                Intrinsics.l("swiggyEventHandler");
                throw null;
            }
            in.swiggy.android.widget.grid.meals.view.di.a.x(aVar, f(), "lynx_controller");
            SwiggyLynxWebView swiggyLynxWebView = cartLynxFragment.F2;
            String strB = f().b();
            if (swiggyLynxWebView != null) {
                swiggyLynxWebView.addJavascriptInterface(new in.swiggy.android.swiggylynx.ui.v(strB), "__webview_state__");
            }
            in.swiggy.android.swiggylynx.state.b.e(f());
        }
    }

    public final void p(AppType appType) {
        appType.getClass();
        boolean zH0 = com.bumptech.glide.d.h0(appType);
        CartLynxFragment cartLynxFragment = this.f51247a;
        cartLynxFragment.w1().y.setIndeterminateTintList(ColorStateList.valueOf(zH0 ? cartLynxFragment.requireContext().getColor(in.swiggy.android.dls.g.darkSpringGreen) : cartLynxFragment.requireContext().getColor(f.primary_common_color)));
    }

    public final void q(boolean z, String str, com.swiggy.lynx.plugin.core.showheader.f fVar, Function0 function0, Function0 function1) {
        i iVar;
        String str2;
        str.getClass();
        function0.getClass();
        function1.getClass();
        in.swiggy.android.foodcart.databinding.b bVarW1 = this.f51247a.w1();
        ConstraintLayout constraintLayout = bVarW1.C;
        AdvancedToolbar advancedToolbar = bVarW1.E;
        advancedToolbar.getClass();
        if (!z) {
            constraintLayout.setVisibility(8);
            advancedToolbar.setTitle((CharSequence) null);
            advancedToolbar.setNavigationOnClickListener(new in.swiggy.android.commonsui.view.errorview.a(8, function0));
            return;
        }
        int i2 = 8388611;
        if (fVar != null && (str2 = fVar.f26987d) != null) {
            if (str2.equals(TitleAlignmentEnum.CENTRE.getValue())) {
                i2 = 1;
            } else if (str2.equals(TitleAlignmentEnum.RIGHT.getValue())) {
                i2 = 8388613;
            } else if (!str2.equals(TitleAlignmentEnum.LEFT.getValue())) {
                str2.equals(TitleAlignmentEnum.INVALID.getValue());
            }
        }
        constraintLayout.setVisibility(0);
        advancedToolbar.setTitle(str);
        advancedToolbar.setTextGravity(i2);
        int i3 = 7;
        if (fVar != null && (iVar = fVar.f26989f) != null) {
            advancedToolbar.setTrailingButtonIconAppearance(o.CloseNavigationAppearance);
            advancedToolbar.setTrailingOnClickListener(new in.swiggy.android.dogallery.ui.a(new in.swiggy.android.feature.home.b(19, iVar, this), i3));
        }
        advancedToolbar.setNavigationOnClickListener(new in.swiggy.android.commonsui.view.errorview.a(7, function0));
    }

    public final void r(boolean z, boolean z2, WebResourceRequest webResourceRequest, com.swiggy.lynx.webinterface.e eVar) {
        CharSequence charSequence;
        CharSequence charSequence2;
        in.swiggy.android.foodcart.c cVarN = n();
        CartLynxFragment cartLynxFragment = this.f51247a;
        if (cVarN != null) {
            if (!z) {
                cVarN.T0(false);
                return;
            }
            in.swiggy.android.commons.utils.contextservice.c cVar = this.p;
            if (cVar == null) {
                Intrinsics.l("contextService");
                throw null;
            }
            if (!((in.swiggy.android.commons.utils.contextservice.b) cVar).J()) {
                cVarN.T0(true);
                return;
            }
            SwiggyLynxWebView swiggyLynxWebView = cartLynxFragment.F2;
            if (swiggyLynxWebView != null) {
                swiggyLynxWebView.d(webResourceRequest, eVar);
            }
            SharedPreferences sharedPreferences = this.f51248c;
            if (sharedPreferences == null) {
                Intrinsics.l("sharedPreferences");
                throw null;
            }
            if (!Intrinsics.e(sharedPreferences.getString("handle_received_error", v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT), "true")) {
                cVarN.T0(true);
                return;
            } else {
                if (eVar == null || (charSequence2 = eVar.b) == null || !charSequence2.equals("HTTPError")) {
                    cVarN.T0(true);
                    return;
                }
                return;
            }
        }
        in.swiggy.android.foodcart.databinding.b bVarW1 = cartLynxFragment.w1();
        ErrorView errorView = bVarW1.z;
        if (!z) {
            if (z2) {
                i();
            }
            errorView.setVisibility(8);
            bVarW1.A.setVisibility(8);
            return;
        }
        in.swiggy.android.commons.utils.contextservice.c cVar2 = this.p;
        if (cVar2 == null) {
            Intrinsics.l("contextService");
            throw null;
        }
        if (!((in.swiggy.android.commons.utils.contextservice.b) cVar2).J()) {
            if (!in.swiggy.android.widget_item_large_dinersone_restaurant.di.a.t(cartLynxFragment.V2)) {
                errorView.setErrorType(0);
                errorView.setVisibility(0);
                errorView.setActionClickListener(new a(this, 2));
                return;
            } else {
                ErrorViewV2 errorViewV2 = cartLynxFragment.w1().A;
                errorViewV2.setErrorType(0);
                errorViewV2.setVisibility(0);
                errorViewV2.setActionClickListener(new a(this, 4));
                return;
            }
        }
        SwiggyLynxWebView swiggyLynxWebView2 = cartLynxFragment.F2;
        if (swiggyLynxWebView2 != null) {
            swiggyLynxWebView2.d(webResourceRequest, eVar);
        }
        SharedPreferences sharedPreferences2 = this.f51248c;
        if (sharedPreferences2 == null) {
            Intrinsics.l("sharedPreferences");
            throw null;
        }
        if (!Intrinsics.e(sharedPreferences2.getString("handle_received_error", v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT), "true")) {
            t();
        } else if (eVar == null || (charSequence = eVar.b) == null || !charSequence.equals("HTTPError")) {
            t();
        }
    }

    public final void s(ErrorViewV2 errorViewV2) {
        in.swiggy.android.foodcart.c cVarN = n();
        if (cVarN != null) {
            cVarN.T0(true);
        } else if (errorViewV2 != null) {
            errorViewV2.setErrorType(2);
            errorViewV2.setVisibility(0);
            errorViewV2.setActionClickListener(new a(this, 0));
        }
    }

    public final void t() {
        in.swiggy.android.foodcart.c cVarN = n();
        if (cVarN != null) {
            cVarN.T0(true);
            return;
        }
        CartLynxFragment cartLynxFragment = this.f51247a;
        ErrorView errorView = cartLynxFragment.w1().z;
        if (!in.swiggy.android.widget_item_large_dinersone_restaurant.di.a.t(cartLynxFragment.V2)) {
            errorView.setErrorType(2);
            errorView.setVisibility(0);
            errorView.setActionClickListener(new a(this, 3));
        } else {
            ErrorViewV2 errorViewV2 = cartLynxFragment.w1().A;
            errorViewV2.setErrorType(2);
            errorViewV2.setVisibility(0);
            errorViewV2.setActionClickListener(new a(this, 4));
        }
    }

    public final void u(boolean z) {
        CartLynxFragment cartLynxFragment = this.f51247a;
        FrameLayout frameLayout = cartLynxFragment.w1().D;
        if (n() != null) {
            v(false);
            frameLayout.setVisibility(8);
            return;
        }
        if (z && Intrinsics.e(cartLynxFragment.P2, "cart") && ((in.swiggy.android.web.tejas.resources.f) this.q.getF87262a()).f68623a) {
            v(true);
            frameLayout.setVisibility(8);
        } else if (z) {
            v(false);
            frameLayout.setVisibility(0);
        } else {
            v(false);
            frameLayout.setVisibility(8);
        }
    }

    public final void v(boolean z) {
        Object failure;
        String str;
        Integer intOrNull;
        String str2;
        Integer intOrNull2;
        if (!z) {
            u1 u1Var = this.x;
            if (u1Var != null) {
                u1Var.e(null);
            }
            View view = this.s;
            if (view != null) {
                view.setVisibility(8);
            }
            ShimmerFrameLayout shimmerFrameLayout = this.t;
            if (shimmerFrameLayout != null) {
                shimmerFrameLayout.stopShimmer();
                return;
            }
            return;
        }
        CartLynxFragment cartLynxFragment = this.f51247a;
        in.swiggy.android.foodcart.databinding.b bVarW1 = cartLynxFragment.w1();
        if (this.r == null) {
            ViewStub viewStub = (ViewStub) bVarW1.B.f6552a;
            View viewInflate = viewStub != null ? viewStub.inflate() : null;
            this.r = viewInflate;
            this.s = viewInflate != null ? viewInflate.findViewById(in.swiggy.android.foodcart.i.foodCartShimmerContainer) : null;
            View view2 = this.r;
            this.t = view2 != null ? (ShimmerFrameLayout) view2.findViewById(in.swiggy.android.foodcart.i.foodCartShimmerFrame) : null;
            View view3 = this.r;
            this.u = view3 != null ? view3.findViewById(in.swiggy.android.foodcart.i.foodCartShimmerStatusBarSpacer) : null;
            View view4 = this.r;
            this.v = view4 != null ? view4.findViewById(in.swiggy.android.foodcart.i.foodCartShimmerBottomBar) : null;
            View view5 = this.r;
            this.w = view5 != null ? view5.findViewById(in.swiggy.android.foodcart.i.foodCartShimmerBottomBarCard) : null;
            try {
                k kVar = Result.b;
                failure = cartLynxFragment.T2;
                if (failure == null) {
                    Intrinsics.l("headersFromIntent");
                    throw null;
                }
            } catch (Throwable th) {
                k kVar2 = Result.b;
                failure = new Result.Failure(th);
            }
            if (failure instanceof Result.Failure) {
                failure = null;
            }
            Map map = (Map) failure;
            int iIntValue = (map == null || (str2 = (String) map.get("fullscreenStatusbarHeight")) == null || (intOrNull2 = StringsKt.toIntOrNull(str2)) == null) ? 0 : intOrNull2.intValue();
            int iIntValue2 = (map == null || (str = (String) map.get("fullscreenBottomOffset")) == null || (intOrNull = StringsKt.toIntOrNull(str)) == null) ? 0 : intOrNull.intValue();
            View view6 = this.u;
            if (view6 != null) {
                int iB = b(iIntValue);
                ViewGroup.LayoutParams layoutParams = view6.getLayoutParams();
                layoutParams.height = iB;
                view6.setLayoutParams(layoutParams);
            }
            int iB2 = b(iIntValue2);
            View view7 = this.v;
            if (view7 != null) {
                int iB3 = b(82) + iB2;
                ViewGroup.LayoutParams layoutParams2 = view7.getLayoutParams();
                layoutParams2.height = iB3;
                view7.setLayoutParams(layoutParams2);
            }
            View view8 = this.w;
            if (view8 != null) {
                int iB4 = b(98) + iB2;
                ViewGroup.LayoutParams layoutParams3 = view8.getLayoutParams();
                layoutParams3.height = iB4;
                view8.setLayoutParams(layoutParams3);
            }
        }
        View view9 = this.s;
        if (view9 != null) {
            view9.setVisibility(0);
        }
        ShimmerFrameLayout shimmerFrameLayout2 = this.t;
        if (shimmerFrameLayout2 != null) {
            shimmerFrameLayout2.startShimmer();
        }
        this.x = n.w(LifecycleOwnerKt.getLifecycleScope(cartLynxFragment), null, null, new CartLynxFragmentService$toggleFoodCartShimmer$1(this, null), 3);
    }
}
