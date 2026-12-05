package com.amazon.android.apay.commonlibrary.commonlib.utils;

import android.app.Activity;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import com.amazon.android.apay.commonlibrary.interfaces.model.AppDetails;
import com.newrelic.agent.android.util.Streams;
import in.juspay.hyper.constants.LogCategory;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.b0;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: renamed from: com.amazon.android.apay.commonlibrary.commonlib.utils.a, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001c\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t¨\u0006\n"}, d2 = {"Lcom/amazon/android/apay/commonlibrary/commonlib/utils/DeviceUtil;", "", "()V", "getDeviceAppsList", "", "Lcom/amazon/android/apay/commonlibrary/interfaces/model/AppDetails;", LogCategory.CONTEXT, "Landroid/content/Context;", "intent", "Landroid/content/Intent;", "KuberAndroidSDKCommonLibrary_release"}, k = 1, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class DeviceUtil {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final DeviceUtil f14636a = new DeviceUtil();

    public static ArrayList a(Activity activity, Intent intent) throws PackageManager.NameNotFoundException {
        activity.getClass();
        intent.getClass();
        List<ResolveInfo> listQueryIntentActivities = activity.getPackageManager().queryIntentActivities(intent, Streams.DEFAULT_BUFFER_SIZE);
        listQueryIntentActivities.getClass();
        ArrayList arrayList = new ArrayList(b0.q(listQueryIntentActivities, 10));
        for (ResolveInfo resolveInfo : listQueryIntentActivities) {
            String str = resolveInfo.activityInfo.packageName;
            PackageInfo packageInfo = activity.getPackageManager().getPackageInfo(str, 0);
            ApplicationInfo applicationInfo = resolveInfo.activityInfo.applicationInfo;
            str.getClass();
            arrayList.add(new AppDetails(str, activity.getPackageManager().getApplicationLabel(applicationInfo).toString(), packageInfo.versionName.toString()));
        }
        return arrayList;
    }
}
