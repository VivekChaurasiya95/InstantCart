package androidx.profileinstaller;

import android.content.Context;
import com.amazon.android.apay.commonlibrary.commonlib.manager.BoundServiceManager;
import com.moengage.core.internal.data.reports.ReportSyncTriggerPoint;
import com.moengage.core.internal.data.reports.r;
import com.moengage.core.internal.lifecycle.m;
import com.moengage.core.internal.model.t;
import com.moengage.core.internal.push.PushManager;
import com.moengage.core.internal.push.base.PushBaseHandler;
import com.moengage.core.internal.push.fcm.FcmHandler;
import com.moengage.core.internal.push.pushamp.PushAmpHandler;
import com.moengage.core.internal.push.pushkit.PushKitHandler;
import com.moengage.core.internal.q;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11328a;
    public final /* synthetic */ Context b;

    public /* synthetic */ f(Context context, int i2) {
        this.f11328a = i2;
        this.b = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f11328a;
        int i3 = 1;
        Context context = this.b;
        switch (i2) {
            case 0:
                new ThreadPoolExecutor(0, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue()).execute(new f(context, i3));
                return;
            case 1:
                d.b(context, new androidx.arch.core.executor.a(1), d.f11326a, false);
                return;
            case 2:
                new BoundServiceManager().createBoundServiceConnection(context);
                return;
            case 3:
                try {
                    Lazy lazy = com.moengage.core.internal.logger.g.f24176c;
                    com.moengage.firebase.a.q(0, null, null, new com.moengage.core.internal.data.reports.h(3), 7);
                    ScheduledExecutorService scheduledExecutorService = r.f24046a;
                    Map map = q.b;
                    map.getClass();
                    Iterator it = map.values().iterator();
                    while (it.hasNext()) {
                        r.b(context, (t) it.next(), ReportSyncTriggerPoint.APP_FOREGROUND_PERIODIC_FLUSH, true);
                    }
                    return;
                } catch (Throwable th) {
                    Lazy lazy2 = com.moengage.core.internal.logger.g.f24176c;
                    com.moengage.firebase.a.q(1, th, null, new com.moengage.core.internal.data.reports.h(9), 4);
                    return;
                }
            default:
                synchronized (m.f24170e) {
                    try {
                        if (com.google.android.play.core.appupdate.b.b) {
                            Lazy lazy3 = com.moengage.core.internal.logger.g.f24176c;
                            com.moengage.firebase.a.q(0, null, null, new com.moengage.core.internal.lifecycle.f(13), 7);
                            r.f(context);
                            try {
                                PushBaseHandler pushBaseHandler = PushManager.f24487a;
                                if (pushBaseHandler != null) {
                                    pushBaseHandler.onAppOpen(context);
                                }
                                FcmHandler fcmHandler = PushManager.b;
                                if (fcmHandler != null) {
                                    fcmHandler.registerForPushToken(context);
                                }
                                PushKitHandler pushKitHandler = (PushKitHandler) PushManager.f24488c.getF87262a();
                                if (pushKitHandler != null) {
                                    pushKitHandler.onAppOpen(context);
                                }
                            } catch (Throwable th2) {
                                Lazy lazy4 = com.moengage.core.internal.logger.g.f24176c;
                                com.moengage.firebase.a.q(1, th2, null, new com.moengage.core.internal.notifier.action.b(14), 4);
                            }
                            int i4 = com.moengage.core.internal.inapp.a.f24128a;
                            FcmHandler fcmHandler2 = PushManager.b;
                            if (fcmHandler2 != null) {
                                fcmHandler2.setupOnAppForeground(context);
                            }
                            PushAmpHandler pushAmpHandler = com.moengage.core.internal.push.pushamp.a.f24489a;
                            if (pushAmpHandler != null) {
                                pushAmpHandler.setupOnAppForeground(context);
                            }
                            com.moengage.core.internal.cards.a.a();
                            if (com.moengage.core.internal.rtt.a.f24562a.getF87262a() != null) {
                                throw new ClassCastException();
                            }
                            Lazy lazy5 = com.moengage.core.internal.logger.g.f24176c;
                            com.moengage.firebase.a.q(0, null, null, new com.moengage.core.internal.lifecycle.f(14), 7);
                        }
                    } catch (Throwable th3) {
                        throw th3;
                    }
                    break;
                }
                return;
        }
    }
}
