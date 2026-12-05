package com.mixpanel.android.mpmetrics;

import android.content.Context;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.net.URL;
import java.util.HashMap;

/* JADX INFO: loaded from: classes4.dex */
public final class i {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final HashMap f23509e = new HashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile androidx.navigation.i f23510a;
    public final h b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f23511c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final o f23512d;

    public i(Context context, o oVar) {
        this.f23511c = context;
        this.f23512d = oVar;
        oVar.getClass();
        this.b = new h(this);
        androidx.navigation.i iVarC = c();
        iVarC.getClass();
        new Thread(new com.appsflyer.internal.i(iVarC, 16)).start();
    }

    public static void a(i iVar, String str) {
        iVar.getClass();
        coil3.svg.internal.a.Z("MixpanelAPI.Messages", str + " (Thread " + Thread.currentThread().getId() + ")");
    }

    public static void b(i iVar, String str, Exception exc) {
        StringBuilder sbZ = androidx.camera.camera2.internal.l.z(str, " (Thread ");
        sbZ.append(Thread.currentThread().getId());
        sbZ.append(")");
        String string = sbZ.toString();
        if (coil3.svg.internal.a.P(2)) {
            LogInstrumentation.v("MixpanelAPI.Messages", string, exc);
        }
    }

    public final androidx.navigation.i c() {
        String host;
        if (this.f23510a == null) {
            String str = this.f23512d.f23538i;
            try {
                host = new URL(str).getHost();
            } catch (Exception e2) {
                coil3.svg.internal.a.x("MixpanelAPI.Messages", "Could not extract host from URL " + str + ". Using default host instead.", e2);
                host = "api.mixpanel.com";
            }
            o oVar = this.f23512d;
            this.f23510a = new androidx.navigation.i(oVar.o, oVar.t, host);
        } else {
            this.f23510a.f10993c = this.f23512d.t;
        }
        return this.f23510a;
    }
}
