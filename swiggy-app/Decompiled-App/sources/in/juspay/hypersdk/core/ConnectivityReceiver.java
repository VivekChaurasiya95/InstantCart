package in.juspay.hypersdk.core;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import androidx.annotation.NonNull;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import in.juspay.hyper.constants.Labels;
import in.juspay.hypersmshandler.JuspayDuiHook;
import in.swiggy.android.deeplinks.processor.EditReceiverDetailsProcessor;
import java.util.Map;
import java.util.WeakHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
@Instrumented
public class ConnectivityReceiver extends BroadcastReceiver implements JuspayDuiHook {
    private static final String LOG_TAG = "ConnectivityReceiver";

    @NonNull
    private final Map<Activity, Boolean> attachedMap = new WeakHashMap();

    @NonNull
    private final JuspayServices juspayServices;

    public ConnectivityReceiver(@NonNull JuspayServices juspayServices) {
        this.juspayServices = juspayServices;
    }

    private String getNetworkType() {
        return this.juspayServices.getSessionInfo().getNetworkInfo() != null ? this.juspayServices.getSessionInfo().getNetworkInfo() : "";
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0047  */
    private boolean isMobileDataOn() {
        boolean zIsDataEnabled;
        try {
            Context context = this.juspayServices.getContext();
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService(EditReceiverDetailsProcessor.KEY_RECEIVER_NUMBER);
            boolean z = Settings.Global.getInt(context.getContentResolver(), "airplane_mode_on", 0) == 0;
            if (Build.VERSION.SDK_INT >= 29) {
                if (androidx.compose.ui.graphics.b.a(context, "android.permission.READ_BASIC_PHONE_STATE") == 0) {
                    zIsDataEnabled = telephonyManager.isDataEnabled();
                } else {
                    zIsDataEnabled = false;
                }
            } else if (telephonyManager.getSimState() == 5 && Settings.Global.getInt(context.getContentResolver(), "mobile_data", 1) == 1) {
                zIsDataEnabled = true;
            } else {
                zIsDataEnabled = false;
            }
            return zIsDataEnabled && z;
        } catch (Exception unused) {
        }
    }

    private boolean isNetworkAvailable() {
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) this.juspayServices.getContext().getSystemService("connectivity");
            NetworkInfo activeNetworkInfo = connectivityManager != null ? connectivityManager.getActiveNetworkInfo() : null;
            return activeNetworkInfo != null && activeNetworkInfo.isConnected();
        } catch (Exception e2) {
            this.juspayServices.getSdkTracker().trackAndLogException(LOG_TAG, "action", "system", Labels.System.IS_NETWORK_AVAILABLE, "network failure", e2);
            return false;
        }
    }

    @Override // in.juspay.hypersmshandler.JuspayDuiHook
    public void attach(@NonNull Activity activity) {
        Boolean bool = this.attachedMap.get(activity);
        if (bool == null || !bool.booleanValue()) {
            activity.registerReceiver(this, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
            JuspayServices juspayServices = this.juspayServices;
            String str = LOG_TAG;
            juspayServices.sdkDebug(str, "Attaching the " + str);
            this.attachedMap.put(activity, Boolean.TRUE);
        }
    }

    @Override // in.juspay.hypersmshandler.JuspayDuiHook
    public void detach(@NonNull Activity activity) {
        Boolean bool = this.attachedMap.get(activity);
        if (bool == null || !bool.booleanValue()) {
            return;
        }
        activity.unregisterReceiver(this);
        JuspayServices juspayServices = this.juspayServices;
        String str = LOG_TAG;
        juspayServices.sdkDebug(str, "Detaching the " + str);
        this.attachedMap.put(activity, Boolean.FALSE);
    }

    @Override // in.juspay.hypersmshandler.JuspayDuiHook
    public String execute(@NonNull Activity activity, String str, JSONObject jSONObject) {
        return String.valueOf(isNetworkAvailable());
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("connected", String.valueOf(isNetworkAvailable()));
            jSONObject.put("networkType", getNetworkType());
            jSONObject.put("isMobileDataOn", String.valueOf(isMobileDataOn()));
        } catch (JSONException unused) {
        }
        this.juspayServices.getJBridge().invokeFnInDUIWebview("onNetworkChange", JSONObjectInstrumentation.toString(jSONObject));
    }
}
