package in.juspay.hypersmshandler;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.google.android.gms.common.api.Status;
import com.google.firebase.messaging.Constants;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONArrayInstrumentation;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lin/juspay/hypersmshandler/SmsRetrieverReceiver;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", "hyper-sms-handler_release"}, k = 1, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@Instrumented
public final class SmsRetrieverReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        Bundle extras;
        context.getClass();
        intent.getClass();
        if ("com.google.android.gms.auth.api.phone.SMS_RETRIEVED".equals(intent.getAction())) {
            SmsComponentsProvider.f27714a.getClass();
            SmsComponents smsComponents = SmsComponentsProvider.b;
            if (smsComponents == null || (extras = intent.getExtras()) == null) {
                return;
            }
            Object obj = extras.get("com.google.android.gms.auth.api.phone.EXTRA_STATUS");
            Status status = obj instanceof Status ? (Status) obj : null;
            String string = extras.getString("com.google.android.gms.auth.api.phone.EXTRA_SMS_ORIGINATING_ADDRESS");
            int i2 = status != null ? status.f20591a : 16;
            if (i2 != 0) {
                if (i2 != 15) {
                    return;
                }
                smsComponents.getSmsEventInterface().onSmsRetrieverEvent(SmsEventInterface.RetrieverEvents.ON_RECEIVE, "TIMEOUT");
                return;
            }
            Object obj2 = extras.get("com.google.android.gms.auth.api.phone.EXTRA_SMS_MESSAGE");
            String str = obj2 instanceof String ? (String) obj2 : null;
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put(Constants.MessagePayloadKeys.FROM, "UNKNOWN_BANK");
                jSONObject.put(com.newrelic.agent.android.util.Constants.SessionReplay.OFFLINE_KEY_BODY, str);
                jSONObject.put("time", String.valueOf(System.currentTimeMillis()));
                jSONObject.put("senderId", string);
            } catch (Exception unused) {
            }
            JSONArray jSONArray = new JSONArray();
            jSONArray.put(jSONObject);
            SmsEventInterface smsEventInterface = smsComponents.getSmsEventInterface();
            SmsEventInterface.RetrieverEvents retrieverEvents = SmsEventInterface.RetrieverEvents.ON_RECEIVE;
            String string2 = JSONArrayInstrumentation.toString(jSONArray);
            string2.getClass();
            smsEventInterface.onSmsRetrieverEvent(retrieverEvents, string2);
        }
    }
}
