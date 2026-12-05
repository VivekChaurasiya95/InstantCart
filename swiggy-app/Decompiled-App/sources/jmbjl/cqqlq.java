package jmbjl;

import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.net.http.HttpResponseCache;
import android.os.Bundle;
import android.os.Handler;
import androidx.camera.camera2.internal.l;
import com.payu.threeDS2.constants.PayU3DS2Constants;
import com.payu.threedsbase.constants.APIConstants;
import com.payu.threedsui.constants.UIConstant;
import com.phonepe.intent.sdk.api.TransactionRequest;
import in.swiggy.android.widget.multisizemxn.item.e;
import java.util.ArrayList;
import jmjou.jmjou;
import jmjou.rmqfk;
import krrvc.gvumm;
import krrvc.jmbjl;
import krrvc.oohtx;
import krrvc.rcibs;
import org.json.JSONObject;
import qwsnv.qwsnv;
import qwsnv.wlgrx;
import rmqfk.fffzd;
import rmqfk.hnxwl;
import rmqfk.icjrs;
import rmqfk.krrvc;
import rmqfk.qdqbc;
import rmqfk.qhvsh;
import rmqfk.uauho;
import rmqfk.zihjx;
import wlgrx.npzhg;

/* JADX INFO: loaded from: classes8.dex */
public final class cqqlq implements irjuc, rmqfk, qwsnv {

    /* JADX INFO: renamed from: cqqlq, reason: collision with root package name */
    public chmha f87223cqqlq;

    /* JADX INFO: renamed from: dphej, reason: collision with root package name */
    public krrvc.cqqlq f87224dphej;

    /* JADX INFO: renamed from: irjuc, reason: collision with root package name */
    public int f87225irjuc;

    /* JADX INFO: renamed from: jmbjl, reason: collision with root package name */
    public TransactionRequest f87226jmbjl;

    /* JADX INFO: renamed from: jmjou, reason: collision with root package name */
    public String f87227jmjou;

    /* JADX INFO: renamed from: krrvc, reason: collision with root package name */
    public jmjou f87228krrvc;

    /* JADX INFO: renamed from: npzhg, reason: collision with root package name */
    public int f87229npzhg;

    /* JADX INFO: renamed from: qwsnv, reason: collision with root package name */
    public uauho f87230qwsnv;

    /* JADX INFO: renamed from: rmqfk, reason: collision with root package name */
    public npzhg f87231rmqfk;

    /* JADX INFO: renamed from: wlgrx, reason: collision with root package name */
    public qwsnv.irjuc f87232wlgrx;

    /* JADX INFO: renamed from: zihjx, reason: collision with root package name */
    public jmjou.chmha f87233zihjx;

    /* JADX INFO: renamed from: chmha, reason: collision with root package name */
    public boolean f87222chmha = false;
    public boolean auttf = false;

    @Override // jmbjl.irjuc
    public final void chmha(String str) {
        if (str.toLowerCase().startsWith("https://") && str.toLowerCase().contains(".phonepe.com") && !str.toLowerCase().contains(UIConstant.JAVASCRIPT)) {
            this.f87227jmjou = str;
        }
        if (this.f87223cqqlq == null || !str.equals(null)) {
            return;
        }
        jmbjl("SDK_PAGE_LOAD_COMPLETE");
    }

    @Override // qwsnv.qwsnv
    public final void cqqlq(String str) {
        rcibs.irjuc("V3/DEBIT", "Got v3/debit response");
        if (oohtx.irjuc(this.f87223cqqlq, "TransactionPresenter", "transactionView")) {
            return;
        }
        try {
            hnxwl hnxwlVar = (hnxwl) this.f87228krrvc.irjuc(hnxwl.class);
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.has("data")) {
                hnxwlVar.irjuc(jSONObject.getJSONObject("data"));
            }
            if (hnxwlVar.f90951cqqlq.irjuc().getBoolean("isCacheReportingEnabled", false)) {
                rmqfk.qwsnv qwsnvVarIrjuc = this.f87224dphej.irjuc("SDK_PRE_CACHE_METRICS");
                this.f87228krrvc.getClass();
                if (oohtx.irjuc((Boolean) jmjou.irjuc("com.phonepe.android.sdk.PreCacheEnabled"))) {
                    HttpResponseCache installed = HttpResponseCache.getInstalled();
                    qwsnvVarIrjuc.irjuc("requestCount", Integer.valueOf(installed.getRequestCount())).irjuc("hitCount", Integer.valueOf(installed.getHitCount())).irjuc("networkCount", Integer.valueOf(installed.getNetworkCount())).irjuc("size", Long.valueOf(installed.size())).irjuc("maxSize", Long.valueOf(installed.maxSize())).irjuc("preCacheEnabled", Boolean.TRUE);
                } else {
                    qwsnvVarIrjuc.irjuc("preCacheEnabled", Boolean.FALSE);
                }
                this.f87224dphej.cqqlq(qwsnvVarIrjuc);
            }
        } catch (Exception e2) {
            rcibs.irjuc("TransactionPresenter", e2.getMessage(), e2);
        }
        npzhg npzhgVar = oohtx.irjuc(str, "TransactionPresenter", "res") ? null : (npzhg) rmqfk.irjuc.fromJsonString(str, this.f87228krrvc, npzhg.class);
        this.f87231rmqfk = npzhgVar;
        if (npzhgVar != null) {
            irjuc(npzhgVar);
            return;
        }
        if (this.f87229npzhg >= this.f87225irjuc) {
            rmqfk("Transaction could not be initiated.");
        } else {
            chmha chmhaVar = this.f87223cqqlq;
            if (chmhaVar != null) {
                chmhaVar.irjuc("Transaction could not be initiated.", true);
            }
        }
        this.f87223cqqlq.irjuc(false);
    }

    @Override // jmjou.rmqfk
    public final void init(jmjou jmjouVar, jmjou.chmha chmhaVar) {
        this.f87232wlgrx = (qwsnv.irjuc) jmjouVar.irjuc(qwsnv.irjuc.class);
        this.f87223cqqlq = (chmha) chmhaVar.irjuc("trxView", null);
        this.f87233zihjx = (jmjou.chmha) jmjouVar.irjuc(jmjou.chmha.class, chmhaVar);
        ((jmbjl) jmjouVar.irjuc(jmbjl.class)).getClass();
        this.f87225irjuc = 1;
        this.f87228krrvc = jmjouVar;
        this.f87224dphej = (krrvc.cqqlq) jmjouVar.irjuc(krrvc.cqqlq.class);
    }

    @Override // jmbjl.irjuc
    public final void irjuc(Intent intent, Bundle bundle) {
        Object parcelableExtra = null;
        Object parcelableExtra2 = (bundle == null || !bundle.containsKey("request")) ? null : bundle.get("request");
        if (parcelableExtra2 == null) {
            parcelableExtra2 = (intent == null || intent.getExtras() == null) ? null : intent.getParcelableExtra("request");
        }
        this.f87226jmbjl = (TransactionRequest) parcelableExtra2;
        Object parcelableExtra3 = (bundle == null || !bundle.containsKey("key_debit_response")) ? null : bundle.get("key_debit_response");
        if (parcelableExtra3 == null) {
            parcelableExtra3 = (intent == null || intent.getExtras() == null) ? null : intent.getParcelableExtra("key_debit_response");
        }
        this.f87231rmqfk = (npzhg) parcelableExtra3;
        this.f87227jmjou = (String) ((bundle == null || !bundle.containsKey("key_last_url")) ? null : bundle.get("key_last_url"));
        Object parcelableExtra4 = (bundle == null || !bundle.containsKey("sdk_context")) ? null : bundle.get("sdk_context");
        if (parcelableExtra4 == null) {
            parcelableExtra4 = (intent == null || intent.getExtras() == null) ? null : intent.getParcelableExtra("sdk_context");
        }
        this.f87230qwsnv = (uauho) parcelableExtra4;
        Object obj = (bundle == null || !bundle.containsKey("deeplink_launched")) ? null : bundle.get("deeplink_launched");
        if (obj != null) {
            parcelableExtra = obj;
        } else if (intent != null && intent.getExtras() != null) {
            parcelableExtra = intent.getParcelableExtra("deeplink_launched");
        }
        Boolean bool = (Boolean) parcelableExtra;
        if (bool != null) {
            this.auttf = bool.booleanValue();
        }
        this.f87223cqqlq.irjuc(true);
        if (this.auttf) {
            return;
        }
        String str = this.f87227jmjou;
        if (str != null && !str.isEmpty()) {
            this.f87223cqqlq.jmjou(this.f87227jmjou);
            return;
        }
        npzhg npzhgVar = this.f87231rmqfk;
        if (npzhgVar != null) {
            irjuc(npzhgVar);
            return;
        }
        TransactionRequest transactionRequest = this.f87226jmbjl;
        if (transactionRequest == null) {
            chmha chmhaVar = this.f87223cqqlq;
            if (chmhaVar != null) {
                chmhaVar.irjuc("Invalid data.", true);
                return;
            }
            return;
        }
        if (transactionRequest.getRedirectUrl() != null) {
            this.f87223cqqlq.jmjou(transactionRequest.getRedirectUrl());
            return;
        }
        rcibs.irjuc("V3/DEBIT", "Starting v3/debit call");
        this.f87230qwsnv.irjuc();
        this.f87232wlgrx.irjuc(transactionRequest, this.f87230qwsnv, this);
    }

    @Override // jmjou.rmqfk
    public final boolean isCachingAllowed() {
        return false;
    }

    public final void jmbjl(String str) {
        ((krrvc.cqqlq) this.f87228krrvc.irjuc(krrvc.cqqlq.class)).cqqlq(this.f87224dphej.irjuc(str));
    }

    @Override // jmbjl.irjuc
    public final void jmjou(String str) {
        if (this.f87223cqqlq == null || !str.equals(null)) {
            return;
        }
        krrvc.cqqlq cqqlqVar = this.f87224dphej;
        cqqlqVar.cqqlq(cqqlqVar.irjuc("SDK_RENDER_START"));
    }

    @Override // jmbjl.irjuc
    public final void rmqfk() {
        if (oohtx.irjuc(this.f87223cqqlq, "TransactionPresenter", "transactionView")) {
            return;
        }
        this.f87223cqqlq.irjuc(true);
        this.f87229npzhg++;
        TransactionRequest transactionRequest = this.f87226jmbjl;
        rcibs.irjuc("V3/DEBIT", "Starting v3/debit call");
        this.f87230qwsnv.irjuc();
        this.f87232wlgrx.irjuc(transactionRequest, this.f87230qwsnv, this);
    }

    @Override // jmbjl.irjuc
    public final void chmha() {
        if (this.f87223cqqlq != null) {
            jmbjl("SDK_BACK_CONFIRMED");
            this.f87223cqqlq.chmha(this.f87228krrvc.jmjou("USER_CANCEL").toJsonString());
            ((krrvc.cqqlq) this.f87228krrvc.irjuc(krrvc.cqqlq.class)).cqqlq(this.f87224dphej.irjuc("SDK_MERCHANT_CALLBACK_SENT").irjuc("sdkTransactionStatus", "USER_CANCEL"));
        }
    }

    @Override // jmbjl.irjuc
    public final void jmjou() {
        this.f87223cqqlq = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void jmbjl() {
        irjuc("FAILED");
    }

    public final void rmqfk(String str) {
        this.f87223cqqlq.irjuc(str, false);
        this.f87228krrvc.getClass();
        new Handler().postDelayed(new e(this, 26), 1500L);
    }

    @Override // jmbjl.irjuc
    public final void cqqlq(String str, String str2, String str3) {
        boolean zBooleanValue = ((Boolean) ((icjrs) rmqfk.irjuc.fromJsonString(str2, this.f87228krrvc, icjrs.class)).get("showLoader")).booleanValue();
        chmha chmhaVar = this.f87223cqqlq;
        if (chmhaVar != null) {
            chmhaVar.irjuc(zBooleanValue);
            this.f87223cqqlq.irjuc(str3, null, this.f87228krrvc.jmjou("SUCCESS").toJsonString(), str, ((rmqfk.jmjou) this.f87228krrvc.irjuc(rmqfk.jmjou.class)).toJsonString());
        }
    }

    @Override // jmbjl.irjuc
    public final void cqqlq() {
        if (this.f87223cqqlq == null) {
            rcibs.cqqlq cqqlqVar = rcibs.f88747irjuc;
            if (cqqlqVar != null) {
                cqqlqVar.rmqfk("TransactionPresenter", "{transactionView} is null, returning from the function {onBackPressed}");
                return;
            }
            return;
        }
        jmbjl("SDK_BACK_BUTTON_CLICKED");
        if (this.f87222chmha) {
            rmqfk.qwsnv qwsnvVarIrjuc = ((krrvc.cqqlq) this.f87228krrvc.irjuc(krrvc.cqqlq.class)).irjuc("BACK_PRESSED");
            qwsnvVarIrjuc.irjuc("action", "back press");
            jmjou.chmha chmhaVar = this.f87233zihjx;
            String jsonString = qwsnvVarIrjuc.toJsonString();
            chmhaVar.f87235irjuc.irjuc("eventBridge", null, chmhaVar.f87234cqqlq.jmjou("SUCCESS").toJsonString(), null, jsonString);
            return;
        }
        this.f87223cqqlq.irjuc();
    }

    @Override // jmbjl.irjuc
    public final void irjuc(Bundle bundle) {
        if (oohtx.irjuc(bundle, "TransactionPresenter", "bundle")) {
            return;
        }
        bundle.putParcelable("request", this.f87226jmbjl);
        bundle.putParcelable("key_debit_response", this.f87231rmqfk);
        bundle.putString("key_last_url", this.f87227jmjou);
        bundle.putParcelable("sdk_context", this.f87230qwsnv);
        bundle.putBoolean("deeplink_launched", this.auttf);
    }

    @Override // jmbjl.irjuc
    public final void irjuc(String str) {
        if (oohtx.irjuc(this.f87223cqqlq, "TransactionPresenter", "transactionView")) {
            return;
        }
        jmbjl("SDK_MERCHANT_CALLBACK_SENT");
        qdqbc qdqbcVar = (qdqbc) rmqfk.irjuc.fromJsonString(str, this.f87228krrvc, qdqbc.class);
        if (qdqbcVar == null || qdqbcVar.get("statusCode") == null || !"USER_CANCEL".matches((String) qdqbcVar.get("statusCode"))) {
            this.f87223cqqlq.cqqlq(str);
        } else {
            this.f87223cqqlq.chmha(this.f87228krrvc.jmjou("USER_CANCEL").toJsonString());
        }
    }

    public final void irjuc(npzhg npzhgVar) {
        String str;
        if (((String) npzhgVar.get("code")) != null && (((String) npzhgVar.get("code")).matches("SUCCESS") || ((String) npzhgVar.get("code")).matches("PAYMENT_INITIATED"))) {
            jmbjl("SDK_TRANSACTION_TOKEN_RECEIVED");
            int iOrdinal = gvumm.valueOf((String) rmqfk.irjuc.get((JSONObject) npzhgVar.get("data"), "redirectType")).ordinal();
            if (iOrdinal == 0) {
                this.f87223cqqlq.jmjou((String) rmqfk.irjuc.get((JSONObject) npzhgVar.get("data"), "redirectURL"));
                return;
            }
            if (iOrdinal != 1) {
                return;
            }
            String str2 = (String) rmqfk.irjuc.get((JSONObject) npzhgVar.get("data"), "redirectURL");
            if (this.auttf) {
                return;
            }
            rcibs.jmjou("TransactionPresenter", "Opening PP App with Url: " + str2);
            ((krrvc.cqqlq) this.f87228krrvc.irjuc(krrvc.cqqlq.class)).cqqlq(this.f87224dphej.irjuc("PHONEPE_APP_OPENED_FOR_RESULT").irjuc("intentUrl", str2));
            if (Uri.parse(str2) != null) {
                this.auttf = true;
                this.f87223cqqlq.irjuc(Uri.parse(str2));
                return;
            } else {
                chmha chmhaVar = this.f87223cqqlq;
                if (chmhaVar != null) {
                    chmhaVar.irjuc("Invalid redirection information.", true);
                }
                this.f87223cqqlq.irjuc(false);
                return;
            }
        }
        try {
            str = (String) npzhgVar.get("message");
        } catch (Exception unused) {
            str = "Something went wrong";
        }
        rmqfk(str);
    }

    @Override // jmbjl.irjuc
    public final void irjuc(qhvsh qhvshVar) {
        String string;
        String string2;
        if (qhvshVar == null || this.f87223cqqlq == null) {
            return;
        }
        this.f87228krrvc.getClass();
        String strIrjuc = wlgrx.irjuc(oohtx.irjuc((Boolean) jmjou.irjuc("com.phonepe.android.sdk.isUAT")));
        if (qhvshVar.f90954cqqlq != null) {
            StringBuilder sbY = l.y(strIrjuc);
            sbY.append(qhvshVar.f90954cqqlq);
            ArrayList arrayList = qhvshVar.f90955irjuc;
            if (arrayList == null || arrayList.isEmpty()) {
                string2 = "";
            } else {
                StringBuilder sb = new StringBuilder("?");
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    sb.append(((String) ((fffzd) arrayList.get(i2)).get(PayU3DS2Constants.KEY)) + "=" + ((String) ((fffzd) arrayList.get(i2)).get("value")) + "&");
                }
                sb.setLength(sb.length() - 1);
                string2 = sb.toString();
            }
            sbY.append(string2);
            string = sbY.toString();
        } else {
            string = null;
        }
        this.f87227jmjou = string;
    }

    @Override // jmbjl.irjuc
    public final void irjuc(boolean z, zihjx zihjxVar) {
        rmqfk.qwsnv qwsnvVarIrjuc = this.f87224dphej.irjuc("PHONEPE_APP_RETURNED_RESULT").irjuc("wasCanceled", String.valueOf(z));
        if (zihjxVar != null) {
            qwsnvVarIrjuc.irjuc(APIConstants.PAYMENT_API_RESULT, zihjxVar.toString());
        }
        ((krrvc.cqqlq) this.f87228krrvc.irjuc(krrvc.cqqlq.class)).cqqlq(qwsnvVarIrjuc);
    }

    @Override // qwsnv.qwsnv
    public final void irjuc(String str, int i2) {
        if (oohtx.irjuc(this.f87223cqqlq, "TransactionPresenter", "transactionView")) {
            return;
        }
        this.f87232wlgrx.f90902irjuc.getClass();
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) jmjou.f87239irjuc.getSystemService("connectivity")).getActiveNetworkInfo();
        String str2 = (activeNetworkInfo == null || !activeNetworkInfo.isConnectedOrConnecting()) ? "Network unavailable." : "Transaction could not be initiated.";
        if (this.f87229npzhg >= this.f87225irjuc) {
            rmqfk("Transaction could not be initiated.");
            return;
        }
        chmha chmhaVar = this.f87223cqqlq;
        if (chmhaVar != null) {
            chmhaVar.irjuc(str2, true);
        }
    }

    @Override // jmbjl.irjuc
    public final void irjuc(String str, String str2, String str3) {
        this.f87222chmha = ((Boolean) ((krrvc) rmqfk.irjuc.fromJsonString(str2, this.f87228krrvc, krrvc.class)).get("isJSLoaded")).booleanValue();
        if (this.f87223cqqlq != null) {
            this.f87223cqqlq.irjuc(str3, null, this.f87228krrvc.jmjou("SUCCESS").toJsonString(), str, ((rmqfk.jmjou) this.f87228krrvc.irjuc(rmqfk.jmjou.class)).toJsonString());
        }
    }

    @Override // jmbjl.irjuc
    public final void irjuc() {
        if (this.f87223cqqlq != null) {
            jmbjl("SDK_BACK_CANCELLED");
        }
    }
}
