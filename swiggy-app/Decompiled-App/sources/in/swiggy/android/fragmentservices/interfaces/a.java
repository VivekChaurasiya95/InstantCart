package in.swiggy.android.fragmentservices.interfaces;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.camera.camera2.internal.t1;
import androidx.databinding.ObservableField;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.q1;
import androidx.lifecycle.MutableLiveData;
import in.swiggy.android.CommonAppApplication;
import in.swiggy.android.activities.HomeActivity;
import in.swiggy.android.apputils.web.CallerContext;
import in.swiggy.android.commonapp.navigator.b;
import in.swiggy.android.commonapp.navigator.i;
import in.swiggy.android.commonapp.navigator.m;
import in.swiggy.android.commonapp.navigator.n;
import in.swiggy.android.commoninterfaces.l;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.compose.instamart.giftcard.customization.GiftCardCustomizationLaunchParams;
import in.swiggy.android.deeplink.c;
import in.swiggy.android.discovery.offer.halfcard.OfferHalfCardFragment;
import in.swiggy.android.discovery.services.b0;
import in.swiggy.android.discovery.utils.g;
import in.swiggy.android.dish.dishviewmodels.s;
import in.swiggy.android.feature.collection.CollectionActivity;
import in.swiggy.android.feature.collection.v0;
import in.swiggy.android.feature.offerPopup.OfferInfoPopupFragment;
import in.swiggy.android.feature.offerPopup.OfferPopup;
import in.swiggy.android.feature.web.WebviewActivity;
import in.swiggy.android.foodcart.ViewCartLynxActivity;
import in.swiggy.android.foodcart.h;
import in.swiggy.android.mndutils.datamodel.ToolTipTargetData;
import in.swiggy.android.mndutils.interfaces.p;
import in.swiggy.android.mndutils.navigation.b2;
import in.swiggy.android.mndutils.navigation.c2;
import in.swiggy.android.mndutils.navigation.d2;
import in.swiggy.android.mndutils.navigation.e2;
import in.swiggy.android.mndutils.navigation.f2;
import in.swiggy.android.mndutils.navigation.f4;
import in.swiggy.android.mndutils.navigation.g2;
import in.swiggy.android.mndutils.navigation.i3;
import in.swiggy.android.mndutils.navigation.j1;
import in.swiggy.android.mndutils.navigation.k3;
import in.swiggy.android.mndutils.navigation.n3;
import in.swiggy.android.mndutils.navigation.o;
import in.swiggy.android.mndutils.navigation.o2;
import in.swiggy.android.mndutils.navigation.p2;
import in.swiggy.android.mndutils.navigation.x3;
import in.swiggy.android.mndutils.navigation.z3;
import in.swiggy.android.mxn.feature.instamart.TooltipHighlightFragment;
import in.swiggy.android.nux.login.LoginActivity;
import in.swiggy.android.tejas.commons.feature.home.model.dynamicinfov2.PopupInfo;
import in.swiggy.android.tejas.commons.instamart.analytics.IMProductWithAnalytics;
import in.swiggy.android.tejas.feature.menu.FlowContext;
import in.swiggy.android.tejas.feature.menu.offer.model.OfferHalfCardInfo;
import in.swiggy.android.tejas.giftStore.models.ProductCardWidgetDataModel;
import in.swiggy.android.tejas.im.feedback.data.IMFeedback;
import in.swiggy.android.tejas.utils.e;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import kotlin.Result;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class a implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l f51595a;
    public final c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final SharedPreferences f51596c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f51597d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final FlowContext f51598e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Function0 f51599f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final WeakReference f51600g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final MutableLiveData f51601h;

    public a(l lVar, AppCompatActivity appCompatActivity, c cVar, SharedPreferences sharedPreferences, String str, FlowContext flowContext, Function0 function0, int i2) {
        flowContext = (i2 & 32) != 0 ? null : flowContext;
        function0 = (i2 & 64) != 0 ? null : function0;
        lVar.getClass();
        sharedPreferences.getClass();
        str.getClass();
        this.f51595a = lVar;
        this.b = cVar;
        this.f51596c = sharedPreferences;
        this.f51597d = str;
        this.f51598e = flowContext;
        this.f51599f = function0;
        this.f51600g = new WeakReference(appCompatActivity);
        this.f51601h = new MutableLiveData();
    }

    @Override // in.swiggy.android.mndutils.interfaces.p
    public final void A(String str) {
        if (str != null) {
            try {
                Intent intent = new Intent("android.intent.action.DIAL");
                intent.setData(Uri.parse("tel:".concat(str)));
                AppCompatActivity appCompatActivity = (AppCompatActivity) this.f51600g.get();
                if (appCompatActivity != null) {
                    appCompatActivity.startActivity(intent);
                }
            } catch (Exception e2) {
                w.l("CollectionFragment", e2);
            }
        }
    }

    @Override // in.swiggy.android.mndutils.interfaces.p
    public final void B(String str) {
        AppCompatActivity appCompatActivity = (AppCompatActivity) this.f51600g.get();
        if (appCompatActivity != null) {
            appCompatActivity.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
        }
    }

    @Override // in.swiggy.android.mndutils.interfaces.p
    public final void C(String str) {
        AppCompatActivity appCompatActivity = (AppCompatActivity) this.f51600g.get();
        if (appCompatActivity != null) {
            appCompatActivity.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
        }
    }

    @Override // in.swiggy.android.mndutils.interfaces.p
    public final void D(ToolTipTargetData toolTipTargetData) {
        AppCompatActivity appCompatActivity;
        toolTipTargetData.getClass();
        WeakReference weakReference = this.f51600g;
        AppCompatActivity appCompatActivity2 = (AppCompatActivity) weakReference.get();
        if (appCompatActivity2 == null || appCompatActivity2.getSupportFragmentManager() == null || (appCompatActivity = (AppCompatActivity) weakReference.get()) == null) {
            return;
        }
        Application application = appCompatActivity.getApplication();
        CommonAppApplication commonAppApplication = application instanceof CommonAppApplication ? (CommonAppApplication) application : null;
        if (commonAppApplication == null) {
            return;
        }
        Optional optional = ((b) commonAppApplication.l().get()).f31349g;
        if (optional == null) {
            Intrinsics.l("tooltipHighlightNavigator");
            throw null;
        }
        Optional optional2 = optional.isPresent() ? optional : null;
        if (optional2 == null || ((m) optional2.get()) == null) {
            return;
        }
        FragmentManager supportFragmentManager = appCompatActivity.getSupportFragmentManager();
        supportFragmentManager.getClass();
        if (g.a(supportFragmentManager)) {
            String str = TooltipHighlightFragment.C0;
            in.swiggy.android.dodineoutwidgets.di.a.M(in.swiggy.android.nux.fragments.b.H(toolTipTargetData), appCompatActivity.getSupportFragmentManager(), TooltipHighlightFragment.C0, false);
        }
    }

    @Override // in.swiggy.android.mndutils.interfaces.p
    public final void E(String str, String str2) {
        this.f51601h.setValue(new in.swiggy.android.commons.utils.l(new n3(str, str2)));
    }

    @Override // in.swiggy.android.mndutils.interfaces.p
    public final void F(HashMap map) {
        if (map == null) {
            map = new HashMap();
        }
        FlowContext flowContext = this.f51598e;
        if (flowContext != null) {
            map.put("flowContext", flowContext);
        }
        String strM = M();
        if (strM != null) {
            if (map.containsKey("extra_mro_cart_scope")) {
                strM = null;
            }
            if (strM != null) {
                map.put("extra_mro_cart_scope", strM);
            }
        }
        AppCompatActivity appCompatActivity = (AppCompatActivity) this.f51600g.get();
        if (appCompatActivity != null) {
            Application application = appCompatActivity.getApplication();
            CommonAppApplication commonAppApplication = application instanceof CommonAppApplication ? (CommonAppApplication) application : null;
            if (commonAppApplication == null) {
                return;
            }
            Optional optional = ((b) commonAppApplication.l().get()).f31347e;
            if (optional == null) {
                Intrinsics.l("viewCartNavigator");
                throw null;
            }
            Optional optional2 = optional.isPresent() ? optional : null;
            if (optional2 == null || ((n) optional2.get()) == null) {
                return;
            }
            ObservableField observableField = ViewCartLynxActivity.x1;
            h.b(appCompatActivity, map);
        }
    }

    @Override // in.swiggy.android.mndutils.interfaces.p
    public final void G(IMProductWithAnalytics iMProductWithAnalytics, boolean z, ArrayList arrayList, HashMap map) {
        this.f51601h.setValue(new in.swiggy.android.commons.utils.l(new g2(iMProductWithAnalytics, Boolean.valueOf(z), arrayList, map)));
    }

    @Override // in.swiggy.android.mndutils.interfaces.p
    public final void H(String str, String str2) {
        this.f51601h.setValue(new in.swiggy.android.commons.utils.l(new b2(str, str2)));
    }

    @Override // in.swiggy.android.mndutils.interfaces.p
    public final void I(String str, ArrayList arrayList, HashMap map) {
        AppCompatActivity appCompatActivity;
        Object failure;
        String str2;
        Uri uriB;
        if (str == null) {
            return;
        }
        if ((StringsKt.K(str, "http", false) || StringsKt.K(str, "swiggy://", false) || StringsKt.K(str, "swiggydiners://", false) || StringsKt.K(str, "swiggyirctc://", false) || StringsKt.K(str, "toing://", false)) && (appCompatActivity = (AppCompatActivity) this.f51600g.get()) != null) {
            String strM = M();
            if (strM != null) {
                try {
                    k kVar = Result.b;
                    Uri uri = Uri.parse(str);
                    if (uri != null && uri.getQueryParameter("extra_mro_cart_scope") == null) {
                        failure = uri.buildUpon().appendQueryParameter("extra_mro_cart_scope", strM).build().toString();
                        if (failure instanceof Result.Failure) {
                            failure = str;
                        }
                        str2 = (String) failure;
                    } else {
                        str2 = str;
                    }
                } catch (Throwable th) {
                    k kVar2 = Result.b;
                    failure = new Result.Failure(th);
                }
                if (str2 != null) {
                    str = str2;
                }
            }
            Intent intent = new Intent(appCompatActivity, (Class<?>) HomeActivity.class);
            intent.setAction("android.intent.action.VIEW");
            Uri uri2 = Uri.parse(str);
            if (uri2 != null) {
                FlowContext flowContext = this.f51598e;
                HashMap map2 = map;
                if (flowContext != null) {
                    Map mapC = map;
                    if (map == null) {
                        mapC = p0.c();
                    }
                    HashMap map3 = new HashMap(mapC);
                    map3.put("flow", flowContext.getType());
                    map3.put("start_time", Long.valueOf(flowContext.getStartTime()));
                    map3.put("end_time", Long.valueOf(flowContext.getEndTime()));
                    Long offsetTime = flowContext.getOffsetTime();
                    if (offsetTime == null || map3.put("offset_time", Long.valueOf(offsetTime.longValue())) == null) {
                        map3.remove("offset_time");
                    }
                    map2 = map3;
                }
                uriB = e.b(uri2, map2);
            } else {
                uriB = null;
            }
            intent.setData(uriB);
            if (strM != null) {
                intent.putExtra("extra_mro_cart_scope", strM);
            }
            intent.putExtra("screen_name", this.f51597d);
            if (arrayList != null) {
                intent.putExtra("parentData", arrayList);
            }
            intent.addFlags(603979776);
            c cVar = this.b;
            if (cVar != null) {
                cVar.a(intent, appCompatActivity, true);
            }
        }
    }

    @Override // in.swiggy.android.mndutils.interfaces.p
    public final void J(String str, String str2, String str3, HashMap map) {
        in.swiggy.android.menupage.navigator.b bVar;
        HashMap map2;
        str2.getClass();
        AppCompatActivity appCompatActivity = (AppCompatActivity) this.f51600g.get();
        if (appCompatActivity != null) {
            Application application = appCompatActivity.getApplication();
            application.getClass();
            Optional optional = ((b) ((CommonAppApplication) application).l().get()).f31345c;
            if (optional == null) {
                Intrinsics.l("menuNavigator");
                throw null;
            }
            if (!optional.isPresent()) {
                optional = null;
            }
            if (optional == null || (bVar = (in.swiggy.android.menupage.navigator.b) optional.get()) == null) {
                return;
            }
            FlowContext flowContext = this.f51598e;
            if (flowContext == null) {
                map2 = map;
            } else {
                Map mapC = map;
                if (map == null) {
                    mapC = p0.c();
                }
                HashMap map3 = new HashMap(mapC);
                map3.put("flowContext", flowContext);
                map2 = map3;
            }
            bVar.a(appCompatActivity, str, str2, str3, map2);
        }
    }

    @Override // in.swiggy.android.mndutils.interfaces.p
    public final void K(String str, boolean z) {
        AppCompatActivity appCompatActivity = (AppCompatActivity) this.f51600g.get();
        if (appCompatActivity == null || str == null) {
            return;
        }
        int i2 = CollectionActivity.M;
        v0.g(appCompatActivity, str, "carousel", M());
    }

    @Override // in.swiggy.android.mndutils.interfaces.p
    public final void L() {
        String string = Uri.parse("swiggy://favourites").buildUpon().appendQueryParameter("source_page", "cta").build().toString();
        string.getClass();
        I(string, null, null);
    }

    public final String M() {
        String str;
        Function0 function0 = this.f51599f;
        if (function0 == null || (str = (String) function0.invoke()) == null || StringsKt.T(str)) {
            return null;
        }
        return str;
    }

    @Override // in.swiggy.android.mndutils.interfaces.p
    public final void a(int i2) {
        this.f51601h.setValue(new in.swiggy.android.commons.utils.l(new p2(i2)));
    }

    @Override // in.swiggy.android.mndutils.interfaces.p
    public final void b(IMProductWithAnalytics iMProductWithAnalytics) {
        this.f51601h.setValue(new in.swiggy.android.commons.utils.l(new d2(iMProductWithAnalytics)));
    }

    @Override // in.swiggy.android.mndutils.interfaces.p
    public final void c(IMProductWithAnalytics iMProductWithAnalytics, ArrayList arrayList, HashMap map, List list, boolean z) {
        list.getClass();
        this.f51601h.setValue(new in.swiggy.android.commons.utils.l(new k3(iMProductWithAnalytics, arrayList, map, list, z)));
    }

    @Override // in.swiggy.android.mndutils.interfaces.p
    public final void e(String str) {
        Context context;
        str.getClass();
        if (StringsKt.T(str) || (context = (AppCompatActivity) this.f51600g.get()) == null) {
            return;
        }
        Intent intent = null;
        GiftCardCustomizationLaunchParams giftCardCustomizationLaunchParams = new GiftCardCustomizationLaunchParams(str, false, null, null);
        if (!StringsKt.T(str)) {
            intent = new Intent();
            intent.setClassName(context, "in.swiggy.android.imPdp.views.IMPdpActivity");
            intent.putExtra("extra_gift_card_launch", true);
            intent.putExtras(t1.a(giftCardCustomizationLaunchParams));
        }
        if (intent == null) {
            return;
        }
        context.startActivity(intent);
    }

    @Override // in.swiggy.android.mndutils.interfaces.p
    public final MutableLiveData f() {
        return this.f51601h;
    }

    @Override // in.swiggy.android.mndutils.interfaces.p
    public final void g(HashMap map) {
        AppType appType;
        Object obj = map != null ? map.get("clear_cart_callback") : null;
        obj.getClass();
        in.swiggy.android.feature.cart.callbacks.a aVar = (in.swiggy.android.feature.cart.callbacks.a) obj;
        AppCompatActivity appCompatActivity = (AppCompatActivity) this.f51600g.get();
        if (appCompatActivity != null) {
            Application application = appCompatActivity.getApplication();
            if ((application instanceof CommonAppApplication ? (CommonAppApplication) application : null) == null || (appType = AppType.Swiggy) == null) {
                appType = AppType.Swiggy;
            }
            s.d0(appCompatActivity, aVar, appType);
        }
    }

    @Override // in.swiggy.android.mndutils.interfaces.p
    public final void h(ArrayList arrayList, HashMap map, HashMap map2) {
        map.getClass();
        this.f51601h.setValue(new in.swiggy.android.commons.utils.l(new i3(arrayList, map, map2)));
    }

    @Override // in.swiggy.android.mndutils.interfaces.p
    public final void i(String str, String str2, String str3, String str4, ArrayList arrayList) {
        this.f51601h.setValue(new in.swiggy.android.commons.utils.l(new f4("contextual_discovery", str, str2, str3, str4, null, null, arrayList)));
    }

    @Override // in.swiggy.android.mndutils.interfaces.p
    public final void j(IMFeedback iMFeedback) {
        this.f51601h.setValue(new in.swiggy.android.commons.utils.l(new e2(iMFeedback)));
    }

    @Override // in.swiggy.android.mndutils.interfaces.p
    public final void k(HashMap map) {
        AppCompatActivity appCompatActivity = (AppCompatActivity) this.f51600g.get();
        if (appCompatActivity != null) {
            b0.T(map, appCompatActivity, this.f51596c);
        }
    }

    @Override // in.swiggy.android.mndutils.interfaces.p
    public final void l(String str) {
        this.f51601h.setValue(new in.swiggy.android.commons.utils.l(new o(str)));
    }

    @Override // in.swiggy.android.mndutils.interfaces.p
    public final void m() {
        AppCompatActivity appCompatActivity = (AppCompatActivity) this.f51600g.get();
        if (appCompatActivity != null) {
            appCompatActivity.onBackPressed();
        }
    }

    @Override // in.swiggy.android.mndutils.interfaces.p
    public final void n() {
        i iVar;
        AppCompatActivity appCompatActivity = (AppCompatActivity) this.f51600g.get();
        if (appCompatActivity != null) {
            Application application = appCompatActivity.getApplication();
            CommonAppApplication commonAppApplication = application instanceof CommonAppApplication ? (CommonAppApplication) application : null;
            if (commonAppApplication == null) {
                return;
            }
            Optional optionalB = ((b) commonAppApplication.l().get()).b();
            Optional optional = optionalB.isPresent() ? optionalB : null;
            if (optional == null || (iVar = (i) optional.get()) == null) {
                return;
            }
            iVar.a(appCompatActivity);
        }
    }

    @Override // in.swiggy.android.mndutils.interfaces.p
    public final void o(String str, PopupInfo popupInfo) {
        str.getClass();
        popupInfo.getClass();
        AppCompatActivity appCompatActivity = (AppCompatActivity) this.f51600g.get();
        if (appCompatActivity == null || appCompatActivity.isDestroyed() || appCompatActivity.isFinishing() || appCompatActivity.getSupportFragmentManager().findFragmentByTag("OfferInfoPopupFragment") != null) {
            return;
        }
        OfferPopup offerPopup = new OfferPopup(popupInfo, "menu", str);
        OfferInfoPopupFragment offerInfoPopupFragment = new OfferInfoPopupFragment();
        Bundle bundle = new Bundle();
        bundle.putParcelable("offer_popup_data", offerPopup);
        offerInfoPopupFragment.setArguments(bundle);
        q1 q1VarBeginTransaction = appCompatActivity.getSupportFragmentManager().beginTransaction();
        q1VarBeginTransaction.g(0, offerInfoPopupFragment, "OfferInfoPopupFragment", 1);
        ((androidx.fragment.app.a) q1VarBeginTransaction).p(true);
    }

    @Override // in.swiggy.android.mndutils.interfaces.p
    public final void p() {
        I("swiggy://dislike", null, null);
    }

    @Override // in.swiggy.android.mndutils.interfaces.p
    public final void q(String str, boolean z) {
        str.getClass();
        AppCompatActivity appCompatActivity = (AppCompatActivity) this.f51600g.get();
        if (appCompatActivity != null) {
            int i2 = LoginActivity.I;
            Intent intent = new Intent(appCompatActivity, (Class<?>) LoginActivity.class);
            intent.putExtra("comingFrom", str);
            appCompatActivity.startActivity(intent);
        }
    }

    @Override // in.swiggy.android.mndutils.interfaces.p
    public final void r(String str) {
        if (str == null || StringsKt.T(str)) {
            return;
        }
        this.f51601h.setValue(new in.swiggy.android.commons.utils.l(new j1(str)));
    }

    @Override // in.swiggy.android.mndutils.interfaces.p
    public final void s(String str, List list, String str2, ArrayList arrayList, HashMap map) {
        this.f51601h.setValue(new in.swiggy.android.commons.utils.l(new x3(str, list, str2, arrayList, map)));
    }

    @Override // in.swiggy.android.mndutils.interfaces.p
    public final void t(String str) {
        this.f51601h.setValue(new in.swiggy.android.commons.utils.l(new o2(str)));
    }

    @Override // in.swiggy.android.mndutils.interfaces.p
    public final void u(IMProductWithAnalytics iMProductWithAnalytics, String str, boolean z, ArrayList arrayList, HashMap map) {
        this.f51601h.setValue(new in.swiggy.android.commons.utils.l(new f2(iMProductWithAnalytics, Boolean.valueOf(z), str, arrayList, map)));
    }

    @Override // in.swiggy.android.mndutils.interfaces.p
    public final void v(OfferHalfCardInfo offerHalfCardInfo) {
        FragmentManager supportFragmentManager;
        AppCompatActivity appCompatActivity = (AppCompatActivity) this.f51600g.get();
        if (appCompatActivity == null || (supportFragmentManager = appCompatActivity.getSupportFragmentManager()) == null || supportFragmentManager.isDestroyed()) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putParcelable("offer_data", offerHalfCardInfo);
        OfferHalfCardFragment offerHalfCardFragment = new OfferHalfCardFragment();
        offerHalfCardFragment.setArguments(bundle);
        in.swiggy.android.dodineoutwidgets.di.a.M(offerHalfCardFragment, supportFragmentManager, "MenuItemDetailsBottomSheetV4Fragment", false);
    }

    @Override // in.swiggy.android.mndutils.interfaces.p
    public final void w() {
        b bVar;
        AppCompatActivity appCompatActivity = (AppCompatActivity) this.f51600g.get();
        if (appCompatActivity == null) {
            return;
        }
        Application application = appCompatActivity.getApplication();
        CommonAppApplication commonAppApplication = application instanceof CommonAppApplication ? (CommonAppApplication) application : null;
        if (commonAppApplication == null || (bVar = (b) commonAppApplication.l().get()) == null) {
            return;
        }
        Optional optional = bVar.f31349g;
        if (optional == null) {
            Intrinsics.l("tooltipHighlightNavigator");
            throw null;
        }
        Optional optional2 = optional.isPresent() ? optional : null;
        if (optional2 == null || ((m) optional2.get()) == null) {
            return;
        }
        FragmentManager supportFragmentManager = appCompatActivity.getSupportFragmentManager();
        supportFragmentManager.getClass();
        if (supportFragmentManager.isDestroyed()) {
            return;
        }
        Fragment fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag(TooltipHighlightFragment.C0);
        if (fragmentFindFragmentByTag instanceof TooltipHighlightFragment) {
            ((TooltipHighlightFragment) fragmentFindFragmentByTag).dismissAllowingStateLoss();
        }
    }

    @Override // in.swiggy.android.mndutils.interfaces.p
    public final void x(IMProductWithAnalytics iMProductWithAnalytics, ArrayList arrayList, HashMap map, List list) {
        list.getClass();
        this.f51601h.setValue(new in.swiggy.android.commons.utils.l(new z3(iMProductWithAnalytics, arrayList, map, list)));
    }

    @Override // in.swiggy.android.mndutils.interfaces.p
    public final void y(ProductCardWidgetDataModel productCardWidgetDataModel, List list) {
        list.getClass();
        this.f51601h.setValue(new in.swiggy.android.commons.utils.l(new c2(productCardWidgetDataModel, list)));
    }

    @Override // in.swiggy.android.mndutils.interfaces.p
    public final void z() {
        AppCompatActivity appCompatActivity = (AppCompatActivity) this.f51600g.get();
        if (appCompatActivity != null) {
            Application application = appCompatActivity.getApplication();
            application.getClass();
            Optional optional = ((b) ((CommonAppApplication) application).l().get()).f31346d;
            if (optional == null) {
                Intrinsics.l("webViewActivityNavigator");
                throw null;
            }
            if (!optional.isPresent()) {
                optional = null;
            }
            if (optional == null || ((in.swiggy.android.commonapp.navigator.o) optional.get()) == null) {
                return;
            }
            l lVar = this.f51595a;
            lVar.getClass();
            int i2 = WebviewActivity.L;
            _COROUTINE.a.t(appCompatActivity, CallerContext.SUPER_LANDING, ((in.swiggy.android.feature.web.a) lVar).f50659f);
        }
    }
}
