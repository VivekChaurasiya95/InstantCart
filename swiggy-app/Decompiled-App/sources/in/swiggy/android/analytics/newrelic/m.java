package in.swiggy.android.analytics.newrelic;

import android.content.Context;
import com.bumptech.glide.manager.q;
import com.facebook.network.connectionclass.ConnectionQuality;
import com.newrelic.agent.android.NewRelic;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public abstract class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f30107a;
    public static boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static WeakReference f30108c = new WeakReference(null);

    public static boolean a() {
        return f30108c.get() != null && b;
    }

    public static final void b(String str, String str2) {
        if (a()) {
            try {
                NewRelic.setAttribute(str, str2);
            } catch (Throwable unused) {
            }
        }
    }

    public static void c() {
        if (a()) {
            try {
                ConnectionQuality connectionQualityC = q.d().c((Context) f30108c.get());
                NewRelic.setAttribute("swiggy_connection_quality", connectionQualityC != null ? connectionQualityC.name() : "");
                NewRelic.setAttribute("swiggy_connection_type", kotlin.jvm.internal.m.z((Context) f30108c.get()));
            } catch (Throwable unused) {
            }
        }
    }
}
