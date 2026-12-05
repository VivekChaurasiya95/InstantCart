package com.amazon.android.apay.commonlibrary.commonlib.utils;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.AssetManager;
import android.os.Build;
import androidx.browser.customtabs.d;
import com.amazonaws.mobileconnectors.remoteconfiguration.RemoteConfigurationManager;
import com.payu.threeDS2.constants.LoggingConstants;
import in.juspay.hyper.constants.LogCategory;
import in.juspay.hypersdk.core.PaymentConstants;
import java.util.Scanner;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.amazon.android.apay.commonlibrary.commonlib.utils.c, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001a\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0002J\u0018\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0004H\u0002J\u0018\u0010\u000f\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0004J\u0016\u0010\u0010\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u0013J\u000e\u0010\u0014\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\rJ\u001e\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u0004J \u0010\u001a\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u0004H\u0002JE\u0010\u001b\u001a\u00020\n2\u0006\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u001f2\b\u0010!\u001a\u0004\u0018\u00010\u001f2\b\u0010\"\u001a\u0004\u0018\u00010\u001f2\u0006\u0010\u000e\u001a\u00020\u0004H\u0002¢\u0006\u0002\u0010#J\u0018\u0010$\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0004H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lcom/amazon/android/apay/commonlibrary/commonlib/utils/RemoteConfigurationManagerUtils;", "", "()V", "DELIMITER", "", "addAttributes", "", "currentManager", "Lcom/amazonaws/mobileconnectors/remoteconfiguration/RemoteConfigurationManager;", "appConfigAttributes", "Lcom/amazon/android/apay/commonlibrary/interfaces/model/AppConfigAttributes;", "buildAppConfigAttributes", LogCategory.CONTEXT, "Landroid/content/Context;", PaymentConstants.MERCHANT_ID_CAMEL, "createDecoratedConfigurationManager", "defaultConfig", "Lorg/json/JSONObject;", "appConfigRequestMetaData", "Lcom/amazon/android/apay/commonlibrary/interfaces/model/AppConfigRequestMetaData;", "fetchFromSharedPreferences", "readJsonFile", "assetManager", "Landroid/content/res/AssetManager;", "filename", "encoding", "readTextFile", "updateAppConfigAttributes", "isMshop", "", "majorVersion", "", "releaseNumber", "patchNumber", "flavorNumber", "(ZLjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;)Lcom/amazon/android/apay/commonlibrary/interfaces/model/AppConfigAttributes;", "writeToSharedPreferences", "KuberAndroidSDKCommonLibrary_release"}, k = 1, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class RemoteConfigurationManagerUtils {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final RemoteConfigurationManagerUtils f14638a = new RemoteConfigurationManagerUtils();

    public static RemoteConfigurationManager a(Context context, String str) {
        String next;
        context.getClass();
        RemoteConfigurationManager remoteConfigurationManager = RemoteConfigurationManager.getInstance("arn:aws:remote-config:us-west-2:377838819204:appConfig:a0dfwasf");
        if (remoteConfigurationManager != null) {
            return remoteConfigurationManager;
        }
        if (str == null) {
            SharedPreferences sharedPreferences = context.getSharedPreferences("lpaconfig", 0);
            sharedPreferences.getClass();
            str = sharedPreferences.getString(PaymentConstants.MERCHANT_ID, "ALL");
            str.getClass();
        }
        d dVarA = MshopUtil.a(context);
        boolean z = dVarA.b;
        Integer num = (Integer) dVarA.f896c;
        Integer num2 = (Integer) dVarA.f897d;
        Integer num3 = (Integer) dVarA.f898e;
        Integer num4 = (Integer) dVarA.f899f;
        String str2 = Build.VERSION.RELEASE;
        Integer numValueOf = Integer.valueOf(Build.VERSION.SDK_INT);
        SharedPreferences sharedPreferences2 = context.getSharedPreferences("lpaconfig", 0);
        sharedPreferences2.getClass();
        SharedPreferences.Editor editorEdit = sharedPreferences2.edit();
        editorEdit.putString(PaymentConstants.MERCHANT_ID, str);
        editorEdit.apply();
        RemoteConfigurationManager.Builder builderForAppId = RemoteConfigurationManager.forAppId(context, "arn:aws:remote-config:us-west-2:377838819204:appConfig:a0dfwasf");
        AssetManager assets = context.getApplicationContext().getAssets();
        assets.getClass();
        Scanner scannerUseDelimiter = new Scanner(assets.open("defaultArcusConfig.json"), "UTF-8").useDelimiter("\\A");
        try {
            if (scannerUseDelimiter.hasNext()) {
                next = scannerUseDelimiter.next();
                next.getClass();
            } else {
                next = "";
            }
            scannerUseDelimiter.close();
            RemoteConfigurationManager remoteConfigurationManagerCreateOrGet = builderForAppId.withDefaultConfiguration(new JSONObject(next)).createOrGet();
            remoteConfigurationManagerCreateOrGet.getClass();
            remoteConfigurationManagerCreateOrGet.openAttributes().addAttribute("is_mshop", Boolean.valueOf(z));
            remoteConfigurationManagerCreateOrGet.openAttributes().addAttribute(PaymentConstants.MERCHANT_ID, str);
            remoteConfigurationManagerCreateOrGet.openAttributes().addAttribute("os", LoggingConstants.THREE_DS_ANDROID);
            remoteConfigurationManagerCreateOrGet.openAttributes().addAttribute("os_release_version", str2);
            remoteConfigurationManagerCreateOrGet.openAttributes().addAttribute("os_sdk_version", numValueOf);
            remoteConfigurationManagerCreateOrGet.openAttributes().addAttribute("mshop_major_version", num);
            remoteConfigurationManagerCreateOrGet.openAttributes().addAttribute("mshop_release_version", num2);
            remoteConfigurationManagerCreateOrGet.openAttributes().addAttribute("mshop_patch_version", num3);
            remoteConfigurationManagerCreateOrGet.openAttributes().addAttribute("mshop_flavor_version", num4);
            remoteConfigurationManagerCreateOrGet.openAttributes().addAttribute("super_sdk_version", "L.1.3.8");
            return remoteConfigurationManagerCreateOrGet;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                com.facebook.appevents.c.j(scannerUseDelimiter, th);
                throw th2;
            }
        }
    }
}
