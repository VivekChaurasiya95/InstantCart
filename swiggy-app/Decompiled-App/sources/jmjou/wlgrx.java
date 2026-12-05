package jmjou;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.telephony.SmsMessage;
import androidx.camera.camera2.internal.l;
import defpackage.w;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import krrvc.oohtx;
import krrvc.rcibs;
import rmqfk.auttf;
import rmqfk.dphej;

/* JADX INFO: loaded from: classes8.dex */
public final class wlgrx extends BroadcastReceiver implements rmqfk {

    /* JADX INFO: renamed from: irjuc, reason: collision with root package name */
    public chmha.cqqlq f87248irjuc;

    @Override // jmjou.rmqfk
    public final void init(jmjou jmjouVar, jmjou.chmha chmhaVar) {
    }

    public final void irjuc(Intent intent) {
        Bundle extras = intent.getExtras();
        if (oohtx.irjuc(extras, "SmsReceiver", "bundle")) {
            return;
        }
        Object[] objArr = (Object[]) extras.get("pdus");
        if (oohtx.irjuc(objArr, "SmsReceiver", "pdus")) {
            return;
        }
        for (Object obj : objArr) {
            SmsMessage smsMessageCreateFromPdu = SmsMessage.createFromPdu((byte[]) obj, "3gpp");
            smsMessageCreateFromPdu.getDisplayOriginatingAddress();
            String displayMessageBody = smsMessageCreateFromPdu.getDisplayMessageBody();
            if (this.f87248irjuc != null) {
                rcibs.irjuc("SmsReceiver", "calling sms listener ...");
                qwsnv qwsnvVar = (qwsnv) this.f87248irjuc;
                Matcher matcher = Pattern.compile((String) ((auttf) rmqfk.irjuc.fromJsonString(qwsnvVar.f87247rmqfk, qwsnvVar.f87246qwsnv, auttf.class)).get("regex")).matcher(displayMessageBody);
                if (!matcher.find() || matcher.groupCount() <= 0) {
                    rcibs.irjuc("SMSManager", "message not matched");
                } else {
                    String strGroup = matcher.group(1);
                    dphej dphejVar = (dphej) qwsnvVar.f87246qwsnv.irjuc(dphej.class);
                    dphejVar.put("otp", strGroup);
                    rmqfk.jmjou jmjouVar = (rmqfk.jmjou) qwsnvVar.f87246qwsnv.irjuc(rmqfk.jmjou.class);
                    String jsonString = qwsnvVar.f87246qwsnv.jmjou("SUCCESS").toJsonString();
                    jmjouVar.getClass();
                    jmjouVar.put("data", dphejVar.toJsonObject());
                    String jsonString2 = jmjouVar.toJsonString();
                    rcibs.irjuc("SMSManager", l.w(w.w("calling onBridgeCallBack  callback = {", qwsnvVar.f87241chmha, "}, error = {null}, response={", jsonString, "}, context={"), qwsnvVar.f87245jmjou, "}, body={", jsonString2, "}."));
                    qwsnvVar.f87244jmbjl.irjuc(qwsnvVar.f87241chmha, null, jsonString, qwsnvVar.f87245jmjou, jsonString2);
                }
            }
        }
    }

    @Override // jmjou.rmqfk
    public final boolean isCachingAllowed() {
        return true;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        rcibs.jmjou("SmsReceiver", "Received triggered in SmsReceiver");
        try {
            irjuc(intent);
        } catch (Exception e2) {
            rcibs.irjuc("SmsReceiver", l.q("sms parsing failed with exception = {", e2.getMessage(), "}, intent = {", intent.toString(), "}."), e2);
        }
    }
}
