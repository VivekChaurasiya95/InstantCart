package com.amazon.android.apay.commonlibrary.browsinglib.manager;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import android.util.Pair;
import com.amazon.android.apay.commonlibrary.browsinglib.activity.BrowsingActivity;
import com.amazon.android.apay.commonlibrary.browsinglib.model.BrowsingRequest;
import com.amazon.android.apay.commonlibrary.commonlib.manager.AppConfigManager;
import com.amazon.android.apay.commonlibrary.commonlib.utils.InstrumentUtil;
import com.amazon.android.apay.commonlibrary.commonlib.utils.MshopUtil;
import com.amazon.android.apay.commonlibrary.interfaces.external.MerchantConstants;
import com.amazon.android.apay.commonlibrary.interfaces.model.AmazonPayTransactionRequest;
import in.juspay.hypersdk.core.PaymentConstants;
import in.swiggy.android.tejas.feature.instamart.pathways.transformer.b;
import java.util.HashMap;
import java.util.Objects;
import java.util.UUID;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class BrowsingManager {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f14619a = UUID.randomUUID().toString();

    public final Intent a(AmazonPayTransactionRequest amazonPayTransactionRequest) {
        Intent intent = new Intent("com.amazon.mShop.kuber.rendering.activity.PaymentRenderingService");
        intent.putExtra(PaymentConstants.URL, amazonPayTransactionRequest.getF14683a());
        intent.putExtra("stitchingId", this.f14619a);
        if (amazonPayTransactionRequest.getData() != null && amazonPayTransactionRequest.getData().containsKey(MerchantConstants.MERCHANT_ID)) {
            intent.putExtra("CLIENT_ID", (String) amazonPayTransactionRequest.getData().get(MerchantConstants.MERCHANT_ID));
        }
        intent.setData(Uri.parse("apay_wallet_intent://pay"));
        return intent;
    }

    public final Intent b(AmazonPayTransactionRequest amazonPayTransactionRequest, Context context) {
        String packageName;
        String f14683a = amazonPayTransactionRequest.getF14683a();
        String str = this.f14619a;
        try {
            Uri uri = Uri.parse(f14683a);
            if (uri.getQueryParameterNames().isEmpty()) {
                f14683a = uri.toString();
            } else {
                f14683a = Uri.parse(f14683a + "&stitchingId=" + str).toString();
            }
        } catch (Exception unused) {
        }
        if (amazonPayTransactionRequest.getData() == null || !amazonPayTransactionRequest.getData().containsKey(MerchantConstants.MERCHANT_ID)) {
            packageName = context.getPackageName() == null ? "UNKNOWN" : context.getPackageName();
        } else {
            packageName = (String) amazonPayTransactionRequest.getData().get(MerchantConstants.MERCHANT_ID);
        }
        BrowsingRequest browsingRequest = new BrowsingRequest(f14683a, str, packageName, (amazonPayTransactionRequest.getData() == null || !amazonPayTransactionRequest.getData().containsKey(MerchantConstants.CUSTOM_TAB_TOOLBAR_COLOR)) ? b.PATHWAY_SCROLL_MASTHEAD_SELECTED_COLOR : (String) amazonPayTransactionRequest.getData().get(MerchantConstants.CUSTOM_TAB_TOOLBAR_COLOR));
        Intent intent = new Intent(context, (Class<?>) BrowsingActivity.class);
        intent.putExtra("BrowsingActivityRequest", browsingRequest);
        return intent;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x004d, code lost:
    
        if (java.lang.Boolean.parseBoolean(r1.getQueryParameter("browserRedirect")) != false) goto L17;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Pair c(AmazonPayTransactionRequest amazonPayTransactionRequest, Context context, String str) {
        Boolean boolValueOf;
        Boolean boolValueOf2;
        Boolean boolValueOf3;
        HashMap<String, Object> data = amazonPayTransactionRequest.getData();
        String str2 = this.f14619a;
        if (data == null || !amazonPayTransactionRequest.getData().containsKey(MerchantConstants.VIEW_TYPE) || !MerchantConstants.VIEW_TYPE_BROWSER.equals(amazonPayTransactionRequest.getData().get(MerchantConstants.VIEW_TYPE))) {
            try {
                Uri uri = Uri.parse(amazonPayTransactionRequest.getF14683a());
                if ("/auth_sp".equals(uri.getPath())) {
                    if (uri.getQueryParameter("browserRedirect") != null) {
                    }
                }
            } catch (Exception unused) {
            }
            try {
                Intent intentA = a(amazonPayTransactionRequest);
                boolean z = false;
                try {
                    PackageManager packageManager = context.getPackageManager();
                    ActivityInfo activityInfoResolveActivityInfo = intentA.resolveActivityInfo(packageManager, 0);
                    if (activityInfoResolveActivityInfo != null) {
                        boolValueOf2 = Boolean.valueOf(MshopUtil.c(packageManager.getPackageInfo(activityInfoResolveActivityInfo.packageName, Build.VERSION.SDK_INT >= 28 ? 134217728 : 64)));
                    } else {
                        boolValueOf2 = Boolean.FALSE;
                    }
                } catch (PackageManager.NameNotFoundException unused2) {
                }
                if (boolValueOf2.booleanValue()) {
                    try {
                        JSONObject configData = new AppConfigManager().getConfigData(context, str);
                        Objects.toString(configData);
                        boolValueOf3 = Boolean.valueOf(configData.getBoolean("isSuperSDKEnabled"));
                    } catch (Exception unused3) {
                        boolValueOf3 = Boolean.TRUE;
                    }
                    if (boolValueOf3.booleanValue()) {
                        z = true;
                    }
                }
                boolValueOf = Boolean.valueOf(z);
                if (z) {
                    InstrumentUtil.addMetricEvent("ArcusConfigTrue", "BrowsingManager", str2);
                } else {
                    InstrumentUtil.addMetricEvent("ArcusConfigFalse", "BrowsingManager", str2);
                }
                if (boolValueOf2.booleanValue()) {
                    InstrumentUtil.addMetricEvent("MshopWalletContainerPresent", "BrowsingManager", str2);
                } else {
                    InstrumentUtil.addMetricEvent("MshopWalletContainerNotPresent", "BrowsingManager", str2);
                }
            } catch (Exception unused4) {
                InstrumentUtil.addMetricEvent("ViewTypeCCTFallbackMshopCheckError", "BrowsingManager", str2);
                boolValueOf = Boolean.FALSE;
            }
            if (!boolValueOf.booleanValue()) {
                InstrumentUtil.addMetricEvent("ViewTypeCCTFallback", "BrowsingManager", str2);
                return new Pair("CCT", b(amazonPayTransactionRequest, context));
            }
            InstrumentUtil.addMetricEvent("ViewTypeAPP", "BrowsingManager", str2);
            Intent intentA2 = a(amazonPayTransactionRequest);
            intentA2.setComponent(new ComponentName("in.amazon.mShop.android.shopping", "com.amazon.mShop.kuber.rendering.activity.KuberRenderingActivity"));
            return new Pair("MSHOP", intentA2);
        }
        InstrumentUtil.addMetricEvent("ViewTypeCCT", "BrowsingManager", str2);
        return new Pair("CCT", b(amazonPayTransactionRequest, context));
    }
}
