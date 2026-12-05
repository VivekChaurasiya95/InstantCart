package jmjou;

import android.app.Activity;
import android.content.IntentFilter;
import android.webkit.JavascriptInterface;
import androidx.camera.camera2.internal.l;
import com.phonepe.intent.sdk.bridges.PermissionsHandler;
import defpackage.w;
import in.juspay.hyper.constants.Labels;
import krrvc.rcibs;
import org.json.JSONArray;
import rmqfk.adjic;
import rmqfk.oohtx;

/* JADX INFO: loaded from: classes8.dex */
public final class qwsnv implements chmha.cqqlq, rmqfk {

    /* JADX INFO: renamed from: chmha, reason: collision with root package name */
    public String f87241chmha;

    /* JADX INFO: renamed from: cqqlq, reason: collision with root package name */
    public wlgrx f87242cqqlq;

    /* JADX INFO: renamed from: irjuc, reason: collision with root package name */
    public Activity f87243irjuc;

    /* JADX INFO: renamed from: jmbjl, reason: collision with root package name */
    public chmha.irjuc f87244jmbjl;

    /* JADX INFO: renamed from: jmjou, reason: collision with root package name */
    public String f87245jmjou;

    /* JADX INFO: renamed from: qwsnv, reason: collision with root package name */
    public jmjou f87246qwsnv;

    /* JADX INFO: renamed from: rmqfk, reason: collision with root package name */
    public String f87247rmqfk;

    @Override // jmjou.rmqfk
    public final void init(jmjou jmjouVar, jmjou.chmha chmhaVar) {
        this.f87243irjuc = (Activity) chmhaVar.irjuc("activity", null);
        this.f87242cqqlq = (wlgrx) jmjouVar.irjuc(wlgrx.class);
        this.f87244jmbjl = (chmha.irjuc) chmhaVar.get("bridgeCallback");
        this.f87246qwsnv = jmjouVar;
    }

    @Override // jmjou.rmqfk
    public final boolean isCachingAllowed() {
        return false;
    }

    @JavascriptInterface
    public void startListeningToOTP(String str, String str2, String str3) {
        this.f87241chmha = str3;
        this.f87245jmjou = str;
        this.f87247rmqfk = str2;
        StringBuilder sbW = w.w("listening to otp : jsCallback = {", str3, "}, context = {", str, "}, jsData = {");
        sbW.append(str2);
        sbW.append("}");
        rcibs.irjuc("SMSManager", sbW.toString());
        if (jmbjl.irjuc(this.f87243irjuc, "android.permission.SEND_SMS") && jmbjl.irjuc(this.f87243irjuc, "android.permission.RECEIVE_SMS") && jmbjl.irjuc(this.f87243irjuc, "android.permission.READ_SMS")) {
            this.f87242cqqlq.f87248irjuc = this;
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.provider.Telephony.SMS_RECEIVED");
            intentFilter.setPriority(999);
            intentFilter.addCategory("android.intent.category.DEFAULT");
            this.f87243irjuc.registerReceiver(this.f87242cqqlq, intentFilter);
            return;
        }
        rcibs.cqqlq("SMSManager", "calling permission error call back for SEND_SMS...");
        rmqfk.jmbjl jmbjlVar = (rmqfk.jmbjl) this.f87246qwsnv.irjuc(rmqfk.jmbjl.class);
        jmbjlVar.put("code", PermissionsHandler.PERMISSION_NOT_GRANTED);
        String jsonString = jmbjlVar.toJsonString();
        adjic adjicVar = (adjic) this.f87246qwsnv.irjuc(adjic.class);
        adjicVar.put("permissionType", "android.permission.SEND_SMS");
        oohtx oohtxVar = (oohtx) this.f87246qwsnv.irjuc(oohtx.class);
        JSONArray jSONArray = (JSONArray) oohtxVar.get(Labels.System.PERMISSION);
        if (jSONArray == null) {
            jSONArray = new JSONArray();
        }
        jSONArray.put(adjicVar.getJsonObject());
        oohtxVar.put(Labels.System.PERMISSION, jSONArray);
        rmqfk.jmjou jmjouVar = (rmqfk.jmjou) this.f87246qwsnv.irjuc(rmqfk.jmjou.class);
        jmjouVar.getClass();
        jmjouVar.put("data", oohtxVar.toJsonObject());
        String jsonString2 = jmjouVar.toJsonString();
        String str4 = this.f87241chmha;
        rcibs.irjuc("SMSManager", l.w(w.w("calling onBridgeCallBack  callback = {", str4, "}, error = {", jsonString, "}, response={null}, context={"), this.f87245jmjou, "}, body={", jsonString2, "}."));
        this.f87244jmbjl.irjuc(this.f87241chmha, jsonString, null, this.f87245jmjou, jsonString2);
    }

    @JavascriptInterface
    public void stopListeningToOTP() {
        try {
            rcibs.irjuc("SMSManager", "trying to unregister sms receiver...");
            this.f87243irjuc.unregisterReceiver(this.f87242cqqlq);
            rcibs.irjuc("SMSManager", "sms receiver unregistered successfully");
        } catch (IllegalArgumentException e2) {
            rcibs.cqqlq("SMSManager", "sms receiver un-registration failed with message {" + e2.getMessage() + "} . ignore if sms receiver was not registered in first place");
        }
    }
}
