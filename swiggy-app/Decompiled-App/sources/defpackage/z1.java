package defpackage;

import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.Configuration;
import android.media.RingtoneManager;
import android.net.Uri;
import com.bureau.devicefingerprint.tools.ExceptionSafeExecutorKt;
import java.util.Locale;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes4.dex */
public final class z1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RingtoneManager f91182a;
    public final AssetManager b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Configuration f91183c;

    public z1(Context context) {
        context.getClass();
        this.f91182a = new RingtoneManager(context);
        AssetManager assets = context.getAssets();
        assets.getClass();
        this.b = assets;
        Configuration configuration = context.getResources().getConfiguration();
        configuration.getClass();
        this.f91183c = configuration;
    }

    public static String a() {
        try {
            String language = Locale.getDefault().getLanguage();
            language.getClass();
            return language;
        } catch (Throwable th) {
            ExceptionSafeExecutorKt.logError(th);
            return "";
        }
    }

    public static String e() {
        try {
            String displayName = TimeZone.getDefault().getDisplayName();
            displayName.getClass();
            return displayName;
        } catch (Throwable th) {
            ExceptionSafeExecutorKt.logError(th);
            return "";
        }
    }

    public final String[] b() {
        String[] strArr = new String[0];
        try {
            String[] locales = this.b.getLocales();
            locales.getClass();
            return locales;
        } catch (Throwable th) {
            ExceptionSafeExecutorKt.logError(th);
            return strArr;
        }
    }

    public final String c() {
        try {
            String country = this.f91183c.locale.getCountry();
            country.getClass();
            return country;
        } catch (Throwable th) {
            ExceptionSafeExecutorKt.logError(th);
            return "";
        }
    }

    public final String d() {
        String string;
        try {
            Uri ringtoneUri = this.f91182a.getRingtoneUri(0);
            return (ringtoneUri == null || (string = ringtoneUri.toString()) == null) ? "" : string;
        } catch (Throwable th) {
            ExceptionSafeExecutorKt.logError(th);
            return "";
        }
    }
}
