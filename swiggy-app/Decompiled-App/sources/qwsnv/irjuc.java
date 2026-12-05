package qwsnv;

import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.camera.core.impl.i0;
import com.newrelic.agent.android.util.Constants;
import com.phonepe.intent.sdk.api.AvailabilityCheckRequest;
import com.phonepe.intent.sdk.api.B2BPGRequest;
import com.phonepe.intent.sdk.api.TransactionRequest;
import com.phonepe.intent.sdk.contracts.DeviceIdListener;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import krrvc.oohtx;
import krrvc.rcibs;
import rmqfk.uauho;

/* JADX INFO: loaded from: classes8.dex */
public final class irjuc implements jmjou.rmqfk {

    /* JADX INFO: renamed from: chmha, reason: collision with root package name */
    public krrvc.npzhg f90900chmha;

    /* JADX INFO: renamed from: cqqlq, reason: collision with root package name */
    public jmjou f90901cqqlq;

    /* JADX INFO: renamed from: irjuc, reason: collision with root package name */
    public jmjou.jmjou f90902irjuc;

    /* JADX INFO: renamed from: qwsnv.irjuc$irjuc, reason: collision with other inner class name */
    public interface InterfaceC0148irjuc {
        void irjuc(Map<String, String> map);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void chmha(String str, String str2, qwsnv qwsnvVar, Map map) {
        this.f90901cqqlq.irjuc(str, map, str2, qwsnvVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void cqqlq(String str, String str2, qwsnv qwsnvVar, Map map) {
        this.f90901cqqlq.irjuc(str, map, str2, qwsnvVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void jmjou(String str, String str2, qwsnv qwsnvVar, Map map) {
        this.f90901cqqlq.irjuc(str, map, str2, qwsnvVar);
    }

    @Override // jmjou.rmqfk
    public final void init(jmjou.jmjou jmjouVar, jmjou.jmjou.chmha chmhaVar) {
        this.f90901cqqlq = jmjouVar == null ? null : (chmha) jmjouVar.irjuc(chmha.class);
        this.f90900chmha = (krrvc.npzhg) jmjouVar.irjuc(krrvc.npzhg.class);
        this.f90902irjuc = jmjouVar;
    }

    public final void irjuc(Map<String, String> map, InterfaceC0148irjuc interfaceC0148irjuc) {
        String str;
        String str2;
        String string;
        Bundle bundle;
        Bundle bundle2;
        String string2 = "";
        map.put(Constants.Network.CONTENT_TYPE_HEADER, "application/json");
        map.put("X-CHANNEL-ID", "phonepe_android_sdk");
        map.put("X-SOURCE-VERSION", "1.8.0");
        krrvc.npzhg npzhgVar = this.f90900chmha;
        npzhgVar.getClass();
        try {
            str = npzhgVar.irjuc().getPackageManager().getPackageInfo(npzhgVar.irjuc().getPackageName(), 0).versionName;
        } catch (Exception unused) {
            str = "unknown";
        }
        map.put("X-APP-VERSION", str);
        this.f90900chmha.getClass();
        map.put("X-OS-VERSION", krrvc.npzhg.chmha());
        this.f90900chmha.getClass();
        map.put("X-DEVICE-MODEL", Build.MODEL);
        this.f90900chmha.getClass();
        map.put("X-DEVICE-MANUFACTURER", krrvc.npzhg.cqqlq());
        krrvc.npzhg npzhgVar2 = this.f90900chmha;
        npzhgVar2.getClass();
        try {
            str2 = npzhgVar2.irjuc().getPackageManager().getPackageInfo(npzhgVar2.irjuc().getPackageName(), 0).packageName;
        } catch (Exception unused2) {
            str2 = null;
        }
        map.put("X-MERCHANT-APP-ID", str2);
        map.put("X-SOURCE", "sdk");
        map.put("X-SOURCE-PLATFORM", "android");
        this.f90900chmha.getClass();
        map.put("X-SOURCE-PLATFORM-VERSION", krrvc.npzhg.chmha());
        krrvc.npzhg npzhgVar3 = this.f90900chmha;
        npzhgVar3.getClass();
        try {
            ApplicationInfo applicationInfo = npzhgVar3.irjuc().getPackageManager().getApplicationInfo(npzhgVar3.irjuc().getPackageName(), 128);
            string = (applicationInfo == null || (bundle2 = applicationInfo.metaData) == null) ? "" : bundle2.getString("com.phonepe.android.sdk.AppId");
        } catch (PackageManager.NameNotFoundException unused3) {
            rcibs.cqqlq("getAppId", "Failed to get appId");
        }
        if (!oohtx.chmha(string)) {
            krrvc.npzhg npzhgVar4 = this.f90900chmha;
            npzhgVar4.getClass();
            try {
                ApplicationInfo applicationInfo2 = npzhgVar4.irjuc().getPackageManager().getApplicationInfo(npzhgVar4.irjuc().getPackageName(), 128);
                if (applicationInfo2 != null && (bundle = applicationInfo2.metaData) != null) {
                    string2 = bundle.getString("com.phonepe.android.sdk.AppId");
                }
            } catch (PackageManager.NameNotFoundException unused4) {
                rcibs.cqqlq("getAppId", "Failed to get appId");
            }
            map.put("X-APP-ID", string2);
        }
        this.f90902irjuc.getClass();
        map.put("X-SDK-SESSION-ID", jmjou.jmjou.f87238cqqlq);
        this.f90900chmha.f88743cqqlq.irjuc(false, (DeviceIdListener) new i0(13, this, map, interfaceC0148irjuc));
    }

    @Override // jmjou.rmqfk
    public final boolean isCachingAllowed() {
        return true;
    }

    public final void irjuc(AvailabilityCheckRequest availabilityCheckRequest, uauho uauhoVar, wlgrx.zihjx zihjxVar, @NonNull zihjx zihjxVar2) {
        this.f90902irjuc.getClass();
        String str = wlgrx.irjuc(oohtx.irjuc((Boolean) jmjou.jmjou.irjuc("com.phonepe.android.sdk.isUAT"))) + "/v3/availabilitycheck";
        wlgrx.cqqlq cqqlqVar = (wlgrx.cqqlq) this.f90902irjuc.irjuc(wlgrx.cqqlq.class);
        String data = availabilityCheckRequest.getData();
        if (data == null) {
            cqqlqVar.getClass();
        } else {
            cqqlqVar.put("request", data);
        }
        if (uauhoVar != null) {
            cqqlqVar.put("sdkContext", uauhoVar.toJsonObject());
        }
        if (zihjxVar != null) {
            cqqlqVar.put("phonePeContext", zihjxVar.toJsonObject());
        }
        irjuc(availabilityCheckRequest.getHeaderMap(), new a(this, str, cqqlqVar.toJsonString(), zihjxVar2, 0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void irjuc(String str, String str2, qwsnv qwsnvVar, Map map) {
        this.f90901cqqlq.irjuc(str, map, str2, qwsnvVar);
    }

    public final void irjuc(TransactionRequest transactionRequest, uauho uauhoVar, @NonNull qwsnv qwsnvVar) {
        String aPIUrl = transactionRequest.getAPIUrl();
        this.f90902irjuc.getClass();
        boolean zIrjuc = oohtx.irjuc((Boolean) jmjou.jmjou.irjuc("com.phonepe.android.sdk.isUAT"));
        String str = wlgrx.cqqlq(zIrjuc) + "debit";
        if (aPIUrl != null) {
            str = wlgrx.irjuc(zIrjuc) + aPIUrl;
        }
        String str2 = str;
        wlgrx.wlgrx wlgrxVar = (wlgrx.wlgrx) this.f90902irjuc.irjuc(wlgrx.wlgrx.class);
        String data = transactionRequest.getData();
        if (data == null) {
            wlgrxVar.getClass();
        } else {
            wlgrxVar.put("request", data);
        }
        if (uauhoVar != null) {
            wlgrxVar.put("sdkContext", uauhoVar.toJsonObject());
        }
        irjuc(transactionRequest.getHeaderMap(), new a(this, str2, wlgrxVar.toJsonString(), qwsnvVar, 2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void irjuc(Map map, InterfaceC0148irjuc interfaceC0148irjuc, String str) {
        if (str != null && !str.isEmpty()) {
            map.put("X-DEVICE-ID", str);
            this.f90900chmha.getClass();
            if (str.length() > 35) {
                str = str.replace("-", "").toUpperCase();
            }
            map.put("X-DEVICE-UPI-ID", str.substring(0, Math.min(35, str.length())));
        }
        interfaceC0148irjuc.irjuc(map);
    }

    public final void irjuc(B2BPGRequest b2BPGRequest, uauho uauhoVar, zihjx.irjuc irjucVar) {
        String strI;
        String apiUrl = b2BPGRequest.getApiUrl();
        if (apiUrl == null) {
            apiUrl = "/pg/v1/pay";
        }
        this.f90902irjuc.getClass();
        boolean zIrjuc = oohtx.irjuc((Boolean) jmjou.jmjou.irjuc("com.phonepe.android.sdk.isSimulator"));
        this.f90902irjuc.getClass();
        boolean zIrjuc2 = oohtx.irjuc((Boolean) jmjou.jmjou.irjuc("com.phonepe.android.sdk.isSimulatorStage"));
        this.f90902irjuc.getClass();
        boolean zIrjuc3 = oohtx.irjuc((Boolean) jmjou.jmjou.irjuc("com.phonepe.android.sdk.isUAT"));
        if (zIrjuc) {
            HashSet hashSet = wlgrx.f90911irjuc;
            strI = Intrinsics.i("/apis/merchant-simulator", (zIrjuc2 ? wlgrx.irjuc.SIMULATOR_STAGE : wlgrx.irjuc.SIMULATOR_UAT).f90922irjuc);
        } else {
            HashSet hashSet2 = wlgrx.f90911irjuc;
            strI = Intrinsics.i("/apis/hermes", (zIrjuc3 ? wlgrx.irjuc.API_UAT : wlgrx.irjuc.API_PRODUCTION).f90922irjuc);
        }
        String strI2 = Intrinsics.i(apiUrl, strI);
        wlgrx.chmha chmhaVar = (wlgrx.chmha) this.f90902irjuc.irjuc(wlgrx.chmha.class);
        String data = b2BPGRequest.getData();
        if (data == null) {
            chmhaVar.getClass();
        } else {
            chmhaVar.put("request", data);
        }
        if (uauhoVar != null) {
            chmhaVar.put("sdkContext", uauhoVar.toJsonObject());
        }
        irjuc(b2BPGRequest.getHeaderMaps(), new a(this, strI2, chmhaVar.toJsonString(), irjucVar, 3));
    }

    public final void irjuc(uauho uauhoVar, wlgrx.zihjx zihjxVar, @NonNull npzhg npzhgVar) {
        this.f90902irjuc.getClass();
        String str = wlgrx.irjuc(oohtx.irjuc((Boolean) jmjou.jmjou.irjuc("com.phonepe.android.sdk.isUAT"))) + "/apis/v2/sdk/config";
        this.f90902irjuc.getClass();
        HashMap map = new HashMap();
        map.put("X-SDK-CHECKSUM", oohtx.irjuc(this.f90902irjuc, "/apis/v2/sdk/config", (String) null));
        wlgrx.irjuc irjucVar = (wlgrx.irjuc) this.f90902irjuc.irjuc(wlgrx.irjuc.class);
        irjucVar.getClass();
        if (uauhoVar != null) {
            irjucVar.put("sdkContext", uauhoVar.toJsonObject());
        }
        if (zihjxVar != null) {
            irjucVar.put("phonePeContext", zihjxVar.toJsonObject());
        }
        irjuc(map, new a(this, str, irjucVar.toJsonString(), npzhgVar, 1));
    }
}
