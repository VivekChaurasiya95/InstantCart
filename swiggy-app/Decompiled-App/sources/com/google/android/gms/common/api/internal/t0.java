package com.google.android.gms.common.api.internal;

import android.os.DeadObjectException;
import com.google.android.gms.common.api.Status;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class t0 extends w0 {
    public final d b;

    public t0(int i2, d dVar) {
        super(i2);
        com.google.android.gms.common.internal.c0.j(dVar, "Null methods are not runnable.");
        this.b = dVar;
    }

    @Override // com.google.android.gms.common.api.internal.w0
    public final void a(Status status) {
        try {
            this.b.setFailedResult(status);
        } catch (IllegalStateException e2) {
            LogInstrumentation.w("ApiCallRunner", "Exception reporting failure", e2);
        }
    }

    @Override // com.google.android.gms.common.api.internal.w0
    public final void b(Exception exc) {
        String simpleName = exc.getClass().getSimpleName();
        String localizedMessage = exc.getLocalizedMessage();
        try {
            this.b.setFailedResult(new Status(10, defpackage.w.p(new StringBuilder(simpleName.length() + 2 + String.valueOf(localizedMessage).length()), simpleName, ComposeSessionReplayConstants.Formats.COLON_SPACE, localizedMessage), null, null));
        } catch (IllegalStateException e2) {
            LogInstrumentation.w("ApiCallRunner", "Exception reporting failure", e2);
        }
    }

    @Override // com.google.android.gms.common.api.internal.w0
    public final void c(androidx.work.impl.model.c cVar, boolean z) {
        Boolean boolValueOf = Boolean.valueOf(z);
        Map map = (Map) cVar.f12620a;
        d dVar = this.b;
        map.put(dVar, boolValueOf);
        dVar.addStatusListener(new z0(cVar, dVar));
    }

    @Override // com.google.android.gms.common.api.internal.w0
    public final void d(c0 c0Var) throws DeadObjectException {
        try {
            this.b.run(c0Var.b);
        } catch (RuntimeException e2) {
            b(e2);
        }
    }
}
