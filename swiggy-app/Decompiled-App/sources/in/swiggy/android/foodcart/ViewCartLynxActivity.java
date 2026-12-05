package in.swiggy.android.foodcart;

import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import android.os.WorkSource;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import androidx.activity.d0;
import androidx.activity.m0;
import androidx.activity.o0;
import androidx.activity.u;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.z;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.q1;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwnerKt;
import com.google.android.gms.location.LocationRequest;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.firebase.sessions.settings.RemoteSettings;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.deeplinks.resolver.DinersLinkResolver;
import in.swiggy.android.dls.q;
import in.swiggy.android.feature.landing.viewmodel.k0;
import in.swiggy.android.foodcart.fragments.CartLynxFragment;
import in.swiggy.android.pnrscan_kit.o;
import in.swiggy.android.repositories.cart.services.CartServiceProviderModelsKt;
import in.swiggy.android.repositories.cart.services.ICartPageLifecycleObserver;
import in.swiggy.android.repositories.cart.services.ICartServiceProvider;
import in.swiggy.android.repositories.cart.services.IFoodCartMetadataService;
import in.swiggy.android.swiggylynx.ui.SwiggyLynxWebView;
import in.swiggy.android.swiggylynx.ui.w;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.a0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.text.StringsKt;
import kotlin.text.x;
import kotlinx.coroutines.internal.m;
import kotlinx.coroutines.n;
import okhttp3.HttpUrl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u00072\u00020\b:\u0001\u000bB\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\f"}, d2 = {"Lin/swiggy/android/foodcart/ViewCartLynxActivity;", "Lin/swiggy/android/foodcart/MvvmCartSwiggyBaseActivity;", "", "Lin/swiggy/android/dishkit/interfaces/a;", "Lin/swiggy/android/deeplink/interfaces/f;", "Lin/swiggy/android/commonsui/ui/service/a;", "Lin/swiggy/android/swiggylynx/webviewclient/a;", "Lin/swiggy/android/deeplink/interfaces/e;", "Lin/swiggy/android/pnrscan_kit/b;", "<init>", "()V", "in/swiggy/android/foodcart/h", "foodcart"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public class ViewCartLynxActivity extends MvvmCartSwiggyBaseActivity implements in.swiggy.android.dishkit.interfaces.a, in.swiggy.android.deeplink.interfaces.f, in.swiggy.android.commonsui.ui.service.a, in.swiggy.android.swiggylynx.webviewclient.a, in.swiggy.android.deeplink.interfaces.e, in.swiggy.android.pnrscan_kit.b {
    public boolean A0;
    public in.swiggy.android.foodcart.databinding.a C;
    public in.swiggy.android.feature.payment.services.interfaces.a D;
    public SharedPreferences E;
    public in.swiggy.android.repositories.interfaces.b F;
    public in.swiggy.android.swiggylynx.state.b G;
    public in.swiggy.android.discovery.timetracker.a H;
    public CartLynxFragment I;
    public in.swiggy.android.analytics.interfaces.a J;
    public IFeatureFlags K;
    public in.swiggy.android.navigation.a L;
    public Optional M;
    public dagger.b N;
    public in.swiggy.android.repositories.cart.interfaces.c O;
    public in.swiggy.android.repositories.cart.interfaces.f P;
    public ICartPageLifecycleObserver Q;
    public IFoodCartMetadataService R;
    public ICartServiceProvider S;
    public in.swiggy.android.cartkit.interfaces.a T;
    public in.swiggy.android.searchresults.guidedsearch.d U;
    public in.swiggy.android.feature.loyalty.a V;
    public in.swiggy.android.analytics.newrelic.b W;
    public in.swiggy.android.analytics.interfaces.a X;
    public in.swiggy.android.commonapp.providers.b Y;
    public com.bumptech.glide.manager.a Z;
    public dagger.a c0;
    public in.swiggy.android.foodcart.viewmodels.b g1;
    public boolean p0;
    public final k p1;
    public static final ObservableField x1 = new ObservableField("0");
    public static final ObservableField y1 = new ObservableField("0");
    public static final ObservableField A1 = new ObservableField("");
    public static final ObservableField C1 = new ObservableField();
    public static final ObservableBoolean T1 = new ObservableBoolean(false);
    public final /* synthetic */ in.swiggy.android.pnrscan.j B = new in.swiggy.android.pnrscan.j();
    public final l C0 = new l(this, 1);
    public final l c1 = new l(this, 2);
    public final l e1 = new l(this, 0);

    public ViewCartLynxActivity() {
        in.swiggy.android.feature.menuv2.viewmodel.c cVar = new in.swiggy.android.feature.menuv2.viewmodel.c(this);
        com.google.android.gms.location.g.a(100);
        new ArrayList().add(new LocationRequest(100, 3600000L, 3600000L, Math.max(0L, 3600000L), Long.MAX_VALUE, Long.MAX_VALUE, Integer.MAX_VALUE, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, true, 3600000L, 0, 0, null, false, new WorkSource(null), null));
        registerForActivityResult(new androidx.activity.result.contract.k(3), new androidx.activity.compose.d(cVar, 4)).getClass();
        this.p1 = new k(this, 1);
    }

    public static Unit K0(ViewCartLynxActivity viewCartLynxActivity, d0 d0Var) {
        k0 k0VarQ4;
        d0Var.getClass();
        in.swiggy.android.foodcart.viewmodels.b bVar = viewCartLynxActivity.g1;
        if ((bVar == null || (k0VarQ4 = bVar.q4()) == null || !k0VarQ4.i()) && !viewCartLynxActivity.S0().V1()) {
            d0Var.setEnabled(false);
            super.onBackPressed();
            if (viewCartLynxActivity.p0) {
                if (viewCartLynxActivity.I != null) {
                    w.a(viewCartLynxActivity.S0().F2);
                }
                viewCartLynxActivity.p0 = false;
            }
        }
        return Unit.f87273a;
    }

    @Override // in.swiggy.android.mvvm.base.MvvmActivity
    public final in.swiggy.android.mvvm.base.a C0() {
        if (this.g1 == null) {
            in.swiggy.android.foodcart.activityservices.impl.b bVar = (in.swiggy.android.foodcart.activityservices.impl.b) W0();
            IFeatureFlags iFeatureFlagsO0 = O0();
            ICartServiceProvider iCartServiceProvider = this.S;
            if (iCartServiceProvider == null) {
                Intrinsics.l("cartServiceProvider");
                throw null;
            }
            in.swiggy.android.foodcart.viewmodels.b bVar2 = new in.swiggy.android.foodcart.viewmodels.b(bVar, iFeatureFlagsO0, iCartServiceProvider);
            dagger.b bVar3 = this.N;
            if (bVar3 == null) {
                Intrinsics.l("viewCartActivityViewModelMembersInjector");
                throw null;
            }
            bVar3.injectMembers(bVar2);
            this.g1 = bVar2;
        }
        return this.g1;
    }

    @Override // in.swiggy.android.mvvm.base.MvvmActivity
    public final int D0() {
        return j.activity_view_cart_lynx;
    }

    @Override // in.swiggy.android.commonsui.ui.service.a
    public final int E() {
        return in.swiggy.android.swiggylynx.utils.f.p(O0());
    }

    @Override // in.swiggy.android.base.activities.MvvmSwiggyBaseActivity, in.swiggy.android.mvvm.base.MvvmActivity
    public final LayoutInflater E0() {
        int i2;
        AppType appTypeA = ((in.swiggy.android.dependencyconfig.d) this.q).a();
        appTypeA.getClass();
        if (com.bumptech.glide.d.c0(appTypeA)) {
            i2 = q.Theme_Swiggy_Instamart_Light;
        } else {
            i2 = appTypeA == AppType.Toing ? q.Theme_Swiggy_Storefront_Toing : q.Theme_Swiggy_Storefront_Light;
        }
        LayoutInflater layoutInflaterCloneInContext = getLayoutInflater().cloneInContext(new ContextThemeWrapper(this, i2));
        layoutInflaterCloneInContext.getClass();
        return layoutInflaterCloneInContext;
    }

    @Override // in.swiggy.android.pnrscan_kit.b
    public final in.swiggy.android.pnrscan_kit.a H() {
        return this.B.H();
    }

    @Override // in.swiggy.android.dishkit.interfaces.a
    public final Function1 L2() {
        return this.p1;
    }

    @Override // in.swiggy.android.pnrscan_kit.b
    public final in.swiggy.android.pnrscan.network.d M() {
        return this.B.M();
    }

    /* JADX WARN: Code duplicated, block: B:13:0x001c  */
    public final String N0() {
        String stringExtra;
        Intent intent = getIntent();
        if (intent == null) {
            return CartServiceProviderModelsKt.DEFAULT_MRO_CART_SCOPE;
        }
        String stringExtra2 = intent.getStringExtra("extra_mro_cart_scope");
        String str = null;
        if (stringExtra2 == null) {
            stringExtra = intent.getStringExtra("extra_inherited_mro_cart_scope");
            if (stringExtra != null && !StringsKt.T(stringExtra)) {
                str = stringExtra;
            }
        } else {
            if (StringsKt.T(stringExtra2)) {
                stringExtra2 = null;
            }
            if (stringExtra2 == null) {
                stringExtra = intent.getStringExtra("extra_inherited_mro_cart_scope");
                if (stringExtra != null) {
                    str = stringExtra;
                }
            } else {
                str = stringExtra2;
            }
        }
        return str == null ? CartServiceProviderModelsKt.DEFAULT_MRO_CART_SCOPE : str;
    }

    public final IFeatureFlags O0() {
        IFeatureFlags iFeatureFlags = this.K;
        if (iFeatureFlags != null) {
            return iFeatureFlags;
        }
        Intrinsics.l("featureFlags");
        throw null;
    }

    @Override // in.swiggy.android.pnrscan_kit.b
    public final void P() {
        this.B.P();
    }

    public final CartLynxFragment S0() {
        CartLynxFragment cartLynxFragment = this.I;
        if (cartLynxFragment != null) {
            return cartLynxFragment;
        }
        Intrinsics.l("mLynxFragment");
        throw null;
    }

    public final com.bumptech.glide.manager.a T0() {
        com.bumptech.glide.manager.a aVar = this.Z;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("mediaUploadBridgeUseCase");
        throw null;
    }

    @Override // in.swiggy.android.pnrscan_kit.b
    public final void U() {
        this.B.U();
    }

    public final in.swiggy.android.swiggylynx.state.b U0() {
        in.swiggy.android.swiggylynx.state.b bVar = this.G;
        if (bVar != null) {
            return bVar;
        }
        Intrinsics.l("stateManager");
        throw null;
    }

    @Override // in.swiggy.android.commonsui.ui.service.a
    public final void W(String str) {
        in.swiggy.android.swiggylynx.utils.f.B(str, O0(), new k(this, 0));
    }

    public final in.swiggy.android.mvvm.services.j W0() {
        if (this.w == null) {
            Object obj = this.u.get();
            obj.getClass();
            in.swiggy.android.commons.utils.contextservice.c cVar = (in.swiggy.android.commons.utils.contextservice.c) obj;
            Optional optional = this.M;
            if (optional == null) {
                Intrinsics.l("menuNavigator");
                throw null;
            }
            in.swiggy.android.commonapp.providers.b bVar = this.Y;
            if (bVar == null) {
                Intrinsics.l("tnsWorkerStarter");
                throw null;
            }
            this.w = new in.swiggy.android.foodcart.activityservices.impl.b(this, cVar, optional, bVar);
        }
        androidx.work.impl.model.j jVar = this.w;
        jVar.getClass();
        return jVar;
    }

    @Override // in.swiggy.android.pnrscan_kit.b
    public final void X() {
        this.B.X();
    }

    @Override // in.swiggy.android.pnrscan_kit.b
    public final void Z(SwiggyLynxWebView swiggyLynxWebView, String str) {
        str.getClass();
        this.B.Z(swiggyLynxWebView, str);
    }

    @Override // in.swiggy.android.pnrscan_kit.b
    public final void g(String str) {
        str.getClass();
        this.B.g(str);
    }

    @Override // in.swiggy.android.deeplink.interfaces.e
    public final String getScope() {
        return N0();
    }

    @Override // in.swiggy.android.deeplink.interfaces.f
    public final String h0() {
        return "cartSource";
    }

    @Override // in.swiggy.android.pnrscan_kit.b
    public final void k() {
        this.B.k();
    }

    @Override // in.swiggy.android.pnrscan_kit.b
    public final o k0() {
        return this.B.k0();
    }

    @Override // in.swiggy.android.commoninterfaces.b
    public final String l() {
        return in.swiggy.android.constants.h.a("cart");
    }

    @Override // in.swiggy.android.pnrscan_kit.b
    public final in.swiggy.android.pnrscan_kit.k m() {
        return this.B.m();
    }

    @Override // in.swiggy.android.pnrscan_kit.b
    public final void m0() {
        this.B.m0();
    }

    @Override // in.swiggy.android.commonsui.ui.service.a
    public final int n() {
        return in.swiggy.android.swiggylynx.utils.f.r(O0());
    }

    @Override // in.swiggy.android.base.activities.MvvmSwiggyBaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onActivityResult(int i2, int i3, Intent intent) {
        super.onActivityResult(i2, i3, intent);
        if (this.I != null) {
            S0().onActivityResult(i2, i3, intent);
            return;
        }
        U0().h(new in.swiggy.android.swiggylynx.utils.a(i2, i3, intent));
        in.swiggy.android.analytics.newrelic.b bVar = this.W;
        if (bVar == null) {
            Intrinsics.l("newrelicPerformanceUtils");
            throw null;
        }
        in.swiggy.android.widget.grid.meals.view.di.a.w(bVar, null, i2, i3, "view_cart_lynx_activity");
        in.swiggy.android.analytics.interfaces.a aVar = this.X;
        if (aVar != null) {
            in.swiggy.android.widget.grid.meals.view.di.a.v(aVar, null, i2, i3, "view_cart_lynx_activity");
        } else {
            Intrinsics.l("swiggyEventHandler");
            throw null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:134:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:139:0x020b  */
    /* JADX WARN: Code duplicated, block: B:141:0x020e  */
    /* JADX WARN: Code duplicated, block: B:25:0x0091  */
    /* JADX WARN: Code duplicated, block: B:73:0x0143  */
    @Override // in.swiggy.android.base.activities.MvvmSwiggyBaseActivity, in.swiggy.android.mvvm.base.MvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String dataString;
        String queryParameter;
        String str;
        String string;
        String string2;
        String string3;
        String strT;
        String strSubstring;
        List<String> listPathSegments;
        Bundle extras;
        super.onCreate(bundle);
        in.swiggy.android.perfkit.jankstats.b bVar = in.swiggy.android.perfkit.jankstats.b.f61864a;
        in.swiggy.android.perfkit.jankstats.b.f(this, new in.swiggy.android.perfkit.jankstats.d(6, in.swiggy.android.constants.h.a("cart"), (Map) null));
        IFeatureFlags iFeatureFlagsO0 = O0();
        in.swiggy.android.analytics.interfaces.a aVar = this.J;
        if (aVar == null) {
            Intrinsics.l("mSwiggyEventHandler");
            throw null;
        }
        dagger.a aVar2 = this.c0;
        if (aVar2 == null) {
            Intrinsics.l("pnrServerExtractorInstance");
            throw null;
        }
        this.B.a(this, iFeatureFlagsO0, aVar, aVar2);
        u.a(this, new o0(0, 0, 1, new m0(0)), new o0(n(), E(), 1, new m0(0)));
        z zVar = this.f57526l;
        zVar.getClass();
        this.C = (in.swiggy.android.foodcart.databinding.a) zVar;
        Intent intent = getIntent();
        String str2 = "";
        if (intent == null || (dataString = intent.getDataString()) == null) {
            dataString = "";
        }
        Uri uri = Uri.parse(dataString);
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        String queryParameter2 = uri.getQueryParameter("retainedCartOrderId");
        if (queryParameter2 == null) {
            queryParameter2 = "";
        }
        ref$ObjectRef.f87429a = queryParameter2;
        Intent intent2 = getIntent();
        if (intent2 != null && (extras = intent2.getExtras()) != null) {
            String string4 = extras.getString("retainedCartOrderId");
            if (string4 == null) {
                string4 = (String) ref$ObjectRef.f87429a;
            } else {
                if (StringsKt.T(string4)) {
                    string4 = null;
                }
                if (string4 == null) {
                    string4 = (String) ref$ObjectRef.f87429a;
                }
            }
            ref$ObjectRef.f87429a = string4;
        }
        Intent intent3 = getIntent();
        Bundle extras2 = intent3 != null ? intent3.getExtras() : null;
        if (extras2 == null || (queryParameter = extras2.getString("back_action")) == null) {
            queryParameter = uri.getQueryParameter("back_action");
        }
        String strDecode = (queryParameter == null || StringsKt.T(queryParameter)) ? null : URLDecoder.decode(queryParameter, StandardCharsets.UTF_8.toString());
        if (strDecode == null || StringsKt.T(strDecode)) {
            str = null;
        } else {
            String string5 = strDecode.toString();
            string5.getClass();
            if (x.x(string5, "swiggy://", false)) {
                strT = x.t(string5, "swiggy://", "https://www.swiggy.com/", false);
            } else if (x.x(string5, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, false)) {
                strT = x.t(string5, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_APP_URL, false);
            } else if (x.x(string5, "toing://", false)) {
                strT = x.t(string5, "toing://", "https://www.swiggy.com/", false);
            } else {
                strT = x.x(string5, "instamart://", false) ? x.t(string5, "instamart://", "https://www.swiggy.com/", false) : string5;
            }
            HttpUrl httpUrlV = com.airbnb.lottie.compose.a.v(strT, HttpUrl.INSTANCE);
            if (x.x(string5, "swiggy://", false) || x.x(string5, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, false) || x.x(string5, "instamart://", false) || x.x(string5, "swiggydiners://", false) || x.x(string5, "toing://", false)) {
                try {
                    int length = string5.length();
                    int iQ = StringsKt.Q(string5, ':', 0, 6);
                    int i2 = iQ + 2;
                    if (length > i2 && string5.charAt(iQ + 1) == '/' && string5.charAt(i2) == '/') {
                        int i3 = iQ + 3;
                        int i4 = i3;
                        while (i4 < length) {
                            char cCharAt = string5.charAt(i4);
                            if (cCharAt == '#' || cCharAt == '/' || cCharAt == '?' || cCharAt == '\\') {
                                break;
                            } else {
                                i4++;
                            }
                        }
                        strSubstring = string5.substring(i3, i4);
                    } else {
                        strSubstring = "";
                    }
                } catch (Exception unused) {
                }
            } else if (httpUrlV == null || (strSubstring = httpUrlV.getHost()) == null) {
                strSubstring = "";
            }
            if (httpUrlV != null) {
                httpUrlV.query();
            }
            if (httpUrlV == null || (listPathSegments = httpUrlV.pathSegments()) == null) {
                a0.l(RemoteSettings.FORWARD_SLASH_STRING);
            } else {
                new ArrayList(listPathSegments);
            }
            if (httpUrlV != null) {
                httpUrlV.encodedPath();
            }
            str = strSubstring;
        }
        in.swiggy.android.repositories.cart.interfaces.c cVar = this.O;
        if (cVar == null) {
            Intrinsics.l("cartPrefetchService");
            throw null;
        }
        if (cVar.a(N0())) {
            in.swiggy.android.repositories.cart.interfaces.c cVar2 = this.O;
            if (cVar2 == null) {
                Intrinsics.l("cartPrefetchService");
                throw null;
            }
            if (!cVar2.e(extras2)) {
                in.swiggy.android.repositories.cart.interfaces.c cVar3 = this.O;
                if (cVar3 == null) {
                    Intrinsics.l("cartPrefetchService");
                    throw null;
                }
                cVar3.b();
            }
        }
        if (extras2 == null || (string = extras2.getString("cartSource")) == null) {
            string = "";
        }
        if (extras2 != null && (string3 = extras2.getString("cartEntry")) != null) {
            str2 = string3;
        }
        if (extras2 == null) {
            string2 = CartServiceProviderModelsKt.DEFAULT_MRO_CART_SCOPE;
        } else {
            string2 = extras2.getString("extra_mro_cart_scope");
            if (string2 == null) {
                string2 = extras2.getString("extra_inherited_mro_cart_scope");
                if (string2 != null || StringsKt.T(string2)) {
                    string2 = null;
                }
            } else {
                if (StringsKt.T(string2)) {
                    string2 = null;
                }
                if (string2 == null) {
                    string2 = extras2.getString("extra_inherited_mro_cart_scope");
                    if (string2 != null) {
                        string2 = null;
                    } else {
                        string2 = null;
                    }
                }
            }
            if (string2 == null) {
                string2 = CartServiceProviderModelsKt.DEFAULT_MRO_CART_SCOPE;
            }
        }
        IFoodCartMetadataService iFoodCartMetadataService = this.R;
        if (iFoodCartMetadataService == null) {
            Intrinsics.l("foodCartMetadataService");
            throw null;
        }
        iFoodCartMetadataService.retainCartSource(string2, string);
        IFoodCartMetadataService iFoodCartMetadataService2 = this.R;
        if (iFoodCartMetadataService2 == null) {
            Intrinsics.l("foodCartMetadataService");
            throw null;
        }
        String value = O0().getValue("android_mro_cart_web_url");
        if (value == null) {
            value = "https://payments.swiggy.com/static-html/mro-cart-main-app/?state=MRO_FOOD_CART";
        }
        a aVarB = e.b(string2, iFoodCartMetadataService2, value);
        View decorView = getWindow().getDecorView();
        decorView.getClass();
        com.google.common.util.concurrent.c.i(decorView, new in.swiggy.android.compose.instamart.giftcard.orders.ui.f(this, string2, str2, ref$ObjectRef, strDecode, str, aVarB, extras2, bundle));
    }

    @Override // in.swiggy.android.base.activities.MvvmSwiggyBaseActivity, in.swiggy.android.mvvm.base.MvvmActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        C1.y3(this.C0);
        x1.y3(this.e1);
        T1.y3(this.c1);
        if (this.I != null) {
            w.a(S0().F2);
        }
        this.p0 = false;
        Fragment fragmentFindFragmentById = getSupportFragmentManager().findFragmentById(i.viewCartActivityContainer);
        if (fragmentFindFragmentById != null) {
            q1 q1VarBeginTransaction = getSupportFragmentManager().beginTransaction();
            q1VarBeginTransaction.i(fragmentFindFragmentById);
            ((androidx.fragment.app.a) q1VarBeginTransaction).p(true);
        }
        super.onDestroy();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onNewIntent(Intent intent) {
        in.swiggy.android.swiggylynx.plugin.payment.amazonpayplugin.b bVar;
        intent.getClass();
        super.onNewIntent(intent);
        if (this.I == null || (bVar = S0().E2) == null || bVar != null) {
            return;
        }
        Intrinsics.l("amazonPayPlugin");
        throw null;
    }

    @Override // in.swiggy.android.base.activities.MvvmSwiggyBaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        super.onPause();
        in.swiggy.android.discovery.timetracker.a aVar = this.H;
        if (aVar == null) {
            Intrinsics.l("pageTimeTracker");
            throw null;
        }
        aVar.b(in.swiggy.android.constants.h.a("cart"));
        if (this.p0) {
            w.l(S0().F2, false, false);
        }
    }

    @Override // in.swiggy.android.base.activities.MvvmSwiggyBaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        in.swiggy.android.foodcart.viewmodels.b bVar;
        BottomSheetBehavior bottomSheetBehaviorR4;
        super.onResume();
        ICartPageLifecycleObserver iCartPageLifecycleObserver = this.Q;
        if (iCartPageLifecycleObserver == null) {
            Intrinsics.l("cartPageLifecycleObserver");
            throw null;
        }
        iCartPageLifecycleObserver.onCartPageOpened();
        getWindow().getDecorView().requestApplyInsets();
        in.swiggy.android.discovery.timetracker.a aVar = this.H;
        if (aVar == null) {
            Intrinsics.l("pageTimeTracker");
            throw null;
        }
        aVar.a(in.swiggy.android.constants.h.a("cart"));
        if (!this.p0 || (bVar = this.g1) == null || (bottomSheetBehaviorR4 = bVar.r4()) == null) {
            return;
        }
        int iB = bottomSheetBehaviorR4.B();
        if (iB != 3) {
            if (iB != 4) {
                return;
            }
            w.l(S0().F2, true, false);
        } else {
            LifecycleCoroutineScope lifecycleScope = LifecycleOwnerKt.getLifecycleScope(this);
            kotlinx.coroutines.scheduling.e eVar = kotlinx.coroutines.o0.f88175a;
            n.w(lifecycleScope, m.f88127a, null, new ViewCartLynxActivity$updateViewsWithStateChangeOnResume$1$1(this, null), 2);
        }
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        bundle.getClass();
        super.onSaveInstanceState(bundle);
        U0().d(bundle);
    }

    @Override // in.swiggy.android.base.activities.MvvmSwiggyBaseActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (isChangingConfigurations()) {
            return;
        }
        ICartPageLifecycleObserver iCartPageLifecycleObserver = this.Q;
        if (iCartPageLifecycleObserver != null) {
            iCartPageLifecycleObserver.onCartPageClosed();
        } else {
            Intrinsics.l("cartPageLifecycleObserver");
            throw null;
        }
    }

    @Override // in.swiggy.android.swiggylynx.webviewclient.a
    public final void v(List list) {
        T0().g(list);
    }
}
