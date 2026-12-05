package com.payu.threedsui.view.activities;

import android.app.AlertDialog;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Base64;
import android.view.View;
import android.webkit.WebView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.camera.camera2.internal.i;
import androidx.concurrent.futures.q;
import com.google.android.exoplayer2.ui.b0;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.background.ApplicationStateMonitor;
import com.newrelic.agent.android.harvest.AgentHealth;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.newrelic.agent.android.tracing.TraceMachine;
import com.newrelic.agent.android.webView.WebViewInstrumentationCallbacks;
import com.payu.otpparser.OtpCallback;
import com.payu.otpparser.OtpParser;
import com.payu.threedsbase.constants.APIConstants;
import in.swiggy.android.discovery.viewmodels.l;
import java.net.URLDecoder;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;
import kotlin.text.x;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u00022\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\u00050\u0003B\u0007¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/payu/threedsui/view/activities/FallbackActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "Lcom/payu/otpparser/OtpCallback;", "Lkotlin/Function1;", "", "", "<init>", "()V", "3ds2-ui-sdk-android_release"}, k = 1, mv = {1, 6, 0})
@Instrumented
public final class FallbackActivity extends AppCompatActivity implements OtpCallback, Function1, TraceFieldInterface {
    public static final /* synthetic */ int r = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public WebView f25298i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public JSONObject f25299j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public OtpParser f25300k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f25301l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f25302m;
    public boolean n;
    public final q o;
    public Uri p;
    public Uri q;

    public FallbackActivity() {
        kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
        this.o = n.a(kotlinx.coroutines.scheduling.d.f88225a);
    }

    public final void C0() {
        c cVar = new c(this, 0);
        if (isFinishing() || isDestroyed()) {
            return;
        }
        String string = getString(com.payu.threedsui.c.threeds_payu_yes);
        String string2 = getString(com.payu.threedsui.c.threeds_payu_no);
        String string3 = getString(com.payu.threedsui.c.threeds_payu_do_you_really_want_to_cancel_the_payment);
        AlertDialog.Builder builder = new AlertDialog.Builder(this, com.payu.threedsui.d.PayU_3DS1_Cancel_Dialog);
        if (string3 != null) {
            builder.setMessage(string3);
        }
        if (string != null) {
            builder.setPositiveButton(string, cVar);
        }
        if (string2 != null) {
            builder.setNegativeButton(string2, cVar);
        }
        AlertDialog alertDialogCreate = builder.create();
        if (alertDialogCreate != null) {
            alertDialogCreate.show();
        }
    }

    public final void D0(String str, JSONObject jSONObject) {
        WebView webView = this.f25298i;
        try {
            if (jSONObject == null) {
                if (webView != null) {
                    webView.post(new com.moengage.campaigns.core.internal.ulink.d(7, this, str));
                }
            } else if (webView != null) {
                webView.post(new com.moengage.pushbase.activities.d(11, this, str, jSONObject));
            }
        } catch (Exception unused) {
        }
    }

    public final void E0(boolean z) {
        WebView webView;
        WebView webView2 = this.f25298i;
        if (webView2 != null) {
            webView2.setVisibility(0);
        }
        getWindow().setLayout(-1, -1);
        setTheme(com.payu.threedsui.d.PayU_Opaque_Screen);
        if (z) {
            Bundle extras = getIntent().getExtras();
            String str = null;
            try {
                byte[] bArrDecode = Base64.decode(extras != null ? extras.getString(APIConstants.ACS_TEMPLATE) : null, 0);
                bArrDecode.getClass();
                str = new String(bArrDecode, Charsets.UTF_8);
            } catch (IllegalArgumentException unused) {
            }
            if (str == null || (webView = this.f25298i) == null) {
                return;
            }
            webView.loadData(str, APIConstants.TEXT_HTML, "UTF-8");
            return;
        }
        String str2 = this.f25301l;
        if (str2 != null) {
            byte[] bytes = str2.getBytes(Charsets.UTF_8);
            bytes.getClass();
            WebView webView3 = this.f25298i;
            if (webView3 != null) {
                WebViewInstrumentationCallbacks.postUrlCalled(webView3);
                webView3.postUrl(APIConstants.UAT_SECURE_URL, bytes);
            }
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) throws JSONException {
        String str = (String) obj;
        String string = str != null ? StringsKt.u0(str).toString() : null;
        if (string != null && string.length() != 0) {
            if (!this.n) {
                new JSONObject().put("otp", str);
            }
            D0(APIConstants.SUBMIT_OTP, null);
        }
        return Unit.f87273a;
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onActivityResult(int i2, int i3, Intent intent) {
        super.onActivityResult(i2, i3, intent);
        OtpParser otpParser = this.f25300k;
        if (otpParser != null) {
            otpParser.onActivityResult(i2, i3, intent);
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        C0();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        Bundle extras;
        Bundle extras2;
        Bundle extras3;
        Bundle extras4;
        Bundle extras5;
        Bundle extras6;
        TraceMachine.startTracing("FallbackActivity");
        String string = null;
        try {
            TraceMachine.enterMethod(null, "FallbackActivity#onCreate", null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod(null, "FallbackActivity#onCreate", null);
        }
        super.onCreate(bundle);
        setTheme(com.payu.threedsui.d.AppTheme_NoActionBar);
        setContentView(com.payu.threedsui.b.activity_fallback);
        View viewFindViewById = findViewById(com.payu.threedsui.a.toolbar);
        if (viewFindViewById == null) {
            NullPointerException nullPointerException = new NullPointerException("null cannot be cast to non-null type androidx.appcompat.widget.Toolbar");
            TraceMachine.exitMethod();
            throw nullPointerException;
        }
        Toolbar toolbar = (Toolbar) viewFindViewById;
        toolbar.setTitle(getResources().getString(com.payu.threedsui.c.threeds_secure_checkout));
        toolbar.setNavigationOnClickListener(new b0(this, 4));
        WebView webView = (WebView) findViewById(com.payu.threedsui.a.wv_webView);
        this.f25298i = webView;
        int i2 = 0;
        if (webView != null) {
            webView.getSettings().setJavaScriptEnabled(true);
            com.payu.threedsui.webivew.a aVar = new com.payu.threedsui.webivew.a(this, this);
            WebView webView2 = this.f25298i;
            if (webView2 != null) {
                webView2.addJavascriptInterface(aVar, APIConstants.WEBVIEW_INTERFACE);
            }
            webView.setWebChromeClient(new com.payu.threedsui.webivew.b(0));
        }
        WebView webView3 = this.f25298i;
        if (webView3 != null) {
            webView3.setWebViewClient(new e(this));
        }
        Context applicationContext = getApplicationContext();
        applicationContext.getClass();
        if (l.k(applicationContext)) {
            new Thread(new d(this, i2)).start();
        }
        Intent intent = getIntent();
        if (intent != null && (extras6 = intent.getExtras()) != null) {
            this.f25302m = extras6.getBoolean(APIConstants.AUTO_READ);
        }
        l.j(this);
        Intent intent2 = getIntent();
        this.f25301l = (intent2 == null || (extras5 = intent2.getExtras()) == null) ? null : extras5.getString("postData");
        Intent intent3 = getIntent();
        String string2 = (intent3 == null || (extras4 = intent3.getExtras()) == null) ? null : extras4.getString(APIConstants.ACS_TEMPLATE);
        String str = this.f25301l;
        String str2 = (str == null || str.length() == 0) ? null : this.f25301l;
        try {
            Intent intent4 = getIntent();
            String string3 = (intent4 == null || (extras3 = intent4.getExtras()) == null) ? null : extras3.getString(APIConstants.SURL);
            Intent intent5 = getIntent();
            String string4 = (intent5 == null || (extras2 = intent5.getExtras()) == null) ? null : extras2.getString(APIConstants.FURL);
            if (string3 != null && string3.length() != 0) {
                Uri uri = Uri.parse(string3);
                uri.getClass();
                this.p = uri;
            }
            if (string4 != null && string4.length() != 0) {
                Uri uri2 = Uri.parse(string4);
                uri2.getClass();
                this.q = uri2;
            }
            if (str2 != null && this.p == null && this.q == null) {
                List listSplit$default = StringsKt__StringsKt.split$default(x.t(str2, "&amp;", "&", false), new String[]{"&"}, false, 0, 6, null);
                int iA = kotlin.collections.o0.a(kotlin.collections.b0.q(listSplit$default, 10));
                if (iA < 16) {
                    iA = 16;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(iA);
                Iterator it = listSplit$default.iterator();
                while (it.hasNext()) {
                    List listSplit$default2 = StringsKt__StringsKt.split$default((String) it.next(), new String[]{"="}, false, 2, 2, null);
                    linkedHashMap.put((String) listSplit$default2.get(0), URLDecoder.decode((String) listSplit$default2.get(1), "UTF-8"));
                }
                String str3 = (String) linkedHashMap.get(APIConstants.SURL);
                if (str3 != null && str3.length() != 0) {
                    Uri uri3 = Uri.parse(str3);
                    uri3.getClass();
                    this.p = uri3;
                }
                String str4 = (String) linkedHashMap.get(APIConstants.FURL);
                if (str4 != null && str4.length() != 0) {
                    Uri uri4 = Uri.parse(str4);
                    uri4.getClass();
                    this.q = uri4;
                }
            }
        } catch (Exception e2) {
            LogInstrumentation.d(AgentHealth.DEFAULT_KEY, "" + e2.getMessage());
        }
        String str5 = this.f25301l;
        if ((str5 == null || str5.length() == 0) && (string2 == null || string2.length() == 0)) {
            finish();
        }
        if (this.p == null) {
            finish();
        }
        if (this.q == null) {
            finish();
        }
        String str6 = this.f25301l;
        if (str6 == null || str6.length() == 0) {
            Intent intent6 = getIntent();
            if (intent6 != null && (extras = intent6.getExtras()) != null) {
                string = extras.getString(APIConstants.ACS_TEMPLATE);
            }
            if (string != null && string.length() != 0) {
                E0(true);
            }
        } else {
            String str7 = this.f25301l;
            Context applicationContext2 = getApplicationContext();
            applicationContext2.getClass();
            if (l.k(applicationContext2)) {
                this.f25301l = str7;
                E0(false);
            }
        }
        TraceMachine.exitMethod();
    }

    @Override // com.payu.otpparser.OtpCallback
    public final void onOtpReceived(String str) throws JSONException {
        str.getClass();
        String string = StringsKt.u0(str).toString();
        if (string == null || string.length() == 0) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("otp", str);
        D0(APIConstants.FILL_OTP, jSONObject);
        this.n = true;
        new Handler(Looper.getMainLooper()).post(new i(21));
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onRequestPermissionsResult(int i2, String[] strArr, int[] iArr) {
        strArr.getClass();
        iArr.getClass();
        super.onRequestPermissionsResult(i2, strArr, iArr);
        OtpParser otpParser = this.f25300k;
        if (otpParser != null) {
            otpParser.onRequestPermissionsResult(i2, strArr, iArr);
        }
        int i3 = iArr[0];
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        super.onStart();
        ApplicationStateMonitor.getInstance().activityStarted();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        ApplicationStateMonitor.getInstance().activityStopped(isChangingConfigurations());
    }

    @Override // com.payu.otpparser.OtpCallback
    public final void onUserDenied() {
    }
}
