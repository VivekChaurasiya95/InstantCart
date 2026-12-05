package com.amazon.android.apay.commonlibrary.commonlib.manager;

import android.content.Context;
import android.content.res.AssetManager;
import androidx.camera.camera2.internal.compat.g;
import com.amazon.android.apay.commonlibrary.commonlib.utils.RemoteConfigurationManagerUtils;
import com.amazonaws.mobileconnectors.remoteconfiguration.Configuration;
import i.c;
import in.juspay.hyper.constants.LogCategory;
import in.juspay.hypersdk.core.PaymentConstants;
import java.util.Scanner;
import java.util.concurrent.Executors;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0002J\u0016\u0010\t\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bJ\u0018\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b¨\u0006\f"}, d2 = {"Lcom/amazon/android/apay/commonlibrary/commonlib/manager/AppConfigManager;", "", "()V", "arcusInitialization", "", LogCategory.CONTEXT, "Landroid/content/Context;", PaymentConstants.MERCHANT_ID_CAMEL, "", "createArcusConnection", "getConfigData", "Lorg/json/JSONObject;", "KuberAndroidSDKCommonLibrary_release"}, k = 1, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class AppConfigManager {
    public static final void a(AppConfigManager appConfigManager, Context context, String str) {
        appConfigManager.getClass();
        context.getClass();
        str.getClass();
        try {
            RemoteConfigurationManagerUtils.f14638a.getClass();
            RemoteConfigurationManagerUtils.a(context, str).sync(new c(context));
        } catch (Exception e2) {
            e2.getMessage();
        }
    }

    public final void createArcusConnection(@NotNull Context context, @NotNull String merchantId) {
        context.getClass();
        merchantId.getClass();
        Executors.newSingleThreadExecutor().submit(new g(13, this, context, merchantId));
    }

    @NotNull
    public final JSONObject getConfigData(@NotNull Context context, String merchantId) {
        String next;
        context.getClass();
        RemoteConfigurationManagerUtils.f14638a.getClass();
        Configuration configurationOpenConfiguration = RemoteConfigurationManagerUtils.a(context, merchantId).openConfiguration();
        JSONObject asJsonObject = configurationOpenConfiguration != null ? configurationOpenConfiguration.getAsJsonObject() : null;
        if (asJsonObject != null) {
            return asJsonObject;
        }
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
            return new JSONObject(next);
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
