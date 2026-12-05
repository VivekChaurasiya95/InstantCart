package com.payu.otpparser;

import android.content.ActivityNotFoundException;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.telephony.SmsMessage;
import androidx.activity.ComponentActivity;
import com.google.android.gms.common.api.Status;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.n;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: renamed from: com.payu.otpparser.c, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001:\u0001\nB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\u0005¨\u0006\u000b"}, d2 = {"Lcom/payu/otpparser/SMSReceiver;", "Landroid/content/BroadcastReceiver;", "Lcom/payu/otpparser/SMSReceiver$SmsBroadcastReceiverListener;", "smsBroadcastReceiverListener", "<init>", "(Lcom/payu/otpparser/SMSReceiver$SmsBroadcastReceiverListener;)V", "Lcom/payu/otpparser/SMSReceiver$SmsBroadcastReceiverListener;", "getSmsBroadcastReceiverListener", "()Lcom/payu/otpparser/SMSReceiver$SmsBroadcastReceiverListener;", "setSmsBroadcastReceiverListener", "SmsBroadcastReceiverListener", "payu-otp-parser-android_release"}, k = 1, mv = {1, 6, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class SMSReceiver extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public a f25147a;

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        String value;
        Bundle extras;
        a aVar = this.f25147a;
        String className = null;
        if (!Intrinsics.e(intent == null ? null : intent.getAction(), "com.google.android.gms.auth.api.phone.SMS_RETRIEVED")) {
            Object obj = (intent == null || (extras = intent.getExtras()) == null) ? null : extras.get("pdus");
            if (obj == null) {
                com.google.gson.internal.c.s("null cannot be cast to non-null type kotlin.Array<kotlin.Any>");
                return;
            }
            Object[] objArr = (Object[]) obj;
            int length = objArr.length;
            SmsMessage[] smsMessageArr = new SmsMessage[length];
            int i2 = 0;
            String str = "";
            String strI = "";
            while (i2 < length) {
                int i3 = i2 + 1;
                Bundle extras2 = intent.getExtras();
                SmsMessage smsMessageCreateFromPdu = SmsMessage.createFromPdu((byte[]) objArr[i2], extras2 == null ? null : extras2.getString("format"));
                smsMessageArr[i2] = smsMessageCreateFromPdu;
                strI = Intrinsics.i(smsMessageCreateFromPdu == null ? null : smsMessageCreateFromPdu.getMessageBody(), strI);
                i2 = i3;
            }
            aVar.getClass();
            b.a("onSuccess sms permission");
            n nVarB = new Regex("\\b(\\d{6,8})").b(strI);
            if (nVarB != null && (value = nVarB.getValue()) != null) {
                str = value;
            }
            OtpCallback otpCallback = in.swiggy.android.accounts.utils.b.f29706a;
            if (otpCallback != null) {
                otpCallback.onOtpReceived(str);
            }
            aVar.d();
            return;
        }
        Bundle extras3 = intent.getExtras();
        Object obj2 = extras3 == null ? null : extras3.get("com.google.android.gms.auth.api.phone.EXTRA_STATUS");
        if (obj2 == null) {
            com.google.gson.internal.c.s("null cannot be cast to non-null type com.google.android.gms.common.api.Status");
            return;
        }
        int i4 = ((Status) obj2).f20591a;
        boolean z = b.f25146a;
        b.a(Intrinsics.i(Integer.valueOf(i4), "smsRetrieverStatus -"));
        if (i4 != 0) {
            if (i4 != 15) {
                return;
            }
            aVar.getClass();
            b.a("onFailure");
            OtpCallback otpCallback2 = in.swiggy.android.accounts.utils.b.f29706a;
            if (otpCallback2 != null) {
                otpCallback2.onUserDenied();
            }
            aVar.d();
            return;
        }
        Intent intent2 = (Intent) extras3.getParcelable("com.google.android.gms.auth.api.phone.EXTRA_CONSENT_INTENT");
        ComponentActivity componentActivity = aVar.f25143a;
        b.a("onsuccess");
        try {
            componentActivity.getClass();
            ComponentName componentNameResolveActivity = intent2 == null ? null : intent2.resolveActivity(componentActivity.getPackageManager());
            if (String.valueOf(componentNameResolveActivity == null ? null : componentNameResolveActivity.getPackageName()).equals("com.google.android.gms")) {
                if (componentNameResolveActivity != null) {
                    className = componentNameResolveActivity.getClassName();
                }
                if (String.valueOf(className).equals("com.google.android.gms.auth.api.phone.ui.UserConsentPromptActivity")) {
                    FragCallback fragCallback = aVar.f25145d;
                    if (fragCallback != null) {
                        intent2.getClass();
                        fragCallback.onFragCallback(intent2, 101);
                    } else {
                        intent2.getClass();
                        componentActivity.startActivityForResult(intent2, 101);
                    }
                }
            }
        } catch (ActivityNotFoundException e2) {
            e2.printStackTrace();
        }
    }
}
