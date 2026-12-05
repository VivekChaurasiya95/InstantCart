package com.google.android.gms.common.api.internal;

import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.Status;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class v0 extends j0 {
    public final x b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.android.gms.tasks.i f20670c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final u f20671d;

    public v0(int i2, x xVar, com.google.android.gms.tasks.i iVar, u uVar) {
        super(i2);
        this.f20670c = iVar;
        this.b = xVar;
        this.f20671d = uVar;
        if (i2 == 2 && xVar.shouldAutoResolveMissingFeatures()) {
            com.google.gson.internal.c.t("Best-effort write calls cannot pass methods that should auto-resolve missing features.");
            throw null;
        }
    }

    @Override // com.google.android.gms.common.api.internal.w0
    public final void a(Status status) {
        this.f20670c.c(this.f20671d.getException(status));
    }

    @Override // com.google.android.gms.common.api.internal.w0
    public final void b(Exception exc) {
        this.f20670c.c(exc);
    }

    @Override // com.google.android.gms.common.api.internal.w0
    public final void c(androidx.work.impl.model.c cVar, boolean z) {
        Boolean boolValueOf = Boolean.valueOf(z);
        Map map = (Map) cVar.b;
        com.google.android.gms.tasks.i iVar = this.f20670c;
        map.put(iVar, boolValueOf);
        iVar.f21802a.addOnCompleteListener(new androidx.work.impl.model.e(cVar, iVar));
    }

    @Override // com.google.android.gms.common.api.internal.w0
    public final void d(c0 c0Var) throws DeadObjectException {
        com.google.android.gms.tasks.i iVar = this.f20670c;
        try {
            this.b.doExecute(c0Var.b, iVar);
        } catch (DeadObjectException e2) {
            throw e2;
        } catch (RemoteException e3) {
            a(w0.e(e3));
        } catch (RuntimeException e4) {
            iVar.c(e4);
        }
    }

    @Override // com.google.android.gms.common.api.internal.j0
    public final Feature[] f(c0 c0Var) {
        return this.b.zaa();
    }

    @Override // com.google.android.gms.common.api.internal.j0
    public final boolean g(c0 c0Var) {
        return this.b.shouldAutoResolveMissingFeatures();
    }
}
