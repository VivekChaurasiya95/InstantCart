package com.phonepe.intent.sdk.ui;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import android.webkit.ConsoleMessage;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Toast;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.webView.WebViewInstrumentationCallbacks;
import com.payu.threedsbase.constants.APIConstants;
import com.phonepe.intent.sdk.R;
import com.phonepe.intent.sdk.api.B2BPGRequest;
import com.phonepe.intent.sdk.api.PhonePe;
import in.juspay.hypersdk.core.PaymentConstants;
import in.swiggy.android.tejas.oldapi.models.googleplace.c;
import java.util.Arrays;
import java.util.Map;
import jmjou.jmjou;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.p0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlin.text.x;
import krrvc.rcibs;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;
import rmqfk.hnxwl;
import rmqfk.qdqbc;
import rmqfk.qhvsh;
import rmqfk.qwsnv;
import rmqfk.uauho;
import rmqfk.zihjx;
import wlgrx.jmbjl;
import wlgrx.rmqfk;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0007"}, d2 = {"Lcom/phonepe/intent/sdk/ui/B2BPGActivity;", "Lzihjx/chmha;", "<init>", "()V", "irjuc", "cqqlq", "chmha", "IntentSDK_release"}, k = 1, mv = {1, 6, 0})
public final class B2BPGActivity extends zihjx.chmha {

    /* JADX INFO: renamed from: krrvc, reason: collision with root package name */
    public static final /* synthetic */ int f25367krrvc = 0;

    /* JADX INFO: renamed from: npzhg, reason: collision with root package name */
    public zihjx.irjuc f25368npzhg;

    public static final class chmha {
        public static Intent irjuc(Context context, B2BPGRequest b2BPGRequest, @NotNull jmjou jmjouVar, String str, boolean z) {
            jmjouVar.getClass();
            uauho uauhoVar = (uauho) jmjouVar.irjuc(uauho.class);
            Bundle bundle = new Bundle();
            bundle.putParcelable("data_factory", jmjouVar);
            bundle.putParcelable("request", b2BPGRequest);
            bundle.putParcelable("sdk_context", uauhoVar);
            bundle.putString("openIntentWithApp", str);
            Map mapG = p0.g(new Pair("targetPackageName", str), new Pair(PaymentConstants.MERCHANT_ID_CAMEL, (String) jmjou.irjuc("com.phonepe.android.sdk.MerchantId")), new Pair("merchantTransactionId", (String) jmjou.irjuc("transactionId")), new Pair("merchantUserId", (String) jmjou.irjuc("merchantUserId")), new Pair("isApiCalledInSDK", Boolean.valueOf(z)));
            krrvc.cqqlq cqqlqVar = (krrvc.cqqlq) PhonePe.getObjectFactory().irjuc(krrvc.cqqlq.class);
            qwsnv qwsnvVarIrjuc = cqqlqVar.irjuc("B2B_PG_TRANSACTION_REQUEST");
            for (Map.Entry entry : mapG.entrySet()) {
                qwsnvVarIrjuc.irjuc((String) entry.getKey(), entry.getValue());
            }
            cqqlqVar.cqqlq(qwsnvVarIrjuc);
            Intent intent = new Intent(context, (Class<?>) B2BPGActivity.class);
            intent.putExtras(bundle);
            return intent;
        }
    }

    @Instrumented
    public static final class cqqlq extends WebViewClient {
        @Override // android.webkit.WebViewClient
        public final boolean shouldOverrideUrlLoading(@NotNull WebView webView, @NotNull String str) {
            webView.getClass();
            str.getClass();
            WebViewInstrumentationCallbacks.loadUrlCalled(webView);
            webView.loadUrl(str);
            return true;
        }
    }

    public static final class irjuc extends WebChromeClient {

        /* JADX INFO: renamed from: irjuc, reason: collision with root package name */
        public final jmjou f25369irjuc;

        /* JADX INFO: renamed from: com.phonepe.intent.sdk.ui.B2BPGActivity$irjuc$irjuc, reason: collision with other inner class name */
        public /* synthetic */ class C0041irjuc {

            /* JADX INFO: renamed from: irjuc, reason: collision with root package name */
            public static final /* synthetic */ int[] f25370irjuc;

            static {
                int[] iArr = new int[ConsoleMessage.MessageLevel.values().length];
                iArr[ConsoleMessage.MessageLevel.LOG.ordinal()] = 1;
                iArr[ConsoleMessage.MessageLevel.ERROR.ordinal()] = 2;
                iArr[ConsoleMessage.MessageLevel.DEBUG.ordinal()] = 3;
                iArr[ConsoleMessage.MessageLevel.WARNING.ordinal()] = 4;
                iArr[ConsoleMessage.MessageLevel.TIP.ordinal()] = 5;
                f25370irjuc = iArr;
            }
        }

        public irjuc(jmjou jmjouVar) {
            this.f25369irjuc = jmjouVar;
        }

        @Override // android.webkit.WebChromeClient
        public final boolean onConsoleMessage(@NotNull ConsoleMessage consoleMessage) {
            consoleMessage.getClass();
            jmjou jmjouVar = this.f25369irjuc;
            hnxwl hnxwlVar = jmjouVar == null ? null : (hnxwl) jmjouVar.irjuc(hnxwl.class);
            if (hnxwlVar != null && hnxwlVar.f90951cqqlq.irjuc().getBoolean("areWebLogsEnabled", false)) {
                ConsoleMessage.MessageLevel messageLevel = consoleMessage.messageLevel();
                int i2 = messageLevel == null ? -1 : C0041irjuc.f25370irjuc[messageLevel.ordinal()];
                if (i2 == 1) {
                    String strMessage = consoleMessage.message();
                    int iLineNumber = consoleMessage.lineNumber();
                    String strSourceId = consoleMessage.sourceId();
                    rcibs.cqqlq cqqlqVar = rcibs.f88747irjuc;
                    if (cqqlqVar != null) {
                        cqqlqVar.chmha(strMessage, iLineNumber, strSourceId);
                    }
                } else if (i2 == 2) {
                    String strMessage2 = consoleMessage.message();
                    int iLineNumber2 = consoleMessage.lineNumber();
                    String strSourceId2 = consoleMessage.sourceId();
                    rcibs.cqqlq cqqlqVar2 = rcibs.f88747irjuc;
                    if (cqqlqVar2 != null) {
                        cqqlqVar2.cqqlq(strMessage2, iLineNumber2, strSourceId2);
                    }
                } else if (i2 == 3) {
                    String strMessage3 = consoleMessage.message();
                    int iLineNumber3 = consoleMessage.lineNumber();
                    String strSourceId3 = consoleMessage.sourceId();
                    rcibs.cqqlq cqqlqVar3 = rcibs.f88747irjuc;
                    if (cqqlqVar3 != null) {
                        cqqlqVar3.irjuc(strMessage3, iLineNumber3, strSourceId3);
                    }
                } else if (i2 == 4) {
                    String strMessage4 = consoleMessage.message();
                    int iLineNumber4 = consoleMessage.lineNumber();
                    String strSourceId4 = consoleMessage.sourceId();
                    rcibs.cqqlq cqqlqVar4 = rcibs.f88747irjuc;
                    if (cqqlqVar4 != null) {
                        cqqlqVar4.rmqfk(strMessage4, iLineNumber4, strSourceId4);
                    }
                } else if (i2 == 5) {
                    String strMessage5 = consoleMessage.message();
                    int iLineNumber5 = consoleMessage.lineNumber();
                    String strSourceId5 = consoleMessage.sourceId();
                    rcibs.cqqlq cqqlqVar5 = rcibs.f88747irjuc;
                    if (cqqlqVar5 != null) {
                        cqqlqVar5.jmjou(strMessage5, iLineNumber5, strSourceId5);
                    }
                }
            }
            jmjou jmjouVar2 = this.f25369irjuc;
            krrvc.cqqlq cqqlqVar6 = jmjouVar2 != null ? (krrvc.cqqlq) jmjouVar2.irjuc(krrvc.cqqlq.class) : null;
            if (cqqlqVar6 != null) {
                cqqlqVar6.cqqlq(cqqlqVar6.irjuc("SDK_WEB_VIEW_CONSOLE_ERROR").irjuc("errorMessage", consoleMessage.message()));
            }
            return false;
        }

        @Override // android.webkit.WebChromeClient
        public final void onProgressChanged(@NotNull WebView webView, int i2) {
            webView.getClass();
        }
    }

    public static final void irjuc(B2BPGActivity b2BPGActivity, zihjx.cqqlq cqqlqVar) {
        String str;
        String string;
        b2BPGActivity.getClass();
        if (!(cqqlqVar instanceof zihjx.cqqlq.irjuc)) {
            if (cqqlqVar instanceof zihjx.cqqlq.C0149cqqlq) {
                zihjx.cqqlq.C0149cqqlq c0149cqqlq = (zihjx.cqqlq.C0149cqqlq) cqqlqVar;
                String str2 = c0149cqqlq.f91196irjuc;
                Boolean bool = c0149cqqlq.f91195cqqlq;
                Bundle bundle = c0149cqqlq.f91194chmha;
                Intent intent = new Intent();
                intent.putExtra("key_txn_result", str2);
                if (bundle != null) {
                    intent.putExtras(bundle);
                }
                if (Intrinsics.e(bool, Boolean.TRUE)) {
                    b2BPGActivity.setResult(0, intent);
                } else {
                    b2BPGActivity.setResult(-1, intent);
                }
                b2BPGActivity.finish();
                return;
            }
            return;
        }
        jmbjl jmbjlVar = ((zihjx.cqqlq.irjuc) cqqlqVar).f91197irjuc;
        wlgrx.jmjou jmjouVar = jmbjlVar.f91167chmha;
        String str3 = jmjouVar == null ? null : jmjouVar.f91170cqqlq;
        if (str3 == null || StringsKt.T(str3)) {
            rmqfk rmqfkVar = jmbjlVar.f91169irjuc;
            boolean zE = rmqfkVar == null ? false : Intrinsics.e((Boolean) rmqfkVar.get("success"), Boolean.TRUE);
            rmqfk rmqfkVar2 = jmbjlVar.f91169irjuc;
            if (zE) {
                String str4 = (String) rmqfk.irjuc.getOrNull((JSONObject) rmqfk.irjuc.getOrNull((JSONObject) rmqfkVar2.get("data"), "instrumentResponse"), "intentUrl");
                String str5 = (String) rmqfk.irjuc.getOrNull((JSONObject) rmqfk.irjuc.getOrNull((JSONObject) rmqfk.irjuc.getOrNull((JSONObject) jmbjlVar.f91169irjuc.get("data"), "instrumentResponse"), "redirectInfo"), PaymentConstants.URL);
                String str6 = (String) rmqfk.irjuc.getOrNull((JSONObject) rmqfk.irjuc.getOrNull((JSONObject) rmqfk.irjuc.getOrNull((JSONObject) jmbjlVar.f91169irjuc.get("data"), "instrumentResponse"), "redirectInfo"), FirebaseAnalytics.Param.METHOD);
                String str7 = (String) rmqfk.irjuc.getOrNull((JSONObject) rmqfk.irjuc.getOrNull((JSONObject) jmbjlVar.f91169irjuc.get("data"), "instrumentResponse"), "type");
                if (str4 == null || StringsKt.T(str4)) {
                    if (str5 != null && !StringsKt.T(str5) && x.q(str6, APIConstants.HTTP_REQUEST_TYPE_GET, true)) {
                        rcibs.chmha("B2BPGActivity", "handling redirect URL");
                        zihjx.irjuc irjucVar = b2BPGActivity.f25368npzhg;
                        if (irjucVar == null) {
                            Intrinsics.l("b2BPGViewModel");
                            throw null;
                        }
                        krrvc.rmqfk rmqfkVarIrjuc = irjucVar.irjuc();
                        String str8 = irjucVar.f91202jmjou;
                        rmqfkVarIrjuc.getClass();
                        Map mapG = p0.g(new Pair("redirectUrl", str5), new Pair("targetPackageName", str8), new Pair(PaymentConstants.MERCHANT_ID_CAMEL, rmqfkVarIrjuc.f88751irjuc), new Pair("merchantTransactionId", rmqfkVarIrjuc.f88750cqqlq), new Pair("merchantUserId", rmqfkVarIrjuc.f88749chmha));
                        krrvc.cqqlq cqqlqVar2 = (krrvc.cqqlq) PhonePe.getObjectFactory().irjuc(krrvc.cqqlq.class);
                        qwsnv qwsnvVarIrjuc = cqqlqVar2.irjuc("B2B_PG_API_CALL_SUCCESS");
                        for (Map.Entry entry : mapG.entrySet()) {
                            qwsnvVarIrjuc.irjuc((String) entry.getKey(), entry.getValue());
                        }
                        cqqlqVar2.cqqlq(qwsnvVarIrjuc);
                        if (str5 == null || StringsKt.T(str5)) {
                            return;
                        }
                        b2BPGActivity.f91191rmqfk.setVisibility(0);
                        b2BPGActivity.jmjou(str5);
                        return;
                    }
                    if (!x.q(str7, "UPI_COLLECT", true)) {
                        rcibs.cqqlq cqqlqVar3 = rcibs.f88747irjuc;
                        if (cqqlqVar3 != null) {
                            cqqlqVar3.rmqfk("B2BPGActivity", "Not able to handle intent or redirect URL");
                        }
                        zihjx.irjuc irjucVar2 = b2BPGActivity.f25368npzhg;
                        if (irjucVar2 == null) {
                            Intrinsics.l("b2BPGViewModel");
                            throw null;
                        }
                        irjucVar2.irjuc(null);
                        rcibs.cqqlq("B2BPGActivity", "closing screen and showing error");
                        zihjx.irjuc irjucVar3 = b2BPGActivity.f25368npzhg;
                        if (irjucVar3 == null) {
                            Intrinsics.l("b2BPGViewModel");
                            throw null;
                        }
                        irjucVar3.irjuc("FAILED");
                        Toast.makeText(b2BPGActivity, "FAILED", 1).show();
                        b2BPGActivity.finish();
                        return;
                    }
                    rcibs.chmha("B2BPGActivity", "handling UPI collect");
                    zihjx.irjuc irjucVar4 = b2BPGActivity.f25368npzhg;
                    if (irjucVar4 == null) {
                        Intrinsics.l("b2BPGViewModel");
                        throw null;
                    }
                    irjucVar4.f91203npzhg.setValue(new zihjx.cqqlq.C0149cqqlq(c.OK_RESPONSE, Boolean.FALSE, null));
                    zihjx.irjuc irjucVar5 = b2BPGActivity.f25368npzhg;
                    if (irjucVar5 == null) {
                        Intrinsics.l("b2BPGViewModel");
                        throw null;
                    }
                    krrvc.rmqfk rmqfkVarIrjuc2 = irjucVar5.irjuc();
                    String str9 = irjucVar5.f91202jmjou;
                    rmqfkVarIrjuc2.getClass();
                    Map mapG2 = p0.g(new Pair("targetPackageName", str9), new Pair(PaymentConstants.MERCHANT_ID_CAMEL, rmqfkVarIrjuc2.f88751irjuc), new Pair("merchantTransactionId", rmqfkVarIrjuc2.f88750cqqlq), new Pair("merchantUserId", rmqfkVarIrjuc2.f88749chmha), new Pair("type", "UPI_COLLECT"));
                    krrvc.cqqlq cqqlqVar4 = (krrvc.cqqlq) PhonePe.getObjectFactory().irjuc(krrvc.cqqlq.class);
                    qwsnv qwsnvVarIrjuc2 = cqqlqVar4.irjuc("B2B_PG_API_CALL_SUCCESS");
                    for (Map.Entry entry2 : mapG2.entrySet()) {
                        qwsnvVarIrjuc2.irjuc((String) entry2.getKey(), entry2.getValue());
                    }
                    cqqlqVar4.cqqlq(qwsnvVarIrjuc2);
                    return;
                }
                rcibs.chmha("B2BPGActivity", "handling intent URL");
                zihjx.irjuc irjucVar6 = b2BPGActivity.f25368npzhg;
                if (irjucVar6 == null) {
                    Intrinsics.l("b2BPGViewModel");
                    throw null;
                }
                krrvc.rmqfk rmqfkVarIrjuc3 = irjucVar6.irjuc();
                String str10 = irjucVar6.f91202jmjou;
                rmqfkVarIrjuc3.getClass();
                Map mapG3 = p0.g(new Pair("intentUrl", str4), new Pair("targetPackageName", str10), new Pair(PaymentConstants.MERCHANT_ID_CAMEL, rmqfkVarIrjuc3.f88751irjuc), new Pair("merchantTransactionId", rmqfkVarIrjuc3.f88750cqqlq), new Pair("merchantUserId", rmqfkVarIrjuc3.f88749chmha));
                krrvc.cqqlq cqqlqVar5 = (krrvc.cqqlq) PhonePe.getObjectFactory().irjuc(krrvc.cqqlq.class);
                qwsnv qwsnvVarIrjuc3 = cqqlqVar5.irjuc("B2B_PG_API_CALL_SUCCESS");
                for (Map.Entry entry3 : mapG3.entrySet()) {
                    qwsnvVarIrjuc3.irjuc((String) entry3.getKey(), entry3.getValue());
                }
                cqqlqVar5.cqqlq(qwsnvVarIrjuc3);
                Uri uri = Uri.parse(str4);
                wlgrx.qwsnv qwsnvVar = jmbjlVar.f91168cqqlq;
                String str11 = qwsnvVar == null ? null : qwsnvVar.f91172irjuc;
                if (str11 == null) {
                    str11 = "";
                }
                zihjx.irjuc irjucVar7 = b2BPGActivity.f25368npzhg;
                if (irjucVar7 == null) {
                    Intrinsics.l("b2BPGViewModel");
                    throw null;
                }
                String string2 = uri == null ? null : uri.toString();
                krrvc.rmqfk rmqfkVarIrjuc4 = irjucVar7.irjuc();
                rmqfkVarIrjuc4.getClass();
                Map mapG4 = p0.g(new Pair("intentUri", string2), new Pair("targetPackageName", str11), new Pair(PaymentConstants.MERCHANT_ID_CAMEL, rmqfkVarIrjuc4.f88751irjuc), new Pair("merchantTransactionId", rmqfkVarIrjuc4.f88750cqqlq), new Pair("merchantUserId", rmqfkVarIrjuc4.f88749chmha));
                krrvc.cqqlq cqqlqVar6 = (krrvc.cqqlq) PhonePe.getObjectFactory().irjuc(krrvc.cqqlq.class);
                qwsnv qwsnvVarIrjuc4 = cqqlqVar6.irjuc("B2B_PG_OPEN_APP_FOR_INTENT_STARTED");
                for (Map.Entry entry4 : mapG4.entrySet()) {
                    qwsnvVarIrjuc4.irjuc((String) entry4.getKey(), entry4.getValue());
                }
                cqqlqVar6.cqqlq(qwsnvVarIrjuc4);
                rcibs.irjuc("B2BPGActivity", String.format("request activity start for result for uri = {%s}.", Arrays.copyOf(new Object[]{uri}, 1)));
                if (StringsKt.T(str11)) {
                    zihjx.irjuc irjucVar8 = b2BPGActivity.f25368npzhg;
                    if (irjucVar8 == null) {
                        Intrinsics.l("b2BPGViewModel");
                        throw null;
                    }
                    irjucVar8.irjuc(uri == null ? null : uri.toString(), str11, "TARGET_APP_PACKAGE_NAME_NULL");
                    rcibs.irjuc("B2BPGActivity", "Target app package name is null");
                    Intent intent2 = new Intent();
                    intent2.putExtra("key_error_code", "ERROR_TARGET_APP_PACKAGE_NAME_IS_NULL");
                    b2BPGActivity.setResult(0, intent2);
                    b2BPGActivity.finish();
                }
                Intent intent3 = new Intent("android.intent.action.VIEW", uri);
                intent3.setPackage(str11);
                if (b2BPGActivity.isFinishing()) {
                    return;
                }
                rcibs.irjuc("B2BPGActivity", String.format("starting activity for intent = {%s}.", Arrays.copyOf(new Object[]{intent3.toString()}, 1)));
                ComponentName componentNameResolveActivity = intent3.resolveActivity(b2BPGActivity.getPackageManager());
                zihjx.irjuc irjucVar9 = b2BPGActivity.f25368npzhg;
                if (componentNameResolveActivity == null) {
                    if (irjucVar9 == null) {
                        Intrinsics.l("b2BPGViewModel");
                        throw null;
                    }
                    irjucVar9.irjuc(uri == null ? null : uri.toString(), str11, "INTENT_RESOLVE_ACTIVITY_NULL");
                    Intent intent4 = new Intent();
                    intent4.putExtra("key_error_code", "ERROR_APP_NOT_FOUND_WITH_GIVEN_PACKAGE_NAME");
                    b2BPGActivity.setResult(0, intent4);
                    b2BPGActivity.finish();
                    return;
                }
                if (irjucVar9 == null) {
                    Intrinsics.l("b2BPGViewModel");
                    throw null;
                }
                String string3 = uri == null ? null : uri.toString();
                krrvc.rmqfk rmqfkVarIrjuc5 = irjucVar9.irjuc();
                rmqfkVarIrjuc5.getClass();
                Map mapG5 = p0.g(new Pair("intentUri", string3), new Pair("targetPackageName", str11), new Pair(PaymentConstants.MERCHANT_ID_CAMEL, rmqfkVarIrjuc5.f88751irjuc), new Pair("merchantTransactionId", rmqfkVarIrjuc5.f88750cqqlq), new Pair("merchantUserId", rmqfkVarIrjuc5.f88749chmha));
                krrvc.cqqlq cqqlqVar7 = (krrvc.cqqlq) PhonePe.getObjectFactory().irjuc(krrvc.cqqlq.class);
                qwsnv qwsnvVarIrjuc5 = cqqlqVar7.irjuc("B2B_PG_OPEN_APP_FOR_INTENT_SUCCESS");
                for (Map.Entry entry5 : mapG5.entrySet()) {
                    qwsnvVarIrjuc5.irjuc((String) entry5.getKey(), entry5.getValue());
                }
                cqqlqVar7.cqqlq(qwsnvVarIrjuc5);
                b2BPGActivity.startActivityForResult(intent3, 725);
                return;
            }
            str = "b2BPGViewModel";
            string = rmqfkVar2 == null ? null : (String) rmqfkVar2.get("message");
        } else {
            wlgrx.jmjou jmjouVar2 = jmbjlVar.f91167chmha;
            if (jmjouVar2 == null) {
                str = "b2BPGViewModel";
            } else {
                string = jmjouVar2.f91170cqqlq;
                str = "b2BPGViewModel";
            }
        }
        rcibs.cqqlq("B2BPGActivity", "closing screen and showing error");
        zihjx.irjuc irjucVar10 = b2BPGActivity.f25368npzhg;
        if (irjucVar10 == null) {
            Intrinsics.l(str);
            throw null;
        }
        irjucVar10.irjuc(string);
        if (string == null) {
            string = b2BPGActivity.getString(R.string.error_message);
        }
        string.getClass();
        Toast.makeText(b2BPGActivity, string, 1).show();
        b2BPGActivity.finish();
    }

    @Override // chmha.irjuc
    public final void cqqlq(String str, String str2, String str3) {
    }

    @Override // zihjx.chmha
    public final void jmjou() {
        this.f91191rmqfk.setWebViewClient(new cqqlq());
        WebView webView = this.f91191rmqfk;
        Parcelable parcelableExtra = getIntent().getParcelableExtra("data_factory");
        webView.setWebChromeClient(new irjuc(parcelableExtra instanceof jmjou ? (jmjou) parcelableExtra : null));
        super.jmjou();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onActivityResult(int i2, int i3, Intent intent) {
        super.onActivityResult(i2, i3, intent);
        zihjx.irjuc irjucVar = this.f25368npzhg;
        if (irjucVar == null) {
            Intrinsics.l("b2BPGViewModel");
            throw null;
        }
        if (i2 == 725) {
            boolean z = i3 == 0;
            zihjx zihjxVarIrjuc = zihjx.irjuc(intent);
            jmjou jmjouVar = irjucVar.f91200irjuc;
            qdqbc qdqbcVarJmjou = jmjouVar == null ? null : jmjouVar.jmjou("FAILED");
            String string = zihjxVarIrjuc == null ? null : zihjxVarIrjuc.toString();
            if (string == null) {
                string = qdqbcVarJmjou == null ? null : qdqbcVarJmjou.toJsonString();
            }
            irjucVar.f91203npzhg.setValue(new zihjx.cqqlq.C0149cqqlq(string, Boolean.valueOf(z), null));
            krrvc.rmqfk rmqfkVarIrjuc = irjucVar.irjuc();
            String str = irjucVar.f91202jmjou;
            rmqfkVarIrjuc.getClass();
            Map mapG = p0.g(new Pair("response", string), new Pair("isUserCancelled", Boolean.valueOf(z)), new Pair("targetPackageName", str), new Pair(PaymentConstants.MERCHANT_ID_CAMEL, rmqfkVarIrjuc.f88751irjuc), new Pair("merchantTransactionId", rmqfkVarIrjuc.f88750cqqlq), new Pair("merchantUserId", rmqfkVarIrjuc.f88749chmha));
            krrvc.cqqlq cqqlqVar = (krrvc.cqqlq) PhonePe.getObjectFactory().irjuc(krrvc.cqqlq.class);
            qwsnv qwsnvVarIrjuc = cqqlqVar.irjuc("B2B_PG_UPI_APP_RETURNED_RESULT");
            for (Map.Entry entry : mapG.entrySet()) {
                qwsnvVarIrjuc.irjuc((String) entry.getKey(), entry.getValue());
            }
            cqqlqVar.cqqlq(qwsnvVarIrjuc);
        }
    }

    @Override // zihjx.chmha, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ViewModel viewModel = new ViewModelProvider(this).get((Class<ViewModel>) zihjx.irjuc.class);
        viewModel.getClass();
        zihjx.irjuc irjucVar = (zihjx.irjuc) viewModel;
        this.f25368npzhg = irjucVar;
        Parcelable parcelableExtra = getIntent().getParcelableExtra("data_factory");
        jmjou jmjouVar = parcelableExtra instanceof jmjou ? (jmjou) parcelableExtra : null;
        if (jmjouVar != null) {
            irjucVar.f91200irjuc = jmjouVar;
        }
        String stringExtra = getIntent().getStringExtra("B2B_PG_Response");
        zihjx.irjuc irjucVar2 = this.f25368npzhg;
        if (irjucVar2 == null) {
            Intrinsics.l("b2BPGViewModel");
            throw null;
        }
        Bundle extras = getIntent().getExtras();
        irjucVar2.f91202jmjou = extras == null ? null : extras.getString("openIntentWithApp");
        B2BPGRequest b2BPGRequest = extras == null ? null : (B2BPGRequest) extras.getParcelable("request");
        if (b2BPGRequest == null) {
            b2BPGRequest = null;
        }
        irjucVar2.f91207zihjx = b2BPGRequest;
        uauho uauhoVar = extras == null ? null : (uauho) extras.getParcelable("sdk_context");
        if (uauhoVar == null) {
            uauhoVar = null;
        }
        irjucVar2.f91198chmha = uauhoVar;
        if (stringExtra == null || StringsKt.T(stringExtra)) {
            rcibs.chmha("B2BPGActivity", "making b2b pg call");
            zihjx.irjuc irjucVar3 = this.f25368npzhg;
            if (irjucVar3 == null) {
                Intrinsics.l("b2BPGViewModel");
                throw null;
            }
            krrvc.rmqfk rmqfkVarIrjuc = irjucVar3.irjuc();
            String str = irjucVar3.f91202jmjou;
            rmqfkVarIrjuc.getClass();
            Map mapG = p0.g(new Pair("targetPackageName", str), new Pair(PaymentConstants.MERCHANT_ID_CAMEL, rmqfkVarIrjuc.f88751irjuc), new Pair("merchantTransactionId", rmqfkVarIrjuc.f88750cqqlq), new Pair("merchantUserId", rmqfkVarIrjuc.f88749chmha));
            krrvc.cqqlq cqqlqVar = (krrvc.cqqlq) PhonePe.getObjectFactory().irjuc(krrvc.cqqlq.class);
            qwsnv qwsnvVarIrjuc = cqqlqVar.irjuc("B2B_PG_API_CALL_STARTED");
            for (Map.Entry entry : mapG.entrySet()) {
                qwsnvVarIrjuc.irjuc((String) entry.getKey(), entry.getValue());
            }
            cqqlqVar.cqqlq(qwsnvVarIrjuc);
            qwsnv.irjuc irjucVar4 = (qwsnv.irjuc) irjucVar3.f91199cqqlq.getF87262a();
            if (irjucVar4 != null) {
                irjucVar4.irjuc(irjucVar3.f91207zihjx, irjucVar3.f91198chmha, irjucVar3);
            }
        } else {
            rcibs.chmha("B2BPGActivity", "PAY API response detected, not making API call");
            zihjx.irjuc irjucVar5 = this.f25368npzhg;
            if (irjucVar5 == null) {
                Intrinsics.l("b2BPGViewModel");
                throw null;
            }
            irjucVar5.f91203npzhg.setValue(new zihjx.cqqlq.irjuc(new jmbjl((rmqfk) rmqfk.irjuc.fromJsonString(stringExtra, irjucVar5.f91200irjuc, rmqfk.class), new wlgrx.qwsnv(irjucVar5.f91202jmjou), null, 4)));
        }
        zihjx.irjuc irjucVar6 = this.f25368npzhg;
        if (irjucVar6 == null) {
            Intrinsics.l("b2BPGViewModel");
            throw null;
        }
        irjucVar6.f91203npzhg.observe(this, new androidx.compose.runtime.livedata.a(this, 1));
    }

    @Override // chmha.irjuc
    public final void irjuc(qhvsh qhvshVar) {
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0050  */
    @Override // chmha.irjuc
    public final void irjuc(String str) {
        zihjx.cqqlq.C0149cqqlq c0149cqqlq;
        qdqbc qdqbcVarJmjou;
        zihjx.irjuc irjucVar = this.f25368npzhg;
        if (irjucVar != null) {
            qdqbc qdqbcVar = (qdqbc) rmqfk.irjuc.fromJsonString(str, irjucVar.f91200irjuc, qdqbc.class);
            MutableLiveData<zihjx.cqqlq> mutableLiveData = irjucVar.f91203npzhg;
            if ((qdqbcVar == null ? null : (String) qdqbcVar.get("statusCode")) != null) {
                Object obj = qdqbcVar.get("statusCode");
                obj.getClass();
                if (new Regex((String) obj).f("USER_CANCEL")) {
                    jmjou jmjouVar = irjucVar.f91200irjuc;
                    c0149cqqlq = new zihjx.cqqlq.C0149cqqlq((jmjouVar == null || (qdqbcVarJmjou = jmjouVar.jmjou("USER_CANCEL")) == null) ? null : qdqbcVarJmjou.toJsonString(), Boolean.TRUE, null);
                } else {
                    c0149cqqlq = new zihjx.cqqlq.C0149cqqlq(str, Boolean.FALSE, null);
                }
            } else {
                c0149cqqlq = new zihjx.cqqlq.C0149cqqlq(str, Boolean.FALSE, null);
            }
            mutableLiveData.postValue(c0149cqqlq);
            zihjx.irjuc irjucVar2 = this.f25368npzhg;
            if (irjucVar2 != null) {
                krrvc.rmqfk rmqfkVarIrjuc = irjucVar2.irjuc();
                rmqfkVarIrjuc.getClass();
                Map mapG = p0.g(new Pair("webviewResult", str), new Pair(PaymentConstants.MERCHANT_ID_CAMEL, rmqfkVarIrjuc.f88751irjuc), new Pair("merchantTransactionId", rmqfkVarIrjuc.f88750cqqlq), new Pair("merchantUserId", rmqfkVarIrjuc.f88749chmha));
                krrvc.cqqlq cqqlqVar = (krrvc.cqqlq) PhonePe.getObjectFactory().irjuc(krrvc.cqqlq.class);
                qwsnv qwsnvVarIrjuc = cqqlqVar.irjuc("B2B_PG_WEBVIEW_RESULT");
                for (Map.Entry entry : mapG.entrySet()) {
                    qwsnvVarIrjuc.irjuc((String) entry.getKey(), entry.getValue());
                }
                cqqlqVar.cqqlq(qwsnvVarIrjuc);
                return;
            }
            Intrinsics.l("b2BPGViewModel");
            throw null;
        }
        Intrinsics.l("b2BPGViewModel");
        throw null;
    }

    @Override // chmha.irjuc
    public final void irjuc(String str, String str2, String str3) {
    }
}
