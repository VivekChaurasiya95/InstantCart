package in.juspay.hypersmshandler;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Bundle;
import android.telephony.SmsMessage;
import com.google.firebase.messaging.Constants;
import com.moengage.campaigns.core.internal.ulink.d;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONArrayInstrumentation;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.payu.threedsbase.constants.APIConstants;
import com.swiggy.assure.v1.x0;
import in.juspay.hyper.constants.Labels;
import in.juspay.hyper.constants.LogCategory;
import in.juspay.hyper.constants.LogSubCategory;
import java.util.Locale;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0001\u0004¨\u0006\u0005"}, d2 = {"Lin/juspay/hypersmshandler/SmsReceiver;", "Landroid/content/BroadcastReceiver;", "Lin/juspay/hypersmshandler/JuspayDuiHook;", "Lin/juspay/hypersmshandler/OnResultHook;", "Companion", "hyper-sms-handler_release"}, k = 1, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@Instrumented
public final class SmsReceiver extends BroadcastReceiver implements JuspayDuiHook, OnResultHook {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String f27720d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SmsServices f27721a;
    public IntentFilter b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Tracker f27722c;

    static {
        new Companion(0);
        f27720d = "SmsReceiver";
    }

    public SmsReceiver(SmsServices smsServices) {
        smsServices.getClass();
        this.f27721a = smsServices;
        this.f27722c = smsServices.f27730a.getTracker();
    }

    public final void a(Intent intent) throws JSONException {
        String strK;
        Bundle extras = intent.getExtras();
        if (extras != null) {
            Object obj = extras.get("pdus");
            Object[] objArr = obj instanceof Object[] ? (Object[]) obj : null;
            if (objArr == null) {
                objArr = new byte[0][];
            }
            int length = objArr.length;
            SmsMessage[] smsMessageArr = new SmsMessage[length];
            JSONArray jSONArray = new JSONArray();
            for (int i2 = 0; i2 < length; i2++) {
                Object obj2 = objArr[i2];
                obj2.getClass();
                SmsMessage smsMessageCreateFromPdu = SmsMessage.createFromPdu((byte[]) obj2);
                String originatingAddress = smsMessageCreateFromPdu.getOriginatingAddress();
                if (originatingAddress == null || (strK = x0.k(originatingAddress)) == null) {
                    strK = "";
                }
                String messageBody = smsMessageCreateFromPdu.getMessageBody();
                messageBody.getClass();
                Locale locale = Locale.getDefault();
                locale.getClass();
                String upperCase = messageBody.toUpperCase(locale);
                upperCase.getClass();
                String strValueOf = String.valueOf(smsMessageCreateFromPdu.getTimestampMillis());
                smsMessageArr[i2] = smsMessageCreateFromPdu;
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(Constants.MessagePayloadKeys.FROM, strK);
                jSONObject.put(com.newrelic.agent.android.util.Constants.SessionReplay.OFFLINE_KEY_BODY, upperCase);
                jSONObject.put("time", strValueOf);
                jSONArray.put(jSONObject);
            }
            if (jSONArray.length() > 0) {
                SmsEventInterface smsEventInterface = this.f27721a.f27730a.getSmsEventInterface();
                String string = JSONArrayInstrumentation.toString(jSONArray);
                string.getClass();
                smsEventInterface.onSmsReceiverEvent(string);
            }
        }
    }

    @Override // in.juspay.hypersmshandler.JuspayDuiHook
    public final void attach(Activity activity) {
        activity.getClass();
        IntentFilter intentFilter = this.b;
        SmsServices smsServices = this.f27721a;
        if (intentFilter != null) {
            if (Build.VERSION.SDK_INT >= 33) {
                smsServices.f27730a.getContext().registerReceiver(this, this.b, 2);
                return;
            } else {
                smsServices.f27730a.getContext().registerReceiver(this, this.b);
                return;
            }
        }
        SmsConsentHandler smsConsentHandler = smsServices.b;
        if (smsConsentHandler == null) {
            this.f27722c.trackAction("system", "error", "sms_receiver", "missing", "SmsConsentHandler");
            return;
        }
        Intent intent = smsConsentHandler.b;
        if (intent != null) {
            smsServices.f27730a.getSmsEventInterface().onSmsConsentEvent(intent, 11, null);
        }
        smsConsentHandler.f27718d = new d(20, this, smsConsentHandler);
    }

    @Override // in.juspay.hypersmshandler.JuspayDuiHook
    public final void detach(Activity activity) {
        activity.getClass();
        try {
            IntentFilter intentFilter = this.b;
            SmsServices smsServices = this.f27721a;
            if (intentFilter != null) {
                smsServices.f27730a.getContext().unregisterReceiver(this);
                return;
            }
            SmsConsentHandler smsConsentHandler = smsServices.b;
            if (smsConsentHandler != null) {
                smsConsentHandler.f27718d = null;
            }
        } catch (Exception unused) {
        }
    }

    @Override // in.juspay.hypersmshandler.JuspayDuiHook
    public final String execute(Activity activity, String str, JSONObject jSONObject) {
        activity.getClass();
        if (jSONObject != null) {
            try {
                if (jSONObject.has("smsReadStartTime")) {
                    return this.f27721a.a(null, jSONObject.getString("smsReadStartTime"), null);
                }
            } catch (JSONException e2) {
                Tracker tracker = this.f27722c;
                String str2 = f27720d;
                str2.getClass();
                tracker.trackAndLogException(str2, "action", "system", "broadcast_receiver", "Exception while trying to read sms from Inbox: ", e2);
                return APIConstants.AUTHENTICATION_INFO_VALUE;
            }
        }
        return this.f27721a.a(null, String.valueOf(System.currentTimeMillis() - 60000), null);
    }

    @Override // in.juspay.hypersmshandler.OnResultHook
    public final boolean onActivityResult(int i2, int i3, Intent intent) {
        if (i2 != 11) {
            return false;
        }
        SmsServices smsServices = this.f27721a;
        SmsConsentHandler smsConsentHandler = smsServices.b;
        if (smsConsentHandler != null) {
            smsConsentHandler.c();
        }
        SmsServices$resetSmsConsentHandler$1 smsServices$resetSmsConsentHandler$1 = new SmsServices$resetSmsConsentHandler$1(smsServices, smsServices.f27730a);
        smsServices.b = smsServices$resetSmsConsentHandler$1;
        smsServices$resetSmsConsentHandler$1.f27718d = null;
        if (intent == null) {
            SmsEventInterface smsEventInterface = this.f27721a.f27730a.getSmsEventInterface();
            SmsServices.f27727c.getClass();
            smsEventInterface.onActivityResultEvent(SmsServices.f27728d);
            return true;
        }
        if (i3 == -1) {
            String stringExtra = intent.getStringExtra("com.google.android.gms.auth.api.phone.EXTRA_SMS_MESSAGE");
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(Constants.MessagePayloadKeys.FROM, "UNKNOWN_BANK");
                jSONObject.put(com.newrelic.agent.android.util.Constants.SessionReplay.OFFLINE_KEY_BODY, stringExtra);
                jSONObject.put("time", String.valueOf(System.currentTimeMillis()));
                this.f27721a.f27730a.getSmsEventInterface().onActivityResultEvent(JSONObjectInstrumentation.toString(jSONObject));
                this.f27722c.trackAction("system", "debug", "broadcast_receiver", Labels.Android.ON_ACTIVITY_RESULT, "Response sent back to microapp");
            } catch (JSONException e2) {
                SmsEventInterface smsEventInterface2 = this.f27721a.f27730a.getSmsEventInterface();
                SmsServices.f27727c.getClass();
                smsEventInterface2.onActivityResultEvent(SmsServices.f27728d);
                Tracker tracker = this.f27722c;
                String str = f27720d;
                str.getClass();
                tracker.trackAndLogException(str, LogCategory.API_CALL, LogSubCategory.ApiCall.SDK, "sms_consent", "JSON Exception", e2);
            }
        } else if (i3 == 0) {
            this.f27722c.trackAction("system", "debug", "broadcast_receiver", Labels.Android.ON_ACTIVITY_RESULT, "User denied SMS consent");
            this.f27721a.f27730a.getSmsEventInterface().onActivityResultEvent("DENIED");
        }
        return true;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        context.getClass();
        intent.getClass();
        try {
            if ("android.provider.Telephony.SMS_RECEIVED".equals(intent.getAction())) {
                a(intent);
            }
        } catch (Exception e2) {
            Tracker tracker = this.f27722c;
            String str = f27720d;
            str.getClass();
            tracker.trackAndLogException(str, "action", "system", "broadcast_receiver", "Failed to receive sms", e2);
        }
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0016\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lin/juspay/hypersmshandler/SmsReceiver$Companion;", "", "()V", "LOG_TAG", "", "kotlin.jvm.PlatformType", "SMS_CONSENT_REQUEST", "", "hyper-sms-handler_release"}, k = 1, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public /* synthetic */ Companion(int i2) {
            this();
        }

        private Companion() {
        }
    }

    public static final void a(SmsReceiver smsReceiver, SmsConsentHandler smsConsentHandler) {
        smsReceiver.getClass();
        smsReceiver.getClass();
        Intent intent = smsConsentHandler.b;
        if (intent != null) {
            smsReceiver.f27721a.f27730a.getSmsEventInterface().onSmsConsentEvent(intent, 11, null);
        }
    }
}
