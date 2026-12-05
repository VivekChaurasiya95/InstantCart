package in.swiggy.swiggylytics.core.utils;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.ToNumberPolicy;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.util.Timer;

/* JADX INFO: loaded from: classes3.dex */
@Instrumented
public class NetworkUtils {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f85714a;
    public static Gson b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static Timer f85715c;

    public static Gson a() {
        if (b == null) {
            b = new GsonBuilder().setObjectToNumberStrategy(ToNumberPolicy.LONG_OR_DOUBLE).create();
        }
        return b;
    }
}
