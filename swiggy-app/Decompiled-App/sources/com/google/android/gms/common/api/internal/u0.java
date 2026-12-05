package com.google.android.gms.common.api.internal;

import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;

/* JADX INFO: loaded from: classes4.dex */
public final class u0 extends j0 {
    public final com.google.android.gms.tasks.i b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f20668c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f20669d;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public u0(m mVar, com.google.android.gms.tasks.i iVar) {
        this(4, iVar);
        this.f20668c = 1;
        this.f20669d = mVar;
    }

    @Override // com.google.android.gms.common.api.internal.w0
    public final void a(Status status) {
        this.b.c(new ApiException(status));
    }

    @Override // com.google.android.gms.common.api.internal.w0
    public final void b(Exception exc) {
        this.b.c(exc);
    }

    @Override // com.google.android.gms.common.api.internal.w0
    public final /* bridge */ /* synthetic */ void c(androidx.work.impl.model.c cVar, boolean z) {
        int i2 = this.f20668c;
    }

    @Override // com.google.android.gms.common.api.internal.w0
    public final void d(c0 c0Var) throws DeadObjectException {
        try {
            j(c0Var);
        } catch (DeadObjectException e2) {
            a(w0.e(e2));
            throw e2;
        } catch (RemoteException e3) {
            a(w0.e(e3));
        } catch (RuntimeException e4) {
            this.b.c(e4);
        }
    }

    @Override // com.google.android.gms.common.api.internal.j0
    public final Feature[] f(c0 c0Var) {
        switch (this.f20668c) {
            default:
            case 0:
                return null;
        }
    }

    @Override // com.google.android.gms.common.api.internal.j0
    public final boolean g(c0 c0Var) {
        int i2 = this.f20668c;
        Object obj = this.f20669d;
        switch (i2) {
            case 0:
                return ((l0) obj).f20646a.b;
            default:
                l0 l0Var = (l0) c0Var.f20610f.get((m) obj);
                return l0Var != null && l0Var.f20646a.b;
        }
    }

    public final void j(c0 c0Var) {
        int i2 = this.f20668c;
        Object obj = this.f20669d;
        com.google.android.gms.tasks.i iVar = this.b;
        switch (i2) {
            case 0:
                l0 l0Var = (l0) obj;
                q qVar = l0Var.f20646a;
                qVar.b(c0Var.b, iVar);
                m mVarB = qVar.f20661a.b();
                if (mVarB != null) {
                    c0Var.f20610f.put(mVarB, l0Var);
                }
                break;
            default:
                l0 l0Var2 = (l0) c0Var.f20610f.remove((m) obj);
                if (l0Var2 == null) {
                    iVar.d(Boolean.FALSE);
                } else {
                    ((s) ((n0) l0Var2.b).b.f19641d).accept(c0Var.b, iVar);
                    l0Var2.f20646a.f20661a.a();
                }
                break;
        }
    }

    public u0(int i2, com.google.android.gms.tasks.i iVar) {
        super(i2);
        this.b = iVar;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public u0(l0 l0Var, com.google.android.gms.tasks.i iVar) {
        this(3, iVar);
        this.f20668c = 0;
        this.f20669d = l0Var;
    }

    private final /* bridge */ /* synthetic */ void h(androidx.work.impl.model.c cVar, boolean z) {
    }

    private final /* bridge */ /* synthetic */ void i(androidx.work.impl.model.c cVar, boolean z) {
    }
}
