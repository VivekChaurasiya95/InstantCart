package com.google.mlkit.common.sdkinternal;

import android.content.Context;
import android.content.pm.PackageManager;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.k;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class CommonUtils {
    private static final k zza = new k("CommonUtils", "");

    private CommonUtils() {
    }

    @NonNull
    public static String getAppVersion(@NonNull Context context) {
        try {
            return String.valueOf(context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode);
        } catch (PackageManager.NameNotFoundException e2) {
            zza.b("CommonUtils", "Exception thrown when trying to get app version ".concat(e2.toString()));
            return "";
        }
    }

    @NonNull
    public static String languageTagFromLocale(@NonNull Locale locale) {
        return locale.toLanguageTag();
    }
}
