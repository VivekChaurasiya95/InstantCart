package in.swiggy.android.swiggylynx.ui;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.content.res.ColorStateList;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Vibrator;
import android.provider.Settings;
import android.view.View;
import android.view.ViewStub;
import android.view.WindowManager;
import android.webkit.WebResourceRequest;
import android.webkit.WebSettings;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import androidx.activity.m0;
import androidx.appcompat.app.t0;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.x0;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import androidx.lifecycle.ViewModelProvider;
import com.amazon.identity.auth.device.authorization.AuthorizationResponseParser;
import com.appsflyer.AppsFlyerLib;
import com.facebook.shimmer.ShimmerFrameLayout;
import com.payu.threedsbase.constants.APIConstants;
import com.swiggy.lynx.plugin.core.showheader.TitleAlignmentEnum;
import dagger.android.support.DaggerAppCompatActivity;
import in.juspay.hyper.constants.Labels;
import in.juspay.hyper.constants.LogSubCategory;
import in.juspay.hypersdk.core.PaymentConstants;
import in.swiggy.android.apputils.c0;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.commonsui.view.errorview.ErrorView;
import in.swiggy.android.commonsui.view.errorview.ErrorViewV2;
import in.swiggy.android.commonsui.view.toolbar.AdvancedToolbar;
import in.swiggy.android.feature.chatbubble.FloatingBubbleService;
import in.swiggy.android.instamart_base.store.StoreType;
import in.swiggy.android.lottieloader.ScreenName;
import in.swiggy.android.repositories.cart.services.CartServiceProviderExtensionsKt;
import in.swiggy.android.repositories.cart.services.ICartService;
import in.swiggy.android.repositories.cart.services.ICartServiceProvider;
import in.swiggy.android.repositories.cart.services.IFoodCartMetadataService;
import in.swiggy.android.swiggylynx.plugin.SwiggyLynxPluginData;
import in.swiggy.android.swiggylynx.utils.IllegalHostException;
import java.io.Serializable;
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
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.a0;
import kotlin.collections.o0;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.u1;
import okhttp3.OkHttpClient;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0016\u0018\u0000 \u000e2\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u00042\u00020\u00042\u00020\u00072\u00020\u00042\u00020\b2\u00020\t2\u00020\n2\u00020\u000b:\u0001\u000fB\u0007¢\u0006\u0004\b\f\u0010\r¨\u0006\u0010"}, d2 = {"Lin/swiggy/android/swiggylynx/ui/LynxActivity;", "Ldagger/android/support/DaggerAppCompatActivity;", "Lcom/swiggy/lynx/webinterface/c;", "Lin/swiggy/android/swiggylynx/webviewclient/b;", "", "Lin/swiggy/android/web/b;", "Lin/swiggy/android/swiggylynx/ui/c;", "Lin/swiggy/android/deeplink/interfaces/f;", "Lin/swiggy/android/commonsui/ui/service/a;", "Lin/swiggy/android/swiggylynx/utils/q;", "Lin/swiggy/android/swiggylynx/webviewclient/a;", "Lin/swiggy/android/pnrscan_kit/b;", "<init>", "()V", "Companion", "in/swiggy/android/swiggylynx/ui/h", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public class LynxActivity extends DaggerAppCompatActivity implements com.swiggy.lynx.webinterface.c, in.swiggy.android.swiggylynx.webviewclient.b, in.swiggy.android.web.b, c, in.swiggy.android.deeplink.interfaces.f, in.swiggy.android.commonsui.ui.service.a, in.swiggy.android.swiggylynx.utils.q, in.swiggy.android.swiggylynx.webviewclient.a, in.swiggy.android.pnrscan_kit.b {

    @NotNull
    public static final h Companion = new h();
    public static boolean q3 = false;
    public static boolean r3 = false;
    public static boolean s3 = true;
    public dagger.b A;
    public dagger.a A0;
    public boolean A1;
    public in.swiggy.android.lottieloader.databinding.a A2;
    public in.swiggy.android.repositories.saveablecontexts.g B;
    public final io.reactivex.disposables.a B2;
    public in.swiggy.android.dependencyconfig.g C;
    public SwiggyLynxWebView C0;
    public OkHttpClient C1;
    public boolean C2;
    public io.reactivex.processors.a D;
    public List D2;
    public io.reactivex.processors.a E;
    public boolean E2;
    public io.reactivex.processors.c F;
    public String F2;
    public io.reactivex.processors.c G;
    public String G2;
    public io.reactivex.processors.c H;
    public Set H2;
    public io.reactivex.processors.a I;
    public Map I2;
    public in.swiggy.android.dash.postorder.a J;
    public Map J2;
    public in.swiggy.android.dash.postorder.c K;
    public String K2;
    public in.swiggy.android.dash.postorder.b L;
    public boolean L2;
    public in.swiggy.android.accounts.fragmentservices.impl.e M;
    public int M2;
    public in.swiggy.android.repositories.interfaces.b N;
    public boolean N2;
    public com.google.net.cronet.okhttptransport.b O;
    public boolean O2;
    public in.swiggy.android.commons.utils.a P;
    public boolean P2;
    public in.swiggy.android.web.utility.a Q;
    public boolean Q2;
    public in.swiggy.android.feature.ozone.a R;
    public String R2;
    public in.swiggy.android.commons.ozone.a S;
    public String S2;
    public in.swiggy.android.instamart.repository.k T;
    public in.swiggy.android.swiggylynx.state.b T1;
    public String T2;
    public androidx.camera.view.c U;
    public IFeatureFlags U1;
    public String U2;
    public dagger.a V;
    public in.swiggy.android.swiggylynx.plugin.addressSorting.c V1;
    public in.swiggy.android.web.loader.b V2;
    public dagger.a W;
    public in.swiggy.android.swiggylocation.reverseGeocode.a W1;
    public boolean W2;
    public dagger.a X;
    public in.swiggy.android.tejas.feature.irctc.a X1;
    public boolean X2;
    public dagger.a Y;
    public in.swiggy.android.tejas.feature.overlay.a Y1;
    public boolean Y2;
    public dagger.a Z;
    public in.swiggy.android.discovery.pageskeleton.datamanager.b Z1;
    public Double Z2;
    public in.swiggy.android.cappingsdk.b a2;
    public Double a3;
    public in.swiggy.android.utils.s b2;
    public boolean b3;
    public com.google.android.play.core.integrity.d c0;
    public FrameLayout c1;
    public in.swiggy.android.lottieloader.k c2;
    public String c3;
    public c0 d2;
    public String d3;
    public String e1;
    public in.swiggy.android.commons.remoteConfig.a e2;
    public t0 e3;
    public in.swiggy.android.searchresults.guidedsearch.d f2;
    public final Lazy f3;
    public ProgressBar g1;
    public in.swiggy.android.repositories.address.a g2;
    public in.swiggy.android.swiggylynx.b g3;
    public dagger.a h2;
    public in.swiggy.android.swiggylynx.webchromeclient.c h3;
    public in.swiggy.android.dataencryption.userdetails.g i2;
    public in.swiggy.android.swiggylynx.webviewclient.e i3;
    public in.swiggy.android.feature.loyalty.a j2;
    public final Lazy j3;
    public in.swiggy.android.swiggylocation.base.a k2;
    public final in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.permissions.e k3;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public in.swiggy.android.deeplink.c f65916l;
    public dagger.a l2;
    public final Lazy l3;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public in.swiggy.android.commons.utils.contextservice.c f65917m;
    public final androidx.activity.compose.internal.b m3;
    public in.swiggy.android.mvvm.services.k n;
    public in.swiggy.android.repositories.cart.interfaces.c n2;
    public View n3;
    public SharedPreferences o;
    public dagger.a o2;
    public ShimmerFrameLayout o3;
    public in.swiggy.android.payment.utility.inappupi.a p;
    public String p0;
    public u1 p1;
    public View p3;
    public in.swiggy.android.repositories.interfaces.a q;
    public ICartServiceProvider r;
    public IFoodCartMetadataService s;
    public final in.swiggy.android.permission.b s2;
    public in.swiggy.android.analytics.newrelic.b t;
    public final in.swiggy.android.permission.b t2;
    public in.swiggy.koordinates.compass.core.b u;
    public final in.swiggy.android.permission.b u2;
    public in.swiggy.android.swiggylynx.headers.b v;
    public final in.swiggy.android.permission.b v2;
    public in.swiggy.android.analytics.impl.a w;
    public final in.swiggy.android.permission.b w2;
    public in.swiggy.android.analytics.interfaces.a x;
    public boolean x1;
    public final in.swiggy.android.permission.b x2;
    public in.swiggy.android.navigation.a y;
    public u1 y1;
    public final in.swiggy.android.permission.b y2;
    public in.swiggy.android.commonsui.view.fonts.d z;
    public final in.swiggy.android.permission.b z2;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.pnrscan.j f65915k = new in.swiggy.android.pnrscan.j();
    public final Lazy m2 = LazyKt.lazy(new d(this, 9));
    public final Stack p2 = new Stack();
    public final Lazy q2 = LazyKt.lazy(new in.swiggy.android.swiggylynx.plugin.payment.upiplugin.isupiavailable.a(25));
    public final Lazy r2 = LazyKt.lazy(new d(this, 12));

    public LynxActivity() {
        int i2 = Build.VERSION.SDK_INT;
        this.s2 = i2 >= 33 ? new in.swiggy.android.permission.b(this, kotlin.collections.z.c("android.permission.POST_NOTIFICATIONS")) : null;
        this.t2 = new in.swiggy.android.permission.b(this, kotlin.collections.z.c("android.permission.CALL_PHONE"));
        this.u2 = new in.swiggy.android.permission.b(this, a0.j("android.permission.CAMERA", "android.permission.RECORD_AUDIO"));
        this.v2 = new in.swiggy.android.permission.b(this, kotlin.collections.z.c("android.permission.CAMERA"));
        this.w2 = new in.swiggy.android.permission.b(this, kotlin.collections.z.c("android.permission.RECORD_AUDIO"));
        this.x2 = new in.swiggy.android.permission.b(this, kotlin.collections.z.c("android.permission.WRITE_EXTERNAL_STORAGE"));
        this.y2 = new in.swiggy.android.permission.b(this, i2 >= 31 ? a0.j("android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION") : kotlin.collections.z.c("android.permission.ACCESS_FINE_LOCATION"));
        this.z2 = new in.swiggy.android.permission.b(this, kotlin.collections.z.c("android.permission.READ_CONTACTS"));
        this.B2 = new io.reactivex.disposables.a();
        this.C2 = true;
        this.D2 = EmptyList.f87280a;
        this.I2 = p0.c();
        this.M2 = -9;
        this.R2 = "";
        this.S2 = "";
        this.T2 = "";
        this.U2 = "";
        this.c3 = "";
        this.f3 = LazyKt.lazy(new d(this, 13));
        this.j3 = LazyKt.lazy(new d(this, 14));
        this.k3 = new in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.permissions.e(this);
        this.l3 = LazyKt.lazy(new d(this, 15));
        this.m3 = new androidx.activity.compose.internal.b(this, 18);
    }

    public static final void C0(LynxActivity lynxActivity) {
        SwiggyLynxWebView swiggyLynxWebView;
        String url;
        String url2;
        Stack stack = lynxActivity.p2;
        if (lynxActivity.O0().f()) {
            return;
        }
        if (lynxActivity.getSupportFragmentManager().getBackStackEntryCount() > 0) {
            lynxActivity.getSupportFragmentManager().popBackStackImmediate();
            return;
        }
        SwiggyLynxWebView swiggyLynxWebView2 = lynxActivity.C0;
        if ((swiggyLynxWebView2 != null && (url2 = swiggyLynxWebView2.getUrl()) != null && StringsKt.K(url2, "custom_back=true", false)) || (((swiggyLynxWebView = lynxActivity.C0) != null && (url = swiggyLynxWebView.getUrl()) != null && StringsKt.K(url, "play-game", false)) || lynxActivity.a1().equals("true"))) {
            if (!lynxActivity.W2 && !lynxActivity.X2) {
                SwiggyLynxWebView swiggyLynxWebView3 = lynxActivity.C0;
                if (swiggyLynxWebView3 != null) {
                    swiggyLynxWebView3.evaluateJavascript("javascript: handleHardwareBack()", null);
                    return;
                }
                return;
            }
            if (in.swiggy.android.orderdetails.utils.b.F(lynxActivity.K0()) && lynxActivity.G1()) {
                return;
            }
            lynxActivity.m3.setEnabled(false);
            super.onBackPressed();
            return;
        }
        SwiggyLynxWebView swiggyLynxWebView4 = lynxActivity.C0;
        if (swiggyLynxWebView4 == null || !swiggyLynxWebView4.canGoBack()) {
            FrameLayout frameLayout = (FrameLayout) lynxActivity.findViewById(in.swiggy.android.swiggylynx.e.webContainer);
            if (frameLayout != null && com.facebook.appevents.j.D(1, Integer.valueOf(frameLayout.getChildCount()))) {
                lynxActivity.v1();
                FrameLayout frameLayout2 = (FrameLayout) lynxActivity.findViewById(in.swiggy.android.swiggylynx.e.webContainer);
                if (frameLayout2 != null) {
                    frameLayout2.removeView((View) stack.pop());
                }
                lynxActivity.C0 = (SwiggyLynxWebView) stack.peek();
                in.swiggy.android.swiggylynx.mixpanel.b bVarU0 = lynxActivity.U0();
                SwiggyLynxWebView swiggyLynxWebView5 = lynxActivity.C0;
                bVarU0.c(swiggyLynxWebView5 != null ? swiggyLynxWebView5.getUrl() : null);
                return;
            }
            if (lynxActivity.f1().contains("payment_pending")) {
                lynxActivity.f1().edit().remove("payment_pending").apply();
            }
            if (!lynxActivity.N2) {
                lynxActivity.x();
                return;
            }
            b bVar = HelpOverlayCustomDialogFragment.Companion;
            in.swiggy.android.commons.utils.a aVarE0 = lynxActivity.E0();
            bVar.getClass();
            in.swiggy.android.dodineoutwidgets.di.a.M(b.a(aVarE0, true), lynxActivity.getSupportFragmentManager(), "LynxActivity", false);
        }
    }

    public static boolean D0(Context context) {
        return in.swiggy.android.feature.logout.a.F(context).getInt("chat_open_count", 0) <= 3 && "true".equals(in.swiggy.android.feature.logout.a.F(context).getString("enable_chat_bubble_v6", "true")) && !Settings.canDrawOverlays(context);
    }

    public final boolean A1() {
        return !StringsKt.K(r1(), in.swiggy.android.instamart.deeplink.b.c(K0()), false) && Intrinsics.e(this.T2, "instamart") && ((in.swiggy.android.discovery.datamanager.c) d1()).w();
    }

    @Override // in.swiggy.android.swiggylynx.webviewclient.b
    public final void B0() {
        E1(false);
    }

    public final void B1(String str, Map map) {
        S0().a(S0().v(9999, this.c3, str, "", map));
    }

    public final void C1(ProgressBar progressBar, boolean z) {
        int color;
        if (z || com.bumptech.glide.d.c0(((in.swiggy.android.dependencyconfig.d) E0()).a())) {
            color = progressBar.getContext().getColor(in.swiggy.android.dls.g.brightBlue);
        } else {
            color = com.bumptech.glide.d.h0(((in.swiggy.android.dependencyconfig.d) E0()).a()) ? progressBar.getContext().getColor(in.swiggy.android.dls.g.darkSpringGreen) : progressBar.getContext().getColor(in.swiggy.android.commonsui.ui.f.primary_common_color);
        }
        progressBar.setIndeterminateTintList(ColorStateList.valueOf(color));
    }

    public final void D1(boolean z, com.swiggy.lynx.webinterface.e eVar, WebResourceRequest webResourceRequest) {
        CharSequence charSequenceB;
        Uri url;
        String string;
        CharSequence charSequenceB2;
        final boolean zT = in.swiggy.android.widget_item_large_dinersone_restaurant.di.a.t(this.e1);
        char c2 = 1;
        final int i2 = 0;
        if (zT) {
            ErrorViewV2 errorViewV2 = (ErrorViewV2) findViewById(in.swiggy.android.swiggylynx.e.errorContainerV2);
            if (errorViewV2 != null) {
                errorViewV2.setErrorType(2);
            }
            ErrorViewV2 errorViewV3 = (ErrorViewV2) findViewById(in.swiggy.android.swiggylynx.e.errorContainerV2);
            if (errorViewV3 != null) {
                errorViewV3.setVisibility(0);
            }
            ErrorViewV2 errorViewV4 = (ErrorViewV2) findViewById(in.swiggy.android.swiggylynx.e.errorContainerV2);
            if (errorViewV4 != null) {
                errorViewV4.setActionClickListener(new Function0(this) { // from class: in.swiggy.android.swiggylynx.ui.f
                    public final /* synthetic */ LynxActivity b;

                    {
                        this.b = this;
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        int i3 = i2;
                        boolean z2 = zT;
                        LynxActivity lynxActivity = this.b;
                        switch (i3) {
                            case 0:
                                h hVar = LynxActivity.Companion;
                                lynxActivity.B1("lynx_generic_error_retry_clicked", o0.b(new Pair("is_checkout_flow", String.valueOf(z2))));
                                SwiggyLynxWebView swiggyLynxWebView = lynxActivity.C0;
                                if (swiggyLynxWebView != null) {
                                    swiggyLynxWebView.reload();
                                }
                                break;
                            default:
                                h hVar2 = LynxActivity.Companion;
                                lynxActivity.B1("lynx_generic_error_retry_clicked", o0.b(new Pair("is_checkout_flow", String.valueOf(z2))));
                                SwiggyLynxWebView swiggyLynxWebView2 = lynxActivity.C0;
                                if (swiggyLynxWebView2 != null) {
                                    swiggyLynxWebView2.reload();
                                }
                                break;
                        }
                        return Unit.f87273a;
                    }
                });
            }
        } else {
            ErrorView errorView = (ErrorView) findViewById(in.swiggy.android.swiggylynx.e.errorContainer);
            if (errorView != null) {
                errorView.setErrorType(2);
            }
            ErrorView errorView2 = (ErrorView) findViewById(in.swiggy.android.swiggylynx.e.errorContainer);
            if (errorView2 != null) {
                errorView2.setVisibility(0);
            }
            ErrorView errorView3 = (ErrorView) findViewById(in.swiggy.android.swiggylynx.e.errorContainer);
            if (errorView3 != null) {
                final char c3 = c2 == true ? 1 : 0;
                errorView3.setActionClickListener(new Function0(this) { // from class: in.swiggy.android.swiggylynx.ui.f
                    public final /* synthetic */ LynxActivity b;

                    {
                        this.b = this;
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        int i3 = c3;
                        boolean z2 = zT;
                        LynxActivity lynxActivity = this.b;
                        switch (i3) {
                            case 0:
                                h hVar = LynxActivity.Companion;
                                lynxActivity.B1("lynx_generic_error_retry_clicked", o0.b(new Pair("is_checkout_flow", String.valueOf(z2))));
                                SwiggyLynxWebView swiggyLynxWebView = lynxActivity.C0;
                                if (swiggyLynxWebView != null) {
                                    swiggyLynxWebView.reload();
                                }
                                break;
                            default:
                                h hVar2 = LynxActivity.Companion;
                                lynxActivity.B1("lynx_generic_error_retry_clicked", o0.b(new Pair("is_checkout_flow", String.valueOf(z2))));
                                SwiggyLynxWebView swiggyLynxWebView2 = lynxActivity.C0;
                                if (swiggyLynxWebView2 != null) {
                                    swiggyLynxWebView2.reload();
                                }
                                break;
                        }
                        return Unit.f87273a;
                    }
                });
            }
        }
        this.Y2 = true;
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
            SwiggyLynxWebView swiggyLynxWebView = this.C0;
            if (swiggyLynxWebView != null) {
                url2 = swiggyLynxWebView.getUrl();
            }
        } else {
            url2 = string;
        }
        B1("lynx_generic_error_screen_shown", p0.g(pair, pair2, pair3, pair4, new Pair("error_url", url2 != null ? url2 : ""), new Pair("is_http_error", String.valueOf((eVar == null || (charSequenceB = eVar.b()) == null || !charSequenceB.equals("HTTPError")) ? false : true))));
    }

    @Override // in.swiggy.android.commonsui.ui.service.a
    public final int E() {
        return in.swiggy.android.swiggylynx.utils.f.p(K0());
    }

    public final in.swiggy.android.commons.utils.a E0() {
        in.swiggy.android.commons.utils.a aVar = this.P;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("appBuildDetails");
        throw null;
    }

    public final void E1(boolean z) {
        View viewFindViewById;
        if (this.O2 && this.P2 && ((in.swiggy.android.web.tejas.resources.j) this.l3.getF87262a()).a()) {
            if (!z) {
                w1("from_web");
                return;
            }
            if (this.n3 == null) {
                ViewStub viewStub = (ViewStub) findViewById(in.swiggy.android.swiggylynx.e.lynxShimmerStub);
                if (viewStub == null) {
                    return;
                }
                View viewInflate = viewStub.inflate();
                this.n3 = viewInflate;
                this.p3 = viewInflate != null ? viewInflate.findViewById(in.swiggy.android.swiggylynx.e.lynxShimmerContainer) : null;
                View view = this.n3;
                ShimmerFrameLayout shimmerFrameLayout = view != null ? (ShimmerFrameLayout) view.findViewById(in.swiggy.android.swiggylynx.e.lynxShimmerFrame) : null;
                this.o3 = shimmerFrameLayout;
                if (shimmerFrameLayout != null) {
                    in.swiggy.android.feature.logout.a.H(shimmerFrameLayout, true);
                }
                View view2 = this.n3;
                if (view2 != null && (viewFindViewById = view2.findViewById(in.swiggy.android.swiggylynx.e.lynxShimmerBackButton)) != null) {
                    viewFindViewById.setOnClickListener(new in.swiggy.android.dogallery.ui.a(this, 28));
                }
            }
            u1 u1Var = this.p1;
            if (u1Var != null) {
                u1Var.e(null);
            }
            this.x1 = false;
            View view3 = this.n3;
            if (view3 != null) {
                view3.setVisibility(0);
            }
            View view4 = this.p3;
            if (view4 != null) {
                view4.setVisibility(0);
            }
            ShimmerFrameLayout shimmerFrameLayout2 = this.o3;
            if (shimmerFrameLayout2 != null) {
                shimmerFrameLayout2.startShimmer();
            }
            this.p1 = kotlinx.coroutines.n.w(LifecycleOwnerKt.getLifecycleScope(this), null, null, new LynxActivity$toggleLynxShimmer$2(this, null), 3);
        }
    }

    public final void F1(boolean z) {
        if (com.facebook.appevents.j.O(K0().getValue("android_in_app_review_webview"), false)) {
            Map map = this.J2;
            if (map == null) {
                Intrinsics.l("extraParamaters");
                throw null;
            }
            String str = (String) map.get("showInAppRating");
            if (str == null) {
                str = "";
            }
            if (com.facebook.appevents.j.O(str, false) || z) {
                String value = K0().getValue("in_app_review_track_delay");
                long jU = value != null ? com.facebook.appevents.j.U(Long.parseLong(APIConstants.AUTH_OUTSIDE_PAYU), value) : 0L;
                d dVar = new d(this, 10);
                in.swiggy.android.swiggylynx.b bVar = this.g3;
                if (bVar != null) {
                    kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(bVar), com.google.android.gms.internal.mlkit_genai_prompt.a.i(in.swiggy.android.commons.utils.f.c()), null, new LynxActivity$triggerInAppRating$$inlined$delayOnIoThread$1(jU, null, dVar), 2);
                }
            }
        }
    }

    public final boolean G1() {
        t0 t0Var;
        String strR1;
        boolean z = false;
        if (!in.swiggy.android.orderdetails.utils.b.F(K0()) || !this.O2 || !this.P2 || (t0Var = this.e3) == null) {
            return false;
        }
        SwiggyLynxWebView swiggyLynxWebView = this.C0;
        if (swiggyLynxWebView == null || (strR1 = swiggyLynxWebView.getUrl()) == null) {
            strR1 = ((this.W2 || this.X2) && this.F2 != null) ? r1() : null;
        }
        String str = strR1;
        if (((in.swiggy.android.discovery.datamanager.c) d1()).w() && ((in.swiggy.android.discovery.datamanager.c) d1()).y()) {
            z = true;
        }
        String str2 = (String) this.f3.getF87262a();
        int backStackEntryCount = getSupportFragmentManager().getBackStackEntryCount();
        FrameLayout frameLayout = this.c1;
        return t0Var.s(z, str, str2, backStackEntryCount, frameLayout != null ? frameLayout.getChildCount() : 1, ((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) N0()).f85010f.getValue()).f84864a, new d(this, 4));
    }

    @Override // in.swiggy.android.pnrscan_kit.b
    public final in.swiggy.android.pnrscan_kit.a H() {
        return this.f65915k.H();
    }

    public final in.swiggy.android.commons.utils.contextservice.c H0() {
        in.swiggy.android.commons.utils.contextservice.c cVar = this.f65917m;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.l("contextService");
        throw null;
    }

    public final void H1(String str) {
        Regex regex = y.f66024a;
        String strA = y.a(str, (String) this.f3.getF87262a());
        if (strA.equals(this.d3)) {
            return;
        }
        this.d3 = strA;
        in.swiggy.android.perfkit.jankstats.b bVar = in.swiggy.android.perfkit.jankstats.b.f61864a;
        in.swiggy.android.perfkit.jankstats.b.f(this, new in.swiggy.android.perfkit.jankstats.d(6, strA, (Map) null));
    }

    public final in.swiggy.android.deeplink.c J0() {
        in.swiggy.android.deeplink.c cVar = this.f65916l;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.l("deepLinkHandler");
        throw null;
    }

    public final IFeatureFlags K0() {
        IFeatureFlags iFeatureFlags = this.U1;
        if (iFeatureFlags != null) {
            return iFeatureFlags;
        }
        Intrinsics.l("featureFlags");
        throw null;
    }

    @Override // in.swiggy.android.pnrscan_kit.b
    public final in.swiggy.android.pnrscan.network.d M() {
        return this.f65915k.M();
    }

    @Override // in.swiggy.android.web.k
    public final LifecycleOwner M0() {
        return this;
    }

    public final in.swiggy.koordinates.compass.core.b N0() {
        in.swiggy.koordinates.compass.core.b bVar = this.u;
        if (bVar != null) {
            return bVar;
        }
        Intrinsics.l("locationContext");
        throw null;
    }

    public final in.swiggy.android.swiggylynx.usecase.f O0() {
        return (in.swiggy.android.swiggylynx.usecase.f) this.r2.getF87262a();
    }

    @Override // in.swiggy.android.pnrscan_kit.b
    public final void P() {
        this.f65915k.P();
    }

    @Override // in.swiggy.android.swiggylynx.ui.c
    public final Context P0() {
        return this;
    }

    @Override // in.swiggy.android.web.k
    public final Context Q() {
        return this;
    }

    @Override // in.swiggy.android.swiggylynx.webviewclient.b
    /* JADX INFO: renamed from: Q0, reason: from getter */
    public final boolean getO2() {
        return this.O2;
    }

    public final in.swiggy.android.analytics.interfaces.a S0() {
        in.swiggy.android.analytics.interfaces.a aVar = this.x;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("mSwiggyEventHandler");
        throw null;
    }

    public final in.swiggy.android.dependencyconfig.g T0() {
        in.swiggy.android.dependencyconfig.g gVar = this.C;
        if (gVar != null) {
            return gVar;
        }
        Intrinsics.l("mSwiggyLynxInterface");
        throw null;
    }

    @Override // in.swiggy.android.pnrscan_kit.b
    public final void U() {
        this.f65915k.U();
    }

    public final in.swiggy.android.swiggylynx.mixpanel.b U0() {
        return (in.swiggy.android.swiggylynx.mixpanel.b) this.j3.getF87262a();
    }

    @Override // com.swiggy.lynx.webinterface.c
    public final void V(boolean z, String str, com.swiggy.lynx.plugin.core.showheader.f fVar, Function0 function0, Function0 function1) {
        com.swiggy.lynx.plugin.core.showheader.i iVarB;
        String strA;
        str.getClass();
        function0.getClass();
        function1.getClass();
        View viewFindViewById = findViewById(in.swiggy.android.swiggylynx.e.toolbar);
        if (!z) {
            ConstraintLayout constraintLayout = (ConstraintLayout) findViewById(in.swiggy.android.swiggylynx.e.header);
            if (constraintLayout != null) {
                constraintLayout.setVisibility(8);
            }
            if (viewFindViewById instanceof AdvancedToolbar) {
                AdvancedToolbar advancedToolbar = (AdvancedToolbar) viewFindViewById;
                advancedToolbar.setTitle((CharSequence) null);
                advancedToolbar.setNavigationOnClickListener(new in.swiggy.android.commonsui.view.errorview.a(13, function0));
                return;
            }
            return;
        }
        int i2 = 8388611;
        if (fVar != null && (strA = fVar.a()) != null) {
            if (strA.equals(TitleAlignmentEnum.CENTRE.getValue())) {
                i2 = 1;
            } else if (strA.equals(TitleAlignmentEnum.RIGHT.getValue())) {
                i2 = 8388613;
            } else if (!strA.equals(TitleAlignmentEnum.LEFT.getValue())) {
                strA.equals(TitleAlignmentEnum.INVALID.getValue());
            }
        }
        ConstraintLayout constraintLayout2 = (ConstraintLayout) findViewById(in.swiggy.android.swiggylynx.e.header);
        if (constraintLayout2 != null) {
            constraintLayout2.setVisibility(0);
        }
        if (viewFindViewById instanceof AdvancedToolbar) {
            AdvancedToolbar advancedToolbar2 = (AdvancedToolbar) viewFindViewById;
            advancedToolbar2.setTitle(str);
            advancedToolbar2.setTextGravity(i2);
            int i3 = 12;
            if (fVar != null && (iVarB = fVar.b()) != null) {
                advancedToolbar2.setTrailingButtonIconAppearance(in.swiggy.android.commonsui.ui.o.CloseNavigationAppearance);
                advancedToolbar2.setTrailingOnClickListener(new in.swiggy.android.dogallery.ui.a(new in.swiggy.android.payment.utility.placeorder.e(i3, iVarB, this), 29));
            }
            advancedToolbar2.setNavigationOnClickListener(new in.swiggy.android.commonsui.view.errorview.a(i3, function0));
        }
    }

    @Override // in.swiggy.android.web.b
    /* JADX INFO: renamed from: V0, reason: from getter */
    public final boolean getE2() {
        return this.E2;
    }

    @Override // in.swiggy.android.commonsui.ui.service.a
    public final void W(String str) {
        in.swiggy.android.swiggylynx.utils.f.B(str, K0(), new e(this, 0));
    }

    public final in.swiggy.android.navigation.a W0() {
        in.swiggy.android.navigation.a aVar = this.y;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("navigationContext");
        throw null;
    }

    @Override // in.swiggy.android.pnrscan_kit.b
    public final void X() {
        this.f65915k.X();
    }

    public final in.swiggy.android.analytics.newrelic.b Y0() {
        in.swiggy.android.analytics.newrelic.b bVar = this.t;
        if (bVar != null) {
            return bVar;
        }
        Intrinsics.l("newrelicPerformanceUtils");
        throw null;
    }

    @Override // in.swiggy.android.pnrscan_kit.b
    public final void Z(SwiggyLynxWebView swiggyLynxWebView, String str) {
        str.getClass();
        this.f65915k.Z(swiggyLynxWebView, str);
    }

    public final String a1() {
        return (this.O2 && (Intrinsics.e(this.T2, "home") || Intrinsics.e(this.T2, "deeplink")) && ((in.swiggy.android.discovery.datamanager.c) d1()).w()) ? "true" : in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        super.attachBaseContext(_COROUTINE.a.o(context, this));
    }

    @Override // in.swiggy.android.web.k
    public final in.swiggy.android.permission.d b0() {
        return this.v2;
    }

    @Override // in.swiggy.android.swiggylynx.webviewclient.b
    public void b1(boolean z) {
        View view;
        View view2;
        this.W2 = z;
        if (!z) {
            in.swiggy.android.lottieloader.databinding.a aVar = this.A2;
            if (aVar != null && (view = aVar.f10142e) != null) {
                view.setVisibility(8);
            }
            in.swiggy.android.web.loader.b bVar = this.V2;
            if (bVar != null) {
                bVar.c();
            }
            FrameLayout frameLayout = (FrameLayout) findViewById(in.swiggy.android.swiggylynx.e.loaderContainer);
            if (frameLayout != null) {
                frameLayout.setVisibility(8);
            }
            if (O0().h()) {
                O0().d();
                return;
            }
            return;
        }
        if (A1() && this.A2 != null) {
            E1(false);
            in.swiggy.android.lottieloader.databinding.a aVar2 = this.A2;
            if (aVar2 == null || (view2 = aVar2.f10142e) == null) {
                return;
            }
            view2.setVisibility(0);
            return;
        }
        if (r3 && (!Intrinsics.e(this.T2, "instamart") || !((in.swiggy.android.discovery.datamanager.c) d1()).w())) {
            E1(false);
            in.swiggy.android.web.loader.b bVar2 = this.V2;
            if (bVar2 != null) {
                bVar2.d();
                return;
            }
            return;
        }
        if (O0().h()) {
            E1(false);
            O0().i();
            return;
        }
        if (this.P2 && this.O2 && ((in.swiggy.android.web.tejas.resources.j) this.l3.getF87262a()).a()) {
            E1(true);
            FrameLayout frameLayout2 = (FrameLayout) findViewById(in.swiggy.android.swiggylynx.e.loaderContainer);
            if (frameLayout2 != null) {
                frameLayout2.setVisibility(8);
                return;
            }
            return;
        }
        E1(false);
        FrameLayout frameLayout3 = (FrameLayout) findViewById(in.swiggy.android.swiggylynx.e.loaderContainer);
        if (frameLayout3 != null) {
            frameLayout3.setVisibility(0);
        }
    }

    public final in.swiggy.android.tejas.feature.overlay.a c1() {
        in.swiggy.android.tejas.feature.overlay.a aVar = this.Y1;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("overlayDataProvider");
        throw null;
    }

    @Override // in.swiggy.android.web.b
    public final HashMap d0() {
        HashMap map = new HashMap();
        in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.i.Companion.getClass();
        String strA = in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.f.a();
        if (!StringsKt.T(strA)) {
            map.put("conversation_id", strA);
        }
        List list = this.D2;
        if (list != null) {
            if (list.isEmpty()) {
                list = null;
            }
            if (list != null) {
                map.put("available_sources", CollectionsKt.b0(list, ",", null, null, null, 62));
            }
        }
        if (map.isEmpty()) {
            return null;
        }
        return map;
    }

    public final in.swiggy.android.discovery.pageskeleton.datamanager.b d1() {
        in.swiggy.android.discovery.pageskeleton.datamanager.b bVar = this.Z1;
        if (bVar != null) {
            return bVar;
        }
        Intrinsics.l("pageSkeletonDataManager");
        throw null;
    }

    @Override // in.swiggy.android.web.k
    public final in.swiggy.android.permission.d f0() {
        return this.t2;
    }

    public final SharedPreferences f1() {
        SharedPreferences sharedPreferences = this.o;
        if (sharedPreferences != null) {
            return sharedPreferences;
        }
        Intrinsics.l("sharedPreferences");
        throw null;
    }

    @Override // in.swiggy.android.pnrscan_kit.b
    public final void g(String str) {
        str.getClass();
        this.f65915k.g(str);
    }

    @Override // in.swiggy.android.deeplink.interfaces.f
    public final String h0() {
        return "LynxScreen";
    }

    @Override // in.swiggy.android.web.b
    /* JADX INFO: renamed from: h1, reason: from getter */
    public final boolean getC2() {
        return this.C2;
    }

    @Override // in.swiggy.android.swiggylynx.webviewclient.b
    public final void i(boolean z) {
        this.C2 = z;
    }

    public final in.swiggy.android.swiggylynx.state.b i1() {
        in.swiggy.android.swiggylynx.state.b bVar = this.T1;
        if (bVar != null) {
            return bVar;
        }
        Intrinsics.l("stateManager");
        throw null;
    }

    @Override // in.swiggy.android.pnrscan_kit.b
    public final void k() {
        this.f65915k.k();
    }

    @Override // in.swiggy.android.pnrscan_kit.b
    public final in.swiggy.android.pnrscan_kit.o k0() {
        return this.f65915k.k0();
    }

    public final io.reactivex.disposables.a k1() {
        io.reactivex.disposables.a aVarS3;
        in.swiggy.android.swiggylynx.b bVar = this.g3;
        return (bVar == null || (aVarS3 = bVar.S3()) == null) ? this.B2 : aVarS3;
    }

    @Override // in.swiggy.android.pnrscan_kit.b
    public final in.swiggy.android.pnrscan_kit.k m() {
        return this.f65915k.m();
    }

    @Override // in.swiggy.android.pnrscan_kit.b
    public final void m0() {
        this.f65915k.m0();
    }

    @Override // in.swiggy.android.commonsui.ui.service.a
    public final int n() {
        return in.swiggy.android.swiggylynx.utils.f.r(K0());
    }

    @Override // in.swiggy.android.swiggylynx.webviewclient.b
    public final void n1(boolean z) {
        this.E2 = z;
    }

    @Override // in.swiggy.android.swiggylynx.webviewclient.b
    public final void o0(String str) {
        U0().c(str);
        H1(str);
    }

    @Override // in.swiggy.android.swiggylynx.webviewclient.b
    public final void o1(String str) {
        U0().c(str);
        if (this.Y2 && !this.X2) {
            this.Y2 = false;
            B1("lynx_generic_error_recovered", o0.b(new Pair("is_checkout_flow", String.valueOf(in.swiggy.android.widget_item_large_dinersone_restaurant.di.a.t(this.e1)))));
        }
        if (this.O2) {
            dagger.a aVar = this.V;
            if (aVar == null) {
                Intrinsics.l("imCartImprovementChangesUseCase");
                throw null;
            }
            if (!((in.swiggy.android.swiggylynx.usecase.c) aVar.get()).c() || this.A1) {
                return;
            }
            u1 u1Var = this.y1;
            if (u1Var != null) {
                u1Var.e(null);
            }
            this.y1 = kotlinx.coroutines.n.w(LifecycleOwnerKt.getLifecycleScope(this), null, null, new LynxActivity$onPageFinished$1(this, null), 3);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onActivityResult(int i2, int i3, Intent intent) {
        SwiggyLynxWebView swiggyLynxWebView = this.C0;
        if (swiggyLynxWebView != null) {
            swiggyLynxWebView.g(i2, i3, intent);
        }
        in.swiggy.android.swiggylynx.webchromeclient.c cVar = this.h3;
        if (cVar == null) {
            Intrinsics.l("webChromeClient");
            throw null;
        }
        cVar.a(i2, i3, intent);
        in.swiggy.android.widget.grid.meals.view.di.a.w(Y0(), this.C0, i2, i3, "lynx_activity");
        in.swiggy.android.widget.grid.meals.view.di.a.v(S0(), this.C0, i2, i3, "lynx_activity");
        if (this.C0 == null) {
            in.swiggy.android.commons.utils.w.l("lynx_activity", new Throwable());
        }
        super.onActivityResult(i2, i3, intent);
    }

    /* JADX WARN: Code duplicated, block: B:82:0x0245  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v8, types: [android.view.View, in.swiggy.android.commonsui.view.errorview.ErrorViewV2] */
    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r15v10 */
    /* JADX WARN: Type inference failed for: r15v11 */
    /* JADX WARN: Type inference failed for: r15v2, types: [int] */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [int] */
    /* JADX WARN: Type inference failed for: r4v6 */
    @Override // dagger.android.support.DaggerAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        ?? r4;
        ?? r15;
        ?? r0;
        boolean z;
        Object obj;
        ProgressBar progressBar;
        in.swiggy.koordinates.core.e eVar;
        super.onCreate(bundle);
        boolean z2 = false;
        if (in.swiggy.android.orderdetails.utils.b.F(K0())) {
            if (bundle == null || !bundle.getBoolean("im_cart_entry_location_captured")) {
                eVar = ((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) N0()).f85010f.getValue()).f84864a;
            } else {
                eVar = (bundle.containsKey("im_cart_entry_latitude") && bundle.containsKey("im_cart_entry_longitude")) ? new in.swiggy.koordinates.core.e(bundle.getDouble("im_cart_entry_latitude"), bundle.getDouble("im_cart_entry_longitude")) : null;
            }
            this.e3 = new t0(eVar);
        }
        IFeatureFlags iFeatureFlagsK0 = K0();
        in.swiggy.android.analytics.interfaces.a aVarS0 = S0();
        dagger.a aVar = this.l2;
        if (aVar == null) {
            Intrinsics.l("pnrServerExtractorInstance");
            throw null;
        }
        this.f65915k.a(this, iFeatureFlagsK0, aVarS0, aVar);
        int i2 = 0;
        androidx.activity.u.a(this, new androidx.activity.o0(0, 0, 1, new m0(i2)), new androidx.activity.o0(n(), E(), 1, new m0(i2)));
        in.swiggy.android.feature.loyalty.a aVar2 = this.j2;
        if (aVar2 == null) {
            Intrinsics.l("loyaltyStore");
            throw null;
        }
        aVar2.a();
        String stringExtra = getIntent().getStringExtra("source_screen");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.T2 = stringExtra;
        in.swiggy.android.swiggylynx.b bVar = (in.swiggy.android.swiggylynx.b) new ViewModelProvider(this).get(in.swiggy.android.swiggylynx.b.class);
        this.g3 = bVar;
        if (bVar != null) {
            dagger.b bVar2 = this.A;
            if (bVar2 == null) {
                Intrinsics.l("lynxActivityViewModelMembersInjector");
                throw null;
            }
            bVar2.injectMembers(bVar);
        }
        in.swiggy.android.swiggylynx.b bVar3 = this.g3;
        if (bVar3 != null) {
            bVar3.init();
        }
        in.swiggy.android.swiggylynx.b bVar4 = this.g3;
        if (bVar4 != null) {
            bVar4.T3();
        }
        O0().c();
        i1().f(bundle);
        try {
            Bundle extras = getIntent().getExtras();
            Serializable serializable = extras != null ? extras.getSerializable("parentData") : null;
            View decorView = getWindow().getDecorView();
            decorView.getClass();
            com.google.common.util.concurrent.c.i(decorView, new in.swiggy.android.feature.landing.service.b(6, this, (ArrayList) serializable, bundle));
            O0().g();
            setContentView(in.swiggy.android.swiggylynx.f.activity_lynx);
            _COROUTINE.a.e(this);
            try {
                try {
                    if (this.h3 == null) {
                        try {
                            z1();
                            SharedPreferences sharedPreferencesF1 = f1();
                            in.swiggy.android.permission.b bVar5 = this.u2;
                            in.swiggy.android.permission.b bVar6 = this.w2;
                            in.swiggy.android.permission.b bVar7 = this.y2;
                            try {
                                in.swiggy.android.permission.b bVar8 = this.v2;
                                IFeatureFlags iFeatureFlagsK1 = K0();
                                in.swiggy.android.mvvm.services.k kVar = this.n;
                                if (kVar == null) {
                                    Intrinsics.l("resourceService");
                                    throw null;
                                }
                                z = false;
                                this.h3 = new in.swiggy.android.swiggylynx.webchromeclient.c(this, this, sharedPreferencesF1, bVar5, bVar6, bVar7, bVar8, this, iFeatureFlagsK1, kVar, H0(), E0(), this.c3, S0());
                                obj = bVar5;
                            } catch (Throwable th) {
                                th = th;
                                z2 = false;
                                r4 = 3;
                                r15 = z2;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            z2 = false;
                        }
                        in.swiggy.android.commons.utils.w.l("LynxActivity", th);
                        setContentView(in.swiggy.android.swiggylynx.f.lynx_error_view_layout);
                        r0 = (ErrorViewV2) findViewById(in.swiggy.android.swiggylynx.e.errorContainerControllerV2);
                        if (r0 != 0) {
                            r0.setErrorType(2);
                            r0.setVisibility(r15);
                            r0.setActionClickListener(new d(this, r4));
                        }
                        getOnBackPressedDispatcher().b(this.m3, this);
                        return;
                    }
                    z = false;
                    obj = decorView;
                    if (progressBar == null) {
                        Intrinsics.l("progressBar");
                        throw null;
                    }
                    C1(progressBar, this.O2);
                    x1();
                    kotlinx.coroutines.n.w(LifecycleOwnerKt.getLifecycleScope(this), null, null, new LynxActivity$initFlowListener$1(this, null), 3);
                    SwiggyLynxWebView swiggyLynxWebView = this.C0;
                    if (swiggyLynxWebView != null) {
                        swiggyLynxWebView.setNewrelicPerformanceUtils(Y0());
                    }
                    getOnBackPressedDispatcher().b(this.m3, this);
                    return;
                } catch (Throwable th3) {
                    th = th3;
                    r4 = obj;
                    r15 = z;
                    in.swiggy.android.commons.utils.w.l("LynxActivity", th);
                    setContentView(in.swiggy.android.swiggylynx.f.lynx_error_view_layout);
                    r0 = (ErrorViewV2) findViewById(in.swiggy.android.swiggylynx.e.errorContainerControllerV2);
                    if (r0 != 0) {
                        r0.setErrorType(2);
                        r0.setVisibility(r15);
                        r0.setActionClickListener(new d(this, r4));
                    }
                }
                O0().a();
                this.C0 = (SwiggyLynxWebView) findViewById(in.swiggy.android.swiggylynx.e.defaultLynxView);
                this.c1 = (FrameLayout) findViewById(in.swiggy.android.swiggylynx.e.webContainer);
                View viewFindViewById = findViewById(in.swiggy.android.swiggylynx.e.determinateBar);
                viewFindViewById.getClass();
                this.g1 = (ProgressBar) viewFindViewById;
                this.O2 = getIntent().getBooleanExtra("isInstamart", z);
                getIntent().getBooleanExtra("isInstaMax", z);
                getIntent().getBooleanExtra("isInsanelygood", z);
                this.Q2 = getIntent().getBooleanExtra("isQuiz", z);
                String stringExtra2 = getIntent().getStringExtra("orderJson");
                if (stringExtra2 == null) {
                    stringExtra2 = "";
                }
                this.R2 = stringExtra2;
                String stringExtra3 = getIntent().getStringExtra("launchScreen");
                if (stringExtra3 == null) {
                    stringExtra3 = "";
                }
                this.S2 = stringExtra3;
                String stringExtra4 = getIntent().getStringExtra("source");
                if (stringExtra4 == null) {
                    stringExtra4 = "";
                }
                this.U2 = stringExtra4;
                r3 = getIntent().getBooleanExtra("show_dash_loaders", z);
                progressBar = this.g1;
            } catch (Throwable th4) {
                th = th4;
            }
        } catch (Throwable th5) {
            th = th5;
            r4 = 3;
            r15 = 0;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        in.swiggy.android.tejas.oldapi.network.responses.a0 a0Var;
        in.swiggy.android.tejas.oldapi.network.responses.a0 a0VarD;
        in.swiggy.android.tejas.oldapi.network.responses.a0 a0VarD2;
        U0().a(null);
        in.swiggy.android.swiggylynx.webviewclient.e eVar = this.i3;
        if (eVar != null) {
            eVar.k();
        }
        SwiggyLynxWebView swiggyLynxWebView = this.C0;
        if (swiggyLynxWebView != null) {
            swiggyLynxWebView.c();
        }
        int i2 = 0;
        if (q3) {
            q3 = false;
            W0();
            in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.i.Companion.getClass();
            String strA = in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.f.a();
            strA.getClass();
            in.swiggy.android.feature.chatbubble.v2.manager.b.f47915m = false;
            MutableLiveData mutableLiveData = in.swiggy.android.feature.chatbubble.a.f47849a;
            in.swiggy.android.feature.chatbubble.a.f(System.currentTimeMillis(), strA, true);
            W0().j(this);
            in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.f.b();
        }
        Object systemService = getSystemService("vibrator");
        in.swiggy.android.tejas.oldapi.network.responses.f fVar = null;
        Object[] objArr = 0;
        Vibrator vibrator = systemService instanceof Vibrator ? (Vibrator) systemService : null;
        if (vibrator != null) {
            vibrator.cancel();
        }
        if (this.M2 == 1123 && !this.W2) {
            io.reactivex.processors.a aVar = this.D;
            if (aVar == null) {
                Intrinsics.l("refundStatus");
                throw null;
            }
            in.swiggy.android.tejas.oldapi.network.responses.p pVar = (in.swiggy.android.tejas.oldapi.network.responses.p) aVar.s();
            if (Intrinsics.e((pVar == null || (a0VarD2 = pVar.getRefundStatusDetails()) == null) ? null : Boolean.valueOf(a0VarD2.getIsUserRefundStatusChanged()), Boolean.TRUE)) {
                a0Var = (pVar == null || (a0VarD = pVar.getRefundStatusDetails()) == null) ? null : in.swiggy.android.tejas.oldapi.network.responses.a0.a(a0VarD);
            } else {
                a0Var = new in.swiggy.android.tejas.oldapi.network.responses.a0(i2);
            }
            io.reactivex.processors.a aVar2 = this.E;
            if (aVar2 == null) {
                Intrinsics.l("refundCrouton");
                throw null;
            }
            aVar2.t(Boolean.FALSE);
            io.reactivex.processors.a aVar3 = this.D;
            if (aVar3 == null) {
                Intrinsics.l("refundStatus");
                throw null;
            }
            aVar3.t(pVar != null ? in.swiggy.android.tejas.oldapi.network.responses.p.b(pVar, a0Var) : new in.swiggy.android.tejas.oldapi.network.responses.p(fVar, (in.swiggy.android.tejas.oldapi.network.responses.a0) (objArr == true ? 1 : 0), 7));
        }
        this.O2 = false;
        r3 = false;
        k1().dispose();
        u1 u1Var = this.p1;
        if (u1Var != null) {
            u1Var.e(null);
        }
        this.p1 = null;
        this.x1 = false;
        SwiggyLynxWebView swiggyLynxWebView2 = this.C0;
        if (swiggyLynxWebView2 != null) {
            swiggyLynxWebView2.destroy();
        }
        this.B2.dispose();
        super.onDestroy();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onNewIntent(Intent intent) {
        intent.getClass();
        super.onNewIntent(intent);
        SwiggyLynxWebView swiggyLynxWebView = this.C0;
        if (swiggyLynxWebView != null) {
            swiggyLynxWebView.h(intent);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        super.onPause();
        this.b3 = true;
        SwiggyLynxWebView swiggyLynxWebView = this.C0;
        if (swiggyLynxWebView != null) {
            swiggyLynxWebView.evaluateJavascript("window.pagePause();", null);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        super.onResume();
        getWindow().getDecorView().requestApplyInsets();
        W0().j(this);
        SwiggyLynxWebView swiggyLynxWebView = this.C0;
        if (swiggyLynxWebView != null) {
            swiggyLynxWebView.evaluateJavascript("window.pageResume();", null);
        }
        this.b3 = false;
        if (this.O2) {
            if (s3) {
                w.k(this.C0, getIntent().getExtras());
            }
            s3 = true;
        }
        try {
            S0().p(S0().t("web_view", "LYNX_ACTIVITY", ((n) new in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a(kotlin.jvm.internal.q.a(n.class), new j(this, 1)).getF87262a()).a().getUrl(), 9999));
        } catch (Exception e2) {
            in.swiggy.android.commons.utils.w.l("LynxActivity", e2);
        }
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        t0 t0Var;
        bundle.getClass();
        super.onSaveInstanceState(bundle);
        if (in.swiggy.android.orderdetails.utils.b.F(K0()) && (t0Var = this.e3) != null) {
            bundle.putBoolean("im_cart_entry_location_captured", true);
            in.swiggy.koordinates.core.e eVarI = t0Var.i();
            if (eVarI != null) {
                bundle.putDouble("im_cart_entry_latitude", eVarI.f85061a);
                bundle.putDouble("im_cart_entry_longitude", eVarI.b);
            }
        }
        i1().d(bundle);
        in.swiggy.android.swiggylynx.state.b bVarI1 = i1();
        SwiggyLynxWebView swiggyLynxWebView = this.C0;
        String url = swiggyLynxWebView != null ? swiggyLynxWebView.getUrl() : null;
        if (url == null) {
            url = "";
        }
        bVarI1.g(bundle, url);
    }

    public final String r1() {
        String str = this.F2;
        if (str != null) {
            return str;
        }
        Intrinsics.l(PaymentConstants.URL);
        throw null;
    }

    public final in.swiggy.android.repositories.interfaces.a s1() {
        in.swiggy.android.repositories.interfaces.a aVar = this.q;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l(LogSubCategory.Action.USER);
        throw null;
    }

    public final WhitelistedDeeplinkDomainConfig t1() {
        Object failure;
        String value = K0().getValue("whitelisted_deeplink_domains_allowed_in_app");
        if (value == null) {
            value = "{ \"whitelistedDomains\": [\"swiggy.com\", \"swig.gy\", \"d1.swiggyops.de\", \"u4.swiggyops.de\", \"staging-stores.swiggyops.de\", \"sf.swiggyops.de\", \"gifting-ui-ui-cont.uat.singapore.swig.gy\", \"ofo-service.u4.singapore.swig.gy\", \"social-ofo-mweb.sf.singapore.swig.gy\", \"social-ofo-mweb.u4.singapore.swig.gy\", \"social-ofo-mweb.uat.singapore.swig.gy\", \"nyee-mweb.uat.singapore.swig.gy\", \"staging.swiggy.com\", \"reviews.swiggy.com\", \"swiggy.scenes.social\", \"portal.stg.swiggyops.de\", \"sw-moments-new-onboard-loader-mweb.u4.singapore.swig.gy\", \"swiggy.cloud\", \"sw-moments-gifter-flow-mweb.u4.singapore.swig.gy\", \"surveymonkey.com\", \"dineout.co.in\", \"instamart.in\", \"joinplayroom.com\"],\"isFeatureEnabledV2\":\"false\" }";
        }
        try {
            kotlin.k kVar = Result.b;
            kotlinx.serialization.json.a aVar = kotlinx.serialization.json.b.f88604d;
            aVar.getClass();
            failure = (WhitelistedDeeplinkDomainConfig) aVar.b(value, WhitelistedDeeplinkDomainConfig.INSTANCE.serializer());
        } catch (Throwable th) {
            kotlin.k kVar2 = Result.b;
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

    @Override // com.swiggy.lynx.webinterface.c
    public final void u0(String str, Map map, boolean z, boolean z2, boolean z3, String str2) {
        in.swiggy.android.web.loader.b bVar;
        String str3;
        WebSettings settings;
        Context context;
        str.getClass();
        map.getClass();
        if (z) {
            SwiggyLynxWebView swiggyLynxWebView = new SwiggyLynxWebView(this);
            FrameLayout frameLayout = (FrameLayout) findViewById(in.swiggy.android.swiggylynx.e.webContainer);
            if (frameLayout != null) {
                frameLayout.addView(swiggyLynxWebView);
            }
            this.C0 = swiggyLynxWebView;
            y1(swiggyLynxWebView, null);
        }
        if (z) {
            com.bumptech.glide.d.T(this, f1());
        }
        LinkedHashMap linkedHashMapK = p0.k(this.I2, map);
        U0().c(str);
        WhitelistedDeeplinkDomainConfig whitelistedDeeplinkDomainConfigT1 = t1();
        String strA = k.a.A(str);
        if (strA.equals("invalid")) {
            in.swiggy.android.commons.utils.w.l("LynxActivity", new IllegalHostException(str));
        }
        boolean z4 = in.swiggy.android.commons.utils.c.I(str, whitelistedDeeplinkDomainConfigT1.getF65939a(), new in.swiggy.android.swiggylynx.plugin.cart.h(6)) || !(Intrinsics.e(this.T2, "deeplink") || Intrinsics.e(this.T2, "login"));
        this.N2 = StringsKt.K(str, "conversations", true) && D0(this);
        boolean zK = StringsKt.K(str, "conversations", true);
        q3 = zK;
        if (zK) {
            W0();
            in.swiggy.android.feature.chatbubble.v2.manager.b bVar2 = in.swiggy.android.feature.chatbubble.v2.manager.b.f47904a;
            if (in.swiggy.android.feature.chatbubble.v2.manager.b.f47910h) {
                in.swiggy.android.feature.chatbubble.v2.manager.b.d(bVar2);
            } else {
                WindowManager windowManager = FloatingBubbleService.f47837l;
                com.facebook.appevents.internal.e.D();
            }
        }
        if (this.O2) {
            if (A1()) {
                in.swiggy.android.lottieloader.k kVar = this.c2;
                if (kVar == null) {
                    Intrinsics.l("lottieLoaderFactory");
                    throw null;
                }
                in.swiggy.android.mvvm.base.a aVarA = kVar.a(ScreenName.INSTAMART_L2, -1, new in.swiggy.android.swiggylynx.plugin.payment.upiplugin.isupiavailable.a(24));
                if (aVarA instanceof in.swiggy.android.lottieloader.l) {
                    in.swiggy.android.lottieloader.databinding.a aVar = (in.swiggy.android.lottieloader.databinding.a) androidx.databinding.h.d(getLayoutInflater(), in.swiggy.android.lottieloader.n.lottie_loader_layout, this.C0, true, null);
                    this.A2 = aVar;
                    in.swiggy.android.lottieloader.l lVar = (in.swiggy.android.lottieloader.l) aVarA;
                    if (aVar != null) {
                        aVar.c0(lVar);
                    }
                    lVar.init();
                }
                bVar = null;
            } else {
                androidx.databinding.z zVarD = androidx.databinding.h.d(getLayoutInflater(), in.swiggy.android.web.f.view_instamart_loader, this.C0, true, null);
                zVarD.getClass();
                in.swiggy.android.web.databinding.c cVar = (in.swiggy.android.web.databinding.c) zVarD;
                SharedPreferences sharedPreferencesF1 = f1();
                io.reactivex.disposables.a aVarK1 = k1();
                in.swiggy.android.commonsui.view.fonts.d dVar = this.z;
                if (dVar == null) {
                    Intrinsics.l("fontService");
                    throw null;
                }
                in.swiggy.android.web.utility.a aVar2 = this.Q;
                if (aVar2 == null) {
                    Intrinsics.l("instamartLottieLoaderHelper");
                    throw null;
                }
                in.swiggy.android.web.loader.a aVar3 = new in.swiggy.android.web.loader.a(sharedPreferencesF1, aVarK1, dVar, aVar2);
                cVar.Z(aVar3);
                bVar = aVar3;
            }
        } else if (this.Q2) {
            androidx.databinding.z zVarD2 = androidx.databinding.h.d(getLayoutInflater(), in.swiggy.android.web.f.view_quiz_loader, this.C0, true, null);
            zVarD2.getClass();
            in.swiggy.android.web.databinding.d dVar2 = (in.swiggy.android.web.databinding.d) zVarD2;
            in.swiggy.android.mvvm.services.k kVar2 = this.n;
            if (kVar2 == null) {
                Intrinsics.l("resourceService");
                throw null;
            }
            in.swiggy.android.web.loader.d dVar3 = new in.swiggy.android.web.loader.d(kVar2, f1());
            dVar2.Z(dVar3);
            bVar = dVar3;
        } else {
            androidx.databinding.z zVarD3 = androidx.databinding.h.d(getLayoutInflater(), in.swiggy.android.dash.i.view_web_loading, this.C0, true, null);
            zVarD3.getClass();
            in.swiggy.android.web.loader.b bVar3 = new in.swiggy.android.web.loader.b();
            ((in.swiggy.android.dash.databinding.u1) zVarD3).Z(bVar3);
            bVar = bVar3;
        }
        this.V2 = bVar;
        if (z4 && !strA.equals("invalid")) {
            in.swiggy.android.repositories.interfaces.a aVarS1 = s1();
            in.swiggy.android.commons.utils.contextservice.c cVarH0 = H0();
            in.swiggy.koordinates.compass.core.b bVarN0 = N0();
            String str4 = this.G2;
            if (str4 == null) {
                Intrinsics.l("webFlow");
                throw null;
            }
            in.swiggy.android.repositories.interfaces.b bVarU1 = u1();
            SharedPreferences sharedPreferencesF2 = f1();
            IFeatureFlags iFeatureFlagsK0 = K0();
            IFoodCartMetadataService iFoodCartMetadataService = this.s;
            if (iFoodCartMetadataService == null) {
                Intrinsics.l("foodCartMetadataService");
                throw null;
            }
            String cartAddressId$default = IFoodCartMetadataService.getCartAddressId$default(iFoodCartMetadataService, null, 1, null);
            SwiggyLynxWebView swiggyLynxWebView2 = this.C0;
            in.swiggy.android.commons.utils.a aVarE0 = E0();
            in.swiggy.android.feature.ozone.a aVar4 = this.R;
            if (aVar4 == null) {
                Intrinsics.l("ozoneStorageManager");
                throw null;
            }
            in.swiggy.android.instamart.repository.k kVar3 = this.T;
            if (kVar3 == null) {
                Intrinsics.l("storeIdRepository");
                throw null;
            }
            String strF = kVar3.f(StoreType.PRIMARY);
            Set set = this.H2;
            if (set == null) {
                Intrinsics.l("plugins");
                throw null;
            }
            Map mapD = w.d(set);
            String appsFlyerUID = AppsFlyerLib.getInstance().getAppsFlyerUID(this);
            String strA1 = a1();
            String strValueOf = String.valueOf(((in.swiggy.android.discovery.datamanager.c) d1()).w());
            String strValueOf2 = String.valueOf(((in.swiggy.android.discovery.datamanager.c) d1()).C());
            AppType appTypeA = ((in.swiggy.android.dependencyconfig.d) E0()).a();
            in.swiggy.android.commons.remoteConfig.a aVar5 = this.e2;
            if (aVar5 == null) {
                Intrinsics.l("remoteConfig");
                throw null;
            }
            String strValueOf3 = String.valueOf(com.payu.crashlogger.e.B(aVar5));
            in.swiggy.android.searchresults.guidedsearch.d dVar4 = this.f2;
            if (dVar4 == null) {
                Intrinsics.l("r1FinalAddressUtil");
                throw null;
            }
            String strValueOf4 = String.valueOf(dVar4.e());
            in.swiggy.android.repositories.address.a aVar6 = this.g2;
            if (aVar6 == null) {
                Intrinsics.l("addressStore");
                throw null;
            }
            Map map2 = this.I2;
            in.swiggy.android.swiggylocation.base.a aVar7 = this.k2;
            if (aVar7 == null) {
                Intrinsics.l("addressPresentation");
                throw null;
            }
            Boolean boolValueOf = Boolean.valueOf(this.L2);
            in.swiggy.android.instamart.repository.k kVar4 = this.T;
            if (kVar4 == null) {
                Intrinsics.l("storeIdRepository");
                throw null;
            }
            in.swiggy.android.repositories.cart.interfaces.c cVar2 = this.n2;
            if (cVar2 == null) {
                Intrinsics.l("cartPrefetchService");
                throw null;
            }
            dagger.a aVar8 = this.o2;
            if (aVar8 == null) {
                Intrinsics.l("mroPrefetchService");
                throw null;
            }
            w.b(str, aVarS1, cVarH0, bVarN0, str4, bVarU1, sharedPreferencesF2, iFeatureFlagsK0, cartAddressId$default, swiggyLynxWebView2, aVarE0, aVar4, in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, strF, null, mapD, appsFlyerUID, strA1, strValueOf, strValueOf2, appTypeA, strValueOf3, strValueOf4, aVar6, map2, aVar7, boolValueOf, kVar4, cVar2, (in.swiggy.android.repositories.cart.interfaces.f) aVar8.get(), null, -2147450880);
            SwiggyLynxWebView swiggyLynxWebView3 = this.C0;
            in.swiggy.android.dependencyconfig.g gVarT0 = T0();
            ICartServiceProvider iCartServiceProvider = this.r;
            if (iCartServiceProvider == null) {
                Intrinsics.l("cartServiceProvider");
                throw null;
            }
            IFoodCartMetadataService iFoodCartMetadataService2 = this.s;
            if (iFoodCartMetadataService2 == null) {
                Intrinsics.l("foodCartMetadataService");
                throw null;
            }
            ICartService lastInteractedCartService$default = CartServiceProviderExtensionsKt.getLastInteractedCartService$default(iCartServiceProvider, iFoodCartMetadataService2, (String) null, 2, (Object) null);
            IFeatureFlags iFeatureFlagsK1 = K0();
            dagger.a aVar9 = this.W;
            if (aVar9 == null) {
                Intrinsics.l("eventsCartUtil");
                throw null;
            }
            Object obj = aVar9.get();
            obj.getClass();
            in.swiggy.android.swiggylynx.plugin.dinersCart.g gVar = (in.swiggy.android.swiggylynx.plugin.dinersCart.g) obj;
            in.swiggy.android.analytics.newrelic.b bVarY0 = Y0();
            androidx.camera.view.c cVar3 = this.U;
            if (cVar3 == null) {
                Intrinsics.l("imLynxUtils");
                throw null;
            }
            in.swiggy.android.repositories.cart.interfaces.c cVar4 = this.n2;
            if (cVar4 == null) {
                Intrinsics.l("cartPrefetchService");
                throw null;
            }
            dagger.a aVar10 = this.o2;
            if (aVar10 == null) {
                Intrinsics.l("mroPrefetchService");
                throw null;
            }
            Object obj2 = aVar10.get();
            obj2.getClass();
            in.swiggy.android.repositories.cart.interfaces.f fVar = (in.swiggy.android.repositories.cart.interfaces.f) obj2;
            SwiggyLynxWebView swiggyLynxWebView4 = this.C0;
            u.a(swiggyLynxWebView3, gVarT0, lastInteractedCartService$default, iFeatureFlagsK1, gVar, bVarY0, cVar3, cVar4, fVar, this, null, null, null, (swiggyLynxWebView4 == null || (context = swiggyLynxWebView4.getContext()) == null) ? null : context.getPackageManager(), f1(), 7168);
            SwiggyLynxWebView swiggyLynxWebView5 = this.C0;
            if (swiggyLynxWebView5 != null && (settings = swiggyLynxWebView5.getSettings()) != null) {
                settings.setMediaPlaybackRequiresUserGesture(false);
            }
            SwiggyLynxWebView swiggyLynxWebView6 = this.C0;
            if (swiggyLynxWebView6 != null) {
                SwiggyLynxWebView.Companion.getClass();
                str3 = str;
                swiggyLynxWebView6.f(str3, z.a(linkedHashMapK), z2);
            } else {
                str3 = str;
            }
            S0().a(S0().g("web_view", "LYNX_ACTIVITY", str3, "-"));
            SwiggyLynxWebView swiggyLynxWebView7 = this.C0;
            if (swiggyLynxWebView7 != null) {
                in.swiggy.android.swiggylynx.webchromeclient.c cVar5 = this.h3;
                if (cVar5 == null) {
                    Intrinsics.l("webChromeClient");
                    throw null;
                }
                swiggyLynxWebView7.setWebChromeClient(cVar5);
            }
        } else if (whitelistedDeeplinkDomainConfigT1.getB()) {
            setContentView(in.swiggy.android.swiggylynx.f.lynx_error_view_layout);
            ErrorViewV2 errorViewV2 = (ErrorViewV2) findViewById(in.swiggy.android.swiggylynx.e.errorContainerControllerV2);
            if (errorViewV2 != null) {
                errorViewV2.setErrorType(5);
                errorViewV2.setVisibility(0);
                errorViewV2.setActionClickListener(new d(this, 8));
            }
            S0().a(S0().g(Labels.Android.WEBVIEW, "impression-webview-error", str, "-"));
            HashMap map3 = new HashMap();
            map3.put(PaymentConstants.URL, str);
            Y0().h("url_not_whitelisted_error", map3);
        } else {
            SwiggyLynxWebView swiggyLynxWebView8 = this.C0;
            if (swiggyLynxWebView8 != null) {
                swiggyLynxWebView8.f(str, new HashMap(), z2);
            }
            S0().a(S0().g("web_view", "LYNX_ACTIVITY", str, "-"));
        }
        SwiggyLynxWebView swiggyLynxWebView9 = this.C0;
        if (swiggyLynxWebView9 != null) {
            swiggyLynxWebView9.l(K0());
        }
        if (z3 && str2 != null) {
            com.swiggy.lynx.webinterface.b.b(this, true, null, new in.swiggy.android.payment.utility.placeorder.e(13, this, str2), new in.swiggy.android.swiggylynx.plugin.payment.upiplugin.isupiavailable.a(22), 6);
        }
        b1(true);
    }

    public final in.swiggy.android.repositories.interfaces.b u1() {
        in.swiggy.android.repositories.interfaces.b bVar = this.N;
        if (bVar != null) {
            return bVar;
        }
        Intrinsics.l("xpExperimentContext");
        throw null;
    }

    @Override // in.swiggy.android.swiggylynx.webviewclient.a
    public final void v(List list) {
        if (list == null) {
            list = EmptyList.f87280a;
        }
        this.D2 = list;
    }

    public final void v1() {
        ConstraintLayout constraintLayout;
        ConstraintLayout constraintLayout2 = (ConstraintLayout) findViewById(in.swiggy.android.swiggylynx.e.header);
        if (constraintLayout2 == null || constraintLayout2.getVisibility() != 0 || (constraintLayout = (ConstraintLayout) findViewById(in.swiggy.android.swiggylynx.e.header)) == null) {
            return;
        }
        constraintLayout.setVisibility(8);
    }

    public final void w1(String str) {
        u1 u1Var = this.p1;
        if (u1Var != null) {
            u1Var.e(null);
        }
        this.p1 = null;
        if (!this.x1 && !str.equals("from_web")) {
            this.x1 = true;
            Y0().a("im_cart_shimmer_timeout_occurred", p0.e(new Pair("im_cart_shimmer_hide_source", str)));
        }
        View view = this.p3;
        if (view != null) {
            view.setVisibility(8);
        }
        View view2 = this.n3;
        if (view2 != null) {
            view2.setVisibility(8);
        }
        ShimmerFrameLayout shimmerFrameLayout = this.o3;
        if (shimmerFrameLayout != null) {
            shimmerFrameLayout.stopShimmer();
        }
    }

    @Override // com.swiggy.lynx.webinterface.c
    public final void x() {
        if (in.swiggy.android.orderdetails.utils.b.F(K0()) && G1()) {
            return;
        }
        this.m3.setEnabled(false);
        super.onBackPressed();
    }

    @Override // in.swiggy.android.swiggylynx.webviewclient.b
    public final void x0(boolean z, boolean z2, WebResourceRequest webResourceRequest, com.swiggy.lynx.webinterface.e eVar, boolean z3) {
        CharSequence charSequenceB;
        this.X2 = z;
        if (!z) {
            if (z2) {
                v1();
            }
            ErrorView errorView = (ErrorView) findViewById(in.swiggy.android.swiggylynx.e.errorContainer);
            if (errorView != null) {
                errorView.setVisibility(8);
            }
            ErrorViewV2 errorViewV2 = (ErrorViewV2) findViewById(in.swiggy.android.swiggylynx.e.errorContainerV2);
            if (errorViewV2 != null) {
                errorViewV2.setVisibility(8);
                return;
            }
            return;
        }
        int i2 = 1;
        if (((in.swiggy.android.commons.utils.contextservice.b) H0()).J()) {
            SwiggyLynxWebView swiggyLynxWebView = this.C0;
            if (swiggyLynxWebView != null) {
                swiggyLynxWebView.d(webResourceRequest, eVar);
            }
            if (!Intrinsics.e(f1().getString("handle_received_error", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT), "true") || eVar == null || (charSequenceB = eVar.b()) == null || !charSequenceB.equals("HTTPError")) {
                D1(z3, eVar, webResourceRequest);
            }
        } else {
            int i3 = 0;
            if (in.swiggy.android.widget_item_large_dinersone_restaurant.di.a.t(this.e1)) {
                ErrorViewV2 errorViewV3 = (ErrorViewV2) findViewById(in.swiggy.android.swiggylynx.e.errorContainerV2);
                if (errorViewV3 != null) {
                    errorViewV3.setErrorType(0);
                }
                ErrorViewV2 errorViewV4 = (ErrorViewV2) findViewById(in.swiggy.android.swiggylynx.e.errorContainerV2);
                if (errorViewV4 != null) {
                    errorViewV4.setVisibility(0);
                }
                ErrorViewV2 errorViewV5 = (ErrorViewV2) findViewById(in.swiggy.android.swiggylynx.e.errorContainerV2);
                if (errorViewV5 != null) {
                    errorViewV5.setActionClickListener(new d(this, i3));
                }
            } else {
                ErrorView errorView2 = (ErrorView) findViewById(in.swiggy.android.swiggylynx.e.errorContainer);
                if (errorView2 != null) {
                    errorView2.setErrorType(0);
                }
                ErrorView errorView3 = (ErrorView) findViewById(in.swiggy.android.swiggylynx.e.errorContainer);
                if (errorView3 != null) {
                    errorView3.setVisibility(0);
                }
                ErrorView errorView4 = (ErrorView) findViewById(in.swiggy.android.swiggylynx.e.errorContainer);
                if (errorView4 != null) {
                    errorView4.setActionClickListener(new d(this, i2));
                }
            }
        }
        V(true, "", null, new d(this, 2), new in.swiggy.android.swiggylynx.plugin.payment.upiplugin.isupiavailable.a(23));
    }

    public final void x1() {
        SwiggyLynxWebView swiggyLynxWebView;
        if ((r3 || ((Boolean) this.m2.getF87262a()).booleanValue()) && (swiggyLynxWebView = this.C0) != null) {
            in.swiggy.android.foodcart.fragments.c cVar = new in.swiggy.android.foodcart.fragments.c(swiggyLynxWebView);
            WeakHashMap weakHashMap = x0.f10008a;
            androidx.core.view.o0.m(swiggyLynxWebView, cVar);
            if (swiggyLynxWebView.isAttachedToWindow()) {
                swiggyLynxWebView.requestApplyInsets();
            } else {
                swiggyLynxWebView.addOnAttachStateChangeListener(new l());
            }
        }
    }

    public final void y1(SwiggyLynxWebView swiggyLynxWebView, ArrayList arrayList) {
        in.swiggy.android.web.utility.f fVarD;
        ArrayList arrayList2;
        LynxActivity lynxActivity = this;
        lynxActivity.p2.push(swiggyLynxWebView);
        SwiggyLynxWebView swiggyLynxWebView2 = lynxActivity.C0;
        if (swiggyLynxWebView2 != null) {
            swiggyLynxWebView2.setViewUpdateHandler(lynxActivity);
        }
        ArrayList arrayList3 = new ArrayList();
        Set<SwiggyLynxPluginData> set = lynxActivity.H2;
        if (set == null) {
            Intrinsics.l("plugins");
            throw null;
        }
        for (SwiggyLynxPluginData swiggyLynxPluginData : set) {
            if (swiggyLynxPluginData instanceof SwiggyLynxPluginData.SwiggyLynxCorePluginData) {
                SwiggyLynxPluginData.SwiggyLynxCorePluginData swiggyLynxCorePluginData = (SwiggyLynxPluginData.SwiggyLynxCorePluginData) swiggyLynxPluginData;
                SwiggyLynxWebView swiggyLynxWebView3 = lynxActivity.C0;
                io.reactivex.processors.c cVar = lynxActivity.F;
                if (cVar == null) {
                    Intrinsics.l("limitErrorProcessor");
                    throw null;
                }
                Map mapA = swiggyLynxCorePluginData.getB();
                in.swiggy.android.cappingsdk.b bVar = lynxActivity.a2;
                if (bVar == null) {
                    Intrinsics.l("frequencyCappingHelper");
                    throw null;
                }
                String appsFlyerUID = AppsFlyerLib.getInstance().getAppsFlyerUID(lynxActivity);
                in.swiggy.android.instamart.repository.k kVar = lynxActivity.T;
                if (kVar == null) {
                    Intrinsics.l("storeIdRepository");
                    throw null;
                }
                String strF = kVar.f(StoreType.PRIMARY);
                in.swiggy.android.commons.remoteConfig.a aVar = lynxActivity.e2;
                if (aVar == null) {
                    Intrinsics.l("remoteConfig");
                    throw null;
                }
                in.swiggy.android.repositories.address.a aVar2 = lynxActivity.g2;
                if (aVar2 == null) {
                    Intrinsics.l("addressStore");
                    throw null;
                }
                LynxActivity$initialisePlugins$1$1 lynxActivity$initialisePlugins$1$1 = new LynxActivity$initialisePlugins$1$1(lynxActivity);
                d dVar = new d(lynxActivity, 6);
                d dVar2 = new d(lynxActivity, 7);
                in.swiggy.android.repositories.cart.interfaces.c cVar2 = lynxActivity.n2;
                if (cVar2 == null) {
                    Intrinsics.l("cartPrefetchService");
                    throw null;
                }
                dagger.a aVar3 = lynxActivity.o2;
                if (aVar3 == null) {
                    Intrinsics.l("mroPrefetchService");
                    throw null;
                }
                x.a(lynxActivity, arrayList3, swiggyLynxWebView3, cVar, mapA, bVar, appsFlyerUID, strF, arrayList, aVar, aVar2, lynxActivity$initialisePlugins$1$1, dVar, dVar2, cVar2, (in.swiggy.android.repositories.cart.interfaces.f) aVar3.get());
                arrayList2 = arrayList3;
            } else {
                arrayList2 = arrayList3;
                if (swiggyLynxPluginData instanceof SwiggyLynxPluginData.FileUploadPluginData) {
                    dagger.a aVar4 = lynxActivity.A0;
                    if (aVar4 == null) {
                        Intrinsics.l("relayVendorRepository");
                        throw null;
                    }
                    arrayList2.add(new in.swiggy.android.swiggylynx.plugin.fileupload.b(aVar4, LifecycleOwnerKt.getLifecycleScope(lynxActivity), ((in.swiggy.android.dependencyconfig.d) lynxActivity.E0()).a()));
                } else if (swiggyLynxPluginData instanceof SwiggyLynxPluginData.PaymentLynxPluginData) {
                    SwiggyLynxPluginData.PaymentLynxPluginData paymentLynxPluginData = (SwiggyLynxPluginData.PaymentLynxPluginData) swiggyLynxPluginData;
                    String strA = paymentLynxPluginData.getF64931a();
                    if (strA != null) {
                        lynxActivity.e1 = strA;
                    }
                    String strA2 = paymentLynxPluginData.getF64931a();
                    io.reactivex.disposables.a aVarK1 = lynxActivity.k1();
                    in.swiggy.android.dataencryption.userdetails.g gVar = lynxActivity.i2;
                    if (gVar == null) {
                        Intrinsics.l("userDetailsUseCase");
                        throw null;
                    }
                    x.c(lynxActivity, strA2, arrayList2, aVarK1, gVar);
                } else if (swiggyLynxPluginData instanceof SwiggyLynxPluginData.EmpathyLynxPluginData) {
                    x.d(((SwiggyLynxPluginData.EmpathyLynxPluginData) swiggyLynxPluginData).getF64926a(), arrayList2);
                } else if (swiggyLynxPluginData instanceof SwiggyLynxPluginData.DashPluginData) {
                    x.b(lynxActivity, ((SwiggyLynxPluginData.DashPluginData) swiggyLynxPluginData).getF64924a(), arrayList2, lynxActivity.T2);
                } else if (swiggyLynxPluginData instanceof SwiggyLynxPluginData.PermissionPluginData) {
                    arrayList2.add(lynxActivity.k3);
                } else if (swiggyLynxPluginData instanceof SwiggyLynxPluginData.LocationPluginData) {
                    in.swiggy.android.repositories.interfaces.a aVarS1 = lynxActivity.s1();
                    in.swiggy.koordinates.compass.core.b bVarN0 = lynxActivity.N0();
                    in.swiggy.android.navigation.a aVarW0 = lynxActivity.W0();
                    in.swiggy.android.swiggylocation.reverseGeocode.a aVar5 = lynxActivity.W1;
                    if (aVar5 == null) {
                        Intrinsics.l("reverseGeoCodeManager");
                        throw null;
                    }
                    in.swiggy.android.swiggylocation.base.a aVar6 = lynxActivity.k2;
                    if (aVar6 == null) {
                        Intrinsics.l("addressPresentation");
                        throw null;
                    }
                    LynxActivity lynxActivity2 = lynxActivity;
                    lynxActivity = lynxActivity2;
                    arrayList2.add(new in.swiggy.android.swiggylynx.plugin.location.g(aVarS1, lynxActivity2, bVarN0, aVarW0, aVar5, aVar6));
                } else if (swiggyLynxPluginData instanceof SwiggyLynxPluginData.MenuListPluginData) {
                    arrayList2.add(new in.swiggy.android.swiggylynx.plugin.menulistplugin.c(lynxActivity.T0()));
                } else if (swiggyLynxPluginData instanceof SwiggyLynxPluginData.IrctcPluginData) {
                    in.swiggy.android.tejas.feature.irctc.a aVar7 = lynxActivity.X1;
                    if (aVar7 == null) {
                        Intrinsics.l("irctcDataProvider");
                        throw null;
                    }
                    arrayList2.add(new in.swiggy.android.swiggylynx.plugin.irctcplugin.d(aVar7, new LynxActivity$initialisePlugins$1$5(lynxActivity), new LynxActivity$initialisePlugins$1$6(lynxActivity), lynxActivity));
                } else if (swiggyLynxPluginData instanceof SwiggyLynxPluginData.AppScannerPluginData) {
                    PackageManager packageManager = lynxActivity.getPackageManager();
                    packageManager.getClass();
                    arrayList2.add(com.google.android.gms.ads.y.p(packageManager));
                }
            }
            arrayList3 = arrayList2;
        }
        ArrayList arrayList4 = arrayList3;
        SwiggyLynxWebView swiggyLynxWebView4 = lynxActivity.C0;
        boolean zB = false;
        if (swiggyLynxWebView4 != null) {
            com.swiggy.lynx.plugin.a[] aVarArr = (com.swiggy.lynx.plugin.a[]) arrayList4.toArray(new com.swiggy.lynx.plugin.a[0]);
            swiggyLynxWebView4.setPlugins((com.swiggy.lynx.plugin.a[]) Arrays.copyOf(aVarArr, aVarArr.length));
        }
        SwiggyLynxWebView swiggyLynxWebView5 = lynxActivity.C0;
        if (swiggyLynxWebView5 != null) {
            swiggyLynxWebView5.setWhiteListedDomains(new ArrayList(lynxActivity.t1().getF65939a()));
        }
        SwiggyLynxWebView swiggyLynxWebView6 = lynxActivity.C0;
        if (swiggyLynxWebView6 != null) {
            in.swiggy.android.swiggylynx.webchromeclient.c cVar3 = lynxActivity.h3;
            if (cVar3 == null) {
                Intrinsics.l("webChromeClient");
                throw null;
            }
            swiggyLynxWebView6.setWebChromeClient(cVar3);
        }
        SwiggyLynxWebView swiggyLynxWebView7 = lynxActivity.C0;
        if (swiggyLynxWebView7 != null) {
            in.swiggy.android.swiggylynx.b bVar2 = lynxActivity.g3;
            d0 viewModelScope = bVar2 != null ? ViewModelKt.getViewModelScope(bVar2) : null;
            SharedPreferences sharedPreferencesF1 = lynxActivity.f1();
            in.swiggy.android.repositories.interfaces.b bVarU1 = lynxActivity.u1();
            in.swiggy.android.commons.utils.gson.c cVarT = kotlin.jvm.internal.m.t();
            cVarT.getClass();
            OkHttpClient okHttpClient = lynxActivity.C1;
            if (okHttpClient == null) {
                Intrinsics.l("okhttp");
                throw null;
            }
            in.swiggy.android.commons.utils.contextservice.c cVarH0 = lynxActivity.H0();
            in.swiggy.android.analytics.newrelic.b bVarY0 = lynxActivity.Y0();
            HashMap mapE = Intrinsics.e(lynxActivity.K0().getValue("im_pdp_preheat_enabled"), "true") ? p0.e(new Pair("pdp_page_preheat", String.valueOf(lynxActivity.K0().getValue("pdp_page_preheat")))) : new HashMap();
            dagger.a aVar8 = lynxActivity.h2;
            if (aVar8 == null) {
                Intrinsics.l("webNativeNetworkingAdapter");
                throw null;
            }
            Object obj = aVar8.get();
            obj.getClass();
            LynxActivity lynxActivity3 = lynxActivity;
            in.swiggy.android.swiggylynx.webviewclient.e eVar = new in.swiggy.android.swiggylynx.webviewclient.e(lynxActivity3, viewModelScope, this, sharedPreferencesF1, bVarU1, cVarT, okHttpClient, cVarH0, bVarY0, mapE, (in.swiggy.android.swiggylynx.network.b) obj, lynxActivity.K0(), this);
            lynxActivity = lynxActivity3;
            lynxActivity.i3 = eVar;
            swiggyLynxWebView7.setWebViewClient(eVar);
        }
        if (com.facebook.appevents.j.O(lynxActivity.K0().getValue("payments_html_caching_enabled"), false)) {
            String str = lynxActivity.G2;
            if (str == null) {
                Intrinsics.l("webFlow");
                throw null;
            }
            if (str.equals("payment")) {
                String strR1 = lynxActivity.r1();
                String str2 = lynxActivity.K2;
                if (str2 == null) {
                    Intrinsics.l("businessLine");
                    throw null;
                }
                String value = lynxActivity.K0().getValue("payment_webview_cache_url");
                if (value == null) {
                    value = "https://payments.swiggy.com/?flow=payment";
                }
                in.swiggy.android.swiggylynx.webviewclient.e eVar2 = lynxActivity.i3;
                if (eVar2 != null && (fVarD = eVar2.d()) != null) {
                    zB = fVarD.b(value, str2);
                }
                if (zB) {
                    strR1 = value;
                }
                lynxActivity.F2 = strR1;
            }
        }
    }

    public final void z1() {
        String url = ((n) new in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a(kotlin.jvm.internal.q.a(n.class), new j(this, 0)).getF87262a()).a().getUrl();
        if (StringsKt.K(url, "screen_name", false)) {
            String queryParameter = Uri.parse(url).getQueryParameter("screen_name");
            if (queryParameter == null) {
                queryParameter = "";
            }
            this.c3 = queryParameter;
        }
        H1(url);
    }
}
