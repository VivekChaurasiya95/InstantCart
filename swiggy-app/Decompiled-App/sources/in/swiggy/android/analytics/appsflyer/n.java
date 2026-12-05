package in.swiggy.android.analytics.appsflyer;

import android.content.Context;
import com.appsflyer.AFLogger;
import com.appsflyer.AppsFlyerConversionListener;
import com.appsflyer.AppsFlyerLib;

/* JADX INFO: loaded from: classes.dex */
public abstract class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static AppsFlyerLib f29973a;

    public static AppsFlyerLib a(Context context, in.swiggy.android.dependencyconfig.a aVar, boolean z, AppsFlyerConversionListener appsFlyerConversionListener) {
        if (f29973a == null && aVar.b() && f29973a == null) {
            if (appsFlyerConversionListener == null) {
                appsFlyerConversionListener = new m();
            }
            AppsFlyerLib appsFlyerLibInit = AppsFlyerLib.getInstance().init("xQKNGNLUmHLZPzwfpj6zUX", appsFlyerConversionListener, context.getApplicationContext());
            f29973a = appsFlyerLibInit;
            if (z) {
                appsFlyerLibInit.setDebugLog(true);
                f29973a.setLogLevel(AFLogger.LogLevel.VERBOSE);
            }
            f29973a.start(context.getApplicationContext());
        }
        return f29973a;
    }
}
