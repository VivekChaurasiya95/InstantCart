package in.juspay.hyperupi;

import android.annotation.SuppressLint;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.database.Cursor;
import android.os.Build;
import android.os.Bundle;
import android.provider.ContactsContract;
import android.provider.Settings;
import android.telephony.SubscriptionInfo;
import android.telephony.SubscriptionManager;
import android.telephony.TelephonyManager;
import androidx.camera.camera2.internal.l;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONArrayInstrumentation;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.newrelic.agent.android.util.SafeJsonPrimitive;
import com.payu.threeDS2.constants.LoggingConstants;
import defpackage.w;
import in.juspay.hyper.constants.Labels;
import in.juspay.hyper.constants.LogCategory;
import in.juspay.hyper.constants.LogLevel;
import in.juspay.hyper.constants.LogSubCategory;
import in.juspay.hyper.core.BridgeComponents;
import in.juspay.hyper.core.JsCallback;
import in.juspay.hyper.core.TrackerInterface;
import in.juspay.hypersdk.core.PaymentConstants;
import in.swiggy.android.deeplinks.processor.EditReceiverDetailsProcessor;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 *2\u00020\u0001:\u0002*+B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\u001c\u001a\u00020\nJ\u000e\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u001e\u001a\u00020\bJE\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\n2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\n0#2\b\u0010$\u001a\u0004\u0018\u00010\n2\u0006\u0010%\u001a\u00020\n2\b\u0010&\u001a\u0004\u0018\u00010\n2\u0006\u0010'\u001a\u00020(¢\u0006\u0002\u0010)R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082D¢\u0006\u0002\n\u0000R\u0011\u0010\t\u001a\u00020\n8G¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\r\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b\r\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u000f\"\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\n8F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\fR\u001a\u0010\u0015\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001a\u001a\u00020\n8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\f¨\u0006,"}, d2 = {"Lin/juspay/hyperupi/UPIUtils;", "", "bridgeComponents", "Lin/juspay/hyper/core/BridgeComponents;", "(Lin/juspay/hyper/core/BridgeComponents;)V", LogCategory.CONTEXT, "Landroid/content/Context;", "deliveryFailedCode", "", "deviceDetails", "", CLConstants.FIELD_GET_DEVICE_DETAILS, "()Ljava/lang/String;", "isAirplaneModeOn", "", "()Z", "isBindStarted", "setBindStarted", "(Z)V", "simOperators", "getSimOperators", "smsSendingTryCount", "getSmsSendingTryCount", "()I", "setSmsSendingTryCount", "(I)V", "subscriberId", "getSubscriberId", "getContactList", "isSimActive", FirebaseAnalytics.Param.INDEX, "sendSms", "", "simSlot", "mobileNumbers", "", CLConstants.SHARED_PREFERENCE_ITEM_TOKEN, "tries", "callback", "onRegisterCallback", "Lin/juspay/hyperupi/OnRegisterCallback;", "(Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lin/juspay/hyperupi/OnRegisterCallback;)V", "Companion", "SendSmsThread", "hyper-upi_release"}, k = 1, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@Instrumented
public final class UPIUtils {
    private static final String LOG_TAG = "UPIUtils";

    @NotNull
    private final BridgeComponents bridgeComponents;

    @NotNull
    private final Context context;
    private final int deliveryFailedCode;
    private boolean isBindStarted;
    private int smsSendingTryCount;

    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\u00020\u0001:\u0001)BA\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0002\u0010\fJ\b\u0010\u001d\u001a\u00020\u001eH\u0016J(\u0010\u001f\u001a\u00020\u001e2\u000e\u0010 \u001a\n0!R\u00060\u0000R\u00020\"2\u0006\u0010#\u001a\u00020\b2\u0006\u0010$\u001a\u00020\bH\u0002J,\u0010%\u001a\u00020\u001e2\b\u0010&\u001a\u0004\u0018\u00010'2\b\u0010(\u001a\u0004\u0018\u00010'2\u000e\u0010 \u001a\n0!R\u00060\u0000R\u00020\"H\u0002R\u001a\u0010\r\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u000e\u0010\u0015\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0014R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0014R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0018¨\u0006*"}, d2 = {"Lin/juspay/hyperupi/UPIUtils$SendSmsThread;", "Ljava/lang/Thread;", "simSlot", "", "mobileNumber", CLConstants.SHARED_PREFERENCE_ITEM_TOKEN, "callback", "tries", "", "length", "onRegisterCallback", "Lin/juspay/hyperupi/OnRegisterCallback;", "(Lin/juspay/hyperupi/UPIUtils;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IILin/juspay/hyperupi/OnRegisterCallback;)V", "bindDeviceOnDeliveryIntent", "", "getBindDeviceOnDeliveryIntent", "()Z", "setBindDeviceOnDeliveryIntent", "(Z)V", "getCallback", "()Ljava/lang/String;", "counter", "isInterrupted", "getLength", "()I", "getMobileNumber", "smsTimeoutThread", "getToken", "getTries", "run", "", "sendCallback", "smsBroadcastReceiver", "Lin/juspay/hyperupi/UPIUtils$SendSmsThread$SMSBroadcastReceiver;", "Lin/juspay/hyperupi/UPIUtils;", "resultCode", CLConstants.FIELD_ERROR_CODE, "sendSMS", "sentPI", "Landroid/app/PendingIntent;", "deliverPI", "SMSBroadcastReceiver", "hyper-upi_release"}, k = 1, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public final class SendSmsThread extends Thread {
        private boolean bindDeviceOnDeliveryIntent;
        private final String callback;
        private int counter;
        private boolean isInterrupted;
        private final int length;

        @NotNull
        private final String mobileNumber;

        @NotNull
        private final OnRegisterCallback onRegisterCallback;

        @NotNull
        private final String simSlot;
        private Thread smsTimeoutThread;
        final /* synthetic */ UPIUtils this$0;
        private final String token;
        private final int tries;

        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b¢\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\b\u0010\n\u001a\u00020\u0007H\u0016J\u0006\u0010\u000b\u001a\u00020\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lin/juspay/hyperupi/UPIUtils$SendSmsThread$SMSBroadcastReceiver;", "Landroid/content/BroadcastReceiver;", "Lin/juspay/hyperupi/ResetCallback;", "(Lin/juspay/hyperupi/UPIUtils$SendSmsThread;)V", "isRegistered", "", "registerWithFlag", "", "onRegisterCallback", "Lin/juspay/hyperupi/OnRegisterCallback;", "reset", "unregisterWithFlag", "hyper-upi_release"}, k = 1, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public abstract class SMSBroadcastReceiver extends BroadcastReceiver implements ResetCallback {
            private boolean isRegistered;

            public SMSBroadcastReceiver() {
            }

            public final synchronized void registerWithFlag(@NotNull OnRegisterCallback onRegisterCallback) {
                try {
                    onRegisterCallback.getClass();
                    int i2 = Build.VERSION.SDK_INT;
                    SendSmsThread sendSmsThread = SendSmsThread.this;
                    if (i2 >= 33) {
                        sendSmsThread.this$0.context.registerReceiver(this, new IntentFilter(UPIConstants.SMS_SENT + SendSmsThread.this.getMobileNumber()), 2);
                    } else {
                        sendSmsThread.this$0.context.registerReceiver(this, new IntentFilter(UPIConstants.SMS_SENT + SendSmsThread.this.getMobileNumber()));
                    }
                    if (SendSmsThread.this.getBindDeviceOnDeliveryIntent()) {
                        SendSmsThread sendSmsThread2 = SendSmsThread.this;
                        if (i2 >= 33) {
                            sendSmsThread2.this$0.context.registerReceiver(this, new IntentFilter(UPIConstants.SMS_DELIVERY + SendSmsThread.this.getMobileNumber()), 2);
                        } else {
                            sendSmsThread2.this$0.context.registerReceiver(this, new IntentFilter(UPIConstants.SMS_DELIVERY + SendSmsThread.this.getMobileNumber()));
                        }
                    }
                    this.isRegistered = true;
                    onRegisterCallback.onRegistered(this);
                } catch (Throwable th) {
                    throw th;
                }
            }

            @Override // in.juspay.hyperupi.ResetCallback
            public void reset() {
                unregisterWithFlag();
            }

            public final synchronized void unregisterWithFlag() {
                if (this.isRegistered) {
                    this.isRegistered = false;
                    SendSmsThread.this.this$0.context.unregisterReceiver(this);
                }
            }
        }

        public SendSmsThread(@NotNull UPIUtils uPIUtils, @NotNull String str, String str2, String str3, String str4, int i2, @NotNull int i3, OnRegisterCallback onRegisterCallback) {
            str.getClass();
            str2.getClass();
            onRegisterCallback.getClass();
            this.this$0 = uPIUtils;
            this.simSlot = str;
            this.mobileNumber = str2;
            this.token = str3;
            this.callback = str4;
            this.tries = i2;
            this.length = i3;
            this.onRegisterCallback = onRegisterCallback;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void sendCallback(SMSBroadcastReceiver smsBroadcastReceiver, int resultCode, int errorCode) {
            String strD;
            this.this$0.bridgeComponents.getTrackerInterface().trackAction(LogSubCategory.ApiCall.SDK, "info", Labels.System.UPI_UTILS, "SMS Callback", w.g(resultCode, errorCode, "resultCode : ", ", errorCode : "));
            smsBroadcastReceiver.unregisterWithFlag();
            if (this.callback == null) {
                return;
            }
            if (resultCode == -1) {
                strD = l.v(new StringBuilder("window.callUICallback(\""), this.callback, "\", \"SUCCESS\")");
            } else if (resultCode == 1) {
                StringBuilder sb = new StringBuilder("window.callUICallback(\"");
                sb.append(this.callback);
                sb.append("\", \"GENERIC_FAILURE");
                strD = l.v(sb, errorCode == 0 ? "" : l.i(errorCode, "_"), "\", \"837\")");
            } else if (resultCode == 4) {
                strD = l.v(new StringBuilder("window.callUICallback(\""), this.callback, "\", \"NO_SERVICE\", \"838\")");
            } else if (resultCode == 3) {
                strD = l.v(new StringBuilder("window.callUICallback(\""), this.callback, "\", \"NULL_PDU\", \"839\")");
            } else if (resultCode == 2) {
                strD = l.v(new StringBuilder("window.callUICallback(\""), this.callback, "\", \"RADIO_OFF\", \"840\")");
            } else {
                int i2 = this.this$0.deliveryFailedCode;
                String str = this.callback;
                strD = errorCode == i2 ? w.D("window.callUICallback(\"", str, "\", \"DELIVERY_FAILED\", \"841\")") : w.D("window.callUICallback(\"", str, "\", \"EXCEPTION\", \"837\")");
            }
            JsCallback jsCallback = this.this$0.bridgeComponents.getJsCallback();
            if (jsCallback != null) {
                jsCallback.addJsToWebView(strD);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void sendSMS(final PendingIntent sentPI, final PendingIntent deliverPI, final SMSBroadcastReceiver smsBroadcastReceiver) {
            this.counter++;
            this.isInterrupted = false;
            SimUtils.INSTANCE.sendSMS(this.this$0.context, this.this$0.bridgeComponents.getTrackerInterface(), Integer.parseInt(this.simSlot), this.mobileNumber, this.token + SafeJsonPrimitive.NULL_CHAR + this.mobileNumber, sentPI, deliverPI);
            Thread thread = this.smsTimeoutThread;
            if (thread != null) {
                thread.interrupt();
            }
            final UPIUtils uPIUtils = this.this$0;
            Thread thread2 = new Thread() { // from class: in.juspay.hyperupi.UPIUtils$SendSmsThread$sendSMS$1
                @Override // java.lang.Thread, java.lang.Runnable
                public void run() {
                    super.run();
                    try {
                        Thread.sleep(15000L);
                    } catch (InterruptedException e2) {
                        TrackerInterface trackerInterface = uPIUtils.bridgeComponents.getTrackerInterface();
                        String str = UPIUtils.LOG_TAG;
                        str.getClass();
                        trackerInterface.trackAndLogException(str, "action", "system", Labels.System.UPI_UTILS, "SendSMS InterruptedException", e2);
                    }
                    if (isInterrupted()) {
                        return;
                    }
                    if (this.counter < this.getTries()) {
                        this.sendSMS(sentPI, deliverPI, smsBroadcastReceiver);
                        return;
                    }
                    if (!uPIUtils.getIsBindStarted() && uPIUtils.getSmsSendingTryCount() == this.getLength()) {
                        this.sendCallback(smsBroadcastReceiver, 0, uPIUtils.deliveryFailedCode);
                        return;
                    }
                    UPIUtils uPIUtils2 = uPIUtils;
                    synchronized (this) {
                        uPIUtils2.setSmsSendingTryCount(uPIUtils2.getSmsSendingTryCount() + 1);
                    }
                    try {
                        smsBroadcastReceiver.unregisterWithFlag();
                    } catch (Exception e3) {
                        TrackerInterface trackerInterface2 = uPIUtils.bridgeComponents.getTrackerInterface();
                        String str2 = UPIUtils.LOG_TAG;
                        str2.getClass();
                        trackerInterface2.trackAndLogException(str2, "action", "system", Labels.System.UPI_UTILS, "SendSMS Unregistering Receiver Exception", e3);
                    }
                }
            };
            this.smsTimeoutThread = thread2;
            thread2.start();
        }

        public final boolean getBindDeviceOnDeliveryIntent() {
            return this.bindDeviceOnDeliveryIntent;
        }

        public final String getCallback() {
            return this.callback;
        }

        public final int getLength() {
            return this.length;
        }

        @NotNull
        public final String getMobileNumber() {
            return this.mobileNumber;
        }

        public final String getToken() {
            return this.token;
        }

        public final int getTries() {
            return this.tries;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            final PendingIntent broadcast;
            this.bindDeviceOnDeliveryIntent = this.this$0.bridgeComponents.getSdkConfig().optBoolean(UPIConstants.DELIVERY_INTENT_BINDING, false);
            final PendingIntent broadcast2 = PendingIntent.getBroadcast(this.this$0.context, 0, new Intent(UPIConstants.SMS_SENT + this.mobileNumber), 67108864);
            if (this.bindDeviceOnDeliveryIntent) {
                broadcast = PendingIntent.getBroadcast(this.this$0.context, 0, new Intent(UPIConstants.SMS_DELIVERY + this.mobileNumber), 67108864);
            } else {
                broadcast = null;
            }
            final UPIUtils uPIUtils = this.this$0;
            SMSBroadcastReceiver sMSBroadcastReceiver = new SMSBroadcastReceiver() { // from class: in.juspay.hyperupi.UPIUtils$SendSmsThread$run$sentSmsListener$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super();
                }

                @Override // android.content.BroadcastReceiver
                public void onReceive(@NotNull Context context, Intent intent) {
                    Bundle extras;
                    context.getClass();
                    int resultCode = getResultCode();
                    int i2 = 0;
                    if (intent != null && intent.getExtras() != null && (extras = intent.getExtras()) != null) {
                        i2 = extras.getInt(CLConstants.FIELD_ERROR_CODE);
                    }
                    if (resultCode == -1 && !uPIUtils.getIsBindStarted() && !this.this$0.getBindDeviceOnDeliveryIntent()) {
                        uPIUtils.setBindStarted(true);
                        this.this$0.sendCallback(this, resultCode, i2);
                        return;
                    }
                    if (resultCode != -1 && this.this$0.counter < this.this$0.getTries()) {
                        this.this$0.sendSMS(broadcast2, broadcast, this);
                        return;
                    }
                    if (!uPIUtils.getIsBindStarted() && uPIUtils.getSmsSendingTryCount() == this.this$0.getLength()) {
                        this.this$0.sendCallback(this, resultCode, i2);
                        return;
                    }
                    UPIUtils uPIUtils2 = uPIUtils;
                    synchronized (this) {
                        uPIUtils2.setSmsSendingTryCount(uPIUtils2.getSmsSendingTryCount() + 1);
                    }
                    unregisterWithFlag();
                }
            };
            sMSBroadcastReceiver.registerWithFlag(this.onRegisterCallback);
            sendSMS(broadcast2, broadcast, sMSBroadcastReceiver);
            if (this.bindDeviceOnDeliveryIntent) {
                final UPIUtils uPIUtils2 = this.this$0;
                new SMSBroadcastReceiver() { // from class: in.juspay.hyperupi.UPIUtils$SendSmsThread$run$deliverSmsListener$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super();
                    }

                    @Override // android.content.BroadcastReceiver
                    public void onReceive(@NotNull Context context, @NotNull Intent intent) {
                        context.getClass();
                        intent.getClass();
                        int resultCode = getResultCode();
                        this.this$0.isInterrupted = true;
                        if (resultCode == -1 && !uPIUtils2.getIsBindStarted()) {
                            uPIUtils2.setBindStarted(true);
                            this.this$0.sendCallback(this, -1, 0);
                            return;
                        }
                        if (resultCode != -1 && this.this$0.counter < this.this$0.getTries()) {
                            this.this$0.sendSMS(broadcast2, broadcast, this);
                            return;
                        }
                        if (!uPIUtils2.getIsBindStarted() && uPIUtils2.getSmsSendingTryCount() == this.this$0.getLength()) {
                            this.this$0.sendCallback(this, resultCode, uPIUtils2.deliveryFailedCode);
                            return;
                        }
                        UPIUtils uPIUtils3 = uPIUtils2;
                        synchronized (this) {
                            uPIUtils3.setSmsSendingTryCount(uPIUtils3.getSmsSendingTryCount() + 1);
                        }
                        try {
                            unregisterWithFlag();
                        } catch (Exception e2) {
                            TrackerInterface trackerInterface = uPIUtils2.bridgeComponents.getTrackerInterface();
                            String str = UPIUtils.LOG_TAG;
                            str.getClass();
                            trackerInterface.trackAndLogException(str, "action", "system", Labels.System.UPI_UTILS, "Unregistering Receiver Exception", e2);
                        }
                    }
                }.registerWithFlag(this.onRegisterCallback);
            }
        }

        public final void setBindDeviceOnDeliveryIntent(boolean z) {
            this.bindDeviceOnDeliveryIntent = z;
        }
    }

    public UPIUtils(@NotNull BridgeComponents bridgeComponents) {
        bridgeComponents.getClass();
        this.bridgeComponents = bridgeComponents;
        this.deliveryFailedCode = 9999;
        this.context = bridgeComponents.getContext();
    }

    private final String getSubscriberId() {
        String string;
        JSONArray jSONArray = new JSONArray();
        SubscriptionManager subscriptionManager = (SubscriptionManager) this.context.getSystemService(SubscriptionManager.class);
        List<SubscriptionInfo> activeSubscriptionInfoList = subscriptionManager != null ? subscriptionManager.getActiveSubscriptionInfoList() : null;
        if (activeSubscriptionInfoList != null) {
            Iterator<SubscriptionInfo> it = activeSubscriptionInfoList.iterator();
            while (it.hasNext()) {
                jSONArray.put(String.valueOf(it.next().getSubscriptionId()));
            }
            string = JSONArrayInstrumentation.toString(jSONArray);
        } else {
            string = "SIM_CARD_NOT_AVAILABLE";
        }
        string.getClass();
        return string;
    }

    @NotNull
    public final String getContactList() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("error", false);
        JSONArray jSONArray = new JSONArray();
        try {
            Cursor cursorQuery = this.context.getContentResolver().query(ContactsContract.CommonDataKinds.Phone.CONTENT_URI, new String[]{"display_name", "data1"}, null, null, "display_name ASC");
            if (cursorQuery != null) {
                while (cursorQuery.moveToNext()) {
                    try {
                        String string = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("display_name"));
                        String string2 = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("data1"));
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("name", string);
                        jSONObject2.put("mobileNumber", string2);
                        jSONArray.put(jSONObject2);
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            com.facebook.appevents.c.j(cursorQuery, th);
                            throw th2;
                        }
                    }
                }
                cursorQuery.close();
            }
            jSONObject.put(PaymentConstants.PAYLOAD, jSONArray);
        } catch (Exception e2) {
            TrackerInterface trackerInterface = this.bridgeComponents.getTrackerInterface();
            String str = LOG_TAG;
            str.getClass();
            trackerInterface.trackAndLogException(str, "action", "system", Labels.System.UPI_UTILS, "GetContactList Exception", e2);
            jSONObject.put("error", true);
            jSONObject.put(PaymentConstants.PAYLOAD, e2.toString());
        }
        String string3 = JSONObjectInstrumentation.toString(jSONObject);
        string3.getClass();
        return string3;
    }

    @SuppressLint({"HardwareIds"})
    @NotNull
    public final String getDeviceDetails() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("os", "ANDROID");
            jSONObject.put("androidAPILevel", String.valueOf(Build.VERSION.SDK_INT));
            jSONObject.put(LoggingConstants.VERSION_KEY, Build.VERSION.RELEASE);
            jSONObject.put("appVersion", this.context.getPackageManager().getPackageInfo(this.context.getPackageName(), 0).versionName);
            jSONObject.put("model", Build.MODEL);
            jSONObject.put("manufacturer", Build.MANUFACTURER);
            jSONObject.put("geocode", "");
            jSONObject.put(FirebaseAnalytics.Param.LOCATION, "");
            jSONObject.put("capability", "");
            jSONObject.put("ip", "");
            jSONObject.put(RemoteConfigConstants.RequestFieldKey.PACKAGE_NAME, this.context.getPackageName());
            jSONObject.put(CLConstants.SALT_FIELD_DEVICE_ID, this.bridgeComponents.getSessionInfoInterface().getDeviceId());
            jSONObject.put("subscriberId", getSubscriberId());
            jSONObject.put("androidId", Settings.Secure.getString(this.context.getContentResolver(), "android_id"));
        } catch (Exception e2) {
            TrackerInterface trackerInterface = this.bridgeComponents.getTrackerInterface();
            String str = LOG_TAG;
            str.getClass();
            trackerInterface.trackAndLogException(str, "action", "system", Labels.System.UPI_UTILS, "GetDeviceDetails Exception", e2);
        }
        String string = JSONObjectInstrumentation.toString(jSONObject);
        string.getClass();
        return string;
    }

    public final String getSimOperators() {
        try {
            JSONArray jSONArray = new JSONArray();
            SubscriptionManager subscriptionManager = (SubscriptionManager) this.context.getSystemService(SubscriptionManager.class);
            List<SubscriptionInfo> activeSubscriptionInfoList = subscriptionManager != null ? subscriptionManager.getActiveSubscriptionInfoList() : null;
            if (activeSubscriptionInfoList != null) {
                int i2 = 0;
                for (SubscriptionInfo subscriptionInfo : activeSubscriptionInfoList) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("id", String.valueOf(i2));
                    jSONObject.put("simSerialNo", String.valueOf(subscriptionInfo.getSubscriptionId()));
                    jSONObject.put("provider", subscriptionInfo.getCarrierName());
                    jSONArray.put(jSONObject);
                    i2++;
                }
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("simDetails", jSONArray);
                return JSONObjectInstrumentation.toString(jSONObject2);
            }
            int i3 = Build.VERSION.SDK_INT;
            if (i3 >= 34) {
                List<SubscriptionInfo> allSubscriptionInfoList = subscriptionManager != null ? subscriptionManager.getAllSubscriptionInfoList() : null;
                if (allSubscriptionInfoList != null) {
                    this.bridgeComponents.getTrackerInterface().trackLifecycle(LogSubCategory.Action.USER, LogLevel.CRITICAL, Labels.System.UPI_UTILS, "GetSIMOperators FAILED : allSubscriptionInfoList", allSubscriptionInfoList);
                }
            }
            if (i3 >= 30) {
                List<SubscriptionInfo> completeActiveSubscriptionInfoList = subscriptionManager != null ? subscriptionManager.getCompleteActiveSubscriptionInfoList() : null;
                if (completeActiveSubscriptionInfoList != null) {
                    this.bridgeComponents.getTrackerInterface().trackLifecycle(LogSubCategory.Action.USER, LogLevel.CRITICAL, Labels.System.UPI_UTILS, "GetSIMOperators FAILED : completeActiveSubscriptionInfoList", completeActiveSubscriptionInfoList);
                }
            }
            if (i3 < 28) {
                return "SIM_CARD_NOT_AVAILABLE";
            }
            List<SubscriptionInfo> accessibleSubscriptionInfoList = subscriptionManager != null ? subscriptionManager.getAccessibleSubscriptionInfoList() : null;
            if (accessibleSubscriptionInfoList == null) {
                return "SIM_CARD_NOT_AVAILABLE";
            }
            this.bridgeComponents.getTrackerInterface().trackLifecycle(LogSubCategory.Action.USER, LogLevel.CRITICAL, Labels.System.UPI_UTILS, "GetSIMOperators FAILED : accessibleSubscriptionInfoList", accessibleSubscriptionInfoList);
            return "SIM_CARD_NOT_AVAILABLE";
        } catch (Exception e2) {
            TrackerInterface trackerInterface = this.bridgeComponents.getTrackerInterface();
            String str = LOG_TAG;
            str.getClass();
            trackerInterface.trackAndLogException(str, "action", "system", Labels.System.UPI_UTILS, "GetSIMOperators Exception", e2);
            return null;
        }
    }

    public final int getSmsSendingTryCount() {
        return this.smsSendingTryCount;
    }

    public final boolean isAirplaneModeOn() {
        return Settings.Global.getInt(this.context.getContentResolver(), "airplane_mode_on", 0) != 0;
    }

    /* JADX INFO: renamed from: isBindStarted, reason: from getter */
    public final boolean getIsBindStarted() {
        return this.isBindStarted;
    }

    public final boolean isSimActive(int index) {
        SubscriptionInfo subscriptionInfo;
        TelephonyManager telephonyManagerCreateForSubscriptionId;
        SubscriptionInfo subscriptionInfo2;
        int i2 = Build.VERSION.SDK_INT;
        Context context = this.context;
        if (i2 >= 26) {
            SubscriptionManager subscriptionManager = (SubscriptionManager) context.getSystemService(SubscriptionManager.class);
            List<SubscriptionInfo> activeSubscriptionInfoList = subscriptionManager != null ? subscriptionManager.getActiveSubscriptionInfoList() : null;
            if (activeSubscriptionInfoList != null && (subscriptionInfo2 = activeSubscriptionInfoList.get(index)) != null) {
                int simSlotIndex = subscriptionInfo2.getSimSlotIndex();
                Object systemService = this.context.getSystemService(EditReceiverDetailsProcessor.KEY_RECEIVER_NUMBER);
                telephonyManagerCreateForSubscriptionId = systemService instanceof TelephonyManager ? (TelephonyManager) systemService : null;
                if (telephonyManagerCreateForSubscriptionId != null && telephonyManagerCreateForSubscriptionId.getSimState(simSlotIndex) == 5) {
                    return true;
                }
            }
            return false;
        }
        SubscriptionManager subscriptionManager2 = (SubscriptionManager) context.getSystemService(SubscriptionManager.class);
        List<SubscriptionInfo> activeSubscriptionInfoList2 = subscriptionManager2 != null ? subscriptionManager2.getActiveSubscriptionInfoList() : null;
        if (activeSubscriptionInfoList2 != null && (subscriptionInfo = activeSubscriptionInfoList2.get(index)) != null) {
            int subscriptionId = subscriptionInfo.getSubscriptionId();
            Object systemService2 = this.context.getSystemService(EditReceiverDetailsProcessor.KEY_RECEIVER_NUMBER);
            TelephonyManager telephonyManager = systemService2 instanceof TelephonyManager ? (TelephonyManager) systemService2 : null;
            telephonyManagerCreateForSubscriptionId = telephonyManager != null ? telephonyManager.createForSubscriptionId(subscriptionId) : null;
            if (telephonyManagerCreateForSubscriptionId != null && telephonyManagerCreateForSubscriptionId.getSimState() == 5) {
                return true;
            }
        }
        return false;
    }

    public final void sendSms(@NotNull String simSlot, @NotNull String[] mobileNumbers, String token, @NotNull String tries, String callback, @NotNull OnRegisterCallback onRegisterCallback) {
        simSlot.getClass();
        mobileNumbers.getClass();
        tries.getClass();
        onRegisterCallback.getClass();
        this.isBindStarted = false;
        this.smsSendingTryCount = 1;
        int length = mobileNumbers.length;
        for (String str : mobileNumbers) {
            new SendSmsThread(this, simSlot, str, token, callback, Integer.parseInt(tries), length, onRegisterCallback).start();
        }
    }

    public final void setBindStarted(boolean z) {
        this.isBindStarted = z;
    }

    public final void setSmsSendingTryCount(int i2) {
        this.smsSendingTryCount = i2;
    }
}
