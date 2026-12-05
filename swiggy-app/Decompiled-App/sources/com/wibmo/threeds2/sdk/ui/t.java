package com.wibmo.threeds2.sdk.ui;

import android.app.Activity;
import android.content.Context;
import android.content.res.AssetManager;
import android.graphics.Typeface;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Handler;
import android.view.WindowManager;
import com.wibmo.threeds2.sdk.cfg.UiCustomization;
import java.io.PrintWriter;
import java.io.StringWriter;

/* JADX INFO: loaded from: classes5.dex */
public abstract class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Handler f27274a = null;
    public static boolean b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static float f27275c;

    public static int a(Context context, int i2) {
        if (!b) {
            f27275c = context.getResources().getDisplayMetrics().densityDpi / 160.0f;
            b = true;
        }
        return (int) (((double) (i2 * f27275c)) + 0.5d);
    }

    public static Typeface b(ChallengeNativeActivity challengeNativeActivity, String str, int i2) {
        try {
            if (str.isEmpty()) {
                return Typeface.create(challengeNativeActivity.getString(com.wibmo.threeds2.sdk.h.avenirNextFontName), i2);
            }
            AssetManager assets = challengeNativeActivity.getAssets();
            if (str.contains("assets/")) {
                str = str.substring(7);
            }
            return Typeface.createFromAsset(assets, str);
        } catch (Exception unused) {
            return Typeface.create(challengeNativeActivity.getString(com.wibmo.threeds2.sdk.h.avenirNextFontName), i2);
        }
    }

    public static Typeface c(ChallengeNativeActivity challengeNativeActivity, String str, int i2, String str2) {
        try {
            if (UiCustomization.FontType.ROBOTO_REGULAR.name().equals(str)) {
                return Typeface.create(str, i2);
            }
            if (UiCustomization.FontType.ROBOTO_MEDIUM.name().equals(str)) {
                return Typeface.create(str, i2);
            }
            if (str2.isEmpty()) {
                return Typeface.create(str, i2);
            }
            AssetManager assets = challengeNativeActivity.getAssets();
            if (str2.contains("assets/")) {
                str2 = str2.substring(7);
            }
            return Typeface.createFromAsset(assets, str2);
        } catch (Exception unused) {
            return Typeface.create(str, i2);
        }
    }

    public static String d(String str, String str2) {
        if (UiCustomization.ButtonTextTransformType.UPPER_CASE.name().equals(str)) {
            return str2.toUpperCase();
        }
        if (!UiCustomization.ButtonTextTransformType.LOWER_CASE.name().equals(str)) {
            return str2;
        }
        return str2.substring(0, 1).toUpperCase() + str2.substring(1).toLowerCase();
    }

    public static String e(Throwable th) {
        StringWriter stringWriter = new StringWriter();
        th.printStackTrace(new PrintWriter(stringWriter));
        return stringWriter.toString();
    }

    public static void f(q qVar) {
        try {
            if (qVar.getWindow().getDecorView().getRootView().isShown()) {
                qVar.dismiss();
            }
        } catch (WindowManager.BadTokenException | IllegalArgumentException e2) {
            e2.getMessage();
        }
    }

    public static void g(r rVar) {
        try {
            if (rVar.getWindow().getDecorView().getRootView().isShown()) {
                rVar.dismiss();
            }
        } catch (WindowManager.BadTokenException | IllegalArgumentException e2) {
            e2.getMessage();
        }
    }

    public static boolean h(Activity activity) {
        ConnectivityManager connectivityManager = (ConnectivityManager) activity.getSystemService("connectivity");
        NetworkInfo activeNetworkInfo = connectivityManager != null ? connectivityManager.getActiveNetworkInfo() : null;
        return activeNetworkInfo != null && activeNetworkInfo.isConnected();
    }

    public static void i(String str) {
        if (str.length() > 4000) {
            int length = str.length() / 4000;
            int i2 = 0;
            while (i2 <= length) {
                int i3 = i2 + 1;
                int i4 = i3 * 4000;
                if (i4 >= str.length()) {
                    str.substring(i2 * 4000);
                } else {
                    str.substring(i2 * 4000, i4);
                }
                i2 = i3;
            }
        }
    }
}
