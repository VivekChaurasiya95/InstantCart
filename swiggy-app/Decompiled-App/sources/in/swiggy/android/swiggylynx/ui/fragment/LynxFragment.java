package in.swiggy.android.swiggylynx.ui.fragment;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.WorkSource;
import android.util.DisplayMetrics;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.webkit.ValueCallback;
import android.webkit.WebResourceRequest;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.amazon.identity.auth.device.authorization.AuthorizationResponseParser;
import com.google.android.gms.location.LocationRequest;
import com.swiggy.lynx.plugin.core.showheader.TitleAlignmentEnum;
import dagger.android.support.DaggerFragment;
import in.swiggy.android.activities.HomeActivity;
import in.swiggy.android.apputils.c0;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.commonsui.view.errorview.ErrorView;
import in.swiggy.android.commonsui.view.errorview.ErrorViewV2;
import in.swiggy.android.commonsui.view.toolbar.AdvancedToolbar;
import in.swiggy.android.deeplinks.processor.CollectionLinkProcessor;
import in.swiggy.android.repositories.cart.services.ICartServiceProvider;
import in.swiggy.android.swiggylynx.ui.LynxActivity;
import in.swiggy.android.swiggylynx.ui.LynxSource;
import in.swiggy.android.swiggylynx.ui.SwiggyLynxWebView;
import in.swiggy.android.tejas.feature.home.model.pageconfig.PopUpWidgetCrossButtonPosition;
import in.swiggy.android.tejas.feature.listing.v;
import in.swiggy.android.utils.s;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Stack;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.a0;
import kotlin.collections.o0;
import kotlin.collections.p0;
import kotlin.collections.z;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.text.StringsKt;
import kotlin.text.x;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u000f2\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u00072\u00020\b2\u00020\t2\u00020\n2\u00020\t2\u00020\u000b2\u00020\f:\u0001\u0010B\u0007¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0011"}, d2 = {"Lin/swiggy/android/swiggylynx/ui/fragment/LynxFragment;", "Ldagger/android/support/DaggerFragment;", "Lcom/swiggy/lynx/webinterface/c;", "Lin/swiggy/android/swiggylynx/webviewclient/b;", "Lin/swiggy/android/swiggylynx/ui/c;", "Lin/swiggy/android/payment/behaviour/a;", "Lin/swiggy/android/bottombar/interfaces/d;", "Lin/swiggy/android/bottombar/interfaces/f;", "Lin/swiggy/android/bottombar/interfaces/b;", "", "Lin/swiggy/android/swiggylynx/lynxFragment/b;", "Lin/swiggy/android/bottombar/interfaces/e;", "Lin/swiggy/android/bottombar/interfaces/c;", "<init>", "()V", "Companion", "in/swiggy/android/swiggylynx/ui/fragment/h", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class LynxFragment extends DaggerFragment implements com.swiggy.lynx.webinterface.c, in.swiggy.android.swiggylynx.webviewclient.b, in.swiggy.android.swiggylynx.ui.c, in.swiggy.android.payment.behaviour.a, in.swiggy.android.bottombar.interfaces.d, in.swiggy.android.bottombar.interfaces.f, in.swiggy.android.bottombar.interfaces.b, in.swiggy.android.swiggylynx.lynxFragment.b, in.swiggy.android.bottombar.interfaces.e, in.swiggy.android.bottombar.interfaces.c {

    @NotNull
    public static final h Companion;
    public static final /* synthetic */ kotlin.reflect.k[] R2;
    public in.swiggy.android.repositories.interfaces.a A0;
    public in.swiggy.android.commons.utils.a A1;
    public in.swiggy.android.feature.landing.service.a A2;
    public final Lazy B2;
    public ICartServiceProvider C0;
    public in.swiggy.android.apputils.bottombar.c C1;
    public boolean C2;
    public String D2;
    public String E2;
    public boolean F2;
    public boolean G2;
    public final in.swiggy.android.permission.e H2;
    public final in.swiggy.android.permission.e I2;
    public final in.swiggy.android.permission.e J2;
    public final in.swiggy.android.permission.e K2;
    public final in.swiggy.android.permission.e L2;
    public final in.swiggy.android.permission.e M2;
    public final in.swiggy.android.permission.e N2;
    public in.swiggy.android.swiggylynx.databinding.b O;
    public final in.swiggy.android.permission.e O2;
    public PopUpWidgetCrossButtonPosition P;
    public final in.swiggy.android.mvvm.utils.f P2;
    public javax.inject.a Q;
    public final f Q2;
    public final Lazy R;
    public final Stack S;
    public in.swiggy.android.swiggylynx.ui.fragment.di.a T;
    public io.reactivex.processors.c T1;
    public in.swiggy.android.swiggylynx.webviewclient.e U;
    public io.reactivex.processors.c U1;
    public final Lazy V;
    public io.reactivex.processors.a V1;
    public in.swiggy.android.swiggylynx.webchromeclient.c W;
    public IFeatureFlags W1;
    public n X;
    public in.swiggy.android.swiggylynx.plugin.addressSorting.c X1;
    public in.swiggy.android.dependencyconfig.g Y;
    public in.swiggy.android.swiggylocation.reverseGeocode.a Y1;
    public in.swiggy.koordinates.compass.core.b Z;
    public in.swiggy.android.feature.ozone.a Z1;
    public in.swiggy.android.payment.utility.inappupi.a a2;
    public in.swiggy.android.commons.ozone.a b2;
    public in.swiggy.android.commons.utils.contextservice.c c0;
    public in.swiggy.android.dash.postorder.a c1;
    public in.swiggy.android.web.utility.a c2;
    public in.swiggy.android.tejas.feature.irctc.a d2;
    public in.swiggy.android.dash.postorder.c e1;
    public in.swiggy.android.tejas.feature.overlay.a e2;
    public in.swiggy.android.deeplink.interfaces.a f2;
    public in.swiggy.android.dash.postorder.b g1;
    public in.swiggy.android.cappingsdk.b g2;
    public com.google.android.play.core.integrity.d h2;
    public s i2;
    public String j2;
    public c0 k2;
    public in.swiggy.android.commons.remoteConfig.a l2;
    public in.swiggy.android.mvvm.services.k m2;
    public in.swiggy.android.searchresults.guidedsearch.d n2;
    public in.swiggy.android.analytics.interfaces.a o2;
    public SharedPreferences p0;
    public in.swiggy.android.accounts.fragmentservices.impl.e p1;
    public in.swiggy.android.repositories.address.a p2;
    public dagger.a q2;
    public in.swiggy.android.dataencryption.userdetails.g r2;
    public in.swiggy.android.feature.loyalty.a s2;
    public in.swiggy.android.swiggylocation.base.a t2;
    public androidx.camera.view.c u2;
    public in.swiggy.android.instamart.repository.k v2;
    public final Lazy w2;
    public in.swiggy.android.repositories.interfaces.b x1;
    public in.swiggy.android.repositories.cart.interfaces.c x2;
    public in.swiggy.android.analytics.newrelic.b y1;
    public in.swiggy.android.repositories.cart.interfaces.f y2;
    public Function1 z2;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(LynxFragment.class, "dynamicHeightListener", "getDynamicHeightListener()Lin/swiggy/android/swiggylynx/plugin/dynamicHeight/DynamicWidgetHeightListener;", 0);
        kotlin.jvm.internal.q.f87457a.getClass();
        R2 = new kotlin.reflect.k[]{propertyReference1Impl};
        Companion = new h();
    }

    /* JADX WARN: Type inference failed for: r1v21, types: [in.swiggy.android.swiggylynx.ui.fragment.f] */
    public LynxFragment() {
        k kVar = new k(this, kotlin.jvm.internal.q.a(in.swiggy.android.swiggylynx.ui.fragment.viewmodel.e.class), this);
        Lazy lazy = in.swiggy.android.commons.utils.p.f32020a;
        this.R = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) kVar);
        this.S = new Stack();
        int i2 = 0;
        this.V = LazyKt.lazy(new a(this, i2));
        this.w2 = LazyKt.lazy(new a(this, 2));
        this.B2 = LazyKt.lazy(new a(this, 4));
        this.E2 = "";
        in.swiggy.android.swiggylynx.plugin.cart.h hVar = new in.swiggy.android.swiggylynx.plugin.cart.h(this);
        com.google.android.gms.location.g.a(100);
        new ArrayList().add(new LocationRequest(100, 3600000L, 3600000L, Math.max(0L, 3600000L), Long.MAX_VALUE, Long.MAX_VALUE, Integer.MAX_VALUE, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, true, 3600000L, 0, 0, null, false, new WorkSource(null), null));
        registerForActivityResult(new androidx.activity.result.contract.k(3), new in.swiggy.android.permission.gps.c(hVar, i2)).getClass();
        int i3 = Build.VERSION.SDK_INT;
        this.H2 = i3 >= 33 ? new in.swiggy.android.permission.e(this, z.c("android.permission.POST_NOTIFICATIONS")) : null;
        this.I2 = new in.swiggy.android.permission.e(this, z.c("android.permission.CALL_PHONE"));
        this.J2 = new in.swiggy.android.permission.e(this, a0.j("android.permission.CAMERA", "android.permission.RECORD_AUDIO"));
        this.K2 = new in.swiggy.android.permission.e(this, z.c("android.permission.CAMERA"));
        this.L2 = new in.swiggy.android.permission.e(this, z.c("android.permission.RECORD_AUDIO"));
        this.M2 = new in.swiggy.android.permission.e(this, i3 >= 31 ? a0.j("android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION") : z.c("android.permission.ACCESS_FINE_LOCATION"));
        this.N2 = new in.swiggy.android.permission.e(this, z.c("android.permission.READ_CONTACTS"));
        this.O2 = new in.swiggy.android.permission.e(this, z.c("android.permission.WRITE_EXTERNAL_STORAGE"));
        this.P2 = new in.swiggy.android.mvvm.utils.f(this, in.swiggy.android.swiggylynx.plugin.dynamicHeight.a.class);
        this.Q2 = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: in.swiggy.android.swiggylynx.ui.fragment.f
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                SwiggyLynxWebView swiggyLynxWebViewV1;
                Resources resources;
                DisplayMetrics displayMetrics;
                h hVar2 = LynxFragment.Companion;
                LynxFragment lynxFragment = this.f65970a;
                if (lynxFragment.isVisible() && lynxFragment.isResumed() && (swiggyLynxWebViewV1 = lynxFragment.v1()) != null) {
                    Rect rect = new Rect();
                    swiggyLynxWebViewV1.getWindowVisibleDisplayFrame(rect);
                    int height = swiggyLynxWebViewV1.getHeight() - (rect.bottom - rect.top);
                    Context context = swiggyLynxWebViewV1.getContext();
                    float f2 = (context == null || (resources = context.getResources()) == null || (displayMetrics = resources.getDisplayMetrics()) == null) ? 1.0f : displayMetrics.density;
                    String name = "LynxFragment";
                    if (height <= lynxFragment.getResources().getDimensionPixelSize(in.swiggy.android.commonsui.ui.g.dimen_50dp)) {
                        try {
                            SwiggyLynxWebView swiggyLynxWebViewV2 = lynxFragment.v1();
                            if (swiggyLynxWebViewV2 != null) {
                                swiggyLynxWebViewV2.evaluateJavascript("javascript: keyboardStateChanged(false, 0)", null);
                                return;
                            }
                            return;
                        } catch (Exception e2) {
                            if (LynxFragment.class.isAnonymousClass()) {
                                name = LynxFragment.class.getName();
                                if (name.length() > 23) {
                                    name = name.substring(name.length() - 23, name.length());
                                }
                            }
                            w.l(name, e2);
                            return;
                        }
                    }
                    try {
                        SwiggyLynxWebView swiggyLynxWebViewV3 = lynxFragment.v1();
                        if (swiggyLynxWebViewV3 != null) {
                            swiggyLynxWebViewV3.evaluateJavascript("javascript: keyboardStateChanged(true, " + (height / f2) + ")", null);
                        }
                    } catch (Exception e3) {
                        if (LynxFragment.class.isAnonymousClass()) {
                            name = LynxFragment.class.getName();
                            if (name.length() > 23) {
                                name = name.substring(name.length() - 23, name.length());
                            }
                        }
                        w.l(name, e3);
                    }
                }
            }
        };
    }

    @Override // in.swiggy.android.bottombar.interfaces.c
    public final void A() {
        I1().d4();
    }

    public final in.swiggy.android.analytics.interfaces.a A1() {
        in.swiggy.android.analytics.interfaces.a aVar = this.o2;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("mSwiggyEventHandler");
        throw null;
    }

    public final in.swiggy.android.dependencyconfig.g B1() {
        in.swiggy.android.dependencyconfig.g gVar = this.Y;
        if (gVar != null) {
            return gVar;
        }
        Intrinsics.l("mSwiggyLynxInterface");
        throw null;
    }

    public final in.swiggy.android.swiggylynx.mixpanel.b C1() {
        return (in.swiggy.android.swiggylynx.mixpanel.b) this.V.getF87262a();
    }

    @Override // in.swiggy.android.bottombar.interfaces.b
    public final void D0(String str, String str2, final Function1 function1) {
        String strD = defpackage.w.D("javascript: allowNativeBottomBarExit('", I1().N3(str, str2), "')");
        SwiggyLynxWebView swiggyLynxWebViewV1 = v1();
        if (swiggyLynxWebViewV1 != null) {
            swiggyLynxWebViewV1.evaluateJavascript(strD, new ValueCallback() { // from class: in.swiggy.android.swiggylynx.ui.fragment.e
                @Override // android.webkit.ValueCallback
                public final void onReceiveValue(Object obj) {
                    h hVar = LynxFragment.Companion;
                    function1.invoke(Boolean.valueOf(!x.l((String) obj, v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, false)));
                }
            });
        }
    }

    public final in.swiggy.android.analytics.newrelic.b D1() {
        in.swiggy.android.analytics.newrelic.b bVar = this.y1;
        if (bVar != null) {
            return bVar;
        }
        Intrinsics.l("newrelicPerformanceUtils");
        throw null;
    }

    public final in.swiggy.android.tejas.feature.overlay.a E1() {
        in.swiggy.android.tejas.feature.overlay.a aVar = this.e2;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("overlayDataProvider");
        throw null;
    }

    public final SharedPreferences F1() {
        SharedPreferences sharedPreferences = this.p0;
        if (sharedPreferences != null) {
            return sharedPreferences;
        }
        Intrinsics.l("sharedPreferences");
        throw null;
    }

    public final io.reactivex.disposables.a H1() {
        return I1().M3();
    }

    public final in.swiggy.android.swiggylynx.ui.fragment.viewmodel.e I1() {
        return (in.swiggy.android.swiggylynx.ui.fragment.viewmodel.e) this.R.getF87262a();
    }

    @Override // in.swiggy.android.bottombar.interfaces.d
    public final void J0(boolean z) {
        if (z && O1()) {
            FragmentActivity activity = getActivity();
            if (activity != null && w1().d() != null) {
                HomeActivity homeActivity = activity instanceof HomeActivity ? (HomeActivity) activity : null;
                if (homeActivity != null) {
                    homeActivity.L1(false, false);
                }
            }
            I1().K3().f(8);
        }
        I1().j4(z);
    }

    public final boolean J1() {
        SwiggyLynxWebView swiggyLynxWebViewV1;
        String url;
        String url2;
        if (isVisible()) {
            if (getChildFragmentManager().getBackStackEntryCount() > 0) {
                getChildFragmentManager().popBackStackImmediate();
                return true;
            }
            SwiggyLynxWebView swiggyLynxWebViewV2 = v1();
            if ((swiggyLynxWebViewV2 == null || (url2 = swiggyLynxWebViewV2.getUrl()) == null || !StringsKt.K(url2, "custom_back=true", false)) && ((swiggyLynxWebViewV1 = v1()) == null || (url = swiggyLynxWebViewV1.getUrl()) == null || !StringsKt.K(url, "play-game", false))) {
                SwiggyLynxWebView swiggyLynxWebViewV3 = v1();
                if (swiggyLynxWebViewV3 == null || !swiggyLynxWebViewV3.canGoBack()) {
                    return I1().X3();
                }
            } else {
                in.swiggy.android.web.loader.b bVarA = y1().a();
                boolean z = bVarA != null && bVarA.b().b;
                boolean z2 = u1().z.getVisibility() == 0;
                if (!z && !z2) {
                    SwiggyLynxWebView swiggyLynxWebViewV4 = v1();
                    if (swiggyLynxWebViewV4 != null) {
                        swiggyLynxWebViewV4.evaluateJavascript("javascript: handleHardwareBack()", null);
                        return true;
                    }
                }
            }
            return true;
        }
        return false;
    }

    @Override // in.swiggy.android.bottombar.interfaces.e
    public final void K1(boolean z) {
        I1().K1(z);
    }

    public final boolean L1() {
        Bundle arguments = getArguments();
        if (arguments == null || !arguments.containsKey("darkTheme")) {
            FragmentActivity activity = getActivity();
            LynxActivity lynxActivity = activity instanceof LynxActivity ? (LynxActivity) activity : null;
            if (lynxActivity != null) {
                return _COROUTINE.a.I(lynxActivity);
            }
        } else {
            Bundle arguments2 = getArguments();
            if (arguments2 != null && arguments2.getBoolean("darkTheme", false)) {
                return true;
            }
        }
        return false;
    }

    @Override // in.swiggy.android.web.k
    public final LifecycleOwner M0() {
        return this;
    }

    public final boolean M1() {
        Bundle arguments = getArguments();
        return arguments != null && arguments.getBoolean("show_dash_loaders", false);
    }

    public final boolean N1() {
        Bundle arguments = getArguments();
        return arguments != null && arguments.getBoolean("isExternalWidget", false);
    }

    public final boolean O1() {
        Bundle arguments;
        return I1().Y3() && (arguments = getArguments()) != null && arguments.getBoolean("isInstamart", false);
    }

    @Override // androidx.fragment.app.Fragment, in.swiggy.android.swiggylynx.ui.c
    public final Context P0() {
        return getF30397e();
    }

    public final boolean P1() {
        return ((m) new in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a(kotlin.jvm.internal.q.a(m.class), new j(this, 4)).getF87262a()).b() == LynxSource.GLOBAL_SEARCH;
    }

    @Override // androidx.fragment.app.Fragment, in.swiggy.android.web.k
    public final Context Q() {
        return getF30397e();
    }

    @Override // in.swiggy.android.swiggylynx.webviewclient.b
    /* JADX INFO: renamed from: Q0 */
    public final boolean getO2() {
        Bundle arguments = getArguments();
        return Intrinsics.e(arguments != null ? Boolean.valueOf(arguments.getBoolean("isInstamart", false)) : null, Boolean.TRUE);
    }

    public final boolean Q1() {
        if (isVisible()) {
            return I1().a4().i();
        }
        return false;
    }

    public final boolean R1() {
        Bundle arguments = getArguments();
        return arguments != null && arguments.getBoolean("isQuicks", false);
    }

    public final void S1(String str, Map map) {
        A1().a(A1().v(9999, this.E2, str, "", map));
    }

    public final void T1(boolean z, com.swiggy.lynx.webinterface.e eVar, WebResourceRequest webResourceRequest) {
        CharSequence charSequenceB;
        Uri url;
        String string;
        CharSequence charSequenceB2;
        final boolean zT = in.swiggy.android.widget_item_large_dinersone_restaurant.di.a.t(this.D2);
        char c2 = 1;
        final int i2 = 0;
        if (zT) {
            ErrorViewV2 errorViewV2 = u1().A;
            errorViewV2.setErrorType(2);
            errorViewV2.setVisibility(0);
            errorViewV2.setActionClickListener(new Function0(this) { // from class: in.swiggy.android.swiggylynx.ui.fragment.d
                public final /* synthetic */ LynxFragment b;

                {
                    this.b = this;
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    int i3 = i2;
                    boolean z2 = zT;
                    LynxFragment lynxFragment = this.b;
                    switch (i3) {
                        case 0:
                            h hVar = LynxFragment.Companion;
                            lynxFragment.S1("lynx_generic_error_retry_clicked", o0.b(new Pair("is_checkout_flow", String.valueOf(z2))));
                            SwiggyLynxWebView swiggyLynxWebViewV1 = lynxFragment.v1();
                            if (swiggyLynxWebViewV1 != null) {
                                swiggyLynxWebViewV1.reload();
                            }
                            break;
                        default:
                            h hVar2 = LynxFragment.Companion;
                            lynxFragment.S1("lynx_generic_error_retry_clicked", o0.b(new Pair("is_checkout_flow", String.valueOf(z2))));
                            SwiggyLynxWebView swiggyLynxWebViewV2 = lynxFragment.v1();
                            if (swiggyLynxWebViewV2 != null) {
                                swiggyLynxWebViewV2.reload();
                            }
                            break;
                    }
                    return Unit.f87273a;
                }
            });
        } else {
            ErrorView errorView = u1().z;
            errorView.setErrorType(2);
            errorView.setVisibility(0);
            final char c3 = c2 == true ? 1 : 0;
            errorView.setActionClickListener(new Function0(this) { // from class: in.swiggy.android.swiggylynx.ui.fragment.d
                public final /* synthetic */ LynxFragment b;

                {
                    this.b = this;
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    int i3 = c3;
                    boolean z2 = zT;
                    LynxFragment lynxFragment = this.b;
                    switch (i3) {
                        case 0:
                            h hVar = LynxFragment.Companion;
                            lynxFragment.S1("lynx_generic_error_retry_clicked", o0.b(new Pair("is_checkout_flow", String.valueOf(z2))));
                            SwiggyLynxWebView swiggyLynxWebViewV1 = lynxFragment.v1();
                            if (swiggyLynxWebViewV1 != null) {
                                swiggyLynxWebViewV1.reload();
                            }
                            break;
                        default:
                            h hVar2 = LynxFragment.Companion;
                            lynxFragment.S1("lynx_generic_error_retry_clicked", o0.b(new Pair("is_checkout_flow", String.valueOf(z2))));
                            SwiggyLynxWebView swiggyLynxWebViewV2 = lynxFragment.v1();
                            if (swiggyLynxWebViewV2 != null) {
                                swiggyLynxWebViewV2.reload();
                            }
                            break;
                    }
                    return Unit.f87273a;
                }
            });
        }
        this.F2 = true;
        Pair pair = new Pair("did_crash", String.valueOf(z));
        Pair pair2 = new Pair("is_checkout_flow", String.valueOf(zT));
        String url2 = null;
        String strValueOf = eVar != null ? String.valueOf(eVar.a()) : null;
        if (strValueOf == null) {
            strValueOf = "";
        }
        Pair pair3 = new Pair("error_code", strValueOf);
        String string2 = (eVar == null || (charSequenceB2 = eVar.b()) == null) ? null : charSequenceB2.toString();
        if (string2 == null) {
            string2 = "";
        }
        Pair pair4 = new Pair(AuthorizationResponseParser.ERROR_DESCRIPTION, string2);
        if (webResourceRequest == null || (url = webResourceRequest.getUrl()) == null || (string = url.toString()) == null) {
            SwiggyLynxWebView swiggyLynxWebViewV1 = v1();
            if (swiggyLynxWebViewV1 != null) {
                url2 = swiggyLynxWebViewV1.getUrl();
            }
        } else {
            url2 = string;
        }
        S1("lynx_generic_error_screen_shown", p0.g(pair, pair2, pair3, pair4, new Pair("error_url", url2 != null ? url2 : ""), new Pair("is_http_error", String.valueOf((eVar == null || (charSequenceB = eVar.b()) == null || !charSequenceB.equals("HTTPError")) ? false : true))));
    }

    @Override // com.swiggy.lynx.webinterface.c
    public final void V(boolean z, String str, com.swiggy.lynx.plugin.core.showheader.f fVar, final Function0 function0, Function0 function1) {
        com.swiggy.lynx.plugin.core.showheader.i iVarB;
        String strA;
        str.getClass();
        function0.getClass();
        function1.getClass();
        AdvancedToolbar advancedToolbar = u1().F;
        advancedToolbar.getClass();
        final int i2 = 1;
        if (!z) {
            u1().C.setVisibility(8);
            advancedToolbar.setTitle((CharSequence) null);
            advancedToolbar.setNavigationOnClickListener(new View.OnClickListener() { // from class: in.swiggy.android.swiggylynx.ui.fragment.c
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i3 = i2;
                    Function0 function2 = function0;
                    switch (i3) {
                        case 0:
                            h hVar = LynxFragment.Companion;
                            function2.invoke();
                            break;
                        default:
                            h hVar2 = LynxFragment.Companion;
                            function2.invoke();
                            break;
                    }
                }
            });
            return;
        }
        int i3 = 8388611;
        if (fVar != null && (strA = fVar.a()) != null) {
            if (!strA.equals(TitleAlignmentEnum.CENTRE.getValue())) {
                if (strA.equals(TitleAlignmentEnum.RIGHT.getValue())) {
                    i2 = 8388613;
                } else {
                    if (!strA.equals(TitleAlignmentEnum.LEFT.getValue())) {
                        strA.equals(TitleAlignmentEnum.INVALID.getValue());
                    }
                    i2 = 8388611;
                }
            }
            i3 = i2;
        }
        final int i4 = 0;
        u1().C.setVisibility(0);
        advancedToolbar.setTitle(str);
        advancedToolbar.setTextGravity(i3);
        if (fVar != null && (iVarB = fVar.b()) != null) {
            advancedToolbar.setTrailingButtonIconAppearance(in.swiggy.android.commonsui.ui.o.CloseNavigationAppearance);
            advancedToolbar.setTrailingOnClickListener(new b(new in.swiggy.android.payment.utility.placeorder.e(14, iVarB, this), 2));
        }
        advancedToolbar.setNavigationOnClickListener(new View.OnClickListener() { // from class: in.swiggy.android.swiggylynx.ui.fragment.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i5 = i4;
                Function0 function2 = function0;
                switch (i5) {
                    case 0:
                        h hVar = LynxFragment.Companion;
                        function2.invoke();
                        break;
                    default:
                        h hVar2 = LynxFragment.Companion;
                        function2.invoke();
                        break;
                }
            }
        });
    }

    @Override // in.swiggy.android.web.k
    public final in.swiggy.android.permission.d b0() {
        return this.K2;
    }

    @Override // in.swiggy.android.swiggylynx.webviewclient.b
    public final void b1(boolean z) {
        if (this.X != null) {
            u1().Z(y1());
            y1().b(z);
        }
    }

    @Override // in.swiggy.android.web.b
    public final HashMap d0() {
        return null;
    }

    @Override // in.swiggy.android.swiggylynx.ui.c
    public final void e0() {
        if (this.C2) {
            in.swiggy.android.feature.landing.service.a aVar = this.A2;
            if (aVar != null) {
                aVar.invoke();
                return;
            }
            return;
        }
        if (!O1() || Q1()) {
            C1().a(null);
            this.S.clear();
        }
        FragmentActivity activity = getActivity();
        if (activity != null) {
            Function1 function1 = this.z2;
            if (function1 != null) {
                function1.invoke(150L);
                return;
            }
            in.swiggy.android.feature.landing.service.a aVar2 = this.A2;
            if (aVar2 != null) {
                aVar2.invoke();
                return;
            }
            in.swiggy.android.navigation.a aVarD = w1().d();
            if (aVarD != null) {
                aVarD.i(activity);
            }
        }
    }

    @Override // in.swiggy.android.web.k
    public final in.swiggy.android.permission.d f0() {
        return this.I2;
    }

    @Override // in.swiggy.android.bottombar.interfaces.d
    public final BusinessLine m0() {
        return BusinessLine.Invalid;
    }

    @Override // in.swiggy.android.swiggylynx.webviewclient.b
    public final void o0(String str) {
        C1().c(str);
        Lazy lazy = this.B2;
        in.swiggy.android.swiggylynx.utils.j jVar = (in.swiggy.android.swiggylynx.utils.j) lazy.getF87262a();
        SwiggyLynxWebView swiggyLynxWebViewV1 = v1();
        if (jVar.d(swiggyLynxWebViewV1 != null ? swiggyLynxWebViewV1.getUrl() : null)) {
            ((in.swiggy.android.swiggylynx.utils.j) lazy.getF87262a()).a();
        } else {
            ((in.swiggy.android.swiggylynx.utils.j) lazy.getF87262a()).c();
        }
    }

    @Override // in.swiggy.android.swiggylynx.webviewclient.b
    public final void o1(String str) {
        C1().c(str);
        if (!this.F2 || this.G2) {
            return;
        }
        this.F2 = false;
        S1("lynx_generic_error_recovered", o0.b(new Pair("is_checkout_flow", String.valueOf(in.swiggy.android.widget_item_large_dinersone_restaurant.di.a.t(this.D2)))));
    }

    @Override // androidx.fragment.app.Fragment
    public final void onActivityResult(int i2, int i3, Intent intent) {
        SwiggyLynxWebView swiggyLynxWebViewV1 = v1();
        if (swiggyLynxWebViewV1 != null) {
            swiggyLynxWebViewV1.g(i2, i3, intent);
        }
        in.swiggy.android.swiggylynx.webchromeclient.c cVar = this.W;
        if (cVar == null) {
            Intrinsics.l("chromeClient");
            throw null;
        }
        cVar.a(i2, i3, intent);
        super.onActivityResult(i2, i3, intent);
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        in.swiggy.android.web.loader.b dVar;
        int color;
        Object failure;
        Object failure2;
        Object failure3;
        Bundle arguments;
        layoutInflater.getClass();
        Bundle arguments2 = getArguments();
        Boolean boolValueOf = arguments2 != null ? Boolean.valueOf(arguments2.getBoolean("isInstamart", false)) : null;
        Boolean boolValueOf2 = Boolean.valueOf(M1());
        boolean zN1 = N1();
        Bundle arguments3 = getArguments();
        Boolean boolValueOf3 = arguments3 != null ? Boolean.valueOf(arguments3.getBoolean("isQuiz", false)) : null;
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.e(boolValueOf, bool)) {
            SharedPreferences sharedPreferencesG = w1().g();
            io.reactivex.disposables.a aVarH1 = H1();
            in.swiggy.android.commonsui.view.fonts.d dVarB = w1().b();
            in.swiggy.android.web.utility.a aVar = this.c2;
            if (aVar == null) {
                Intrinsics.l("instamartLottieLoaderHelper");
                throw null;
            }
            dVar = new in.swiggy.android.web.loader.a(sharedPreferencesG, aVarH1, dVarB, aVar);
        } else if (boolValueOf2.equals(bool)) {
            dVar = new in.swiggy.android.web.loader.b();
        } else {
            dVar = Intrinsics.e(boolValueOf3, bool) ? new in.swiggy.android.web.loader.d(w1().f(), w1().g()) : null;
        }
        this.X = new n(dVar);
        if (zN1) {
            y1().c();
        }
        androidx.databinding.z zVarD = androidx.databinding.h.d(layoutInflater, in.swiggy.android.swiggylynx.f.fragment_lynx, viewGroup, false, null);
        zVarD.getClass();
        this.O = (in.swiggy.android.swiggylynx.databinding.b) zVarD;
        Bundle arguments4 = getArguments();
        this.P = (PopUpWidgetCrossButtonPosition) (arguments4 != null ? arguments4.getSerializable("cross_button_postion") : null);
        if (O1()) {
            if (this.C1 == null) {
                Intrinsics.l("dashWebLinkProcessorUtils");
                throw null;
            }
            in.swiggy.android.deeplink.interfaces.a aVar2 = this.f2;
            if (aVar2 == null) {
                Intrinsics.l("navigator");
                throw null;
            }
            if (in.swiggy.android.apputils.bottombar.c.b(((in.swiggy.android.discovery.dynamicbottombar.b) aVar2).b)) {
                FragmentActivity activity = getActivity();
                if (activity != null && w1().d() != null) {
                    HomeActivity homeActivity = activity instanceof HomeActivity ? (HomeActivity) activity : null;
                    if (homeActivity != null) {
                        homeActivity.L1(false, false);
                    }
                }
                I1().K3().f(8);
            }
        }
        Bundle arguments5 = getArguments();
        boolean z = arguments5 != null ? arguments5.getBoolean("isInstamart", false) : false;
        I1().i4(z);
        ProgressBar progressBar = u1().y;
        progressBar.getClass();
        if (z || com.bumptech.glide.d.c0(((in.swiggy.android.dependencyconfig.d) t1()).a())) {
            color = progressBar.getContext().getColor(in.swiggy.android.dls.g.brightBlue);
        } else {
            color = com.bumptech.glide.d.h0(((in.swiggy.android.dependencyconfig.d) t1()).a()) ? progressBar.getContext().getColor(in.swiggy.android.dls.g.darkSpringGreen) : progressBar.getContext().getColor(in.swiggy.android.commonsui.ui.f.primary_common_color);
        }
        progressBar.setIndeterminateTintList(ColorStateList.valueOf(color));
        Context context = getF30397e();
        if (context != null) {
            try {
                kotlin.k kVar = Result.b;
                FragmentActivity activity2 = getActivity();
                LynxActivity lynxActivity = activity2 instanceof LynxActivity ? (LynxActivity) activity2 : null;
                failure = lynxActivity != null ? lynxActivity.I2 : null;
            } catch (Throwable th) {
                kotlin.k kVar2 = Result.b;
                failure = new Result.Failure(th);
            }
            Map mapC = (Map) (failure instanceof Result.Failure ? null : failure);
            if (mapC == null) {
                mapC = p0.c();
            }
            boolean zQ = x.q((String) mapC.get("applyDineoutV2LoaderBg"), "true", true);
            try {
                failure2 = Boolean.valueOf(Intrinsics.e(Uri.parse(((m) new in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a(kotlin.jvm.internal.q.a(m.class), new j(this, 0)).getF87262a()).a().getUrl()).getQueryParameter("page_name"), "DINEOUT_CART_ONE_BENEFITS"));
            } catch (Throwable th2) {
                kotlin.k kVar3 = Result.b;
                failure2 = new Result.Failure(th2);
            }
            Object obj = Boolean.FALSE;
            if (failure2 instanceof Result.Failure) {
                failure2 = obj;
            }
            boolean zBooleanValue = ((Boolean) failure2).booleanValue();
            boolean zL1 = L1();
            try {
                failure3 = Boolean.valueOf(x.q(Uri.parse(((m) new in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a(kotlin.jvm.internal.q.a(m.class), new j(this, 1)).getF87262a()).a().getUrl()).getQueryParameter(CollectionLinkProcessor.THEME), "dineout", true));
            } catch (Throwable th3) {
                kotlin.k kVar4 = Result.b;
                failure3 = new Result.Failure(th3);
            }
            Object obj2 = Boolean.FALSE;
            if (failure3 instanceof Result.Failure) {
                failure3 = obj2;
            }
            boolean zBooleanValue2 = ((Boolean) failure3).booleanValue();
            if (zQ || zBooleanValue || zL1 || zBooleanValue2) {
                FrameLayout frameLayout = u1().D;
                TypedArray typedArrayObtainStyledAttributes = new ContextThemeWrapper(context, zL1 ? in.swiggy.android.dls.q.Theme_Swiggy_Dineout_Dark : in.swiggy.android.dls.q.Theme_Swiggy_Dineout_Light).getTheme().obtainStyledAttributes(new int[]{in.swiggy.android.dls.f.canvasSecondary});
                typedArrayObtainStyledAttributes.getClass();
                int color2 = typedArrayObtainStyledAttributes.getColor(0, -1);
                typedArrayObtainStyledAttributes.recycle();
                frameLayout.setBackgroundColor(color2);
            }
        }
        if (N1() && (arguments = getArguments()) != null && arguments.getBoolean("widgetBackgroundTransparency", false)) {
            u1().D.setBackgroundColor(0);
        }
        View view = u1().f10142e;
        view.getClass();
        return view;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() {
        SwiggyLynxWebView swiggyLynxWebViewV1;
        ViewTreeObserver viewTreeObserver;
        C1().a(null);
        super.onDestroyView();
        H1().dispose();
        in.swiggy.android.swiggylynx.webviewclient.e eVar = this.U;
        if (eVar != null) {
            if (eVar == null) {
                Intrinsics.l("webViewClient");
                throw null;
            }
            eVar.k();
        }
        SwiggyLynxWebView swiggyLynxWebViewV2 = v1();
        if (swiggyLynxWebViewV2 != null) {
            swiggyLynxWebViewV2.c();
        }
        if (M1() && (swiggyLynxWebViewV1 = v1()) != null && (viewTreeObserver = swiggyLynxWebViewV1.getViewTreeObserver()) != null) {
            viewTreeObserver.removeOnGlobalLayoutListener(this.Q2);
        }
        SwiggyLynxWebView swiggyLynxWebViewV3 = v1();
        if (swiggyLynxWebViewV3 != null) {
            swiggyLynxWebViewV3.destroy();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() {
        Integer numP3;
        Window window;
        SwiggyLynxWebView swiggyLynxWebViewV1;
        ViewTreeObserver viewTreeObserver;
        super.onPause();
        SwiggyLynxWebView swiggyLynxWebViewV2 = v1();
        if (swiggyLynxWebViewV2 != null) {
            swiggyLynxWebViewV2.onPause();
        }
        if (M1() && (swiggyLynxWebViewV1 = v1()) != null && (viewTreeObserver = swiggyLynxWebViewV1.getViewTreeObserver()) != null) {
            viewTreeObserver.removeOnGlobalLayoutListener(this.Q2);
        }
        if (!M1() || (numP3 = I1().P3()) == null) {
            return;
        }
        int iIntValue = numP3.intValue();
        FragmentActivity activity = getActivity();
        if (activity == null || (window = activity.getWindow()) == null) {
            return;
        }
        window.setSoftInputMode(iIntValue);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() {
        String name;
        SwiggyLynxWebView swiggyLynxWebViewV1;
        ViewTreeObserver viewTreeObserver;
        ViewTreeObserver viewTreeObserver2;
        super.onResume();
        if (I1().b4()) {
            return;
        }
        A();
        SwiggyLynxWebView swiggyLynxWebViewV2 = v1();
        if (swiggyLynxWebViewV2 != null) {
            swiggyLynxWebViewV2.onResume();
        }
        if (M1()) {
            SwiggyLynxWebView swiggyLynxWebViewV3 = v1();
            f fVar = this.Q2;
            if (swiggyLynxWebViewV3 != null && (viewTreeObserver2 = swiggyLynxWebViewV3.getViewTreeObserver()) != null) {
                viewTreeObserver2.removeOnGlobalLayoutListener(fVar);
            }
            SwiggyLynxWebView swiggyLynxWebViewV4 = v1();
            if (swiggyLynxWebViewV4 != null && (viewTreeObserver = swiggyLynxWebViewV4.getViewTreeObserver()) != null) {
                viewTreeObserver.addOnGlobalLayoutListener(fVar);
            }
        }
        if (I1().Z3()) {
            LynxActivity.Companion.getClass();
            if (in.swiggy.android.swiggylynx.ui.h.a()) {
                Bundle arguments = getArguments();
                if (Intrinsics.e(arguments != null ? Boolean.valueOf(arguments.getBoolean("isInstamart", false)) : null, Boolean.TRUE) && (swiggyLynxWebViewV1 = v1()) != null) {
                    swiggyLynxWebViewV1.evaluateJavascript("javascript: BUILD_IM_CART()", null);
                }
            }
            in.swiggy.android.swiggylynx.ui.h.d();
        }
        if (!N1()) {
            String str = (String) I1().U3().b;
            if (str != null) {
                in.swiggy.android.widget.grid.rxcards.view.di.b.w0(this, str, (String) I1().J3().b);
            }
            String str2 = (String) I1().T3().b;
            if (str2 != null) {
                in.swiggy.android.widget.grid.rxcards.view.di.b.g0(getActivity(), !in.swiggy.android.widget.grid.rxcards.view.di.b.Q(in.swiggy.android.instamart_widgets.di.b.W(str2)));
            }
        }
        try {
            A1().p(A1().t("web_view", "LYNX_FRAGMENT", ((m) new in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a(kotlin.jvm.internal.q.a(m.class), new j(this, 6)).getF87262a()).a().getUrl(), 9999));
        } catch (Exception e2) {
            if (LynxFragment.class.isAnonymousClass()) {
                name = LynxFragment.class.getName();
                if (name.length() > 23) {
                    name = name.substring(name.length() - 23, name.length());
                }
            } else {
                name = "LynxFragment";
            }
            w.l(name, e2);
        }
    }

    /* JADX WARN: Failed to calculate best type for var: r0v35 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v35 ??, new type: java.lang.Boolean
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r0v35 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v35 ??, new type: java.lang.Boolean
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r0v85 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v85 ??, new type: java.lang.Boolean
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r0v86 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v86 ??, new type: in.swiggy.android.commonsui.ui.service.a
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r14v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r14v0 ??, new type: in.swiggy.android.commonsui.ui.service.a
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r14v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r14v0 ??, new type: in.swiggy.android.commonsui.ui.service.a
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r14v1 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r14v1 ??, new type: in.swiggy.android.commonsui.ui.service.a
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r14v1 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r14v1 ??, new type: in.swiggy.android.commonsui.ui.service.a
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r14v2 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r14v2 ??, new type: in.swiggy.android.commonsui.ui.service.a
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r15v5 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r15v5 ??, new type: java.lang.Boolean
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v35 ??, new type: java.lang.Object
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.applyWithWiderAllow(TypeUpdate.java:66)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryWiderObjects(FixTypesVisitor.java:795)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:249)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
        Caused by: java.lang.NullPointerException
        */
    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(android.view.View r22, android.os.Bundle r23) {
        /*
            Method dump skipped, instruction units count: 888
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: in.swiggy.android.swiggylynx.ui.fragment.LynxFragment.onViewCreated(android.view.View, android.os.Bundle):void");
    }

    @Override // in.swiggy.android.bottombar.interfaces.c
    public final void s() {
    }

    public final in.swiggy.android.commons.utils.a t1() {
        in.swiggy.android.commons.utils.a aVar = this.A1;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("appBuildDetails");
        throw null;
    }

    @Override // com.swiggy.lynx.webinterface.c
    public final void u0(String str, Map map, boolean z, boolean z2, boolean z3, String str2) {
        str.getClass();
        map.getClass();
        b1(true);
        C1().c(str);
        I1().e4(str, z2, map, z, str2);
        if (!z3 || str2 == null) {
            return;
        }
        com.swiggy.lynx.webinterface.b.b(this, true, null, new in.swiggy.android.payment.utility.placeorder.e(15, this, str2), null, 22);
    }

    public final in.swiggy.android.swiggylynx.databinding.b u1() {
        in.swiggy.android.swiggylynx.databinding.b bVar = this.O;
        if (bVar != null) {
            return bVar;
        }
        Intrinsics.l(CLConstants.CRED_TYPE_BINDING);
        throw null;
    }

    @Override // in.swiggy.android.bottombar.interfaces.c
    public final void v(boolean z) {
        I1().m4(z);
    }

    public final SwiggyLynxWebView v1() {
        Stack stack = this.S;
        if (stack.isEmpty()) {
            return null;
        }
        return (SwiggyLynxWebView) stack.peek();
    }

    public final in.swiggy.android.swiggylynx.ui.fragment.di.a w1() {
        in.swiggy.android.swiggylynx.ui.fragment.di.a aVar = this.T;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("dependencies");
        throw null;
    }

    @Override // com.swiggy.lynx.webinterface.c
    public final void x() {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.onBackPressed();
        }
    }

    @Override // in.swiggy.android.swiggylynx.webviewclient.b
    public final void x0(boolean z, boolean z2, WebResourceRequest webResourceRequest, com.swiggy.lynx.webinterface.e eVar, boolean z3) {
        CharSequence charSequenceB;
        this.G2 = z;
        if (!z) {
            if (z2 && u1().C.getVisibility() == 0) {
                u1().C.setVisibility(8);
            }
            u1().z.setVisibility(8);
            u1().A.setVisibility(8);
            return;
        }
        if (!((in.swiggy.android.commons.utils.contextservice.b) w1().a()).J()) {
            if (in.swiggy.android.widget_item_large_dinersone_restaurant.di.a.t(this.D2)) {
                ErrorViewV2 errorViewV2 = u1().A;
                errorViewV2.setErrorType(0);
                errorViewV2.setVisibility(0);
                errorViewV2.setActionClickListener(new a(this, 5));
                return;
            }
            ErrorView errorView = u1().z;
            errorView.setErrorType(0);
            errorView.setVisibility(0);
            errorView.setActionClickListener(new a(this, 6));
            return;
        }
        SwiggyLynxWebView swiggyLynxWebViewV1 = v1();
        if (swiggyLynxWebViewV1 != null) {
            swiggyLynxWebViewV1.d(webResourceRequest, eVar);
        }
        if (!Intrinsics.e(w1().g().getString("handle_received_error", v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT), "true")) {
            T1(z3, eVar, webResourceRequest);
        } else if (eVar == null || (charSequenceB = eVar.b()) == null || !charSequenceB.equals("HTTPError")) {
            T1(z3, eVar, webResourceRequest);
        }
    }

    public final IFeatureFlags x1() {
        IFeatureFlags iFeatureFlags = this.W1;
        if (iFeatureFlags != null) {
            return iFeatureFlags;
        }
        Intrinsics.l("featureFlags");
        throw null;
    }

    public final n y1() {
        n nVar = this.X;
        if (nVar != null) {
            return nVar;
        }
        Intrinsics.l("loader");
        throw null;
    }

    public final in.swiggy.koordinates.compass.core.b z1() {
        in.swiggy.koordinates.compass.core.b bVar = this.Z;
        if (bVar != null) {
            return bVar;
        }
        Intrinsics.l("locationContext");
        throw null;
    }
}
