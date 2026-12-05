package in.juspay.hypersdk.core;

import android.app.ActivityManager;
import android.content.Context;
import android.telephony.TelephonyManager;
import android.webkit.CookieManager;
import android.webkit.CookieSyncManager;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import com.payu.threedsbase.constants.APIConstants;
import in.juspay.hyper.constants.Labels;
import in.juspay.hyper.constants.LogSubCategory;
import in.juspay.hypersdk.data.PaymentSessionInfo;
import in.juspay.hypersdk.data.SessionInfo;
import in.juspay.hypersdk.safe.Godel;
import in.juspay.hypersdk.safe.JuspayWebView;
import in.juspay.hypersdk.utils.IntegrationUtils;
import in.juspay.hypersdk.utils.Utils;
import in.swiggy.android.deeplinks.processor.EditReceiverDetailsProcessor;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class PaymentUtils extends Utils {
    private static final String LOG_TAG = "PaymentUtils";

    public static void clearCookies(JuspayServices juspayServices) {
        Context context = juspayServices.getContext();
        SdkTracker sdkTracker = juspayServices.getSdkTracker();
        try {
            CookieSyncManager.createInstance(context).sync();
            CookieManager.getInstance().removeAllCookie();
        } catch (Exception e2) {
            sdkTracker.trackAndLogException(LOG_TAG, "action", "system", Labels.System.UTIL, "Failed to clear cookies", e2);
        }
    }

    public static String getConfigVariableDeclarations(@NonNull Context context, SessionInfo sessionInfo, @NonNull String str) {
        String deviceId = sessionInfo.getDeviceId();
        String androidId = sessionInfo.getAndroidId();
        if (deviceId == null || deviceId.isEmpty()) {
            deviceId = "";
        }
        StringBuilder sb = new StringBuilder("var clientId = '");
        sb.append(sessionInfo.getClientId());
        sb.append("';var juspayDeviceId = '");
        sb.append(deviceId);
        sb.append("';var juspayAndroidId = '");
        sb.append(androidId);
        sb.append("';var godelRemotesVersion = '");
        sb.append(PaymentSessionInfo.getGodelRemotesVersion(context));
        sb.append("';var godelVersion = '");
        sb.append(IntegrationUtils.getGodelVersion(context));
        sb.append("';var buildVersion = '");
        sb.append(IntegrationUtils.getGodelBuildVersion(context));
        sb.append("';var os_version = '");
        sb.append(SessionInfo.getOSVersion());
        return defpackage.w.p(sb, "';var tenantId = '", str, "';");
    }

    public static ConnectivityReceiver getConnectivityReceiver(JuspayServices juspayServices) {
        SdkTracker sdkTracker = juspayServices.getSdkTracker();
        try {
            return new ConnectivityReceiver(juspayServices);
        } catch (Throwable th) {
            sdkTracker.trackAndLogException(LOG_TAG, "action", "system", Labels.System.UTIL, "Failed to register Connectivity receiver (Ignoring)", th);
            return null;
        }
    }

    public static boolean hasTelephonyService(JuspayServices juspayServices) {
        Context context = juspayServices.getContext();
        SdkTracker sdkTracker = juspayServices.getSdkTracker();
        try {
            return ((TelephonyManager) context.getSystemService(EditReceiverDetailsProcessor.KEY_RECEIVER_NUMBER)).getPhoneType() != 0;
        } catch (Throwable th) {
            sdkTracker.trackAndLogException(LOG_TAG, "action", "system", Labels.System.UTIL, "Exception while trying to get telephony service. Returning false.", th);
            return false;
        }
    }

    public static boolean isClassAvailable(String str) {
        try {
            Class.forName(str);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    private static void logMemoryInfo(SdkTracker sdkTracker, ActivityManager.MemoryInfo memoryInfo) {
        sdkTracker.trackContext(LogSubCategory.Context.DEVICE, "info", Labels.Device.MEMORY, "available_memory", Long.valueOf(memoryInfo.availMem));
        sdkTracker.trackContext(LogSubCategory.Context.DEVICE, "info", Labels.Device.MEMORY, "threshold_memory", Long.valueOf(memoryInfo.threshold));
        sdkTracker.trackContext(LogSubCategory.Context.DEVICE, "info", Labels.Device.MEMORY, "total_memory", Long.valueOf(memoryInfo.totalMem));
    }

    public static void refreshPage(JuspayWebView juspayWebView) {
        if (juspayWebView != null) {
            juspayWebView.addJsToWebView("window.location.reload(true);");
        }
    }

    public static void switchOffGodelIfLowOnMemory(Godel godel, JuspayServices juspayServices, PaymentSessionInfo paymentSessionInfo) {
        Exception exc;
        int i2;
        try {
            Context context = juspayServices.getContext();
            SdkTracker sdkTracker = juspayServices.getSdkTracker();
            ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
            ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
            try {
                JSONObject webLabRules = godel.getWebLabRules();
                if (webLabRules != null) {
                    i2 = webLabRules.getInt("shouldUseMemory");
                    try {
                        sdkTracker.trackAction("system", "info", Labels.System.UTIL, "weblab_shouldUseMemory", i2 + " MB");
                    } catch (Exception e2) {
                        exc = e2;
                        sdkTracker.trackAndLogException(LOG_TAG, "action", "system", Labels.System.UTIL, "Exception while fetching shouldUseMemory from config", exc);
                    }
                } else {
                    i2 = 4;
                }
            } catch (Exception e3) {
                exc = e3;
                i2 = 4;
            }
            if (activityManager != null) {
                activityManager.getMemoryInfo(memoryInfo);
                int memoryClass = activityManager.getMemoryClass();
                if (memoryClass < i2) {
                    paymentSessionInfo.setGodelDisabled(PaymentConstants.GodelOffReasons.LOW_ON_MEMORY);
                    sdkTracker.trackAction("system", "info", Labels.System.UTIL, "switching_godel_off", "low on memory - Available memory : " + memoryClass + " MB");
                }
                logMemoryInfo(sdkTracker, memoryInfo);
                sdkTracker.trackAction("system", "info", Labels.System.UTIL, "switchoffgodeliflowonmemory", memoryClass + " MB <" + i2);
            }
        } catch (Exception unused) {
        }
    }

    @Keep
    public static String toJavascriptArray(ArrayList<String> arrayList) {
        if (arrayList == null) {
            return APIConstants.AUTHENTICATION_INFO_VALUE;
        }
        StringBuilder sb = new StringBuilder("[");
        Iterator<String> it = arrayList.iterator();
        while (it.hasNext()) {
            sb.append("\"");
            sb.append(it.next());
            sb.append("\"");
            if (it.hasNext()) {
                sb.append(",");
            }
        }
        sb.append("]");
        return sb.toString();
    }
}
