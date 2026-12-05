package zihjx;

import android.annotation.SuppressLint;
import android.content.IntentFilter;
import android.os.Bundle;
import android.util.Base64;
import android.webkit.WebView;
import android.widget.ProgressBar;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.camera.camera2.internal.l;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.background.ApplicationStateMonitor;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import com.newrelic.agent.android.webView.WebViewInstrumentationCallbacks;
import com.phonepe.intent.sdk.R;
import com.phonepe.intent.sdk.api.B2BPGRequest;
import com.phonepe.intent.sdk.api.TransactionRequest;
import com.phonepe.intent.sdk.bridges.BridgeHandler;
import com.phonepe.intent.sdk.bridges.DataStore;
import com.phonepe.intent.sdk.bridges.PermissionsHandler;
import defpackage.w;
import in.swiggy.dls.im.componentkit.croutons.cart.u;
import jmjou.qwsnv;
import krrvc.jmbjl;
import krrvc.oohtx;
import krrvc.rcibs;
import org.json.JSONObject;
import rmqfk.hnxwl;

/* JADX INFO: loaded from: classes8.dex */
@Instrumented
public abstract class chmha extends AppCompatActivity implements chmha.irjuc, TraceFieldInterface {
    public Trace _nr_trace;

    /* JADX INFO: renamed from: chmha, reason: collision with root package name */
    public DataStore f91185chmha;

    /* JADX INFO: renamed from: cqqlq, reason: collision with root package name */
    public PermissionsHandler f91186cqqlq;

    /* JADX INFO: renamed from: irjuc, reason: collision with root package name */
    public qwsnv f91187irjuc;

    /* JADX INFO: renamed from: jmbjl, reason: collision with root package name */
    public jmjou.jmjou f91188jmbjl;

    /* JADX INFO: renamed from: jmjou, reason: collision with root package name */
    public BridgeHandler f91189jmjou;

    /* JADX INFO: renamed from: qwsnv, reason: collision with root package name */
    public krrvc.cqqlq f91190qwsnv;

    /* JADX INFO: renamed from: rmqfk, reason: collision with root package name */
    public WebView f91191rmqfk;

    /* JADX INFO: renamed from: wlgrx, reason: collision with root package name */
    public ProgressBar f91192wlgrx;

    /* JADX INFO: renamed from: zihjx, reason: collision with root package name */
    public String f91193zihjx;

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void jmbjl() {
        this.f91192wlgrx.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void rmqfk() {
        this.f91192wlgrx.setVisibility(8);
        this.f91191rmqfk.setVisibility(0);
    }

    @Override // com.newrelic.agent.android.api.v2.TraceFieldInterface
    public void _nr_setTrace(Trace trace) {
        try {
            this._nr_trace = trace;
        } catch (Exception unused) {
        }
    }

    public final void chmha() {
        runOnUiThread(new a(this, 1));
    }

    public final void cqqlq() {
        runOnUiThread(new a(this, 0));
    }

    @Override // chmha.irjuc
    public final void irjuc(String str, String str2, String str3, String str4, String str5) {
        ((jmbjl) this.f91188jmbjl.irjuc(jmbjl.class)).getClass();
        StringBuilder sb = new StringBuilder("javascript:");
        sb.append(str);
        sb.append("('");
        sb.append(str2);
        androidx.compose.ui.unit.a.z(sb, "'  , '", str3, "' , '", str4);
        String strP = w.p(sb, "' , '", str5, "')");
        WebView webView = this.f91191rmqfk;
        boolean z = webView != null && webView.getVisibility() == 0;
        if (!isFinishing() || z) {
            runOnUiThread(new u(4, this, strP));
        }
    }

    public void jmjou(String str) {
        try {
            this.f91191rmqfk.getSettings().setCacheMode(!((hnxwl) this.f91188jmbjl.irjuc(hnxwl.class)).f90951cqqlq.irjuc().getBoolean("isWebViewCacheEnabled", true) ? 2 : -1);
        } catch (Exception e2) {
            rcibs.irjuc("BaseWebActivity", e2.getMessage(), e2);
        }
        rcibs.irjuc("CacheMode", "CacheMode: " + this.f91191rmqfk.getSettings().getCacheMode());
        WebView webView = this.f91191rmqfk;
        WebViewInstrumentationCallbacks.loadUrlCalled(webView);
        webView.loadUrl(str);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x00b2 A[Catch: Exception -> 0x0094, TryCatch #0 {Exception -> 0x0094, blocks: (B:16:0x008e, B:22:0x009d, B:24:0x00b2, B:26:0x00c0, B:21:0x0098), top: B:31:0x008c }] */
    /* JADX WARN: Code duplicated, block: B:26:0x00c0 A[Catch: Exception -> 0x0094, TRY_LEAVE, TryCatch #0 {Exception -> 0x0094, blocks: (B:16:0x008e, B:22:0x009d, B:24:0x00b2, B:26:0x00c0, B:21:0x0098), top: B:31:0x008c }] */
    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        TransactionRequest transactionRequest;
        B2BPGRequest b2BPGRequest;
        String data;
        JSONObject jSONObject;
        JSONObject jSONObject2;
        TraceMachine.startTracing("chmha");
        String str = null;
        try {
            TraceMachine.enterMethod(this._nr_trace, "chmha#onCreate", null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod(null, "chmha#onCreate", null);
        }
        super.onCreate(bundle);
        setContentView(R.layout.activity_phonepe_web);
        this.f91191rmqfk = (WebView) findViewById(R.id.phonepe_webview);
        this.f91192wlgrx = (ProgressBar) findViewById(R.id.progressBar);
        this.f91188jmbjl = (jmjou.jmjou) getIntent().getParcelableExtra("data_factory");
        jmjou.jmjou.f87239irjuc = getApplicationContext();
        jmjou.jmjou.chmha chmhaVar = (jmjou.jmjou.chmha) this.f91188jmbjl.irjuc(jmjou.jmjou.chmha.class);
        if (getIntent().getParcelableExtra("request") instanceof TransactionRequest) {
            transactionRequest = (TransactionRequest) getIntent().getParcelableExtra("request");
            b2BPGRequest = null;
        } else if (getIntent().getParcelableExtra("request") instanceof B2BPGRequest) {
            b2BPGRequest = (B2BPGRequest) getIntent().getParcelableExtra("request");
            transactionRequest = null;
        } else {
            transactionRequest = null;
            b2BPGRequest = null;
        }
        this.f91193zihjx = "default";
        if (transactionRequest != null || b2BPGRequest != null) {
            try {
                if (transactionRequest != null) {
                    data = transactionRequest.getData();
                } else if (b2BPGRequest != null) {
                    data = b2BPGRequest.getData();
                } else {
                    jSONObject = new JSONObject(new String(Base64.decode(str, 0)));
                    if (jSONObject.has("paymentSources")) {
                        jSONObject2 = jSONObject.getJSONArray("paymentSources").getJSONObject(0);
                        if (jSONObject2.has("mode")) {
                            this.f91193zihjx = jSONObject2.getString("mode");
                        }
                    }
                }
                str = data;
                jSONObject = new JSONObject(new String(Base64.decode(str, 0)));
                if (jSONObject.has("paymentSources")) {
                    jSONObject2 = jSONObject.getJSONArray("paymentSources").getJSONObject(0);
                    if (jSONObject2.has("mode")) {
                        this.f91193zihjx = jSONObject2.getString("mode");
                    }
                }
            } catch (Exception e2) {
                rcibs.irjuc("BaseWebActivity", e2.getMessage(), e2);
            }
        }
        chmhaVar.put("activity", this);
        chmhaVar.put("bridgeCallback", this);
        chmhaVar.put("nativeCardCallback", this);
        chmhaVar.put("ObjectFactory", this.f91188jmbjl);
        this.f91187irjuc = (qwsnv) this.f91188jmbjl.irjuc(qwsnv.class, chmhaVar);
        this.f91189jmjou = (BridgeHandler) this.f91188jmbjl.irjuc(BridgeHandler.class, chmhaVar);
        this.f91186cqqlq = (PermissionsHandler) this.f91188jmbjl.irjuc(PermissionsHandler.class, chmhaVar);
        this.f91185chmha = (DataStore) this.f91188jmbjl.irjuc(DataStore.class, chmhaVar);
        krrvc.cqqlq cqqlqVar = (krrvc.cqqlq) this.f91188jmbjl.irjuc(krrvc.cqqlq.class);
        this.f91190qwsnv = cqqlqVar;
        cqqlqVar.cqqlq(cqqlqVar.irjuc("SDK_BASE_WEB_ACTIVITY_CREATED"));
        oohtx.chmha(this.f91188jmbjl);
        jmjou();
        TraceMachine.exitMethod();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        oohtx.irjuc(this.f91188jmbjl);
        this.f91191rmqfk.removeJavascriptInterface("SMSManager");
        this.f91191rmqfk.removeJavascriptInterface(PermissionsHandler.TAG);
        this.f91191rmqfk.removeJavascriptInterface(BridgeHandler.TAG);
        this.f91191rmqfk.removeJavascriptInterface(DataStore.TAG);
        this.f91187irjuc.stopListeningToOTP();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onRequestPermissionsResult(int i2, @NonNull String[] strArr, @NonNull int[] iArr) {
        String str;
        if (i2 == 1011) {
            PermissionsHandler permissionsHandler = this.f91186cqqlq;
            if (permissionsHandler != null) {
                permissionsHandler.onPermissionReceived(strArr, iArr);
                return;
            }
            return;
        }
        switch (i2) {
            case 456:
            case 457:
            case 458:
                qwsnv qwsnvVar = this.f91187irjuc;
                qwsnvVar.getClass();
                if (iArr.length > 0) {
                    if (iArr[0] != 0) {
                        String str2 = strArr[0];
                        str2.getClass();
                        switch (str2) {
                            case "android.permission.READ_SMS":
                                str = "PERMISSION_DENIED_READ_SMS";
                                break;
                            case "android.permission.READ_PHONE_STATE":
                                str = "PERMISSION_DENIED_READ_PHONE_STATE";
                                break;
                            case "android.permission.SEND_SMS":
                                str = "PERMISSION_DENIED_SEND_SMS";
                                break;
                            default:
                                str = null;
                                break;
                        }
                        rmqfk.jmbjl jmbjlVar = (rmqfk.jmbjl) qwsnvVar.f87246qwsnv.irjuc(rmqfk.jmbjl.class);
                        jmbjlVar.put("code", str);
                        String jsonString = jmbjlVar.toJsonString();
                        rmqfk.oohtx oohtxVar = (rmqfk.oohtx) qwsnvVar.f87246qwsnv.irjuc(rmqfk.oohtx.class);
                        rmqfk.jmjou jmjouVar = (rmqfk.jmjou) qwsnvVar.f87246qwsnv.irjuc(rmqfk.jmjou.class);
                        jmjouVar.getClass();
                        jmjouVar.put("data", oohtxVar.toJsonObject());
                        String jsonString2 = jmjouVar.toJsonString();
                        String str3 = qwsnvVar.f87241chmha;
                        rcibs.irjuc("SMSManager", l.w(w.w("calling onBridgeCallBack  callback = {", str3, "}, error = {", jsonString, "}, response={null}, context={"), qwsnvVar.f87245jmjou, "}, body={", jsonString2, "}."));
                        qwsnvVar.f87244jmbjl.irjuc(qwsnvVar.f87241chmha, jsonString, null, qwsnvVar.f87245jmjou, jsonString2);
                        break;
                    } else {
                        String str4 = strArr[0];
                        str4.getClass();
                        if (str4.equals("android.permission.READ_SMS")) {
                            qwsnvVar.f87242cqqlq.f87248irjuc = qwsnvVar;
                            IntentFilter intentFilter = new IntentFilter();
                            intentFilter.addAction("android.provider.Telephony.SMS_RECEIVED");
                            intentFilter.setPriority(999);
                            intentFilter.addCategory("android.intent.category.DEFAULT");
                            qwsnvVar.f87243irjuc.registerReceiver(qwsnvVar.f87242cqqlq, intentFilter);
                            break;
                        }
                    }
                }
                break;
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        ApplicationStateMonitor.getInstance().activityStarted();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStop() {
        ApplicationStateMonitor.getInstance().activityStopped(isChangingConfigurations());
        super.onStop();
        this.f91192wlgrx.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void rmqfk(String str) {
        WebView webView = this.f91191rmqfk;
        WebViewInstrumentationCallbacks.loadUrlCalled(webView);
        webView.loadUrl(str);
    }

    @SuppressLint({"AddJavascriptInterface"})
    public void jmjou() {
        this.f91191rmqfk.addJavascriptInterface(this.f91185chmha, DataStore.TAG);
        this.f91191rmqfk.addJavascriptInterface(this.f91189jmjou, BridgeHandler.TAG);
        this.f91191rmqfk.addJavascriptInterface(this.f91187irjuc, "SMSManager");
        this.f91191rmqfk.addJavascriptInterface(this.f91186cqqlq, PermissionsHandler.TAG);
    }
}
