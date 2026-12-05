package com.amazon.android.amazonpay.api;

import android.app.Activity;
import androidx.compose.ui.platform.m;
import com.amazon.android.apay.commonlibrary.commonlib.utils.InstrumentUtil;
import com.amazon.android.apay.commonlibrary.interfaces.external.MerchantConstants;
import com.amazon.android.apay.commonlibrary.interfaces.internal.SDKAuthRole;
import com.amazon.android.apay.commonlibrary.interfaces.internal.SDKBrowsingRole;
import com.amazon.android.apay.commonlibrary.interfaces.internal.SDKPaymentMetadataRole;
import com.amazon.android.apay.commonlibrary.interfaces.model.AmazonPayError;
import com.amazon.android.apay.commonlibrary.interfaces.model.AmazonPayTransactionMetadataRequest;
import com.amazon.android.apay.commonlibrary.interfaces.model.AmazonPayTransactionRequest;
import defpackage.w;
import java.util.HashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ExecutorService f14611a = Executors.newFixedThreadPool(2);
    public static String b = "";

    static {
        Runtime.getRuntime().addShutdownHook(new Thread(new m(1)));
    }

    public static final String a(AmazonPayTransactionMetadataRequest amazonPayTransactionMetadataRequest, Activity activity) throws IllegalAccessException, InstantiationException {
        HashMap<String, Object> data = amazonPayTransactionMetadataRequest.getData();
        Object obj = data != null ? data.get(MerchantConstants.MERCHANT_ID) : null;
        String string = obj != null ? obj.toString() : null;
        if (string == null) {
            string = "";
        }
        e(activity, string);
        f14611a.submit(new androidx.core.app.a(activity, 1));
        Object objNewInstance = Class.forName(b(activity, "ApaySDKPaymentMetadataRole", "common")).newInstance();
        objNewInstance.getClass();
        return ((SDKPaymentMetadataRole) objNewInstance).fetchPaymentMetadata(amazonPayTransactionMetadataRequest, activity);
    }

    public static String b(Activity activity, String str, String str2) {
        int identifier = activity.getResources().getIdentifier(str, "string", activity.getPackageName());
        if (identifier == 0) {
            throw new AmazonPayError("SDK_ERROR", w.D("Apay SDK dependency -", str2, " lib not found"));
        }
        String string = activity.getString(identifier);
        string.getClass();
        return string;
    }

    public static final void c(Activity activity, String str) throws IllegalAccessException, InstantiationException {
        String packageName;
        if (!StringsKt.T("A1ARLXJTNUTBI")) {
            packageName = "A1ARLXJTNUTBI";
        } else if (activity.getPackageName() != null) {
            packageName = activity.getPackageName();
            packageName.getClass();
        } else {
            packageName = "UNKNOWN";
        }
        e(activity, packageName);
        Object objNewInstance = Class.forName(b(activity, "ApaySDKAuthRole", "auth")).newInstance();
        objNewInstance.getClass();
        ((SDKAuthRole) objNewInstance).startAuth(null, "A1ARLXJTNUTBI", str, activity, 888);
    }

    public static final void d(AmazonPayTransactionRequest amazonPayTransactionRequest, Activity activity) throws IllegalAccessException, InstantiationException {
        Object packageName;
        HashMap<String, Object> data = amazonPayTransactionRequest.getData();
        if (data == null || (packageName = data.get(MerchantConstants.MERCHANT_ID)) == null) {
            if (activity.getPackageName() != null) {
                packageName = activity.getPackageName();
                packageName.getClass();
            } else {
                packageName = "UNKNOWN";
            }
        }
        e(activity, packageName.toString());
        Object objNewInstance = Class.forName(b(activity, "ApaySDKBrowsingRole", "common")).newInstance();
        objNewInstance.getClass();
        ((SDKBrowsingRole) objNewInstance).startBrowsing(amazonPayTransactionRequest, activity, 999);
    }

    public static void e(Activity activity, String str) {
        if (!StringsKt.T(b) || str == null || str.length() == 0) {
            return;
        }
        InstrumentUtil.initWithReset(activity, str);
        b = str;
    }
}
