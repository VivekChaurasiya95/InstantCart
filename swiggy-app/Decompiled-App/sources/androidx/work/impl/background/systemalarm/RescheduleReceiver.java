package androidx.work.impl.background.systemalarm;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import androidx.work.impl.q;
import androidx.work.r;

/* JADX INFO: loaded from: classes.dex */
public class RescheduleReceiver extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f12449a = r.g("RescheduleReceiver");

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        r.e().a(f12449a, "Received intent " + intent);
        try {
            q qVarE = q.e(context);
            BroadcastReceiver.PendingResult pendingResultGoAsync = goAsync();
            qVarE.getClass();
            synchronized (q.o) {
                try {
                    BroadcastReceiver.PendingResult pendingResult = qVarE.f12707i;
                    if (pendingResult != null) {
                        pendingResult.finish();
                    }
                    qVarE.f12707i = pendingResultGoAsync;
                    if (qVarE.f12706h) {
                        pendingResultGoAsync.finish();
                        qVarE.f12707i = null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (IllegalStateException e2) {
            r.e().d(f12449a, "Cannot reschedule jobs. WorkManager needs to be initialized via a ContentProvider#onCreate() or an Application#onCreate().", e2);
        }
    }
}
