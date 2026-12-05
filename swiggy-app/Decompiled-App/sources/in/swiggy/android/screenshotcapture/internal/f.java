package in.swiggy.android.screenshotcapture.internal;

import android.app.Application;
import android.content.SharedPreferences;
import defpackage.w;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import kotlin.text.StringsKt;
import kotlin.text.b0;
import kotlin.text.x;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SharedPreferences f63099a;
    public final Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final SimpleDateFormat f63100c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.nux.feature.fraudDetection.a f63101d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.nux.feature.fraudDetection.a f63102e;

    public f(Application application) {
        application.getClass();
        SharedPreferences sharedPreferences = application.getSharedPreferences("screenshot_capture_daily_quota", 0);
        sharedPreferences.getClass();
        this.f63099a = sharedPreferences;
        this.b = new Object();
        this.f63100c = new SimpleDateFormat("yyyyMMdd", Locale.US);
        this.f63101d = new in.swiggy.android.nux.feature.fraudDetection.a(17);
        this.f63102e = new in.swiggy.android.nux.feature.fraudDetection.a(18);
    }

    public static boolean a(String str, String str2) {
        if (x.x(str, "sample_", false)) {
            return str.equals("sample_" + str2);
        }
        if (x.x(str, "count_", false)) {
            String strX = StringsKt.X(str, "count_");
            String strI = b0.I(8, strX);
            if (strI.length() == 8 && strI.equals(str2) && (strX.length() == 8 || strX.charAt(8) == '_')) {
                return true;
            }
        }
        return false;
    }

    public final void b(String str) {
        str.getClass();
        synchronized (this.b) {
            String strConcat = "count_".concat(c());
            String strD = d(str);
            this.f63099a.edit().putInt(strConcat, this.f63099a.getInt(strConcat, 0) + 1).putInt(strD, this.f63099a.getInt(strD, 0) + 1).apply();
        }
    }

    public final String c() {
        String str = this.f63100c.format(new Date(((Number) this.f63102e.invoke()).longValue()));
        str.getClass();
        return str;
    }

    public final String d(String str) {
        str.getClass();
        Locale locale = Locale.US;
        locale.getClass();
        String lowerCase = str.toLowerCase(locale);
        lowerCase.getClass();
        String string = StringsKt.u0(lowerCase).toString();
        if (StringsKt.T(string) || string.equals("na")) {
            string = null;
        }
        if (string == null) {
            string = "unknown";
        }
        return w.n("count_", c(), "_", string);
    }
}
