package com.google.android.gms.common.internal;

import android.R;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.text.TextUtils;
import androidx.collection.z0;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.Locale;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes4.dex */
public abstract class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final z0 f20794a = new z0(0);
    public static Locale b;

    public static String a(Context context, int i2) {
        Resources resources = context.getResources();
        switch (i2) {
            case 1:
                return resources.getString(com.google.android.gms.base.b.common_google_play_services_install_title);
            case 2:
                return resources.getString(com.google.android.gms.base.b.common_google_play_services_update_title);
            case 3:
                return resources.getString(com.google.android.gms.base.b.common_google_play_services_enable_title);
            case 4:
            case 6:
            case 18:
                return null;
            case 5:
                LogInstrumentation.e("GoogleApiAvailability", "An invalid account was specified when connecting. Please provide a valid account.");
                return h(context, "common_google_play_services_invalid_account_title");
            case 7:
                LogInstrumentation.e("GoogleApiAvailability", "Network error occurred. Please retry request later.");
                return h(context, "common_google_play_services_network_error_title");
            case 8:
                LogInstrumentation.e("GoogleApiAvailability", "Internal error occurred. Please see logs for detailed information");
                return null;
            case 9:
                LogInstrumentation.e("GoogleApiAvailability", "Google Play services is invalid. Cannot recover.");
                return null;
            case 10:
                LogInstrumentation.e("GoogleApiAvailability", "Developer error occurred. Please see logs for detailed information");
                return null;
            case 11:
                LogInstrumentation.e("GoogleApiAvailability", "The application is not licensed to the user.");
                return null;
            case 12:
            case 13:
            case 14:
            case 15:
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
            default:
                StringBuilder sb = new StringBuilder(String.valueOf(i2).length() + 22);
                sb.append("Unexpected error code ");
                sb.append(i2);
                LogInstrumentation.e("GoogleApiAvailability", sb.toString());
                return null;
            case 16:
                LogInstrumentation.e("GoogleApiAvailability", "One of the API components you attempted to connect to is not available.");
                return null;
            case 17:
                LogInstrumentation.e("GoogleApiAvailability", "The specified account could not be signed in.");
                return h(context, "common_google_play_services_sign_in_failed_title");
            case 20:
                LogInstrumentation.e("GoogleApiAvailability", "The current user profile is restricted and could not use authenticated features.");
                return h(context, "common_google_play_services_restricted_profile_title");
        }
    }

    public static String b(Context context, int i2) {
        String strH = i2 == 6 ? h(context, "common_google_play_services_resolution_required_title") : a(context, i2);
        return strH == null ? context.getResources().getString(com.google.android.gms.base.b.common_google_play_services_notification_ticker) : strH;
    }

    public static String c(Context context, int i2) {
        Resources resources = context.getResources();
        String strF = f(context);
        if (i2 == 1) {
            return resources.getString(com.google.android.gms.base.b.common_google_play_services_install_text, strF);
        }
        if (i2 == 2) {
            return com.google.android.gms.dynamite.f.y0(context) ? resources.getString(com.google.android.gms.base.b.common_google_play_services_wear_update_text) : resources.getString(com.google.android.gms.base.b.common_google_play_services_update_text, strF);
        }
        if (i2 == 3) {
            return resources.getString(com.google.android.gms.base.b.common_google_play_services_enable_text, strF);
        }
        if (i2 == 5) {
            return g(context, "common_google_play_services_invalid_account_text", strF);
        }
        if (i2 == 7) {
            return g(context, "common_google_play_services_network_error_text", strF);
        }
        if (i2 == 9) {
            return resources.getString(com.google.android.gms.base.b.common_google_play_services_unsupported_text, strF);
        }
        if (i2 == 20) {
            return g(context, "common_google_play_services_restricted_profile_text", strF);
        }
        switch (i2) {
            case 16:
                return g(context, "common_google_play_services_api_unavailable_text", strF);
            case 17:
                return g(context, "common_google_play_services_sign_in_failed_text", strF);
            case 18:
                return resources.getString(com.google.android.gms.base.b.common_google_play_services_updating_text, strF);
            default:
                return resources.getString(com.google.android.gms.common.g.common_google_play_services_unknown_issue, strF);
        }
    }

    public static String d(Context context, int i2) {
        return (i2 == 6 || i2 == 19) ? g(context, "common_google_play_services_resolution_required_text", f(context)) : c(context, i2);
    }

    public static String e(Context context, int i2) {
        Resources resources = context.getResources();
        if (i2 == 1) {
            return resources.getString(com.google.android.gms.base.b.common_google_play_services_install_button);
        }
        if (i2 != 2) {
            return i2 != 3 ? resources.getString(R.string.ok) : resources.getString(com.google.android.gms.base.b.common_google_play_services_enable_button);
        }
        return resources.getString(com.google.android.gms.base.b.common_google_play_services_update_button);
    }

    public static String f(Context context) {
        String packageName = context.getPackageName();
        try {
            Context context2 = (Context) com.google.android.gms.common.wrappers.c.a(context).f6878a;
            return context2.getPackageManager().getApplicationLabel(context2.getPackageManager().getApplicationInfo(packageName, 0)).toString();
        } catch (PackageManager.NameNotFoundException | NullPointerException unused) {
            String str = context.getApplicationInfo().name;
            return TextUtils.isEmpty(str) ? packageName : str;
        }
    }

    public static String g(Context context, String str, String str2) {
        Resources resources = context.getResources();
        String strH = h(context, str);
        if (strH == null) {
            strH = resources.getString(com.google.android.gms.common.g.common_google_play_services_unknown_issue);
        }
        return String.format(resources.getConfiguration().locale, strH, str2);
    }

    public static String h(Context context, String str) {
        Resources resourcesForApplication;
        z0 z0Var = f20794a;
        synchronized (z0Var) {
            try {
                Locale localeB = com.facebook.appevents.f.z(context.getResources().getConfiguration()).b(0);
                if (!localeB.equals(b)) {
                    z0Var.clear();
                    b = localeB;
                }
                String str2 = (String) z0Var.get(str);
                if (str2 != null) {
                    return str2;
                }
                int i2 = com.google.android.gms.common.e.f20708e;
                try {
                    resourcesForApplication = context.getPackageManager().getResourcesForApplication("com.google.android.gms");
                } catch (PackageManager.NameNotFoundException unused) {
                    resourcesForApplication = null;
                }
                if (resourcesForApplication != null) {
                    int identifier = resourcesForApplication.getIdentifier(str, "string", "com.google.android.gms");
                    if (identifier == 0) {
                        StringBuilder sb = new StringBuilder(str.length() + 18);
                        sb.append("Missing resource: ");
                        sb.append(str);
                        LogInstrumentation.w("GoogleApiAvailability", sb.toString());
                    } else {
                        String string = resourcesForApplication.getString(identifier);
                        if (!TextUtils.isEmpty(string)) {
                            z0Var.put(str, string);
                            return string;
                        }
                        StringBuilder sb2 = new StringBuilder(str.length() + 20);
                        sb2.append("Got empty resource: ");
                        sb2.append(str);
                        LogInstrumentation.w("GoogleApiAvailability", sb2.toString());
                    }
                }
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
