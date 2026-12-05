package in.swiggy.android.feature.web;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.TextUtils;
import android.webkit.WebView;
import androidx.activity.d0;
import androidx.activity.m0;
import androidx.activity.o0;
import androidx.activity.u;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.ObservableBoolean;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import in.swiggy.android.CommonAppApplication;
import in.swiggy.android.apputils.web.CallerContext;
import in.swiggy.android.base.activities.MvvmSwiggyBaseActivity;
import in.swiggy.android.commonapp.databinding.g2;
import in.swiggy.android.commonapp.i;
import in.swiggy.android.commoninterfaces.l;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commonsui.ui.utils.Transition;
import in.swiggy.android.compass.defaulting.d;
import in.swiggy.android.constants.h;
import in.swiggy.android.dagger.w1;
import in.swiggy.android.feature.web.service.e;
import in.swiggy.android.menu.header.s;
import in.swiggy.android.mvvm.services.k;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.z;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u0005B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, d2 = {"Lin/swiggy/android/feature/web/WebviewActivity;", "Lin/swiggy/android/base/activities/MvvmSwiggyBaseActivity;", "", "<init>", "()V", "_COROUTINE/a", "commonapp"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class WebviewActivity extends MvvmSwiggyBaseActivity {
    public static final /* synthetic */ int L = 0;
    public in.swiggy.android.repositories.nps.repository.a A;
    public String B;
    public String C;
    public String D;
    public String E;
    public in.swiggy.android.feature.web.viewmodel.c F;
    public final in.swiggy.android.permission.b G = new in.swiggy.android.permission.b(this, z.c("android.permission.CAMERA"));
    public final in.swiggy.android.permission.b H = new in.swiggy.android.permission.b(this, z.c("android.permission.CALL_PHONE"));
    public final Lazy I = LazyKt.lazy(new in.swiggy.android.feature.landing.service.a(this, 17));
    public CallerContext J = CallerContext.OTHER;
    public g2 K;

    public static void K0(d0 d0Var, WebviewActivity webviewActivity, String str) {
        if (str == null || !str.equalsIgnoreCase("true")) {
            d0Var.setEnabled(false);
            super.onBackPressed();
        }
    }

    public static Unit N0(WebviewActivity webviewActivity, d0 d0Var) {
        in.swiggy.android.feature.web.viewmodel.c cVar;
        ObservableBoolean observableBooleanR4;
        in.swiggy.android.feature.web.viewmodel.c cVar2;
        ObservableBoolean observableBooleanQ4;
        d0Var.getClass();
        if (webviewActivity.J == CallerContext.GAMIFICATION && (cVar = webviewActivity.F) != null && (observableBooleanR4 = cVar.r4()) != null && !observableBooleanR4.b && (cVar2 = webviewActivity.F) != null && (observableBooleanQ4 = cVar2.q4()) != null && !observableBooleanQ4.b) {
            webviewActivity.O0().evaluateJavascript("javascript: handleHardwareBack()", new c(d0Var, webviewActivity, 0));
        } else if (webviewActivity.J == CallerContext.NPS) {
            d0Var.setEnabled(false);
            super.onBackPressed();
            in.swiggy.android.repositories.nps.repository.a aVar = webviewActivity.A;
            if (aVar == null) {
                Intrinsics.l("npsDataRepository");
                throw null;
            }
            aVar.f62813a.edit().putBoolean("nps_took_survey", true).apply();
        } else {
            d0Var.setEnabled(false);
            super.onBackPressed();
        }
        return Unit.f87273a;
    }

    @Override // in.swiggy.android.mvvm.base.MvvmActivity
    public final in.swiggy.android.mvvm.base.a C0() {
        String str;
        String str2;
        String string;
        Boolean bool;
        boolean z;
        if (this.F == null) {
            Bundle extras = getIntent().getExtras();
            if (extras != null) {
                Boolean boolValueOf = extras.containsKey(".showNavBar") ? Boolean.valueOf(extras.getBoolean(".showNavBar")) : null;
                if (extras.containsKey("WebviewActivity.callerName")) {
                    in.swiggy.android.apputils.web.a aVar = CallerContext.Companion;
                    String string2 = extras.getString("WebviewActivity.callerName");
                    aVar.getClass();
                    this.J = in.swiggy.android.apputils.web.a.a(string2);
                }
                String string3 = extras.containsKey("WebviewActivity.loadUrl") ? extras.getString("WebviewActivity.loadUrl") : "";
                String string4 = extras.containsKey("WebviewActivity.endUrl") ? extras.getString("WebviewActivity.endUrl") : "";
                if (extras.containsKey("WebviewActivity.launchedFrom") && !TextUtils.isEmpty(extras.getString("WebviewActivity.launchedFrom"))) {
                    this.B = extras.getString("WebviewActivity.launchedFrom");
                }
                if (extras.containsKey("WebviewActivity.messageId") && !TextUtils.isEmpty(extras.getString("WebviewActivity.orderId"))) {
                    this.C = extras.getString("WebviewActivity.orderId");
                    this.E = extras.getString("WebviewActivity.messageId");
                }
                string = extras.containsKey("source_screen") ? extras.getString("source_screen") : "";
                bool = boolValueOf;
                z = extras.containsKey(".isInAppBrowser") ? extras.getBoolean(".isInAppBrowser") : false;
                str = string3;
                str2 = string4;
            } else {
                str = "";
                str2 = str;
                string = str2;
                bool = null;
                z = false;
            }
            if (this.J == null) {
                this.J = CallerContext.OTHER;
            }
            CallerContext callerContext = this.J;
            if (callerContext != null) {
                this.F = new in.swiggy.android.feature.web.viewmodel.c((e) this.I.getF87262a(), callerContext, str, str2, this.B, this.C, this.E, bool, string, z);
                Application application = this.y;
                application.getClass();
                in.swiggy.android.mvvm.e eVar = (in.swiggy.android.mvvm.e) ((CommonAppApplication) application).k().get();
                in.swiggy.android.feature.web.viewmodel.c cVar = this.F;
                eVar.getClass();
                cVar.getClass();
                w1 w1Var = (w1) eVar.f57536a;
                cVar.f30499g = (in.swiggy.koordinates.compass.core.b) w1Var.v.get();
                w1Var.B();
                cVar.f30500h = (d) w1Var.x1.get();
                cVar.f30501i = (in.swiggy.android.repositories.saveablecontexts.d) w1Var.I5.get();
                cVar.f30502j = (in.swiggy.android.repositories.interfaces.a) w1Var.o.get();
                cVar.f30503k = (SharedPreferences) w1Var.f40459d.get();
                cVar.f30504l = (k) w1Var.r.get();
                cVar.f30505m = (k) w1Var.r.get();
                cVar.n = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
                cVar.o = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
                cVar.p = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
                cVar.q = (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get();
                cVar.r = (in.swiggy.android.analytics.impl.a) w1Var.Q.get();
                cVar.s = (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get();
                cVar.t = (in.swiggy.android.commonsui.view.fonts.d) w1Var.u5.get();
                in.swiggy.android.discovery.utils.cache.e.K(cVar, (in.swiggy.android.repositories.nps.service.a) w1Var.c1.get());
                in.swiggy.android.discovery.utils.cache.e.e(cVar, (in.swiggy.android.commoninterfaces.d) w1Var.f40461f.get());
                in.swiggy.android.discovery.utils.cache.e.b(cVar, (in.swiggy.android.commons.utils.a) w1Var.f40467l.get());
                in.swiggy.android.discovery.utils.cache.e.t(cVar, (in.swiggy.android.mvvm.e) w1Var.G5.get());
                in.swiggy.android.discovery.utils.cache.e.a0(cVar, (l) w1Var.e1.get());
                in.swiggy.android.discovery.utils.cache.e.j(cVar, (IFeatureFlags) w1Var.f40463h.get());
                in.swiggy.android.discovery.utils.cache.e.W(cVar, dagger.internal.b.a(w1Var.P));
            }
        }
        return this.F;
    }

    @Override // in.swiggy.android.mvvm.base.MvvmActivity
    public final int D0() {
        return i.generic_webview_layout;
    }

    @Override // in.swiggy.android.base.activities.MvvmSwiggyBaseActivity
    public final Transition J0() {
        return Transition.RIGHT_IN_RIGHT_OUT;
    }

    public final WebView O0() {
        g2 g2Var = this.K;
        g2Var.getClass();
        WebView webView = g2Var.A;
        webView.getClass();
        return webView;
    }

    @Override // in.swiggy.android.commoninterfaces.b
    public final String l() {
        return h.a("WebviewActivity");
    }

    @Override // in.swiggy.android.base.activities.MvvmSwiggyBaseActivity, in.swiggy.android.mvvm.base.MvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        in.swiggy.android.mvvm.e eVar;
        super.onCreate(bundle);
        u.a(this, new o0(0, 0, 1, new m0(0)), new o0(0, 0, 1, new m0(0)));
        androidx.databinding.z zVar = this.f57526l;
        zVar.getClass();
        this.K = (g2) zVar;
        Intent intent = getIntent();
        Bundle extras = intent != null ? intent.getExtras() : null;
        if (extras != null) {
            if (extras.containsKey("WebviewActivity.launchedFrom") && !TextUtils.isEmpty(extras.getString("WebviewActivity.launchedFrom"))) {
                this.B = extras.getString("WebviewActivity.launchedFrom");
            }
            if (extras.containsKey("WebviewActivity.orderId") && !TextUtils.isEmpty(extras.getString("WebviewActivity.orderId"))) {
                this.C = extras.getString("WebviewActivity.orderId");
            }
            if (extras.containsKey("WebviewActivity.callerName") && !TextUtils.isEmpty(extras.getString("WebviewActivity.callerName"))) {
                this.D = extras.getString("WebviewActivity.callerName");
            }
            if (extras.containsKey("WebviewActivity.messageId") && extras.containsKey("WebviewActivity.orderId") && !TextUtils.isEmpty(extras.getString("WebviewActivity.callerName"))) {
                this.D = extras.getString("WebviewActivity.callerName");
                this.C = extras.getString("WebviewActivity.orderId");
                this.E = extras.getString("WebviewActivity.messageId");
            }
            if (extras.containsKey("WebviewActivity.orderId") && !TextUtils.isEmpty(extras.getString("WebviewActivity.orderId"))) {
                this.C = extras.getString("WebviewActivity.orderId");
            }
        }
        if (TextUtils.isEmpty(this.D)) {
            this.D = CallerContext.OTHER.getContext();
        }
        String str = this.B;
        if (str != null && str.equals(in.swiggy.android.tejas.commons.oldapi.utils.a.SUPER_TAG)) {
            f(101);
            g0(PayU3DS2ErrorConstants.TXN_AMOUNT_ERROR_CODE);
        }
        ((e) this.I.getF87262a()).G(new in.swiggy.android.services.h((Toolbar) findViewById(in.swiggy.android.commonapp.h.npsToolbar)));
        Context applicationContext = getApplicationContext();
        CommonAppApplication commonAppApplication = applicationContext instanceof CommonAppApplication ? (CommonAppApplication) applicationContext : null;
        if (commonAppApplication != null && (eVar = (in.swiggy.android.mvvm.e) commonAppApplication.k().get()) != null) {
            w1 w1Var = (w1) eVar.f57536a;
            this.f27359i = (dagger.android.c) w1Var.o5.get();
            this.f30495m = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
            this.n = dagger.internal.b.a(w1Var.N);
            this.o = dagger.internal.b.a(w1Var.o);
            dagger.internal.b.a(w1Var.Q);
            this.p = (SharedPreferences) w1Var.f40459d.get();
            this.q = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
            this.r = w1Var.M0();
            this.s = (in.swiggy.android.commons.breadcrumb.a) w1Var.E2.get();
            this.t = (IFeatureFlags) w1Var.f40463h.get();
            this.u = dagger.internal.b.a(w1Var.t);
            this.v = (dagger.b) w1Var.x7.f27364a;
            in.swiggy.android.discovery.utils.cache.e.J(this, (in.swiggy.android.repositories.nps.repository.a) w1Var.C0.get());
        }
        in.swiggy.android.feature.web.viewmodel.c cVar = this.F;
        if (cVar != null) {
            cVar.w4();
        }
        s.d(this, new in.swiggy.android.dodigitalmenu.navigator.b(this, 26));
    }
}
