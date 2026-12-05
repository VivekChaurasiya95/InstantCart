package in.juspay.hypersmshandler;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.internal.p001authapiphone.zzab;
import com.google.android.gms.tasks.Task;
import com.google.firebase.crashlytics.internal.concurrency.b;
import com.google.firebase.messaging.Constants;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONArrayInstrumentation;
import com.payu.threedsbase.constants.APIConstants;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002¨\u0006\u0003"}, d2 = {"Lin/juspay/hypersmshandler/SmsRetriever;", "Landroid/content/BroadcastReceiver;", "Lin/juspay/hypersmshandler/JuspayDuiHook;", "hyper-sms-handler_release"}, k = 1, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@Instrumented
public final class SmsRetriever extends BroadcastReceiver implements JuspayDuiHook {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SmsComponents f27723a;
    public JSONArray b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f27724c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Context f27725d;

    public SmsRetriever(SmsComponents smsComponents) {
        smsComponents.getClass();
        this.f27723a = smsComponents;
        this.b = new JSONArray();
        this.f27725d = smsComponents.getContext();
    }

    public static final void a(SmsRetriever smsRetriever, Exception exc) {
        smsRetriever.getClass();
        exc.getClass();
        smsRetriever.f27723a.getSmsEventInterface().onSmsRetrieverEvent(SmsEventInterface.RetrieverEvents.ON_ATTACH, APIConstants.FAILURE);
    }

    @Override // in.juspay.hypersmshandler.JuspayDuiHook
    public final void attach(Activity activity) {
        activity.getClass();
        Task<Void> taskStartSmsRetriever = new zzab(this.f27725d).startSmsRetriever();
        taskStartSmsRetriever.getClass();
        taskStartSmsRetriever.g(new app.rive.runtime.kotlin.a(4, new Function1<Void, Unit>() { // from class: in.juspay.hypersmshandler.SmsRetriever.attach.1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                SmsRetriever.this.f27723a.getSmsEventInterface().onSmsRetrieverEvent(SmsEventInterface.RetrieverEvents.ON_ATTACH, "SUCCESS");
                return Unit.f87273a;
            }
        }));
        taskStartSmsRetriever.d(new b(this, 7));
    }

    @Override // in.juspay.hypersmshandler.JuspayDuiHook
    public final void detach(Activity activity) {
        activity.getClass();
    }

    @Override // in.juspay.hypersmshandler.JuspayDuiHook
    public final String execute(Activity activity, String str, JSONObject jSONObject) {
        activity.getClass();
        if (str != null) {
            if (str.equals("getOtp")) {
                if (this.b.length() == 0) {
                    if (this.f27724c) {
                        this.f27723a.getSmsEventInterface().onSmsRetrieverEvent(SmsEventInterface.RetrieverEvents.ON_EXECUTE, "TIMEOUT");
                    }
                    return "SUCCESS";
                }
                SmsEventInterface smsEventInterface = this.f27723a.getSmsEventInterface();
                SmsEventInterface.RetrieverEvents retrieverEvents = SmsEventInterface.RetrieverEvents.ON_EXECUTE;
                JSONArray jSONArray = this.b;
                String string = jSONArray == null ? jSONArray.toString() : JSONArrayInstrumentation.toString(jSONArray);
                string.getClass();
                smsEventInterface.onSmsRetrieverEvent(retrieverEvents, string);
                this.b = new JSONArray();
                return "SUCCESS";
            }
            if (str.equals("cancel")) {
                return "SUCCESS";
            }
        }
        return APIConstants.FAILURE;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        Bundle extras;
        context.getClass();
        intent.getClass();
        if (!"com.google.android.gms.auth.api.phone.SMS_RETRIEVED".equals(intent.getAction()) || (extras = intent.getExtras()) == null) {
            return;
        }
        Status status = (Status) extras.get("com.google.android.gms.auth.api.phone.EXTRA_STATUS");
        String string = extras.getString("com.google.android.gms.auth.api.phone.EXTRA_SMS_ORIGINATING_ADDRESS");
        int i2 = status != null ? status.f20591a : 16;
        if (i2 != 0) {
            if (i2 != 15) {
                return;
            }
            this.f27724c = true;
            this.f27723a.getSmsEventInterface().onSmsRetrieverEvent(SmsEventInterface.RetrieverEvents.ON_RECEIVE, "TIMEOUT");
            return;
        }
        String str = (String) extras.get("com.google.android.gms.auth.api.phone.EXTRA_SMS_MESSAGE");
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(Constants.MessagePayloadKeys.FROM, "UNKNOWN_BANK");
            jSONObject.put(com.newrelic.agent.android.util.Constants.SessionReplay.OFFLINE_KEY_BODY, str);
            jSONObject.put("time", String.valueOf(System.currentTimeMillis()));
            jSONObject.put("senderId", string);
        } catch (Exception unused) {
        }
        this.b.put(jSONObject);
        SmsEventInterface smsEventInterface = this.f27723a.getSmsEventInterface();
        SmsEventInterface.RetrieverEvents retrieverEvents = SmsEventInterface.RetrieverEvents.ON_RECEIVE;
        JSONArray jSONArray = this.b;
        String string2 = jSONArray == null ? jSONArray.toString() : JSONArrayInstrumentation.toString(jSONArray);
        string2.getClass();
        smsEventInterface.onSmsRetrieverEvent(retrieverEvents, string2);
        this.b = new JSONArray();
    }

    public static final void a(Function1 function1, Object obj) {
        function1.getClass();
        function1.invoke(obj);
    }
}
