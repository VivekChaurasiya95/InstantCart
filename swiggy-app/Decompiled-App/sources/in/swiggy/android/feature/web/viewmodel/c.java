package in.swiggy.android.feature.web.viewmodel;

import android.content.SharedPreferences;
import android.net.Uri;
import android.view.KeyEvent;
import android.view.View;
import android.webkit.CookieManager;
import android.webkit.WebView;
import androidx.databinding.ObservableBoolean;
import com.facebook.appevents.j;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import in.juspay.hyper.constants.Labels;
import in.juspay.hypersdk.core.PaymentConstants;
import in.swiggy.android.CommonAppApplication;
import in.swiggy.android.apputils.web.CallerContext;
import in.swiggy.android.apputils.x;
import in.swiggy.android.base.g;
import in.swiggy.android.commonapp.m;
import in.swiggy.android.commoninterfaces.d;
import in.swiggy.android.commoninterfaces.l;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.commonsui.ui.n;
import in.swiggy.android.feature.web.WebviewActivity;
import in.swiggy.android.mvvm.e;
import in.swiggy.android.services.h;
import in.swiggy.android.swiggylynx.ui.WhitelistedDeeplinkDomainConfig;
import in.swiggy.android.tejas.feature.listing.v;
import in.swiggy.android.viewmodelfactoryutils.f;
import java.net.URL;
import java.sql.Date;
import java.util.HashMap;
import kotlin.Result;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes6.dex */
public final class c extends g {
    public final ObservableBoolean A0;
    public final HashMap C0;
    public final in.swiggy.android.feature.web.service.a D;
    public final CallerContext E;
    public String F;
    public String G;
    public final String H;
    public final String I;
    public final String J;
    public final Boolean K;
    public final String L;
    public final boolean M;
    public in.swiggy.android.repositories.nps.service.a N;
    public d O;
    public in.swiggy.android.commons.utils.a P;
    public e Q;
    public l R;
    public IFeatureFlags S;
    public dagger.a T;
    public final ObservableBoolean U;
    public final ObservableBoolean V;
    public final ObservableBoolean W;
    public final ObservableBoolean X;
    public String Y;
    public h Z;
    public boolean c0;
    public String c1;
    public final ObservableBoolean e1;
    public final ObservableBoolean g1;
    public final f p0;
    public final in.swiggy.android.feature.landing.service.a p1;

    public c(in.swiggy.android.feature.web.service.e eVar, CallerContext callerContext, String str, String str2, String str3, String str4, String str5, Boolean bool, String str6, boolean z) {
        eVar.getClass();
        callerContext.getClass();
        this.D = eVar;
        this.E = callerContext;
        this.F = str;
        this.G = str2;
        this.H = str3;
        this.I = str4;
        this.J = str5;
        this.K = bool;
        this.L = str6;
        this.M = z;
        this.U = new ObservableBoolean(false);
        this.V = new ObservableBoolean(false);
        this.W = new ObservableBoolean(false);
        this.X = new ObservableBoolean(false);
        this.p0 = new f(in.swiggy.android.commonsui.ui.h.connection_error, null);
        this.A0 = new ObservableBoolean(false);
        this.C0 = new HashMap();
        this.e1 = new ObservableBoolean(true);
        this.g1 = new ObservableBoolean(false);
        this.p1 = new in.swiggy.android.feature.landing.service.a(this, 18);
    }

    public final void A4() {
        String strW;
        String str;
        String str2;
        String str3;
        String str4;
        CookieManager cookieManager;
        String cookie;
        ObservableBoolean observableBoolean = this.U;
        observableBoolean.f(true);
        int i2 = a.f50686a[this.E.ordinal()];
        in.swiggy.android.feature.web.service.a aVar = this.D;
        HashMap map = this.C0;
        switch (i2) {
            case 1:
                this.c0 = true;
                b4().a(b4().q("nps", "impression-nps-webview-opened", this.J, this.I, "-"));
                this.G = Y3().getString(m.nps_redirect_url);
                String str5 = this.H;
                if (str5 != null) {
                    in.swiggy.android.repositories.nps.service.a aVar2 = this.N;
                    if (aVar2 == null) {
                        Intrinsics.l("npsService");
                        throw null;
                    }
                    SharedPreferences sharedPreferences = aVar2.f62814a.f62813a;
                    if (sharedPreferences.getLong("nps_survey_took_date", 0L) == 0) {
                        sharedPreferences.edit().putLong("nps_survey_took_date", new Date(System.currentTimeMillis()).getTime()).apply();
                    }
                    if (str5.equals(CLConstants.LABEL_ACCOUNT)) {
                        String str6 = this.F;
                        dagger.a aVar3 = this.T;
                        if (aVar3 == null) {
                            Intrinsics.l("userDetailsUseCase");
                            throw null;
                        }
                        String strD = ((in.swiggy.android.dataencryption.userdetails.g) aVar3.get()).d();
                        String strT = ((in.swiggy.android.repositories.saveablecontexts.f) d4()).t();
                        p4();
                        StringBuilder sb = new StringBuilder();
                        sb.append(str6);
                        sb.append("email=");
                        sb.append(strD);
                        sb.append("&source=android-account&user_id=");
                        strW = androidx.camera.camera2.internal.l.v(sb, strT, "&app_version=1895");
                    } else {
                        boolean zEquals = str5.equals("track");
                        String str7 = this.F;
                        if (zEquals) {
                            dagger.a aVar4 = this.T;
                            if (aVar4 == null) {
                                Intrinsics.l("userDetailsUseCase");
                                throw null;
                            }
                            String strD2 = ((in.swiggy.android.dataencryption.userdetails.g) aVar4.get()).d();
                            String strT2 = ((in.swiggy.android.repositories.saveablecontexts.f) d4()).t();
                            p4();
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(str7);
                            sb2.append("email=");
                            sb2.append(strD2);
                            sb2.append("&source=android-track&order_id=");
                            strW = androidx.camera.camera2.internal.l.w(sb2, this.I, "&user_id=", strT2, "&app_version=1895");
                        } else {
                            p4();
                            strW = str7 + "&userAgent=Swiggy-Android&appVersion=1895";
                        }
                    }
                } else {
                    String str8 = this.F;
                    p4();
                    strW = str8 + "&userAgent=Swiggy-Android&appVersion=4.122.0";
                }
                this.F = strW;
                break;
            case 2:
                if (!t4()) {
                    String str9 = this.F;
                    if (str9 != null && StringsKt.K(str9, ".swiggy.com", false) && (str = this.F) != null && !StringsKt.K(str, "?", false)) {
                        x4();
                    }
                } else if (u4() && (str2 = this.F) != null && !StringsKt.K(str2, "?", false)) {
                    x4();
                }
                ((in.swiggy.android.feature.web.service.e) aVar).H(this.F);
                this.c0 = true;
                break;
            case 3:
                if (!t4()) {
                    String str10 = this.F;
                    if (str10 != null && StringsKt.K(str10, ".swiggy.com", false) && (str3 = this.F) != null && !StringsKt.K(str3, "?", false)) {
                        x4();
                    }
                } else if (u4() && (str4 = this.F) != null && !StringsKt.K(str4, "?", false)) {
                    x4();
                }
                CookieManager.getInstance().removeAllCookie();
                map.put("swuid", ((in.swiggy.android.repositories.saveablecontexts.f) ((in.swiggy.android.feature.web.service.e) aVar).f50685m).J());
                map.put(CLConstants.SALT_FIELD_DEVICE_ID, ((in.swiggy.android.repositories.saveablecontexts.f) d4()).u());
                map.put("analytics_launch_screen", "");
                B4();
                z4();
                y4();
                this.c0 = false;
                break;
            case 4:
                in.swiggy.android.feature.web.service.e eVar = (in.swiggy.android.feature.web.service.e) aVar;
                eVar.f50682j.O0().setBackgroundColor(f4().a(in.swiggy.android.commonsui.ui.f.super_default_bg_color));
                CookieManager.getInstance().removeAllCookie();
                map.put("swuid", ((in.swiggy.android.repositories.saveablecontexts.f) eVar.f50685m).J());
                map.put("analytics_launch_screen", "");
                B4();
                z4();
                y4();
                break;
            case 5:
                ((in.swiggy.android.feature.web.service.e) aVar).f50682j.O0().setBackgroundColor(f4().a(in.swiggy.android.commonsui.ui.f.super_default_bg_color));
                map.put("analytics_launch_screen", "");
                CookieManager.getInstance().removeAllCookie();
                B4();
                z4();
                y4();
                break;
            case 6:
                B4();
                z4();
                break;
            case 7:
                CookieManager.getInstance().removeAllCookie();
                map.put("swuid", ((in.swiggy.android.repositories.saveablecontexts.f) ((in.swiggy.android.feature.web.service.e) aVar).f50685m).J());
                map.put("analytics_launch_screen", "");
                B4();
                z4();
                y4();
                this.c0 = true;
                break;
            case 8:
                B4();
                break;
            case 9:
                IFeatureFlags iFeatureFlags = this.S;
                if (iFeatureFlags == null) {
                    Intrinsics.l("featureFlags");
                    throw null;
                }
                String value = iFeatureFlags.getValue("swiggy_pay_specific_cookie_clear_enable");
                if (value == null) {
                    value = "true";
                }
                if (value.equals("true")) {
                    l lVar = this.R;
                    if (lVar == null) {
                        Intrinsics.l("webConstants");
                        throw null;
                    }
                    String str11 = ((in.swiggy.android.feature.web.a) lVar).f50664k;
                    if (str11 != null && (cookie = (cookieManager = CookieManager.getInstance()).getCookie(str11)) != null) {
                        for (String str12 : (String[]) new Regex(";").i(cookie).toArray(new String[0])) {
                            cookieManager.setCookie(str11, ((String[]) new Regex("=").i(str12).toArray(new String[0]))[0] + "=;");
                        }
                    }
                } else {
                    CookieManager.getInstance().removeAllCookie();
                }
                B4();
                z4();
                y4();
                this.c0 = false;
                observableBoolean.f(false);
                break;
                break;
            case 10:
                B4();
                z4();
                y4();
                this.c0 = true;
                this.e1.f(false);
                break;
            case 11:
                B4();
                z4();
                y4();
                map.put(CLConstants.SALT_FIELD_DEVICE_ID, ((in.swiggy.android.repositories.saveablecontexts.f) d4()).u());
                this.c0 = false;
                break;
            case 12:
                this.c0 = false;
                if (u4()) {
                    map.put("swuid", ((in.swiggy.android.repositories.saveablecontexts.f) ((in.swiggy.android.feature.web.service.e) aVar).f50685m).J());
                    map.put(CLConstants.SALT_FIELD_DEVICE_ID, ((in.swiggy.android.repositories.saveablecontexts.f) d4()).u());
                    B4();
                    z4();
                    y4();
                }
                break;
        }
        Boolean bool = this.K;
        if (bool != null) {
            this.c0 = !bool.booleanValue();
        }
        C4();
    }

    public final void B4() {
        String strK = ((in.swiggy.android.repositories.saveablecontexts.f) d4()).K();
        HashMap map = this.C0;
        map.put("tid", strK);
        map.put(CLConstants.SHARED_PREFERENCE_ITEM_TOKEN, ((in.swiggy.android.repositories.saveablecontexts.f) d4()).L());
        map.put("sid", ((in.swiggy.android.repositories.saveablecontexts.f) d4()).G());
    }

    public final void C4() {
        Object failure;
        final in.swiggy.android.feature.web.service.e eVar = (in.swiggy.android.feature.web.service.e) this.D;
        WebviewActivity webviewActivity = eVar.f50682j;
        webviewActivity.O0().setOnKeyListener(new View.OnKeyListener() { // from class: in.swiggy.android.feature.web.service.b
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view, int i2, KeyEvent keyEvent) {
                e eVar2 = eVar;
                WebviewActivity webviewActivity2 = eVar2.f50682j;
                if (keyEvent.getAction() != 0 || i2 != 4) {
                    return false;
                }
                if (webviewActivity2.O0().canGoBack()) {
                    webviewActivity2.O0().goBack();
                    return true;
                }
                ((in.swiggy.android.mvvm.services.m) eVar2.f12629a).l1();
                return false;
            }
        });
        webviewActivity.O0().setWebChromeClient(new in.swiggy.android.feature.web.service.c(eVar));
        eVar.getClass();
        eVar.w = new in.swiggy.android.feature.web.service.d(eVar, eVar.n, eVar);
        WebviewActivity webviewActivity2 = eVar.f50682j;
        webviewActivity2.O0().setWebViewClient(eVar.w);
        eVar.J();
        webviewActivity2.O0().getSettings().setDomStorageEnabled(true);
        webviewActivity2.O0().getSettings().setSupportMultipleWindows(true);
        webviewActivity2.O0().getSettings().setMediaPlaybackRequiresUserGesture(false);
        int i2 = 2;
        webviewActivity2.O0().setLayerType(2, null);
        webviewActivity2.O0().getSettings().setSupportMultipleWindows(true);
        webviewActivity2.O0().setWebChromeClient(new com.payu.threedsui.webivew.b(2));
        p4();
        WebView.setWebContentsDebuggingEnabled(false);
        String str = this.F;
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append("   ");
        HashMap map = this.C0;
        sb.append(map);
        x.f30429e.add(sb.toString());
        switch (a.f50686a[this.E.ordinal()]) {
            case 3:
                eVar.I(this.F, map);
                return;
            case 4:
                l lVar = this.R;
                if (lVar != null) {
                    eVar.I(((in.swiggy.android.feature.web.a) lVar).f50659f, map);
                    return;
                } else {
                    Intrinsics.l("webConstants");
                    throw null;
                }
            case 5:
                l lVar2 = this.R;
                if (lVar2 != null) {
                    eVar.I(((in.swiggy.android.feature.web.a) lVar2).f50660g, map);
                    return;
                } else {
                    Intrinsics.l("webConstants");
                    throw null;
                }
            case 6:
                eVar.I(this.F, map);
                return;
            case 7:
                eVar.I(this.F, map);
                return;
            case 8:
                eVar.I(this.F, map);
                return;
            case 9:
                if (!t4()) {
                    eVar.I(this.F, map);
                    return;
                }
                boolean zU4 = u4();
                String str2 = this.F;
                if (zU4) {
                    eVar.I(str2, map);
                    return;
                } else {
                    eVar.H(str2);
                    return;
                }
            case 10:
                eVar.I(this.F, map);
                return;
            case 11:
                eVar.I(this.F, map);
                return;
            case 12:
                String str3 = this.F;
                if (str3 == null) {
                    s4();
                    return;
                }
                IFeatureFlags iFeatureFlags = this.S;
                if (iFeatureFlags == null) {
                    Intrinsics.l("featureFlags");
                    throw null;
                }
                String value = iFeatureFlags.getValue("whitelisted_deeplink_domains_allowed_in_app");
                if (value == null) {
                    value = "{ \"whitelistedDomains\": [\"swiggy.com\", \"swig.gy\", \"d1.swiggyops.de\", \"u4.swiggyops.de\", \"staging-stores.swiggyops.de\", \"sf.swiggyops.de\", \"gifting-ui-ui-cont.uat.singapore.swig.gy\", \"ofo-service.u4.singapore.swig.gy\", \"social-ofo-mweb.sf.singapore.swig.gy\", \"social-ofo-mweb.u4.singapore.swig.gy\", \"social-ofo-mweb.uat.singapore.swig.gy\", \"nyee-mweb.uat.singapore.swig.gy\", \"staging.swiggy.com\", \"reviews.swiggy.com\", \"swiggy.scenes.social\", \"portal.stg.swiggyops.de\", \"sw-moments-new-onboard-loader-mweb.u4.singapore.swig.gy\", \"swiggy.cloud\", \"sw-moments-gifter-flow-mweb.u4.singapore.swig.gy\", \"surveymonkey.com\", \"dineout.co.in\", \"instamart.in\", \"joinplayroom.com\"],\"isFeatureEnabledV2\":\"false\" }";
                }
                try {
                    k kVar = Result.b;
                    kotlinx.serialization.json.a aVar = kotlinx.serialization.json.b.f88604d;
                    aVar.getClass();
                    failure = (WhitelistedDeeplinkDomainConfig) aVar.b(value, WhitelistedDeeplinkDomainConfig.INSTANCE.serializer());
                    break;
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
                WhitelistedDeeplinkDomainConfig whitelistedDeeplinkDomainConfig = (WhitelistedDeeplinkDomainConfig) failure;
                String str4 = this.L;
                boolean zE = Intrinsics.e(str4, "deeplink");
                boolean z = this.M;
                if ((!zE && !Intrinsics.e(str4, "login")) || !whitelistedDeeplinkDomainConfig.b) {
                    String str5 = this.F;
                    if (!z) {
                        eVar.I(str5, map);
                        return;
                    }
                    boolean zV4 = v4();
                    in.swiggy.android.base.services.uicomponent.a aVar3 = eVar.f50677e;
                    if (str5 == null) {
                        return;
                    }
                    in.swiggy.android.commons.utils.c.K(aVar3.getActivity(), Uri.parse(str5), zV4);
                    aVar3.getActivity().finish();
                    return;
                }
                if (in.swiggy.android.commons.utils.c.I(str3, whitelistedDeeplinkDomainConfig.f65939a, new in.swiggy.android.feature.menuv2.viewmodel.c(15))) {
                    String str6 = this.F;
                    if (!z) {
                        eVar.I(str6, map);
                        return;
                    }
                    boolean zV5 = v4();
                    in.swiggy.android.base.services.uicomponent.a aVar4 = eVar.f50677e;
                    if (str6 == null) {
                        return;
                    }
                    in.swiggy.android.commons.utils.c.K(aVar4.getActivity(), Uri.parse(str6), zV5);
                    aVar4.getActivity().finish();
                    return;
                }
                this.U.f(false);
                this.g1.f(true);
                in.swiggy.android.commonsui.model.c cVar = new in.swiggy.android.commonsui.model.c(in.swiggy.android.commonapp.g.ic_security_error);
                String string = f4().getString(n.this_website_is_blocked_due_to_security_reasons);
                String string2 = f4().getString(n.go_back_to_home);
                in.swiggy.android.customisationsheets.sheets.ui.f fVar = new in.swiggy.android.customisationsheets.sheets.ui.f(this, i2);
                f fVar2 = this.p0;
                fVar2.getClass();
                fVar2.Y3(cVar, string, "", string2, fVar);
                b4().a(b4().g(Labels.Android.WEBVIEW, "impression-webview-error", str3, "-"));
                HashMap map2 = new HashMap();
                map2.put(PaymentConstants.URL, str3);
                e4().h("url_not_whitelisted_error", map2);
                return;
            default:
                eVar.H(this.F);
                return;
        }
    }

    @Override // in.swiggy.android.base.g, in.swiggy.android.mvvm.aarch.a
    public final void O3() {
        this.z = false;
        String str = CommonAppApplication.c0;
        this.c1 = CommonAppApplication.c0;
        CommonAppApplication.c0 = null;
    }

    @Override // in.swiggy.android.base.g, in.swiggy.android.mvvm.aarch.a
    public final void P3() {
        super.P3();
        String str = CommonAppApplication.c0;
        CommonAppApplication.c0 = this.c1;
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        e eVar = this.Q;
        if (eVar == null) {
            Intrinsics.l("injectService");
            throw null;
        }
        eVar.e(this.p0);
        this.v.b(((in.swiggy.android.repositories.saveablecontexts.f) d4()).O.i(io.reactivex.android.schedulers.b.a()).l(new in.swiggy.android.feature.collection.compose.d(new in.swiggy.android.dodigitalmenu.navigator.b(this, 27), 20), new in.swiggy.android.feature.collection.compose.d(new in.swiggy.android.feature.menuv2.viewmodel.c(14), 21)));
    }

    public final String j() {
        switch (a.f50686a[this.E.ordinal()]) {
            case 1:
                return "nps";
            case 2:
                return Labels.Android.WEBVIEW;
            case 3:
                return "chat-webview";
            case 4:
                return "super-landing";
            case 5:
            case 8:
            case 9:
            default:
                return "";
            case 6:
                return "hygiene-rating-page";
            case 7:
                return "menu-story";
            case 10:
                return "gamification";
            case 11:
                return "restaurant-info-webview";
            case 12:
                return Labels.Android.WEBVIEW;
            case 13:
                return "lazy-pay-tnc";
        }
    }

    @Override // in.swiggy.android.base.g
    public final void n4() {
        b4().h(j());
    }

    @Override // in.swiggy.android.base.g, in.swiggy.android.base.h, in.swiggy.android.mvvm.aarch.a
    public final void onDestroy() {
        super.onDestroy();
        in.swiggy.android.feature.web.service.e eVar = (in.swiggy.android.feature.web.service.e) this.D;
        eVar.t.dispose();
        in.swiggy.android.feature.web.service.d dVar = eVar.w;
        if (dVar != null) {
            dVar.b = null;
            dVar.f68609a = null;
            dVar.f68616i = null;
        }
    }

    public final d p4() {
        d dVar = this.O;
        if (dVar != null) {
            return dVar;
        }
        Intrinsics.l("buildConfigDataProvider");
        throw null;
    }

    public final ObservableBoolean q4() {
        return this.e1;
    }

    public final ObservableBoolean r4() {
        return this.U;
    }

    public final void s4() {
        this.U.f(false);
        boolean zJ = ((in.swiggy.android.commons.utils.contextservice.b) V3()).J();
        in.swiggy.android.feature.landing.service.a aVar = this.p1;
        f fVar = this.p0;
        ObservableBoolean observableBoolean = this.A0;
        if (zJ) {
            observableBoolean.f(true);
            fVar.W3(2, new b(aVar), j());
        } else {
            observableBoolean.f(true);
            fVar.W3(0, new b(aVar), j());
        }
    }

    public final boolean t4() {
        IFeatureFlags iFeatureFlags = this.S;
        if (iFeatureFlags == null) {
            Intrinsics.l("featureFlags");
            throw null;
        }
        String value = iFeatureFlags.getValue("swiggy_domain_check_on_swiggy_pay_enabled");
        if (value == null) {
            value = "true";
        }
        return value.equals("true");
    }

    public final boolean u4() {
        String str = this.F;
        if (str != null) {
            try {
                String host = new URL(str).getHost();
                host.getClass();
                if (kotlin.text.x.p(host, ".swiggy.com", false)) {
                    return true;
                }
            } catch (Exception e2) {
                p4();
                w.l("WebviewViewModel", e2);
            }
        }
        return false;
    }

    public final boolean v4() {
        IFeatureFlags iFeatureFlags = this.S;
        if (iFeatureFlags != null) {
            return j.O(iFeatureFlags.getValue("is_in_app_browser_enabled"), true) && j.O(((in.swiggy.android.repositories.saveablecontexts.h) g4()).b("show_in_app_browser", v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT), false);
        }
        Intrinsics.l("featureFlags");
        throw null;
    }

    public final void w4() {
        A4();
    }

    public final void x4() {
        String str = this.F;
        dagger.a aVar = this.T;
        if (aVar == null) {
            Intrinsics.l("userDetailsUseCase");
            throw null;
        }
        String strD = ((in.swiggy.android.dataencryption.userdetails.g) aVar.get()).d();
        String strT = ((in.swiggy.android.repositories.saveablecontexts.f) d4()).t();
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append("?email=");
        sb.append(strD);
        sb.append("&source=");
        sb.append(this.H);
        this.F = androidx.camera.camera2.internal.l.w(sb, "&order_id=", this.I, "&user_id=", strT);
    }

    public final void y4() {
        in.swiggy.koordinates.core.e eVar = ((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) X3()).f85010f.getValue()).f84864a;
        double d2 = eVar.f85061a;
        double d3 = eVar.b;
        String strValueOf = String.valueOf(d2);
        HashMap map = this.C0;
        map.put("lat", strValueOf);
        map.put("lng", String.valueOf(d3));
        if (d2 == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE || d3 == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
            HashMap map2 = new HashMap();
            map2.put("lat", String.valueOf(d2));
            map2.put("lng", String.valueOf(d3));
            e4().h("empty_lat_long", map2);
        }
    }

    public final void z4() {
        HashMap map = this.C0;
        map.put("platform", "Swiggy-Android");
        in.swiggy.android.commons.utils.a aVar = this.P;
        if (aVar == null) {
            Intrinsics.l("appBuildDetails");
            throw null;
        }
        map.put("analytics_platform", com.google.android.gms.dynamite.f.Y(((in.swiggy.android.dependencyconfig.d) aVar).a()));
        p4();
        map.put("version_code", String.valueOf(1895));
    }
}
