package com.google.android.gms.common;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.text.TextUtils;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import in.juspay.airborne.ota.Constants;

/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f20695a;
    public static final d b;

    static {
        int i2 = e.f20708e;
        f20695a = 12451000;
        b = new d();
    }

    public static int a(Context context) {
        int i2 = e.f20708e;
        try {
            return context.getPackageManager().getPackageInfo("com.google.android.gms", 0).versionCode;
        } catch (PackageManager.NameNotFoundException unused) {
            LogInstrumentation.w("GooglePlayServicesUtil", "Google Play services is missing.");
            return 0;
        }
    }

    public static void d(Context context) throws GooglePlayServicesRepairableException, GooglePlayServicesNotAvailableException {
        int i2 = e.f20708e;
        d dVar = b;
        int iC = dVar.c(context, 11925000);
        if (iC != 0) {
            Intent intentB = dVar.b(context, iC, "e");
            StringBuilder sb = new StringBuilder(String.valueOf(iC).length() + 46);
            sb.append("GooglePlayServices not available due to error ");
            sb.append(iC);
            LogInstrumentation.e("GooglePlayServicesUtil", sb.toString());
            if (intentB != null) {
                throw new GooglePlayServicesRepairableException("Google Play Services not available");
            }
            throw new GooglePlayServicesNotAvailableException(iC);
        }
    }

    public Intent b(Context context, int i2, String str) {
        if (i2 != 1 && i2 != 2) {
            if (i2 != 3) {
                return null;
            }
            Uri uriFromParts = Uri.fromParts(Constants.PACKAGE_DIR_NAME, "com.google.android.gms", null);
            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(uriFromParts);
            return intent;
        }
        if (context != null && com.google.android.gms.dynamite.f.y0(context)) {
            Intent intent2 = new Intent("com.google.android.clockwork.home.UPDATE_ANDROID_WEAR_ACTION");
            intent2.setPackage("com.google.android.wearable.app");
            return intent2;
        }
        StringBuilder sb = new StringBuilder("gcore_");
        sb.append(f20695a);
        sb.append("-");
        if (!TextUtils.isEmpty(str)) {
            sb.append(str);
        }
        sb.append("-");
        if (context != null) {
            sb.append(context.getPackageName());
        }
        sb.append("-");
        if (context != null) {
            try {
                sb.append(com.google.android.gms.common.wrappers.c.a(context).c(0, context.getPackageName()).versionCode);
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
        String string = sb.toString();
        Intent intent3 = new Intent("android.intent.action.VIEW");
        Uri.Builder builderAppendQueryParameter = Uri.parse("market://details").buildUpon().appendQueryParameter("id", "com.google.android.gms");
        if (!TextUtils.isEmpty(string)) {
            builderAppendQueryParameter.appendQueryParameter("pcampaignid", string);
        }
        intent3.setData(builderAppendQueryParameter.build());
        intent3.setPackage("com.android.vending");
        intent3.addFlags(524288);
        return intent3;
    }

    public int c(Context context, int i2) {
        int iB = e.b(context, i2);
        boolean zC = true;
        if (iB != 18) {
            zC = iB == 1 ? e.c(context) : false;
        }
        if (zC) {
            return 18;
        }
        return iB;
    }
}
