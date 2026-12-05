package in.juspay.hyperupi;

import android.annotation.TargetApi;
import android.app.PendingIntent;
import android.content.Context;
import android.telephony.SmsManager;
import android.telephony.SubscriptionInfo;
import android.telephony.SubscriptionManager;
import android.telephony.TelephonyManager;
import in.juspay.hyper.constants.Labels;
import in.juspay.hyper.constants.LogCategory;
import in.juspay.hyper.core.TrackerInterface;
import in.swiggy.android.deeplinks.processor.EditReceiverDetailsProcessor;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u000e\u0010\n\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJH\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00042\b\u0010\u0013\u001a\u0004\u0018\u00010\u00042\b\u0010\u0014\u001a\u0004\u0018\u00010\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0007R\u0016\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lin/juspay/hyperupi/SimUtils;", "", "()V", "LOG_TAG", "", "kotlin.jvm.PlatformType", "isDualSim", "", LogCategory.CONTEXT, "Landroid/content/Context;", "isSimSupport", "sendSMS", "", "ctx", "trackerInterface", "Lin/juspay/hyper/core/TrackerInterface;", "simID", "", "toNum", "smsText", "sentIntent", "Landroid/app/PendingIntent;", "deliveryIntent", "hyper-upi_release"}, k = 1, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class SimUtils {

    @NotNull
    public static final SimUtils INSTANCE = new SimUtils();
    private static final String LOG_TAG = "SimUtils";

    private SimUtils() {
    }

    public final boolean isDualSim(@NotNull Context context) {
        context.getClass();
        return androidx.compose.ui.graphics.b.a(context, "android.permission.READ_PHONE_STATE") == 0 && SubscriptionManager.from(context).getActiveSubscriptionInfoCount() > 1;
    }

    public final boolean isSimSupport(@NotNull Context context) {
        context.getClass();
        Object systemService = context.getSystemService(EditReceiverDetailsProcessor.KEY_RECEIVER_NUMBER);
        TelephonyManager telephonyManager = systemService instanceof TelephonyManager ? (TelephonyManager) systemService : null;
        return (telephonyManager == null || telephonyManager.getSimState() == 1) ? false : true;
    }

    @TargetApi(22)
    public final void sendSMS(@NotNull Context ctx, @NotNull TrackerInterface trackerInterface, int simID, String toNum, String smsText, PendingIntent sentIntent, PendingIntent deliveryIntent) {
        ctx.getClass();
        trackerInterface.getClass();
        try {
            if (!isDualSim(ctx)) {
                SmsManager.getDefault().sendTextMessage(toNum, null, smsText, sentIntent, deliveryIntent);
                return;
            }
            ArrayList arrayList = new ArrayList();
            List<SubscriptionInfo> activeSubscriptionInfoList = SubscriptionManager.from(ctx).getActiveSubscriptionInfoList();
            if (activeSubscriptionInfoList != null) {
                Iterator<SubscriptionInfo> it = activeSubscriptionInfoList.iterator();
                while (it.hasNext()) {
                    arrayList.add(Integer.valueOf(it.next().getSubscriptionId()));
                }
            }
            Object obj = arrayList.get(simID);
            obj.getClass();
            SmsManager.getSmsManagerForSubscriptionId(((Number) obj).intValue()).sendTextMessage(toNum, null, smsText, sentIntent, deliveryIntent);
        } catch (Exception e2) {
            String str = LOG_TAG;
            str.getClass();
            trackerInterface.trackAndLogException(str, "action", "system", Labels.System.UTIL, "Exception while sending SMS", e2);
        }
    }
}
