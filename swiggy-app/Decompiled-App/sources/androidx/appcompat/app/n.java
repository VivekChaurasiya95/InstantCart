package androidx.appcompat.app;

import android.content.ComponentName;
import android.content.Context;
import android.os.Build;
import java.lang.ref.WeakReference;
import java.util.concurrent.ScheduledExecutorService;
import kotlin.Lazy;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class n implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f284a;
    public final /* synthetic */ Context b;

    public /* synthetic */ n(Context context, int i2) {
        this.f284a = i2;
        this.b = context;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:42:0x00c0  */
    @Override // java.lang.Runnable
    public final void run() {
        androidx.core.os.i iVar;
        Context context;
        int i2 = this.f284a;
        Object systemService = null;
        Context context2 = this.b;
        switch (i2) {
            case 0:
                int i3 = Build.VERSION.SDK_INT;
                if (i3 >= 33) {
                    ComponentName componentName = new ComponentName(context2, "androidx.appcompat.app.AppLocalesMetadataHolderService");
                    if (context2.getPackageManager().getComponentEnabledSetting(componentName) != 1) {
                        if (i3 >= 33) {
                            androidx.collection.h hVar = t.f314g;
                            hVar.getClass();
                            androidx.collection.f fVar = new androidx.collection.f(hVar);
                            while (fVar.hasNext()) {
                                t tVar = (t) ((WeakReference) fVar.next()).get();
                                if (tVar != null && (context = ((n0) tVar).f286k) != null) {
                                    systemService = context.getSystemService("locale");
                                    if (systemService != null) {
                                        iVar = new androidx.core.os.i(new androidx.core.os.j(p.a(systemService)));
                                    } else {
                                        iVar = androidx.core.os.i.b;
                                    }
                                }
                            }
                            if (systemService != null) {
                                iVar = new androidx.core.os.i(new androidx.core.os.j(p.a(systemService)));
                            } else {
                                iVar = androidx.core.os.i.b;
                            }
                        } else {
                            iVar = t.f310c;
                            if (iVar == null) {
                                iVar = androidx.core.os.i.b;
                            }
                        }
                        if (iVar.f9805a.f9806a.isEmpty()) {
                            String strD = androidx.core.app.g.d(context2);
                            Object systemService2 = context2.getSystemService("locale");
                            if (systemService2 != null) {
                                p.b(systemService2, o.a(strD));
                            }
                        }
                        context2.getPackageManager().setComponentEnabledSetting(componentName, 1, 1);
                    }
                }
                t.f313f = true;
                return;
            case 1:
                synchronized (com.moengage.core.internal.lifecycle.m.f24170e) {
                    if (!com.google.android.play.core.appupdate.b.b) {
                        Lazy lazy = com.moengage.core.internal.logger.g.f24176c;
                        com.moengage.firebase.a.q(0, null, null, new com.moengage.core.internal.lifecycle.j(0), 7);
                        ScheduledExecutorService scheduledExecutorService = com.moengage.core.internal.data.reports.r.f24046a;
                        context2.getClass();
                        try {
                            com.moengage.firebase.a.q(0, null, null, new com.moengage.core.internal.data.reports.h(10), 7);
                            com.moengage.core.internal.data.reports.r.h();
                            com.moengage.core.internal.data.reports.r.b.s(context2);
                        } catch (Throwable th) {
                            Lazy lazy2 = com.moengage.core.internal.logger.g.f24176c;
                            com.moengage.firebase.a.q(1, th, null, new com.moengage.core.internal.data.reports.h(10), 4);
                        }
                        com.moengage.core.internal.lifecycle.m.d(context2);
                        com.moengage.core.internal.lifecycle.m.f(context2);
                        Lazy lazy3 = com.moengage.core.internal.logger.g.f24176c;
                        com.moengage.firebase.a.q(0, null, null, new com.moengage.core.internal.lifecycle.j(1), 7);
                    }
                    break;
                }
                return;
            default:
                Lazy lazy4 = com.moengage.core.internal.logger.g.f24176c;
                com.moengage.firebase.a.q(0, null, null, new com.moengage.core.internal.storage.preference.a(20), 7);
                com.bumptech.glide.d.p0(context2);
                return;
        }
    }
}
