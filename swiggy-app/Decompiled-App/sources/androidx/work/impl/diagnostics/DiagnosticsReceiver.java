package androidx.work.impl.diagnostics;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import androidx.work.impl.q;
import androidx.work.impl.workers.DiagnosticsWorker;
import androidx.work.r;
import androidx.work.t;
import androidx.work.u;

/* JADX INFO: loaded from: classes3.dex */
public class DiagnosticsReceiver extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f12576a = r.g("DiagnosticsRcvr");

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if (intent == null) {
            return;
        }
        r rVarE = r.e();
        String str = f12576a;
        rVarE.a(str, "Requesting diagnostics");
        try {
            context.getClass();
            q qVarE = q.e(context);
            qVarE.getClass();
            qVarE.a((u) new t(DiagnosticsWorker.class).b());
        } catch (IllegalStateException e2) {
            r.e().d(str, "WorkManager is not initialized", e2);
        }
    }
}
