package in.swiggy.android.foodcart.fragments;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebResourceRequest;
import android.webkit.WebSettings;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.o0;
import androidx.core.view.x0;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import com.appsflyer.AppsFlyerLib;
import com.facebook.appevents.j;
import com.google.android.gms.ads.y;
import dagger.android.support.DaggerFragment;
import in.juspay.hyper.constants.Labels;
import in.juspay.hyper.constants.LogSubCategory;
import in.juspay.hypersdk.core.PaymentConstants;
import in.swiggy.android.apputils.c0;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.commonsui.view.errorview.ErrorViewV2;
import in.swiggy.android.constants.h;
import in.swiggy.android.dependencyconfig.g;
import in.swiggy.android.foodcart.ViewCartLynxActivity;
import in.swiggy.android.instamart_base.store.StoreType;
import in.swiggy.android.perfkit.jankstats.f;
import in.swiggy.android.repositories.cart.services.CartServiceProviderContext;
import in.swiggy.android.repositories.cart.services.CartServiceProviderExtensionsKt;
import in.swiggy.android.repositories.cart.services.CartServiceProviderModelsKt;
import in.swiggy.android.repositories.cart.services.ICartOperationsService;
import in.swiggy.android.repositories.cart.services.ICartService;
import in.swiggy.android.repositories.cart.services.ICartServiceProvider;
import in.swiggy.android.repositories.cart.services.IFoodCartMetadataService;
import in.swiggy.android.swiggylynx.plugin.SwiggyLynxPluginData;
import in.swiggy.android.swiggylynx.plugin.cart.manageSwipeGesture.ManageSwipeGestureRequestPayload;
import in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.i;
import in.swiggy.android.swiggylynx.ui.LynxActivity;
import in.swiggy.android.swiggylynx.ui.SwiggyLynxWebView;
import in.swiggy.android.swiggylynx.ui.WhitelistedDeeplinkDomainConfig;
import in.swiggy.android.swiggylynx.ui.u;
import in.swiggy.android.swiggylynx.ui.x;
import in.swiggy.android.swiggylynx.utils.IllegalHostException;
import in.swiggy.android.swiggylynx.webviewclient.e;
import in.swiggy.android.tejas.feature.listing.v;
import in.swiggy.android.tejas.feature.menu.FlowContext;
import in.swiggy.android.utils.s;
import in.swiggy.android.utils.w;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Stack;
import java.util.WeakHashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.a0;
import kotlin.collections.b0;
import kotlin.collections.p0;
import kotlin.collections.z;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.m;
import kotlin.jvm.internal.q;
import kotlin.reflect.k;
import kotlin.text.StringsKt;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.n;
import kotlinx.serialization.json.r;
import okhttp3.OkHttpClient;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u00042\u00020\u0007:\u0001\nB\u0007¢\u0006\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"Lin/swiggy/android/foodcart/fragments/CartLynxFragment;", "Ldagger/android/support/DaggerFragment;", "Lcom/swiggy/lynx/webinterface/c;", "Lin/swiggy/android/swiggylynx/webviewclient/b;", "", "Lin/swiggy/android/payment/behaviour/a;", "Lin/swiggy/android/swiggylynx/ui/c;", "Lin/swiggy/android/perfkit/jankstats/f;", "<init>", "()V", "in/swiggy/android/commonapp/navigator/a", "foodcart"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class CartLynxFragment extends DaggerFragment implements com.swiggy.lynx.webinterface.c, in.swiggy.android.swiggylynx.webviewclient.b, in.swiggy.android.payment.behaviour.a, in.swiggy.android.swiggylynx.ui.c, f {
    public static final in.swiggy.android.commonapp.navigator.a j3;
    public static final /* synthetic */ k[] k3;
    public static final r l3;
    public g A0;
    public OkHttpClient A1;
    public in.swiggy.android.swiggylocation.base.a A2;
    public androidx.camera.view.c B2;
    public in.swiggy.android.swiggylynx.plugin.dinersCart.g C0;
    public in.swiggy.android.swiggylynx.state.b C1;
    public in.swiggy.android.mvvm.services.k C2;
    public in.swiggy.android.navigation.a D2;
    public in.swiggy.android.swiggylynx.plugin.payment.amazonpayplugin.b E2;
    public SwiggyLynxWebView F2;
    public boolean G2;
    public e H2;
    public in.swiggy.android.swiggylynx.webchromeclient.c I2;
    public final Lazy J2 = LazyKt.lazy(new a(this, 0));
    public final Lazy K2 = LazyKt.lazy(new a(this, 1));
    public final Lazy L2 = LazyKt.lazy(new a(this, 2));
    public final Lazy M2 = LazyKt.lazy(new a(this, 3));
    public final Stack N2 = new Stack();
    public in.swiggy.android.foodcart.databinding.b O;
    public String O2;
    public in.swiggy.android.deeplink.c P;
    public String P2;
    public in.swiggy.android.apputils.e Q;
    public Set Q2;
    public in.swiggy.android.commons.utils.contextservice.c R;
    public Map R2;
    public SharedPreferences S;
    public final kotlin.properties.b S2;
    public in.swiggy.android.payment.utility.inappupi.a T;
    public in.swiggy.android.swiggyats.a T1;
    public Map T2;
    public in.swiggy.android.repositories.interfaces.a U;
    public in.swiggy.android.tejas.feature.irctc.a U1;
    public boolean U2;
    public in.swiggy.android.repositories.saveablecontexts.g V;
    public IFeatureFlags V1;
    public String V2;
    public in.swiggy.android.analytics.newrelic.b W;
    public in.swiggy.android.swiggylynx.plugin.addressSorting.c W1;
    public ArrayList W2;
    public in.swiggy.koordinates.compass.core.b X;
    public com.moengage.core.internal.repository.e X1;
    public final Lazy X2;
    public in.swiggy.android.swiggylynx.headers.b Y;
    public in.swiggy.android.feature.ozone.a Y1;
    public final in.swiggy.android.permission.e Y2;
    public in.swiggy.android.analytics.interfaces.a Z;
    public in.swiggy.android.commons.ozone.a Z1;
    public final in.swiggy.android.permission.e Z2;
    public dagger.b a2;
    public final in.swiggy.android.permission.e a3;
    public ICartServiceProvider b2;
    public final in.swiggy.android.permission.e b3;
    public in.swiggy.android.analytics.impl.a c0;
    public in.swiggy.android.repositories.interfaces.b c1;
    public ICartOperationsService c2;
    public final in.swiggy.android.permission.e c3;
    public IFoodCartMetadataService d2;
    public final in.swiggy.android.permission.e d3;
    public dagger.a e1;
    public in.swiggy.android.customisationsheets.cart.b e2;
    public final in.swiggy.android.permission.e e3;
    public in.swiggy.android.cappingsdk.b f2;
    public final in.swiggy.android.permission.e f3;
    public io.reactivex.processors.a g1;
    public com.google.android.play.core.integrity.d g2;
    public final io.reactivex.disposables.a g3;
    public in.swiggy.android.instamart.repository.k h2;
    public ErrorViewV2 h3;
    public s i2;
    public String i3;
    public c0 j2;
    public in.swiggy.android.commons.remoteConfig.a k2;
    public dagger.a l2;
    public in.swiggy.android.searchresults.guidedsearch.d m2;
    public in.swiggy.android.repositories.address.a n2;
    public in.swiggy.android.commoninterfaces.a o2;
    public in.swiggy.android.commoninterfaces.d p0;
    public w p1;
    public dagger.a p2;
    public in.swiggy.android.dataencryption.userdetails.g q2;
    public in.swiggy.android.repositories.cart.interfaces.c r2;
    public in.swiggy.android.repositories.cart.interfaces.f s2;
    public dagger.a t2;
    public dagger.a u2;
    public dagger.a v2;
    public dagger.a w2;
    public com.google.net.cronet.okhttptransport.b x1;
    public in.swiggy.android.accounts.fragmentservices.impl.e x2;
    public in.swiggy.android.commons.utils.a y1;
    public in.swiggy.android.commonapp.providers.a y2;
    public in.swiggy.android.feature.loyalty.a z2;

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(CartLynxFragment.class, "requestCode", "getRequestCode()I", 0);
        q.f87457a.getClass();
        k3 = new k[]{mutablePropertyReference1Impl};
        j3 = new in.swiggy.android.commonapp.navigator.a(18);
        l3 = kotlinx.serialization.json.s.a(new in.swiggy.android.feature.menuv2.viewmodel.c(23));
    }

    public CartLynxFragment() {
        kotlin.properties.a.f87470a.getClass();
        this.S2 = kotlin.properties.a.a();
        this.U2 = true;
        this.W2 = new ArrayList();
        this.X2 = LazyKt.lazy(new a(this, 4));
        int i2 = Build.VERSION.SDK_INT;
        this.Y2 = i2 >= 33 ? new in.swiggy.android.permission.e(this, z.c("android.permission.POST_NOTIFICATIONS")) : null;
        this.Z2 = new in.swiggy.android.permission.e(this, z.c("android.permission.CALL_PHONE"));
        this.a3 = new in.swiggy.android.permission.e(this, z.c("android.permission.READ_CONTACTS"));
        this.b3 = new in.swiggy.android.permission.e(this, a0.j("android.permission.CAMERA", "android.permission.RECORD_AUDIO"));
        this.c3 = new in.swiggy.android.permission.e(this, z.c("android.permission.CAMERA"));
        this.d3 = new in.swiggy.android.permission.e(this, z.c("android.permission.RECORD_AUDIO"));
        this.e3 = new in.swiggy.android.permission.e(this, i2 >= 31 ? a0.j("android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION") : z.c("android.permission.ACCESS_FINE_LOCATION"));
        this.f3 = new in.swiggy.android.permission.e(this, z.c("android.permission.WRITE_EXTERNAL_STORAGE"));
        this.g3 = new io.reactivex.disposables.a();
    }

    public static final void t1(CartLynxFragment cartLynxFragment, ManageSwipeGestureRequestPayload manageSwipeGestureRequestPayload) {
        Integer b;
        if (Build.VERSION.SDK_INT < 29) {
            cartLynxFragment.getClass();
            return;
        }
        int iC = (int) (((in.swiggy.android.commons.utils.contextservice.b) cartLynxFragment.C1()).b.c() - (((manageSwipeGestureRequestPayload == null || (b = manageSwipeGestureRequestPayload.getB()) == null) ? 0 : b.intValue()) * ((in.swiggy.android.commons.utils.contextservice.b) cartLynxFragment.C1()).t()));
        SwiggyLynxWebView swiggyLynxWebView = cartLynxFragment.F2;
        if (swiggyLynxWebView != null) {
            swiggyLynxWebView.setSystemGestureExclusionRects(manageSwipeGestureRequestPayload != null ? Intrinsics.e(manageSwipeGestureRequestPayload.getF65090a(), Boolean.TRUE) : false ? z.c(new Rect(0, iC, ((in.swiggy.android.commons.utils.contextservice.b) cartLynxFragment.C1()).b.d(), ((in.swiggy.android.commons.utils.contextservice.b) cartLynxFragment.C1()).b.c())) : EmptyList.f87280a);
        }
    }

    public final ICartService A1() {
        ICartService cartService;
        String strO1 = O1();
        return (strO1 == null || (cartService = B1().getCartService(new CartServiceProviderContext(strO1, z1()))) == null) ? CartServiceProviderExtensionsKt.getLastInteractedCartService(B1(), E1(), z1()) : cartService;
    }

    public final ICartServiceProvider B1() {
        ICartServiceProvider iCartServiceProvider = this.b2;
        if (iCartServiceProvider != null) {
            return iCartServiceProvider;
        }
        Intrinsics.l("cartServiceProvider");
        throw null;
    }

    public final in.swiggy.android.commons.utils.contextservice.c C1() {
        in.swiggy.android.commons.utils.contextservice.c cVar = this.R;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.l("contextService");
        throw null;
    }

    public final IFeatureFlags D1() {
        IFeatureFlags iFeatureFlags = this.V1;
        if (iFeatureFlags != null) {
            return iFeatureFlags;
        }
        Intrinsics.l("featureFlags");
        throw null;
    }

    public final IFoodCartMetadataService E1() {
        IFoodCartMetadataService iFoodCartMetadataService = this.d2;
        if (iFoodCartMetadataService != null) {
            return iFoodCartMetadataService;
        }
        Intrinsics.l("foodCartMetadataService");
        throw null;
    }

    public final Map F1() {
        Map map = this.R2;
        if (map != null) {
            return map;
        }
        Intrinsics.l("headers");
        throw null;
    }

    public final in.swiggy.koordinates.compass.core.b H1() {
        in.swiggy.koordinates.compass.core.b bVar = this.X;
        if (bVar != null) {
            return bVar;
        }
        Intrinsics.l("locationContext");
        throw null;
    }

    public final in.swiggy.android.analytics.interfaces.a I1() {
        in.swiggy.android.analytics.interfaces.a aVar = this.Z;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("mSwiggyEventHandler");
        throw null;
    }

    public final g J1() {
        g gVar = this.A0;
        if (gVar != null) {
            return gVar;
        }
        Intrinsics.l("mSwiggyLynxInterface");
        throw null;
    }

    public final in.swiggy.android.swiggylynx.mixpanel.b L1() {
        return (in.swiggy.android.swiggylynx.mixpanel.b) this.X2.getF87262a();
    }

    @Override // in.swiggy.android.web.k
    public final LifecycleOwner M0() {
        return this;
    }

    public final in.swiggy.android.repositories.cart.interfaces.f M1() {
        in.swiggy.android.repositories.cart.interfaces.f fVar = this.s2;
        if (fVar != null) {
            return fVar;
        }
        Intrinsics.l("mroPrefetchService");
        throw null;
    }

    public final in.swiggy.android.analytics.newrelic.b N1() {
        in.swiggy.android.analytics.newrelic.b bVar = this.W;
        if (bVar != null) {
            return bVar;
        }
        Intrinsics.l("newrelicPerformanceUtils");
        throw null;
    }

    public final String O1() {
        String string;
        Bundle arguments = getArguments();
        if (arguments != null && (string = arguments.getString("selected_restaurant_id")) != null) {
            if (StringsKt.T(string)) {
                string = null;
            }
            if (string != null) {
                return string;
            }
        }
        List listP1 = P1();
        if (listP1 != null) {
            return (String) CollectionsKt.firstOrNull(listP1);
        }
        return null;
    }

    public final List P1() {
        List listE0;
        String string;
        ArrayList<String> stringArrayList;
        Bundle arguments = getArguments();
        if (arguments == null || (stringArrayList = arguments.getStringArrayList("selected_restaurant_ids")) == null) {
            listE0 = null;
        } else {
            ArrayList arrayList = new ArrayList(b0.q(stringArrayList, 10));
            for (String str : stringArrayList) {
                str.getClass();
                arrayList.add(StringsKt.u0(str).toString());
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : arrayList) {
                if (!StringsKt.T((String) obj)) {
                    arrayList2.add(obj);
                }
            }
            listE0 = CollectionsKt.E0(CollectionsKt.H0(arrayList2));
        }
        List list = listE0;
        if (list != null && !list.isEmpty()) {
            return listE0;
        }
        Bundle arguments2 = getArguments();
        if (arguments2 != null && (string = arguments2.getString("selected_restaurant_id")) != null) {
            if (StringsKt.T(string)) {
                string = null;
            }
            if (string != null) {
                return z.c(string);
            }
        }
        return null;
    }

    @Override // in.swiggy.android.swiggylynx.webviewclient.b
    /* JADX INFO: renamed from: Q0 */
    public final boolean getO2() {
        return false;
    }

    public final SharedPreferences Q1() {
        SharedPreferences sharedPreferences = this.S;
        if (sharedPreferences != null) {
            return sharedPreferences;
        }
        Intrinsics.l("sharedPreferences");
        throw null;
    }

    public final in.swiggy.android.instamart.repository.k R1() {
        in.swiggy.android.instamart.repository.k kVar = this.h2;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.l("storeIdRepository");
        throw null;
    }

    public final String S1() {
        String str = this.O2;
        if (str != null) {
            return str;
        }
        Intrinsics.l(PaymentConstants.URL);
        throw null;
    }

    public final in.swiggy.android.repositories.interfaces.a T1() {
        in.swiggy.android.repositories.interfaces.a aVar = this.U;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l(LogSubCategory.Action.USER);
        throw null;
    }

    public final in.swiggy.android.repositories.interfaces.b U1() {
        in.swiggy.android.repositories.interfaces.b bVar = this.c1;
        if (bVar != null) {
            return bVar;
        }
        Intrinsics.l("xpExperimentContext");
        throw null;
    }

    @Override // com.swiggy.lynx.webinterface.c
    public final void V(boolean z, String str, com.swiggy.lynx.plugin.core.showheader.f fVar, Function0 function0, Function0 function1) {
        str.getClass();
        function0.getClass();
        function1.getClass();
        x1().q(z, str, fVar, function0, function1);
    }

    @Override // in.swiggy.android.web.b
    /* JADX INFO: renamed from: V0 */
    public final boolean getE2() {
        FragmentActivity activity = getActivity();
        ViewCartLynxActivity viewCartLynxActivity = activity instanceof ViewCartLynxActivity ? (ViewCartLynxActivity) activity : null;
        if (viewCartLynxActivity != null) {
            return viewCartLynxActivity.T0().f();
        }
        return false;
    }

    public final boolean V1() {
        SwiggyLynxWebView swiggyLynxWebView;
        String url;
        String url2;
        if (this.O != null) {
            SwiggyLynxWebView swiggyLynxWebView2 = this.F2;
            if ((swiggyLynxWebView2 == null || (url2 = swiggyLynxWebView2.getUrl()) == null || !StringsKt.K(url2, "custom_back=true", false)) && ((swiggyLynxWebView = this.F2) == null || (url = swiggyLynxWebView.getUrl()) == null || !StringsKt.K(url, "play-game", false))) {
                SwiggyLynxWebView swiggyLynxWebView3 = this.F2;
                if (swiggyLynxWebView3 == null || !swiggyLynxWebView3.canGoBack()) {
                    if (j.D(1, Integer.valueOf(w1().F.getChildCount()))) {
                        x1().i();
                        FrameLayout frameLayout = w1().F;
                        Stack stack = this.N2;
                        frameLayout.removeView((View) stack.pop());
                        this.F2 = (SwiggyLynxWebView) stack.peek();
                        in.swiggy.android.swiggylynx.mixpanel.b bVarL1 = L1();
                        SwiggyLynxWebView swiggyLynxWebView4 = this.F2;
                        bVarL1.c(swiggyLynxWebView4 != null ? swiggyLynxWebView4.getUrl() : null);
                        return true;
                    }
                }
                return true;
            }
            if (j.O(Q1().getString("cart_lynx_enable_handle_back", "true"), false)) {
                boolean z = w1().D.getVisibility() == 0;
                boolean z2 = w1().z.getVisibility() == 0 || w1().A.getVisibility() == 0;
                if (!z && !z2) {
                    SwiggyLynxWebView swiggyLynxWebView5 = this.F2;
                    if (swiggyLynxWebView5 != null) {
                        swiggyLynxWebView5.evaluateJavascript("javascript: handleHardwareBack()", null);
                        return true;
                    }
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void W1(SwiggyLynxWebView swiggyLynxWebView) {
        String strJ;
        ArrayList arrayList;
        b bVar;
        b bVar2;
        b bVar3;
        b bVar4;
        CartLynxFragment cartLynxFragment = this;
        cartLynxFragment.N2.push(swiggyLynxWebView);
        cartLynxFragment.F2 = swiggyLynxWebView;
        if (swiggyLynxWebView != null) {
            swiggyLynxWebView.setNewrelicPerformanceUtils(cartLynxFragment.N1());
        }
        SwiggyLynxWebView swiggyLynxWebView2 = cartLynxFragment.F2;
        if (swiggyLynxWebView2 != null) {
            swiggyLynxWebView2.setViewUpdateHandler(cartLynxFragment);
        }
        ArrayList arrayList2 = new ArrayList();
        Set<SwiggyLynxPluginData> set = cartLynxFragment.Q2;
        if (set == null) {
            Intrinsics.l("plugins");
            throw null;
        }
        for (SwiggyLynxPluginData swiggyLynxPluginData : set) {
            if (swiggyLynxPluginData instanceof SwiggyLynxPluginData.SwiggyLynxCorePluginData) {
                SwiggyLynxPluginData.SwiggyLynxCorePluginData swiggyLynxCorePluginData = (SwiggyLynxPluginData.SwiggyLynxCorePluginData) swiggyLynxPluginData;
                SwiggyLynxWebView swiggyLynxWebView3 = cartLynxFragment.F2;
                Map b = swiggyLynxCorePluginData.getB();
                FragmentActivity activity = cartLynxFragment.getActivity();
                activity.getClass();
                AppCompatActivity appCompatActivity = (AppCompatActivity) activity;
                ArrayList arrayList3 = arrayList2;
                in.swiggy.android.deeplink.c cVar = cartLynxFragment.P;
                if (cVar == null) {
                    Intrinsics.l("deepLinkHandler");
                    throw null;
                }
                in.swiggy.android.repositories.interfaces.a aVarT1 = cartLynxFragment.T1();
                in.swiggy.koordinates.compass.core.b bVarH1 = cartLynxFragment.H1();
                in.swiggy.android.analytics.impl.a aVar = cartLynxFragment.c0;
                if (aVar == null) {
                    Intrinsics.l("mSwiggyEventLogger");
                    throw null;
                }
                SharedPreferences sharedPreferencesQ1 = cartLynxFragment.Q1();
                in.swiggy.android.commons.utils.contextservice.c cVarC1 = cartLynxFragment.C1();
                CartLynxFragment$initCorePlugin$plugin$1 cartLynxFragment$initCorePlugin$plugin$1 = new CartLynxFragment$initCorePlugin$plugin$1(cartLynxFragment);
                CartLynxFragment$initCorePlugin$plugin$2 cartLynxFragment$initCorePlugin$plugin$2 = new CartLynxFragment$initCorePlugin$plugin$2(cartLynxFragment);
                IFoodCartMetadataService iFoodCartMetadataServiceE1 = cartLynxFragment.E1();
                String str = cartLynxFragment.P2;
                String str2 = str != null ? str : "";
                CartLynxFragment$initCorePlugin$plugin$3 cartLynxFragment$initCorePlugin$plugin$3 = new CartLynxFragment$initCorePlugin$plugin$3(cartLynxFragment);
                String strS1 = cartLynxFragment.S1();
                in.swiggy.android.repositories.saveablecontexts.g gVar = cartLynxFragment.V;
                if (gVar == null) {
                    Intrinsics.l("userLocationManager");
                    throw null;
                }
                g gVarJ1 = cartLynxFragment.J1();
                in.swiggy.android.repositories.interfaces.b bVarU1 = cartLynxFragment.U1();
                in.swiggy.android.analytics.newrelic.b bVarN1 = cartLynxFragment.N1();
                com.google.net.cronet.okhttptransport.b bVar5 = cartLynxFragment.x1;
                if (bVar5 == null) {
                    Intrinsics.l("crossPollinationDataManager");
                    throw null;
                }
                in.swiggy.android.swiggylynx.state.b bVar6 = cartLynxFragment.C1;
                if (bVar6 == null) {
                    Intrinsics.l("stateManager");
                    throw null;
                }
                in.swiggy.android.commons.utils.a aVarV1 = cartLynxFragment.v1();
                FragmentActivity activity2 = cartLynxFragment.getActivity();
                activity2.getClass();
                LifecycleCoroutineScope lifecycleScope = LifecycleOwnerKt.getLifecycleScope((AppCompatActivity) activity2);
                in.swiggy.android.feature.ozone.a aVar2 = cartLynxFragment.Y1;
                if (aVar2 == null) {
                    Intrinsics.l("ozoneStorageManager");
                    throw null;
                }
                IFeatureFlags iFeatureFlagsD1 = cartLynxFragment.D1();
                CartLynxFragment$initCorePlugin$plugin$4 cartLynxFragment$initCorePlugin$plugin$4 = new CartLynxFragment$initCorePlugin$plugin$4(cartLynxFragment.x1());
                String appsFlyerUID = AppsFlyerLib.getInstance().getAppsFlyerUID(cartLynxFragment.requireContext());
                String strF = cartLynxFragment.R1().f(StoreType.PRIMARY);
                dagger.a aVar3 = cartLynxFragment.e1;
                if (aVar3 == null) {
                    Intrinsics.l("sessionRepository");
                    throw null;
                }
                s sVar = cartLynxFragment.i2;
                if (sVar == null) {
                    Intrinsics.l("launcherIconsUtility");
                    throw null;
                }
                c0 c0Var = cartLynxFragment.j2;
                if (c0Var == null) {
                    Intrinsics.l("swiggyDataSourceHandler");
                    throw null;
                }
                in.swiggy.android.commons.remoteConfig.a aVar4 = cartLynxFragment.k2;
                if (aVar4 == null) {
                    Intrinsics.l("remoteConfig");
                    throw null;
                }
                in.swiggy.android.searchresults.guidedsearch.d dVar = cartLynxFragment.m2;
                if (dVar == null) {
                    Intrinsics.l("r1FinalAddressUtil");
                    throw null;
                }
                in.swiggy.android.repositories.address.a aVar5 = cartLynxFragment.n2;
                if (aVar5 == null) {
                    Intrinsics.l("addressStore");
                    throw null;
                }
                in.swiggy.android.dataencryption.userdetails.g gVar2 = cartLynxFragment.q2;
                if (gVar2 == null) {
                    Intrinsics.l("userDetailsUseCase");
                    throw null;
                }
                in.swiggy.android.swiggylocation.base.a aVar6 = cartLynxFragment.A2;
                if (aVar6 == null) {
                    Intrinsics.l("addressPresentation");
                    throw null;
                }
                i iVar = new i(appCompatActivity, cVar, swiggyLynxWebView3, aVarT1, bVarH1, aVar, CartLynxFragment.class, sharedPreferencesQ1, cVarC1, null, this, cartLynxFragment$initCorePlugin$plugin$1, cartLynxFragment$initCorePlugin$plugin$2, iFoodCartMetadataServiceE1, str2, cartLynxFragment$initCorePlugin$plugin$3, strS1, cartLynxFragment.g3, gVar, "", "", "", gVarJ1, bVarU1, bVarN1, bVar5, bVar6, null, null, aVarV1, lifecycleScope, aVar2, iFeatureFlagsD1, strF, cartLynxFragment$initCorePlugin$plugin$4, b, null, appsFlyerUID, null, false, false, "", null, aVar3, sVar, cartLynxFragment.Y2, cartLynxFragment.Z2, cartLynxFragment.e3, c0Var, aVar4, dVar, cartLynxFragment.f3, aVar5, null, gVar2, aVar6, null, cartLynxFragment.R1(), cartLynxFragment.y1(), cartLynxFragment.M1(), cartLynxFragment.z1(), new a(cartLynxFragment, 8), null, 805306368, -2109732832);
                cartLynxFragment = this;
                arrayList3.add(iVar);
                FragmentActivity activity3 = cartLynxFragment.getActivity();
                activity3.getClass();
                AppCompatActivity appCompatActivity2 = (AppCompatActivity) activity3;
                SharedPreferences sharedPreferencesQ2 = cartLynxFragment.Q1();
                if (cartLynxFragment.p0 == null) {
                    Intrinsics.l("buildConfigDataProvider");
                    throw null;
                }
                arrayList3.add(new in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.socialshare.d(appCompatActivity2, sharedPreferencesQ2, "1487664751476151"));
                FragmentActivity activity4 = cartLynxFragment.getActivity();
                activity4.getClass();
                arrayList3.add(new in.swiggy.android.swiggylynx.plugin.addressplugin.d((AppCompatActivity) activity4, cartLynxFragment.H1(), cartLynxFragment.J1(), true, cartLynxFragment.X1(), cartLynxFragment.e3));
                FragmentActivity activity5 = cartLynxFragment.getActivity();
                AppCompatActivity appCompatActivity3 = activity5 instanceof AppCompatActivity ? (AppCompatActivity) activity5 : null;
                if (appCompatActivity3 != null) {
                    arrayList3.add(new in.swiggy.android.swiggylynx.plugin.contactsplugin.d(appCompatActivity3, cartLynxFragment.J1(), cartLynxFragment.a3, cartLynxFragment.I1()));
                }
                g gVarJ2 = cartLynxFragment.J1();
                FragmentActivity activity6 = cartLynxFragment.getActivity();
                activity6.getClass();
                arrayList3.add(new in.swiggy.android.swiggylynx.plugin.groupcart.b(gVarJ2, (AppCompatActivity) activity6));
                FragmentActivity fragmentActivityRequireActivity = cartLynxFragment.requireActivity();
                fragmentActivityRequireActivity.getClass();
                AppCompatActivity appCompatActivity4 = (AppCompatActivity) fragmentActivityRequireActivity;
                in.swiggy.android.deeplink.c cVar2 = cartLynxFragment.P;
                if (cVar2 == null) {
                    Intrinsics.l("deepLinkHandler");
                    throw null;
                }
                arrayList3.add(new in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.submitfeedback.d(appCompatActivity4, cVar2, new CartLynxFragment$initCorePlugin$2(cartLynxFragment)));
                in.swiggy.android.swiggylynx.plugin.tns.a aVar7 = in.swiggy.android.swiggylynx.plugin.tns.b.Companion;
                IFeatureFlags iFeatureFlagsD2 = cartLynxFragment.D1();
                SharedPreferences sharedPreferencesQ3 = cartLynxFragment.Q1();
                in.swiggy.koordinates.compass.core.b bVarH2 = cartLynxFragment.H1();
                in.swiggy.android.commons.utils.contextservice.c cVarC2 = cartLynxFragment.C1();
                aVar7.getClass();
                in.swiggy.android.swiggylynx.plugin.tns.c cVarA = in.swiggy.android.swiggylynx.plugin.tns.a.a(iFeatureFlagsD2, sharedPreferencesQ3, bVarH2, cVarC2);
                if (cVarA != null) {
                    arrayList3.add(cVarA);
                }
                in.swiggy.android.swiggylynx.plugin.addressSorting.d dVar2 = in.swiggy.android.swiggylynx.plugin.addressSorting.e.Companion;
                IFeatureFlags iFeatureFlagsD3 = cartLynxFragment.D1();
                in.swiggy.android.swiggylynx.plugin.addressSorting.c cVar3 = cartLynxFragment.W1;
                if (cVar3 == null) {
                    Intrinsics.l("addressSortingPluginMapper");
                    throw null;
                }
                dVar2.getClass();
                arrayList3.add(in.swiggy.android.swiggylynx.plugin.addressSorting.d.a(iFeatureFlagsD3, cVar3));
                FragmentActivity fragmentActivityRequireActivity2 = cartLynxFragment.requireActivity();
                fragmentActivityRequireActivity2.getClass();
                AppCompatActivity appCompatActivity5 = (AppCompatActivity) fragmentActivityRequireActivity2;
                g gVarJ3 = cartLynxFragment.J1();
                in.swiggy.android.repositories.interfaces.a aVarT2 = cartLynxFragment.T1();
                in.swiggy.android.swiggylynx.headers.b bVar7 = cartLynxFragment.Y;
                if (bVar7 == null) {
                    Intrinsics.l("defaultHeaders");
                    throw null;
                }
                arrayList3.add(new in.swiggy.android.swiggylynx.plugin.loginplugin.d(appCompatActivity5, gVarJ3, cartLynxFragment.g3, aVarT2, bVar7));
                arrayList3.add(new in.swiggy.android.swiggylynx.plugin.dynamicXPWP.a(cartLynxFragment.Q1(), cartLynxFragment.U1()));
                in.swiggy.android.feature.ozone.a aVar8 = cartLynxFragment.Y1;
                if (aVar8 == null) {
                    Intrinsics.l("ozoneStorageManager");
                    throw null;
                }
                in.swiggy.android.commons.ozone.a aVar9 = cartLynxFragment.Z1;
                if (aVar9 == null) {
                    Intrinsics.l("ozoneTokenFetchAndRefreshManager");
                    throw null;
                }
                FragmentActivity fragmentActivityRequireActivity3 = cartLynxFragment.requireActivity();
                fragmentActivityRequireActivity3.getClass();
                arrayList3.add(new in.swiggy.android.swiggylynx.plugin.ozone.d(aVar8, aVar9, (AppCompatActivity) fragmentActivityRequireActivity3));
                in.swiggy.android.cappingsdk.b bVar8 = cartLynxFragment.f2;
                if (bVar8 == null) {
                    Intrinsics.l("frequencyCappingHelper");
                    throw null;
                }
                arrayList3.add(new in.swiggy.android.swiggylynx.plugin.frequencyCapping.b(bVar8));
                io.reactivex.processors.a aVar10 = cartLynxFragment.g1;
                if (aVar10 == null) {
                    Intrinsics.l("quizFeedback");
                    throw null;
                }
                FragmentActivity fragmentActivityRequireActivity4 = cartLynxFragment.requireActivity();
                fragmentActivityRequireActivity4.getClass();
                arrayList3.add(new in.swiggy.android.swiggylynx.plugin.quizplugin.d(aVar10, (AppCompatActivity) fragmentActivityRequireActivity4, cartLynxFragment.D2, new a(cartLynxFragment, 9)));
                arrayList = arrayList3;
            } else {
                ArrayList arrayList4 = arrayList2;
                int i2 = 1;
                if (swiggyLynxPluginData instanceof SwiggyLynxPluginData.PaymentLynxPluginData) {
                    SwiggyLynxPluginData.PaymentLynxPluginData paymentLynxPluginData = (SwiggyLynxPluginData.PaymentLynxPluginData) swiggyLynxPluginData;
                    String f64931a = paymentLynxPluginData.getF64931a();
                    if (f64931a != null) {
                        cartLynxFragment.V2 = f64931a;
                    }
                    String f64931a2 = paymentLynxPluginData.getF64931a();
                    FragmentActivity activity7 = cartLynxFragment.getActivity();
                    activity7.getClass();
                    AppCompatActivity appCompatActivity6 = (AppCompatActivity) activity7;
                    in.swiggy.android.repositories.interfaces.a aVarT3 = cartLynxFragment.T1();
                    in.swiggy.android.analytics.newrelic.b bVarN2 = cartLynxFragment.N1();
                    SharedPreferences sharedPreferencesQ4 = cartLynxFragment.Q1();
                    in.swiggy.android.payment.utility.inappupi.a aVar11 = cartLynxFragment.T;
                    if (aVar11 == null) {
                        Intrinsics.l("inAppUPIManager");
                        throw null;
                    }
                    com.google.android.play.core.integrity.d dVar3 = cartLynxFragment.g2;
                    if (dVar3 == null) {
                        Intrinsics.l("juspayAnalyticsHandler");
                        throw null;
                    }
                    in.swiggy.android.swiggylynx.plugin.payment.juspayplugin.utility.e eVar = new in.swiggy.android.swiggylynx.plugin.payment.juspayplugin.utility.e(appCompatActivity6, aVarT3, bVarN2, sharedPreferencesQ4, aVar11, dVar3, cartLynxFragment.D1());
                    in.swiggy.android.analytics.newrelic.b bVarN3 = cartLynxFragment.N1();
                    if (cartLynxFragment.o2 == null) {
                        Intrinsics.l("kClassProvider");
                        throw null;
                    }
                    cartLynxFragment.X1();
                    SharedPreferences sharedPreferencesQ5 = cartLynxFragment.Q1();
                    io.reactivex.disposables.a aVar12 = cartLynxFragment.g3;
                    in.swiggy.android.swiggylynx.plugin.payment.amazonpayplugin.utility.c cVar4 = new in.swiggy.android.swiggylynx.plugin.payment.amazonpayplugin.utility.c(aVar12, cartLynxFragment, bVarN3, sharedPreferencesQ5);
                    in.swiggy.android.swiggylynx.plugin.payment.juspayplugin.d dVar4 = new in.swiggy.android.swiggylynx.plugin.payment.juspayplugin.d(cartLynxFragment.Q1(), eVar, aVar12);
                    SharedPreferences sharedPreferencesQ6 = cartLynxFragment.Q1();
                    in.swiggy.android.payment.utility.inappupi.a aVar13 = cartLynxFragment.T;
                    if (aVar13 == null) {
                        Intrinsics.l("inAppUPIManager");
                        throw null;
                    }
                    in.swiggy.android.swiggylynx.plugin.payment.juspayInAppUPI.d dVar5 = new in.swiggy.android.swiggylynx.plugin.payment.juspayInAppUPI.d(sharedPreferencesQ6, eVar, aVar13, aVar12);
                    FragmentActivity fragmentActivityRequireActivity5 = cartLynxFragment.requireActivity();
                    fragmentActivityRequireActivity5.getClass();
                    AppCompatActivity appCompatActivity7 = (AppCompatActivity) fragmentActivityRequireActivity5;
                    in.swiggy.android.repositories.cart.interfaces.cart.a cart = cartLynxFragment.A1().getCart();
                    cart.getClass();
                    in.swiggy.android.analytics.impl.a aVar14 = cartLynxFragment.c0;
                    if (aVar14 == null) {
                        Intrinsics.l("mSwiggyEventLogger");
                        throw null;
                    }
                    SharedPreferences sharedPreferencesQ7 = cartLynxFragment.Q1();
                    in.swiggy.android.analytics.newrelic.b bVarN4 = cartLynxFragment.N1();
                    in.swiggy.android.navigation.a aVar15 = cartLynxFragment.D2;
                    CartLynxFragment$initPaymentPlugin$paymentCorePlugin$1 cartLynxFragment$initPaymentPlugin$paymentCorePlugin$1 = new CartLynxFragment$initPaymentPlugin$paymentCorePlugin$1(cartLynxFragment);
                    in.swiggy.android.deeplink.c cVar5 = cartLynxFragment.P;
                    if (cVar5 == null) {
                        Intrinsics.l("deepLinkHandler");
                        throw null;
                    }
                    ICartServiceProvider iCartServiceProviderB1 = cartLynxFragment.B1();
                    String strS2 = cartLynxFragment.S1();
                    in.swiggy.android.repositories.interfaces.a aVarT4 = cartLynxFragment.T1();
                    in.swiggy.android.tejas.feature.irctc.a aVar16 = cartLynxFragment.U1;
                    if (aVar16 == null) {
                        Intrinsics.l("irctcDataProvider");
                        throw null;
                    }
                    in.swiggy.android.accounts.fragmentservices.impl.e eVar2 = cartLynxFragment.x2;
                    if (eVar2 == null) {
                        Intrinsics.l("giftingPostOrderHandler");
                        throw null;
                    }
                    CartLynxFragment$initPaymentPlugin$paymentCorePlugin$2 cartLynxFragment$initPaymentPlugin$paymentCorePlugin$2 = new CartLynxFragment$initPaymentPlugin$paymentCorePlugin$2(cartLynxFragment);
                    c0 c0Var2 = cartLynxFragment.j2;
                    if (c0Var2 == null) {
                        Intrinsics.l("swiggyDataSourceHandler");
                        throw null;
                    }
                    in.swiggy.android.swiggylynx.plugin.payment.paymentcoreplugin.d dVar6 = new in.swiggy.android.swiggylynx.plugin.payment.paymentcoreplugin.d(appCompatActivity7, f64931a2, cart, aVar12, aVar14, sharedPreferencesQ7, bVarN4, aVar15, cartLynxFragment$initPaymentPlugin$paymentCorePlugin$1, true, cVar5, this, null, null, null, eVar2, strS2, aVarT4, aVar16, c0Var2, iCartServiceProviderB1, null, cartLynxFragment$initPaymentPlugin$paymentCorePlugin$2, cartLynxFragment.v1(), cartLynxFragment.D1(), new CartLynxFragment$initPaymentPlugin$paymentCorePlugin$3(cartLynxFragment), 2125824);
                    SharedPreferences sharedPreferencesQ8 = Q1();
                    in.swiggy.android.analytics.newrelic.b bVarN5 = N1();
                    in.swiggy.android.base.services.uicomponent.a aVarX1 = X1();
                    in.swiggy.android.repositories.interfaces.b bVarU2 = U1();
                    FragmentActivity fragmentActivityRequireActivity6 = requireActivity();
                    fragmentActivityRequireActivity6.getClass();
                    LifecycleCoroutineScope lifecycleScope2 = LifecycleOwnerKt.getLifecycleScope(fragmentActivityRequireActivity6);
                    cartLynxFragment = this;
                    in.swiggy.android.swiggylynx.plugin.payment.upiplugin.d dVar7 = new in.swiggy.android.swiggylynx.plugin.payment.upiplugin.d(cartLynxFragment, sharedPreferencesQ8, bVarN5, true, aVarX1, bVarU2, lifecycleScope2);
                    cartLynxFragment.E2 = new in.swiggy.android.swiggylynx.plugin.payment.amazonpayplugin.b(cVar4, cartLynxFragment.Q1(), cartLynxFragment.N1());
                    in.swiggy.android.swiggylynx.plugin.payment.phonepeplugin.d dVar8 = new in.swiggy.android.swiggylynx.plugin.payment.phonepeplugin.d(cartLynxFragment, cartLynxFragment.N1(), true, cartLynxFragment.X1());
                    arrayList = arrayList4;
                    arrayList.add(dVar6);
                    arrayList.add(dVar7);
                    arrayList.add(dVar4);
                    arrayList.add(dVar5);
                    in.swiggy.android.swiggylynx.plugin.payment.amazonpayplugin.b bVar9 = cartLynxFragment.E2;
                    if (bVar9 == null) {
                        Intrinsics.l("amazonPayPlugin");
                        throw null;
                    }
                    arrayList.add(bVar9);
                    arrayList.add(dVar8);
                } else {
                    arrayList = arrayList4;
                    if (swiggyLynxPluginData instanceof SwiggyLynxPluginData.EmpathyLynxPluginData) {
                        arrayList.add(new in.swiggy.android.swiggylynx.plugin.restempathy.c(((SwiggyLynxPluginData.EmpathyLynxPluginData) swiggyLynxPluginData).getF64926a()));
                    } else if (swiggyLynxPluginData instanceof SwiggyLynxPluginData.CartLynxPluginData) {
                        SwiggyLynxPluginData.CartLynxPluginData cartLynxPluginData = (SwiggyLynxPluginData.CartLynxPluginData) swiggyLynxPluginData;
                        String f64923a = cartLynxPluginData.getF64923a();
                        if (f64923a != null) {
                            cartLynxFragment.V2 = f64923a;
                        }
                        String f64923a2 = cartLynxPluginData.getF64923a();
                        boolean zP = in.swiggy.android.widget.grid.rxcards.view.di.b.P(cartLynxFragment.D1());
                        Bundle arguments = cartLynxFragment.getArguments();
                        FlowContext flowContext = arguments != null ? (FlowContext) arguments.getParcelable("flowContext") : null;
                        FlowContext flowContext2 = flowContext != null ? flowContext : null;
                        if (zP) {
                            in.swiggy.android.foodcart.plugins.g gVar3 = (in.swiggy.android.foodcart.plugins.g) cartLynxFragment.M2.getF87262a();
                            FragmentActivity activity8 = cartLynxFragment.getActivity();
                            activity8.getClass();
                            AppCompatActivity appCompatActivity8 = (AppCompatActivity) activity8;
                            in.swiggy.android.base.services.uicomponent.a aVarX2 = cartLynxFragment.X1();
                            ICartOperationsService iCartOperationsService = cartLynxFragment.c2;
                            if (iCartOperationsService == null) {
                                Intrinsics.l("cartOperationsService");
                                throw null;
                            }
                            in.swiggy.android.repositories.interfaces.a aVarT5 = cartLynxFragment.T1();
                            in.swiggy.koordinates.compass.core.b bVarH3 = cartLynxFragment.H1();
                            SharedPreferences sharedPreferencesQ9 = cartLynxFragment.Q1();
                            CartLynxFragment$createCartPluginV2$1 cartLynxFragment$createCartPluginV2$1 = new CartLynxFragment$createCartPluginV2$1(cartLynxFragment);
                            in.swiggy.android.analytics.newrelic.b bVarN6 = cartLynxFragment.N1();
                            in.swiggy.android.analytics.interfaces.a aVarI1 = cartLynxFragment.I1();
                            in.swiggy.android.repositories.interfaces.b bVarU3 = cartLynxFragment.U1();
                            String strS3 = cartLynxFragment.S1();
                            g gVarJ4 = cartLynxFragment.J1();
                            in.swiggy.android.tejas.feature.irctc.a aVar17 = cartLynxFragment.U1;
                            if (aVar17 == null) {
                                Intrinsics.l("irctcDataProvider");
                                throw null;
                            }
                            CartLynxFragment$createCartPluginV2$2 cartLynxFragment$createCartPluginV2$2 = new CartLynxFragment$createCartPluginV2$2(cartLynxFragment.x1());
                            CartLynxFragment$createCartPluginV2$3 cartLynxFragment$createCartPluginV2$3 = new CartLynxFragment$createCartPluginV2$3(cartLynxFragment);
                            in.swiggy.android.foodcart.c cVarZ1 = cartLynxFragment.Z1();
                            in.swiggy.android.dogallery.ui.gallery.tab.a aVar18 = cVarZ1 == null ? null : new in.swiggy.android.dogallery.ui.gallery.tab.a(cVarZ1, i2);
                            final in.swiggy.android.foodcart.c cVarZ2 = cartLynxFragment.Z1();
                            if (cVarZ2 == null) {
                                bVar3 = 0;
                            } else {
                                final int i3 = 0;
                                bVar3 = new Function1() { // from class: in.swiggy.android.foodcart.fragments.b
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        int i4 = i3;
                                        in.swiggy.android.foodcart.c cVar6 = cVarZ2;
                                        String str3 = (String) obj;
                                        switch (i4) {
                                            case 0:
                                                in.swiggy.android.commonapp.navigator.a aVar19 = CartLynxFragment.j3;
                                                str3.getClass();
                                                cVar6.d(str3);
                                                break;
                                            default:
                                                in.swiggy.android.commonapp.navigator.a aVar20 = CartLynxFragment.j3;
                                                str3.getClass();
                                                cVar6.c1(str3);
                                                break;
                                        }
                                        return Unit.f87273a;
                                    }
                                };
                            }
                            final in.swiggy.android.foodcart.c cVarZ3 = cartLynxFragment.Z1();
                            if (cVarZ3 == null) {
                                bVar4 = 0;
                            } else {
                                final int i4 = 1;
                                bVar4 = new Function1() { // from class: in.swiggy.android.foodcart.fragments.b
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        int i5 = i4;
                                        in.swiggy.android.foodcart.c cVar6 = cVarZ3;
                                        String str3 = (String) obj;
                                        switch (i5) {
                                            case 0:
                                                in.swiggy.android.commonapp.navigator.a aVar19 = CartLynxFragment.j3;
                                                str3.getClass();
                                                cVar6.d(str3);
                                                break;
                                            default:
                                                in.swiggy.android.commonapp.navigator.a aVar20 = CartLynxFragment.j3;
                                                str3.getClass();
                                                cVar6.c1(str3);
                                                break;
                                        }
                                        return Unit.f87273a;
                                    }
                                };
                            }
                            IFeatureFlags iFeatureFlagsD4 = cartLynxFragment.D1();
                            dagger.a aVar19 = cartLynxFragment.u2;
                            if (aVar19 == null) {
                                Intrinsics.l("giftingCartService");
                                throw null;
                            }
                            dagger.a aVar20 = cartLynxFragment.t2;
                            if (aVar20 == null) {
                                Intrinsics.l("imCart");
                                throw null;
                            }
                            dagger.a aVar21 = cartLynxFragment.v2;
                            if (aVar21 == null) {
                                Intrinsics.l("giftingIMCartLocalStorage");
                                throw null;
                            }
                            dagger.a aVar22 = cartLynxFragment.w2;
                            if (aVar22 == null) {
                                Intrinsics.l("giftingCartState");
                                throw null;
                            }
                            arrayList.add(new in.swiggy.android.swiggylynx.plugin.cart.e(appCompatActivity8, aVarX2, iCartOperationsService, aVarT5, bVarH3, sharedPreferencesQ9, cartLynxFragment$createCartPluginV2$1, bVarN6, aVarI1, bVarU3, f64923a2, strS3, gVar3, gVarJ4, aVar17, cartLynxFragment$createCartPluginV2$2, cartLynxFragment$createCartPluginV2$3, aVar18, iFeatureFlagsD4, aVar19, aVar20, aVar21, aVar22, flowContext2, cartLynxFragment.y1(), cartLynxFragment.M1(), cartLynxFragment.E1(), cartLynxFragment.B1(), cartLynxFragment.O1(), cartLynxFragment.z1(), bVar3, bVar4));
                            cartLynxFragment.N1().a("web_cart_cart_plugin_in_use", p0.e(new Pair("cart_plugin_in_use", "CART_PLUGIN_V2")));
                        } else {
                            FragmentActivity activity9 = cartLynxFragment.getActivity();
                            activity9.getClass();
                            AppCompatActivity appCompatActivity9 = (AppCompatActivity) activity9;
                            in.swiggy.android.base.services.uicomponent.a aVarX3 = cartLynxFragment.X1();
                            in.swiggy.android.cartkit.interfaces.a aVar23 = (in.swiggy.android.cartkit.interfaces.a) cartLynxFragment.L2.getF87262a();
                            ICartOperationsService iCartOperationsService2 = cartLynxFragment.c2;
                            if (iCartOperationsService2 == null) {
                                Intrinsics.l("cartOperationsService");
                                throw null;
                            }
                            in.swiggy.android.repositories.interfaces.a aVarT6 = cartLynxFragment.T1();
                            in.swiggy.koordinates.compass.core.b bVarH4 = cartLynxFragment.H1();
                            in.swiggy.android.apputils.e eVar3 = cartLynxFragment.Q;
                            if (eVar3 == null) {
                                Intrinsics.l("deepLinkHandlerUtil");
                                throw null;
                            }
                            SharedPreferences sharedPreferencesQ10 = cartLynxFragment.Q1();
                            CartLynxFragment$initCartPlugin$plugin$1 cartLynxFragment$initCartPlugin$plugin$1 = new CartLynxFragment$initCartPlugin$plugin$1(cartLynxFragment);
                            in.swiggy.android.analytics.newrelic.b bVarN7 = cartLynxFragment.N1();
                            in.swiggy.android.analytics.interfaces.a aVarI2 = cartLynxFragment.I1();
                            in.swiggy.android.repositories.interfaces.b bVarU4 = cartLynxFragment.U1();
                            String strS4 = cartLynxFragment.S1();
                            com.moengage.core.internal.repository.e eVar4 = cartLynxFragment.X1;
                            if (eVar4 == null) {
                                Intrinsics.l("addressEntryPoints");
                                throw null;
                            }
                            g gVarJ5 = cartLynxFragment.J1();
                            in.swiggy.android.tejas.feature.irctc.a aVar24 = cartLynxFragment.U1;
                            if (aVar24 == null) {
                                Intrinsics.l("irctcDataProvider");
                                throw null;
                            }
                            IFeatureFlags iFeatureFlagsD5 = cartLynxFragment.D1();
                            CartLynxFragment$initCartPlugin$plugin$2 cartLynxFragment$initCartPlugin$plugin$2 = new CartLynxFragment$initCartPlugin$plugin$2(cartLynxFragment.x1());
                            CartLynxFragment$initCartPlugin$plugin$3 cartLynxFragment$initCartPlugin$plugin$3 = new CartLynxFragment$initCartPlugin$plugin$3(cartLynxFragment);
                            in.swiggy.android.foodcart.c cVarZ4 = cartLynxFragment.Z1();
                            in.swiggy.android.dogallery.ui.gallery.tab.a aVar25 = cVarZ4 == null ? null : new in.swiggy.android.dogallery.ui.gallery.tab.a(cVarZ4, 1);
                            final in.swiggy.android.foodcart.c cVarZ5 = cartLynxFragment.Z1();
                            if (cVarZ5 == null) {
                                bVar = 0;
                            } else {
                                final int i5 = 0;
                                bVar = new Function1() { // from class: in.swiggy.android.foodcart.fragments.b
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        int i6 = i5;
                                        in.swiggy.android.foodcart.c cVar6 = cVarZ5;
                                        String str3 = (String) obj;
                                        switch (i6) {
                                            case 0:
                                                in.swiggy.android.commonapp.navigator.a aVar110 = CartLynxFragment.j3;
                                                str3.getClass();
                                                cVar6.d(str3);
                                                break;
                                            default:
                                                in.swiggy.android.commonapp.navigator.a aVar26 = CartLynxFragment.j3;
                                                str3.getClass();
                                                cVar6.c1(str3);
                                                break;
                                        }
                                        return Unit.f87273a;
                                    }
                                };
                            }
                            final in.swiggy.android.foodcart.c cVarZ6 = cartLynxFragment.Z1();
                            if (cVarZ6 == null) {
                                bVar2 = 0;
                            } else {
                                final int i6 = 1;
                                bVar2 = new Function1() { // from class: in.swiggy.android.foodcart.fragments.b
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        int i7 = i6;
                                        in.swiggy.android.foodcart.c cVar6 = cVarZ6;
                                        String str3 = (String) obj;
                                        switch (i7) {
                                            case 0:
                                                in.swiggy.android.commonapp.navigator.a aVar110 = CartLynxFragment.j3;
                                                str3.getClass();
                                                cVar6.d(str3);
                                                break;
                                            default:
                                                in.swiggy.android.commonapp.navigator.a aVar26 = CartLynxFragment.j3;
                                                str3.getClass();
                                                cVar6.c1(str3);
                                                break;
                                        }
                                        return Unit.f87273a;
                                    }
                                };
                            }
                            dagger.a aVar26 = cartLynxFragment.u2;
                            if (aVar26 == null) {
                                Intrinsics.l("giftingCartService");
                                throw null;
                            }
                            dagger.a aVar27 = cartLynxFragment.t2;
                            if (aVar27 == null) {
                                Intrinsics.l("imCart");
                                throw null;
                            }
                            dagger.a aVar28 = cartLynxFragment.v2;
                            if (aVar28 == null) {
                                Intrinsics.l("giftingIMCartLocalStorage");
                                throw null;
                            }
                            dagger.a aVar29 = cartLynxFragment.w2;
                            if (aVar29 == null) {
                                Intrinsics.l("giftingCartState");
                                throw null;
                            }
                            arrayList.add(new in.swiggy.android.foodcart.plugins.f(appCompatActivity9, aVarX3, aVar23, iCartOperationsService2, aVarT6, bVarH4, eVar3, sharedPreferencesQ10, cartLynxFragment$initCartPlugin$plugin$1, bVarN7, aVarI2, bVarU4, f64923a2, strS4, eVar4, gVarJ5, aVar24, cartLynxFragment$initCartPlugin$plugin$2, cartLynxFragment$initCartPlugin$plugin$3, aVar25, aVar26, aVar27, aVar28, aVar29, flowContext2, cartLynxFragment.y1(), cartLynxFragment.M1(), cartLynxFragment.E1(), cartLynxFragment.B1(), cartLynxFragment.O1(), cartLynxFragment.z1(), bVar, bVar2, iFeatureFlagsD5));
                            cartLynxFragment.N1().a("web_cart_cart_plugin_in_use", p0.e(new Pair("cart_plugin_in_use", "CART_PLUGIN")));
                        }
                    } else if (swiggyLynxPluginData instanceof SwiggyLynxPluginData.IrctcPluginData) {
                        in.swiggy.android.tejas.feature.irctc.a aVar30 = cartLynxFragment.U1;
                        if (aVar30 == null) {
                            Intrinsics.l("irctcDataProvider");
                            throw null;
                        }
                        CartLynxFragment$initialisePlugins$1$3 cartLynxFragment$initialisePlugins$1$3 = new CartLynxFragment$initialisePlugins$1$3(cartLynxFragment);
                        CartLynxFragment$initialisePlugins$1$4 cartLynxFragment$initialisePlugins$1$4 = new CartLynxFragment$initialisePlugins$1$4(cartLynxFragment);
                        LayoutInflater.Factory activity10 = cartLynxFragment.getActivity();
                        arrayList.add(new in.swiggy.android.swiggylynx.plugin.irctcplugin.d(aVar30, cartLynxFragment$initialisePlugins$1$3, cartLynxFragment$initialisePlugins$1$4, activity10 instanceof in.swiggy.android.pnrscan_kit.b ? (in.swiggy.android.pnrscan_kit.b) activity10 : null));
                    } else if (swiggyLynxPluginData instanceof SwiggyLynxPluginData.MenuListPluginData) {
                        arrayList.add(new in.swiggy.android.swiggylynx.plugin.menulistplugin.c(cartLynxFragment.J1()));
                    } else if (swiggyLynxPluginData instanceof SwiggyLynxPluginData.AppScannerPluginData) {
                        PackageManager packageManager = cartLynxFragment.requireActivity().getPackageManager();
                        packageManager.getClass();
                        arrayList.add(y.p(packageManager));
                    }
                }
            }
            arrayList2 = arrayList;
        }
        ArrayList arrayList5 = arrayList2;
        String str3 = "";
        SwiggyLynxWebView swiggyLynxWebView4 = cartLynxFragment.F2;
        if (swiggyLynxWebView4 != null) {
            com.swiggy.lynx.plugin.a[] aVarArr = (com.swiggy.lynx.plugin.a[]) arrayList5.toArray(new com.swiggy.lynx.plugin.a[0]);
            swiggyLynxWebView4.setPlugins((com.swiggy.lynx.plugin.a[]) Arrays.copyOf(aVarArr, aVarArr.length));
        }
        SwiggyLynxWebView swiggyLynxWebView5 = cartLynxFragment.F2;
        if (swiggyLynxWebView5 != null) {
            swiggyLynxWebView5.setWhiteListedDomains(new ArrayList(cartLynxFragment.x1().h().getF65939a()));
        }
        if (cartLynxFragment.Z1() != null) {
            SwiggyLynxWebView swiggyLynxWebView6 = cartLynxFragment.F2;
            if (swiggyLynxWebView6 != null) {
                swiggyLynxWebView6.setBackgroundColor(0);
            }
            cartLynxFragment.w1().f10142e.setBackgroundColor(0);
            cartLynxFragment.w1().F.setBackgroundColor(0);
        }
        LayoutInflater.Factory activity11 = cartLynxFragment.getActivity();
        in.swiggy.android.commonsui.ui.service.a aVar31 = activity11 instanceof in.swiggy.android.commonsui.ui.service.a ? (in.swiggy.android.commonsui.ui.service.a) activity11 : null;
        SwiggyLynxWebView swiggyLynxWebView7 = cartLynxFragment.F2;
        if (swiggyLynxWebView7 != null) {
            d0 d0VarE = swiggyLynxWebView != null ? in.swiggy.android.widget.griddishfirst.view.di.a.E(swiggyLynxWebView) : null;
            Context applicationContext = cartLynxFragment.requireContext().getApplicationContext();
            SharedPreferences sharedPreferencesQ11 = cartLynxFragment.Q1();
            in.swiggy.android.repositories.interfaces.b bVarU5 = cartLynxFragment.U1();
            in.swiggy.android.commons.utils.gson.c cVarT = m.t();
            cVarT.getClass();
            OkHttpClient okHttpClient = cartLynxFragment.A1;
            if (okHttpClient == null) {
                Intrinsics.l("okhttp");
                throw null;
            }
            in.swiggy.android.commons.utils.contextservice.c cVarC3 = cartLynxFragment.C1();
            in.swiggy.android.analytics.newrelic.b bVarN8 = cartLynxFragment.N1();
            in.swiggy.android.repositories.cart.interfaces.cart.a cart2 = cartLynxFragment.A1().getCart();
            if (cart2 == null || (strJ = cart2.j()) == null) {
                strJ = str3;
            }
            Pair pair = new Pair("cartSource", strJ);
            String value = cartLynxFragment.D1().getValue("cart_page_preheat");
            HashMap mapE = p0.e(pair, new Pair("cart_page_preheat", value != null ? value : ""));
            dagger.a aVar32 = cartLynxFragment.p2;
            if (aVar32 == null) {
                Intrinsics.l("webNativeNetworkingAdapter");
                throw null;
            }
            Object obj = aVar32.get();
            obj.getClass();
            e eVar5 = new e(cartLynxFragment, d0VarE, applicationContext, sharedPreferencesQ11, bVarU5, cVarT, okHttpClient, cVarC3, bVarN8, mapE, (in.swiggy.android.swiggylynx.network.b) obj, cartLynxFragment.D1(), aVar31);
            cartLynxFragment.H2 = eVar5;
            swiggyLynxWebView7.setWebViewClient(eVar5);
        }
        if (swiggyLynxWebView != 0) {
            swiggyLynxWebView.setWebChromeClient(cartLynxFragment.u1());
        }
        SwiggyLynxWebView swiggyLynxWebView8 = cartLynxFragment.F2;
        if (swiggyLynxWebView8 != null) {
            c cVar6 = new c(swiggyLynxWebView8, cartLynxFragment);
            WeakHashMap weakHashMap = x0.f10008a;
            o0.m(swiggyLynxWebView8, cVar6);
            swiggyLynxWebView8.requestApplyInsets();
        }
    }

    public final in.swiggy.android.base.services.uicomponent.a X1() {
        Fragment parentFragment = getParentFragment();
        while (true) {
            if (parentFragment == null) {
                LayoutInflater.Factory activity = getActivity();
                in.swiggy.android.base.services.uicomponent.a aVar = activity instanceof in.swiggy.android.base.services.uicomponent.a ? (in.swiggy.android.base.services.uicomponent.a) activity : null;
                if (aVar != null) {
                    return aVar;
                }
                defpackage.e.f("CartLynxFragment host Activity or parent Fragment must implement SwiggyUIComponent");
                return null;
            }
            in.swiggy.android.base.services.uicomponent.a aVar2 = parentFragment instanceof in.swiggy.android.base.services.uicomponent.a ? (in.swiggy.android.base.services.uicomponent.a) parentFragment : null;
            if (aVar2 != null) {
                return aVar2;
            }
            parentFragment = parentFragment.getParentFragment();
        }
    }

    public final in.swiggy.android.foodcart.c Z1() {
        Fragment parentFragment = getParentFragment();
        while (true) {
            if (parentFragment == null) {
                LayoutInflater.Factory activity = getActivity();
                if (activity instanceof in.swiggy.android.foodcart.c) {
                    return (in.swiggy.android.foodcart.c) activity;
                }
                return null;
            }
            in.swiggy.android.foodcart.c cVar = parentFragment instanceof in.swiggy.android.foodcart.c ? (in.swiggy.android.foodcart.c) parentFragment : null;
            if (cVar != null) {
                return cVar;
            }
            parentFragment = parentFragment.getParentFragment();
        }
    }

    @Override // in.swiggy.android.web.k
    public final in.swiggy.android.permission.d b0() {
        return this.c3;
    }

    @Override // in.swiggy.android.swiggylynx.webviewclient.b
    public final void b1(boolean z) {
        x1().u(z);
    }

    @Override // in.swiggy.android.web.b
    public final HashMap d0() {
        FragmentActivity activity = getActivity();
        ViewCartLynxActivity viewCartLynxActivity = activity instanceof ViewCartLynxActivity ? (ViewCartLynxActivity) activity : null;
        if (viewCartLynxActivity != null) {
            return viewCartLynxActivity.T0().a();
        }
        return null;
    }

    @Override // in.swiggy.android.swiggylynx.ui.c
    public final void e0() {
        x1().a();
    }

    @Override // in.swiggy.android.web.k
    public final in.swiggy.android.permission.d f0() {
        return this.Z2;
    }

    @Override // in.swiggy.android.web.b
    /* JADX INFO: renamed from: h1 */
    public final boolean getC2() {
        FragmentActivity activity = getActivity();
        ViewCartLynxActivity viewCartLynxActivity = activity instanceof ViewCartLynxActivity ? (ViewCartLynxActivity) activity : null;
        if (viewCartLynxActivity != null) {
            return viewCartLynxActivity.T0().e();
        }
        return true;
    }

    @Override // in.swiggy.android.swiggylynx.webviewclient.b
    public final void i(boolean z) {
        FragmentActivity activity = getActivity();
        ViewCartLynxActivity viewCartLynxActivity = activity instanceof ViewCartLynxActivity ? (ViewCartLynxActivity) activity : null;
        if (viewCartLynxActivity != null) {
            viewCartLynxActivity.T0().c(z);
        }
    }

    @Override // in.swiggy.android.perfkit.jankstats.f
    public final String j() {
        return h.a("cart");
    }

    @Override // in.swiggy.android.swiggylynx.webviewclient.b
    public final void n1(boolean z) {
        FragmentActivity activity = getActivity();
        ViewCartLynxActivity viewCartLynxActivity = activity instanceof ViewCartLynxActivity ? (ViewCartLynxActivity) activity : null;
        if (viewCartLynxActivity != null) {
            viewCartLynxActivity.T0().d(z);
        }
    }

    @Override // in.swiggy.android.web.k
    public final HashMap o() {
        return x1().g();
    }

    @Override // in.swiggy.android.swiggylynx.webviewclient.b
    public final void o0(String str) {
        L1().c(str);
        Lazy lazy = this.J2;
        in.swiggy.android.swiggylynx.utils.j jVar = (in.swiggy.android.swiggylynx.utils.j) lazy.getF87262a();
        SwiggyLynxWebView swiggyLynxWebView = this.F2;
        if (jVar.d(swiggyLynxWebView != null ? swiggyLynxWebView.getUrl() : null)) {
            ((in.swiggy.android.swiggylynx.utils.j) lazy.getF87262a()).a();
        } else {
            ((in.swiggy.android.swiggylynx.utils.j) lazy.getF87262a()).c();
        }
    }

    @Override // in.swiggy.android.swiggylynx.webviewclient.b
    public final void o1(String str) {
        L1().c(str);
        String str2 = this.i3;
        if (str2 != null) {
            in.swiggy.android.nux.loginlimit.h.R(5, this.F2, str2);
        }
        in.swiggy.android.foodcart.c cVarZ1 = Z1();
        if (cVarZ1 != null) {
            cVarZ1.l0();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onActivityResult(int i2, int i3, Intent intent) {
        if (this.a2 != null) {
            x1().k(i2, i3, intent);
        }
        in.swiggy.android.swiggylynx.webchromeclient.c cVar = this.I2;
        if (cVar != null) {
            cVar.a(i2, i3, intent);
        }
        super.onActivityResult(i2, i3, intent);
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        String name;
        layoutInflater.getClass();
        try {
            androidx.databinding.z zVarD = androidx.databinding.h.d(layoutInflater.cloneInContext(new ContextThemeWrapper(getActivity(), in.swiggy.android.swiggylynx.h.LynxTheme)), in.swiggy.android.foodcart.j.fragment_cart_lynx, viewGroup, false, null);
            zVarD.getClass();
            in.swiggy.android.foodcart.databinding.b bVar = (in.swiggy.android.foodcart.databinding.b) zVarD;
            bVar.getClass();
            this.O = bVar;
            return w1().f10142e;
        } catch (Throwable th) {
            if (CartLynxFragment.class.isAnonymousClass()) {
                name = CartLynxFragment.class.getName();
                if (name.length() > 23) {
                    name = name.substring(name.length() - 23, name.length());
                }
            } else {
                name = "CartLynxFragment";
            }
            in.swiggy.android.commons.utils.w.l(name, th);
            this.G2 = true;
            View viewInflate = getLayoutInflater().inflate(in.swiggy.android.swiggylynx.f.lynx_error_view_layout, viewGroup, false);
            viewInflate.getClass();
            this.h3 = (ErrorViewV2) viewInflate.findViewById(in.swiggy.android.foodcart.i.errorContainerControllerV2);
            return viewInflate;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        this.g3.dispose();
        SwiggyLynxWebView swiggyLynxWebView = this.F2;
        if (swiggyLynxWebView != null) {
            swiggyLynxWebView.destroy();
        }
        e eVar = this.H2;
        if (eVar != null) {
            eVar.k();
        }
        super.onDestroy();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() {
        L1().a(null);
        this.g3.dispose();
        SwiggyLynxWebView swiggyLynxWebView = this.F2;
        if (swiggyLynxWebView != null) {
            swiggyLynxWebView.c();
        }
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() {
        String name;
        super.onResume();
        try {
            I1().p(I1().t("web_view", "LYNX_CART_FRAGMENT", this.O2 != null ? S1() : "", 9999));
        } catch (Exception e2) {
            if (LynxActivity.Companion.getClass().isAnonymousClass()) {
                name = in.swiggy.android.swiggylynx.ui.h.class.getName();
                if (name.length() > 23) {
                    name = name.substring(name.length() - 23, name.length());
                }
            } else {
                name = in.swiggy.android.swiggylynx.ui.h.class.getSimpleName();
                if (name.length() > 23) {
                    name = name.substring(0, 23);
                }
            }
            in.swiggy.android.commons.utils.w.l(name, e2);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        String name;
        view.getClass();
        super.onViewCreated(view, bundle);
        try {
            Context applicationContext = requireContext().getApplicationContext();
            applicationContext.getClass();
            init(applicationContext);
        } catch (Exception e2) {
            this.G2 = true;
            this.h3 = w1().A;
            if (CartLynxFragment.class.isAnonymousClass()) {
                name = CartLynxFragment.class.getName();
                if (name.length() > 23) {
                    name = name.substring(name.length() - 23, name.length());
                }
            } else {
                name = "CartLynxFragment";
            }
            in.swiggy.android.commons.utils.w.l(name, e2);
        }
        if (this.G2) {
            x1().s(this.h3);
            return;
        }
        in.swiggy.android.feature.loyalty.a aVar = this.z2;
        if (aVar == null) {
            Intrinsics.l("loyaltyStore");
            throw null;
        }
        aVar.a();
        Bundle arguments = getArguments();
        if (arguments != null) {
            x1().l(arguments);
        }
        ((in.swiggy.android.swiggylynx.utils.j) this.J2.getF87262a()).b(getActivity(), in.swiggy.android.swiggylynx.utils.g.f66059a);
        W1(w1().x);
        com.swiggy.lynx.webinterface.b.a(this, S1(), F1(), 252);
        x1().j();
        in.swiggy.android.swiggylynx.state.b bVar = this.C1;
        if (bVar == null) {
            Intrinsics.l("stateManager");
            throw null;
        }
        if (bVar.c(getArguments())) {
            x1().o();
        }
        in.swiggy.android.swiggyats.a aVar2 = this.T1;
        if (aVar2 == null) {
            Intrinsics.l("atsService");
            throw null;
        }
        if (aVar2.f64714e != null) {
            x.e(this.F2);
        }
        n.w(LifecycleOwnerKt.getLifecycleScope(this), null, null, new CartLynxFragment$observeMatchState$1(this, null), 3);
        x1().p(((in.swiggy.android.dependencyconfig.d) v1()).a());
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00f1  */
    @Override // com.swiggy.lynx.webinterface.c
    public final void u0(String str, Map map, boolean z, boolean z2, boolean z3, String str2) {
        boolean z4;
        int i2;
        WebSettings settings;
        String name;
        str.getClass();
        map.getClass();
        if (z) {
            Context applicationContext = requireContext().getApplicationContext();
            applicationContext.getClass();
            SwiggyLynxWebView swiggyLynxWebView = new SwiggyLynxWebView(applicationContext);
            w1().F.addView(swiggyLynxWebView);
            this.F2 = swiggyLynxWebView;
            W1(swiggyLynxWebView);
            SharedPreferences sharedPreferencesQ1 = Q1();
            Context contextRequireContext = requireContext();
            contextRequireContext.getClass();
            com.bumptech.glide.d.T(contextRequireContext, sharedPreferencesQ1);
        }
        boolean z5 = this.U2;
        Map mapK = this.T2;
        if (z5) {
            if (mapK == null) {
                Intrinsics.l("headersFromIntent");
                throw null;
            }
            in.swiggy.android.swiggylynx.headers.b bVar = this.Y;
            if (bVar == null) {
                Intrinsics.l("defaultHeaders");
                throw null;
            }
            mapK = p0.k(mapK, in.swiggy.android.swiggylynx.headers.b.a(bVar, AppsFlyerLib.getInstance().getAppsFlyerUID(requireContext()), null, z1(), 2));
        } else if (mapK == null) {
            Intrinsics.l("headersFromIntent");
            throw null;
        }
        this.R2 = mapK;
        LinkedHashMap linkedHashMapK = p0.k(F1(), map);
        L1().c(str);
        WhitelistedDeeplinkDomainConfig whitelistedDeeplinkDomainConfigH = x1().h();
        String strA = k.a.A(str);
        if (strA.equals("invalid")) {
            if (CartLynxFragment.class.isAnonymousClass()) {
                name = CartLynxFragment.class.getName();
                if (name.length() > 23) {
                    name = name.substring(name.length() - 23, name.length());
                }
            } else {
                name = "CartLynxFragment";
            }
            in.swiggy.android.commons.utils.w.l(name, new IllegalHostException(str));
        }
        Bundle arguments = getArguments();
        if (Intrinsics.e(arguments != null ? arguments.getString("source_screen") : null, "deeplink")) {
            z4 = true;
        } else {
            Bundle arguments2 = getArguments();
            if (Intrinsics.e(arguments2 != null ? arguments2.getString("source_screen") : null, "login")) {
                z4 = true;
            } else {
                z4 = false;
            }
        }
        if ((in.swiggy.android.commons.utils.c.I(str, whitelistedDeeplinkDomainConfigH.getF65939a(), new in.swiggy.android.feature.menuv2.viewmodel.c(21)) || !z4) && !strA.equals("invalid")) {
            in.swiggy.android.repositories.interfaces.a aVarT1 = T1();
            in.swiggy.android.commons.utils.contextservice.c cVarC1 = C1();
            in.swiggy.koordinates.compass.core.b bVarH1 = H1();
            String str3 = this.P2;
            if (str3 == null) {
                str3 = "";
            }
            in.swiggy.android.repositories.interfaces.b bVarU1 = U1();
            String str4 = str3;
            SharedPreferences sharedPreferencesQ2 = Q1();
            IFeatureFlags iFeatureFlagsD1 = D1();
            String cartAddressId$default = IFoodCartMetadataService.getCartAddressId$default(E1(), null, 1, null);
            SwiggyLynxWebView swiggyLynxWebView2 = this.F2;
            in.swiggy.android.commons.utils.a aVarV1 = v1();
            in.swiggy.android.feature.ozone.a aVar = this.Y1;
            if (aVar == null) {
                Intrinsics.l("ozoneStorageManager");
                throw null;
            }
            String strF = R1().f(StoreType.PRIMARY);
            CartLynxFragment$loadUrl$1 cartLynxFragment$loadUrl$1 = new CartLynxFragment$loadUrl$1(x1());
            Set set = this.Q2;
            if (set == null) {
                Intrinsics.l("plugins");
                throw null;
            }
            Map mapD = in.swiggy.android.swiggylynx.ui.w.d(set);
            String appsFlyerUID = AppsFlyerLib.getInstance().getAppsFlyerUID(requireContext());
            AppType appTypeA = ((in.swiggy.android.dependencyconfig.d) v1()).a();
            in.swiggy.android.commons.remoteConfig.a aVar2 = this.k2;
            if (aVar2 == null) {
                Intrinsics.l("remoteConfig");
                throw null;
            }
            String strValueOf = String.valueOf(com.payu.crashlogger.e.B(aVar2));
            in.swiggy.android.searchresults.guidedsearch.d dVar = this.m2;
            if (dVar == null) {
                Intrinsics.l("r1FinalAddressUtil");
                throw null;
            }
            String strValueOf2 = String.valueOf(dVar.e());
            in.swiggy.android.repositories.address.a aVar3 = this.n2;
            if (aVar3 == null) {
                Intrinsics.l("addressStore");
                throw null;
            }
            in.swiggy.android.swiggylocation.base.a aVar4 = this.A2;
            if (aVar4 == null) {
                Intrinsics.l("addressPresentation");
                throw null;
            }
            in.swiggy.android.swiggylynx.ui.w.b(str, aVarT1, cVarC1, bVarH1, str4, bVarU1, sharedPreferencesQ2, iFeatureFlagsD1, cartAddressId$default, swiggyLynxWebView2, aVarV1, aVar, v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, strF, cartLynxFragment$loadUrl$1, mapD, appsFlyerUID, null, null, null, appTypeA, strValueOf, strValueOf2, aVar3, null, aVar4, null, R1(), y1(), M1(), z1(), 168034304);
            SwiggyLynxWebView swiggyLynxWebView3 = this.F2;
            g gVarJ1 = J1();
            ICartService iCartServiceA1 = A1();
            IFeatureFlags iFeatureFlagsD2 = D1();
            in.swiggy.android.swiggylynx.plugin.dinersCart.g gVar = this.C0;
            if (gVar == null) {
                Intrinsics.l("dinersCartStorage");
                throw null;
            }
            in.swiggy.android.analytics.newrelic.b bVarN1 = N1();
            androidx.camera.view.c cVar = this.B2;
            if (cVar == null) {
                Intrinsics.l("imLynxUtils");
                throw null;
            }
            in.swiggy.android.repositories.cart.interfaces.c cVarY1 = y1();
            in.swiggy.android.repositories.cart.interfaces.f fVarM1 = M1();
            String strO1 = O1();
            String strZ1 = z1();
            in.swiggy.android.foodcart.plugins.g gVar2 = (in.swiggy.android.foodcart.plugins.g) this.M2.getF87262a();
            FragmentActivity activity = getActivity();
            u.a(swiggyLynxWebView3, gVarJ1, iCartServiceA1, iFeatureFlagsD2, gVar, bVarN1, cVar, cVarY1, fVarM1, null, strO1, strZ1, gVar2, activity != null ? activity.getPackageManager() : null, Q1(), 512);
            SwiggyLynxWebView swiggyLynxWebView4 = this.F2;
            if (swiggyLynxWebView4 != null && (settings = swiggyLynxWebView4.getSettings()) != null) {
                settings.setMediaPlaybackRequiresUserGesture(false);
            }
            SwiggyLynxWebView swiggyLynxWebView5 = this.F2;
            if (swiggyLynxWebView5 != null) {
                swiggyLynxWebView5.setWebChromeClient(u1());
            }
            SwiggyLynxWebView swiggyLynxWebView6 = this.F2;
            if (swiggyLynxWebView6 != null) {
                SwiggyLynxWebView.Companion.getClass();
                swiggyLynxWebView6.f(str, in.swiggy.android.swiggylynx.ui.z.a(linkedHashMapK), z2);
            }
            I1().a(I1().g("web_view", "LYNX_CART_FRAGMENT", str, "-"));
            i2 = 5;
        } else if (whitelistedDeeplinkDomainConfigH.getB()) {
            ErrorViewV2 errorViewV2 = w1().A;
            this.h3 = errorViewV2;
            if (errorViewV2 != null) {
                i2 = 5;
                errorViewV2.setErrorType(5);
                errorViewV2.setVisibility(0);
                errorViewV2.setActionClickListener(new a(this, 7));
            } else {
                i2 = 5;
            }
            I1().a(I1().g(Labels.Android.WEBVIEW, "impression-webview-error", str, "-"));
            HashMap map2 = new HashMap();
            map2.put(PaymentConstants.URL, str);
            N1().h("url_not_whitelisted_error", map2);
        } else {
            i2 = 5;
            SwiggyLynxWebView swiggyLynxWebView7 = this.F2;
            if (swiggyLynxWebView7 != null) {
                swiggyLynxWebView7.setWebChromeClient(u1());
            }
            SwiggyLynxWebView swiggyLynxWebView8 = this.F2;
            if (swiggyLynxWebView8 != null) {
                swiggyLynxWebView8.f(str, new HashMap(), z2);
            }
            I1().a(I1().g("web_view", "LYNX_CART_FRAGMENT", str, "-"));
        }
        SwiggyLynxWebView swiggyLynxWebView9 = this.F2;
        if (swiggyLynxWebView9 != null) {
            swiggyLynxWebView9.l(D1());
        }
        if (z3 && str2 != null) {
            com.swiggy.lynx.webinterface.b.b(this, true, null, new a(this, i2), null, 22);
        }
        b1(true);
    }

    public final in.swiggy.android.swiggylynx.webchromeclient.c u1() {
        if (this.I2 == null) {
            SharedPreferences sharedPreferencesQ1 = Q1();
            IFeatureFlags iFeatureFlagsD1 = D1();
            in.swiggy.android.mvvm.services.k kVar = this.C2;
            if (kVar == null) {
                Intrinsics.l("resourceService");
                throw null;
            }
            this.I2 = new in.swiggy.android.swiggylynx.webchromeclient.c(this, this, sharedPreferencesQ1, this.b3, this.d3, this.e3, this.c3, this, iFeatureFlagsD1, kVar, C1(), v1(), "", I1());
        }
        in.swiggy.android.swiggylynx.webchromeclient.c cVar = this.I2;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.l("lynxWebChromeClient");
        throw null;
    }

    public final in.swiggy.android.commons.utils.a v1() {
        in.swiggy.android.commons.utils.a aVar = this.y1;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("appBuildDetails");
        throw null;
    }

    public final in.swiggy.android.foodcart.databinding.b w1() {
        in.swiggy.android.foodcart.databinding.b bVar = this.O;
        if (bVar != null) {
            return bVar;
        }
        Intrinsics.l(CLConstants.CRED_TYPE_BINDING);
        throw null;
    }

    @Override // com.swiggy.lynx.webinterface.c
    public final void x() {
        x1().c();
    }

    @Override // in.swiggy.android.swiggylynx.webviewclient.b
    public final void x0(boolean z, boolean z2, WebResourceRequest webResourceRequest, com.swiggy.lynx.webinterface.e eVar, boolean z3) {
        x1().r(z, z2, webResourceRequest, eVar);
    }

    public final in.swiggy.android.foodcart.service.b x1() {
        return (in.swiggy.android.foodcart.service.b) this.K2.getF87262a();
    }

    public final in.swiggy.android.repositories.cart.interfaces.c y1() {
        in.swiggy.android.repositories.cart.interfaces.c cVar = this.r2;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.l("cartPrefetchService");
        throw null;
    }

    public final String z1() {
        String string;
        String string2;
        Bundle arguments = getArguments();
        String str = null;
        if (arguments != null && (string2 = arguments.getString("extra_mro_cart_scope")) != null) {
            if (StringsKt.T(string2)) {
                string2 = null;
            }
            if (string2 != null) {
                return string2;
            }
        }
        Bundle arguments2 = getArguments();
        if (arguments2 != null && (string = arguments2.getString("extra_inherited_mro_cart_scope")) != null && !StringsKt.T(string)) {
            str = string;
        }
        return str == null ? CartServiceProviderModelsKt.DEFAULT_MRO_CART_SCOPE : str;
    }
}
