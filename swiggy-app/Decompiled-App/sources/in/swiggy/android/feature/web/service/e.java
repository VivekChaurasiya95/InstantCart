package in.swiggy.android.feature.web.service;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.text.TextUtils;
import android.util.Base64;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import androidx.compose.foundation.text.contextmenu.internal.y;
import androidx.core.content.FileProvider;
import androidx.lifecycle.LifecycleOwner;
import androidx.work.impl.model.j;
import com.newrelic.agent.android.instrumentation.BitmapFactoryInstrumentation;
import com.newrelic.agent.android.webView.WebViewInstrumentationCallbacks;
import com.payu.threeDS2.constants.LoggingConstants;
import in.swiggy.android.CommonAppApplication;
import in.swiggy.android.apputils.web.CallerContext;
import in.swiggy.android.commonapp.m;
import in.swiggy.android.commoninterfaces.l;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.dagger.w1;
import in.swiggy.android.feature.web.WebviewActivity;
import in.swiggy.android.services.h;
import in.swiggy.android.swiggylynx.ui.SwiggyLynxWebView;
import in.swiggy.android.swiggylynx.ui.z;
import in.swiggy.android.tejas.network.utils.i;
import in.swiggy.android.web.k;
import in.swiggy.android.web.utility.f;
import java.io.File;
import java.io.FileOutputStream;
import java.util.HashMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public final class e extends j implements a, k {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.base.services.uicomponent.a f50677e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final LifecycleOwner f50678f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.permission.d f50679g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.permission.d f50680h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final CommonAppApplication f50681i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final WebviewActivity f50682j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f50683k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f50684l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public in.swiggy.android.repositories.interfaces.a f50685m;
    public f n;
    public SharedPreferences o;
    public in.swiggy.android.analytics.interfaces.a p;
    public l q;
    public in.swiggy.android.payment.utility.paymentservice.a r;
    public IFeatureFlags s;
    public final io.reactivex.disposables.a t;
    public boolean u;
    public boolean v;
    public d w;

    public e(in.swiggy.android.base.services.uicomponent.a aVar, LifecycleOwner lifecycleOwner, in.swiggy.android.permission.d dVar, in.swiggy.android.permission.d dVar2, WebviewActivity webviewActivity, String str, String str2) {
        super(aVar);
        this.t = new io.reactivex.disposables.a();
        this.u = false;
        this.v = false;
        this.f50677e = aVar;
        this.f50682j = webviewActivity;
        CommonAppApplication commonAppApplication = (CommonAppApplication) aVar.getActivity().getApplicationContext();
        this.f50681i = commonAppApplication;
        w1 w1Var = (w1) ((in.swiggy.android.mvvm.e) commonAppApplication.k().get()).f57536a;
        this.b = (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get();
        this.f12630c = (IFeatureFlags) w1Var.f40463h.get();
        this.f12631d = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
        this.f50685m = (in.swiggy.android.repositories.interfaces.a) w1Var.o.get();
        this.n = (f) w1Var.s6.get();
        this.o = (SharedPreferences) w1Var.f40459d.get();
        this.p = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
        this.q = (l) w1Var.e1.get();
        this.r = (in.swiggy.android.payment.utility.paymentservice.a) w1Var.D7.get();
        this.s = (IFeatureFlags) w1Var.f40463h.get();
        this.f50683k = str;
        this.f50684l = str2;
        this.f50678f = lifecycleOwner;
        this.f50679g = dVar;
        this.f50680h = dVar2;
    }

    public final void G(h hVar) {
        WebviewActivity webviewActivity = this.f50682j;
        boolean zIsEmpty = TextUtils.isEmpty(webviewActivity.D);
        CommonAppApplication commonAppApplication = this.f50681i;
        if (zIsEmpty || !webviewActivity.D.equalsIgnoreCase(CallerContext.DELIVERY_INSTRUCTIONS.getContext())) {
            hVar.h(commonAppApplication.getResources().getString(m.pay_now));
        } else {
            hVar.h(commonAppApplication.getResources().getString(m.chat_with_swiggy));
            hVar.i(in.swiggy.android.commonapp.j.menu_help_webview);
            hVar.f64394a.getMenu().findItem(in.swiggy.android.commonapp.h.menu_help_webview).setOnMenuItemClickListener(new y(new in.swiggy.android.commonapp.search.compose.result.overlays.m(this, 3), 2));
        }
        hVar.b(new in.swiggy.android.dogallery.ui.a(this, 4));
        webviewActivity.F.Z = hVar;
    }

    public final void H(String str) {
        J();
        WebView webViewO0 = this.f50682j.O0();
        WebViewInstrumentationCallbacks.loadUrlCalled(webViewO0);
        webViewO0.loadUrl(str);
    }

    public final void I(String str, HashMap map) {
        J();
        boolean zP = i.p(this.f50681i);
        WebviewActivity webviewActivity = this.f50682j;
        if (!zP) {
            webviewActivity.F.s4();
            return;
        }
        WebView webViewO0 = webviewActivity.O0();
        SwiggyLynxWebView.Companion.getClass();
        HashMap mapA = z.a(map);
        WebViewInstrumentationCallbacks.loadUrlCalled(webViewO0);
        webViewO0.loadUrl(str, mapA);
    }

    public final void J() {
        WebviewActivity webviewActivity = this.f50682j;
        webviewActivity.O0().getSettings().setJavaScriptEnabled(true);
        WebView webViewO0 = webviewActivity.O0();
        CommonAppApplication commonAppApplication = this.f50681i;
        commonAppApplication.getClass();
        in.swiggy.android.analytics.appsflyer.l lVar = new in.swiggy.android.analytics.appsflyer.l();
        lVar.f29972a = commonAppApplication;
        webViewO0.addJavascriptInterface(lVar, "android");
        webviewActivity.O0().addJavascriptInterface(new in.swiggy.android.feature.web.jsinterface.c(), LoggingConstants.THREE_DS_ANDROID);
        WebView webViewO1 = webviewActivity.O0();
        in.swiggy.android.feature.web.jsinterface.b bVar = new in.swiggy.android.feature.web.jsinterface.b();
        bVar.f50673a = this;
        webViewO1.addJavascriptInterface(bVar, LoggingConstants.THREE_DS_ANDROID);
        if (webviewActivity.J.equals(CallerContext.GAMIFICATION)) {
            WebView webViewO2 = webviewActivity.O0();
            in.swiggy.android.feature.web.jsinterface.a aVar = new in.swiggy.android.feature.web.jsinterface.a();
            aVar.f50672a = this;
            webViewO2.addJavascriptInterface(aVar, LoggingConstants.THREE_DS_ANDROID);
        }
    }

    public final void K(JSONObject jSONObject) {
        in.swiggy.android.base.services.uicomponent.a aVar = this.f50677e;
        try {
            byte[] bArrDecode = Base64.decode(jSONObject.getString("imageData"), 0);
            Bitmap bitmapDecodeByteArray = BitmapFactoryInstrumentation.decodeByteArray(bArrDecode, 0, bArrDecode.length);
            File file = new File(((in.swiggy.android.mvvm.services.m) this.f12629a).getContext().getFilesDir(), "web");
            if (!file.exists()) {
                file.mkdirs();
            }
            File file2 = new File(file, "tempShareImage.png");
            if (file2.exists()) {
                file2.delete();
            }
            FileOutputStream fileOutputStream = new FileOutputStream(file2);
            bitmapDecodeByteArray.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream);
            fileOutputStream.close();
            Intent intent = new Intent("android.intent.action.SEND");
            intent.setType("image/*");
            if (aVar.getActivity() != null) {
                intent.putExtra("android.intent.extra.STREAM", FileProvider.getUriForFile(aVar.getActivity(), aVar.getActivity().getPackageName() + ".fileProvider", file2));
                intent.addFlags(1);
                aVar.getActivity().startActivity(intent);
            }
        } catch (Exception e2) {
            w.l("WebviewActivity", e2);
        }
    }

    public final void M(long j2, Integer num) {
        Vibrator vibrator = (Vibrator) this.f50677e.getActivity().getSystemService("vibrator");
        if (vibrator == null || !vibrator.hasVibrator()) {
            return;
        }
        if (Build.VERSION.SDK_INT < 26) {
            vibrator.vibrate(j2);
        } else {
            vibrator.vibrate(VibrationEffect.createOneShot(j2, (num == null || !vibrator.hasAmplitudeControl()) ? -1 : num.intValue()));
        }
    }

    @Override // in.swiggy.android.web.k
    public final LifecycleOwner M0() {
        return this.f50678f;
    }

    @Override // in.swiggy.android.web.k
    public final Context Q() {
        return this.f50677e.getActivity();
    }

    @Override // in.swiggy.android.web.b, in.swiggy.android.web.k
    public final void b(boolean z, Uri uri) {
        uri.getClass();
        super.b(z, uri);
    }

    @Override // in.swiggy.android.web.k
    public final in.swiggy.android.permission.d b0() {
        return this.f50679g;
    }

    @Override // in.swiggy.android.web.b
    public final HashMap d0() {
        return null;
    }

    @Override // in.swiggy.android.web.k
    public final in.swiggy.android.permission.d f0() {
        return this.f50680h;
    }

    @Override // in.swiggy.android.web.b
    /* JADX INFO: renamed from: h1 */
    public final boolean getC2() {
        return true;
    }

    @Override // in.swiggy.android.web.b, in.swiggy.android.web.k
    public final HashMap o() {
        return null;
    }

    @Override // in.swiggy.android.web.b, in.swiggy.android.web.k
    public final void p(String str, String str2, String str3, String str4) {
        str.getClass();
        super.p(str, str2, str3, str4);
    }

    @Override // in.swiggy.android.web.b, in.swiggy.android.web.k
    public final void r(WebChromeClient.FileChooserParams fileChooserParams, in.swiggy.android.dls.titleBar.delegate.f fVar, in.swiggy.android.web.i iVar, SharedPreferences sharedPreferences, IFeatureFlags iFeatureFlags, in.swiggy.android.mvvm.services.k kVar, in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.commons.utils.a aVar, String str, in.swiggy.android.analytics.interfaces.a aVar2) {
        fVar.getClass();
        sharedPreferences.getClass();
        iFeatureFlags.getClass();
        kVar.getClass();
        cVar.getClass();
        aVar.getClass();
        str.getClass();
        aVar2.getClass();
        super.r(fileChooserParams, fVar, iVar, sharedPreferences, iFeatureFlags, kVar, cVar, aVar, str, aVar2);
    }

    @Override // in.swiggy.android.web.k
    public final void startActivity(Intent intent) {
        this.f50677e.getActivity().startActivity(intent);
    }

    @Override // in.swiggy.android.web.k
    public final void startActivityForResult(Intent intent, int i2) {
        this.f50677e.getActivity().startActivityForResult(intent, i2);
    }
}
