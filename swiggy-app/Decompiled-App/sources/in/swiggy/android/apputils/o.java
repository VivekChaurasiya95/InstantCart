package in.swiggy.android.apputils;

import android.content.SharedPreferences;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SharedPreferences f30378a;
    public final Lazy b;

    public o(SharedPreferences sharedPreferences) {
        sharedPreferences.getClass();
        this.f30378a = sharedPreferences;
        this.b = LazyKt.lazy(new com.moengage.core.internal.data.reports.l(this, 15));
    }

    public final String a(String str) {
        String host;
        String str2;
        str.getClass();
        HttpUrl httpUrl = HttpUrl.INSTANCE.parse(str);
        if (httpUrl != null && (host = httpUrl.getHost()) != null) {
            Lazy lazy = this.b;
            String str3 = (String) lazy.getF87262a();
            if (str3 != null && (str2 = (String) lazy.getF87262a()) != null && str2.length() != 0 && host.length() != 0) {
                Locale locale = Locale.getDefault();
                locale.getClass();
                String lowerCase = host.toLowerCase(locale);
                lowerCase.getClass();
                if (lowerCase.equals("res.cloudinary.com") && !host.equalsIgnoreCase((String) lazy.getF87262a())) {
                    return kotlin.text.x.t(str, host, str3, false);
                }
            }
        }
        return str;
    }
}
