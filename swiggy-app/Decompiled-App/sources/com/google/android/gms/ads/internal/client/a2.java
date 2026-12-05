package com.google.android.gms.ads.internal.client;

import android.os.RemoteException;

/* JADX INFO: loaded from: classes4.dex */
public final class a2 extends com.google.android.gms.ads.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f20057a = new Object();
    public com.google.android.gms.ads.b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ b2 f20058c;

    public a2(b2 b2Var) {
        this.f20058c = b2Var;
    }

    @Override // com.google.android.gms.ads.b
    public final void a() {
        synchronized (this.f20057a) {
            try {
                com.google.android.gms.ads.b bVar = this.b;
                if (bVar != null) {
                    bVar.a();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.ads.b
    public final void b() {
        synchronized (this.f20057a) {
            try {
                com.google.android.gms.ads.b bVar = this.b;
                if (bVar != null) {
                    bVar.b();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.ads.b
    public final void c(com.google.android.gms.ads.l lVar) {
        b2 b2Var = this.f20058c;
        com.google.android.gms.ads.w wVar = (com.google.android.gms.ads.w) b2Var.f20063e;
        j0 j0Var = (j0) b2Var.f20069k;
        v1 v1VarZzl = null;
        if (j0Var != null) {
            try {
                v1VarZzl = j0Var.zzl();
            } catch (RemoteException e2) {
                com.google.android.gms.ads.internal.util.client.e.g("#007 Could not call remote method.", e2);
            }
        }
        synchronized (wVar.f20269a) {
            wVar.b = v1VarZzl;
        }
        synchronized (this.f20057a) {
            try {
                com.google.android.gms.ads.b bVar = this.b;
                if (bVar != null) {
                    bVar.c(lVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.ads.b
    public final void d() {
        synchronized (this.f20057a) {
            try {
                com.google.android.gms.ads.b bVar = this.b;
                if (bVar != null) {
                    bVar.d();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.ads.b
    public final void e() {
        b2 b2Var = this.f20058c;
        com.google.android.gms.ads.w wVar = (com.google.android.gms.ads.w) b2Var.f20063e;
        j0 j0Var = (j0) b2Var.f20069k;
        v1 v1VarZzl = null;
        if (j0Var != null) {
            try {
                v1VarZzl = j0Var.zzl();
            } catch (RemoteException e2) {
                com.google.android.gms.ads.internal.util.client.e.g("#007 Could not call remote method.", e2);
            }
        }
        synchronized (wVar.f20269a) {
            wVar.b = v1VarZzl;
        }
        synchronized (this.f20057a) {
            try {
                com.google.android.gms.ads.b bVar = this.b;
                if (bVar != null) {
                    bVar.e();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.ads.b
    public final void f() {
        synchronized (this.f20057a) {
            try {
                com.google.android.gms.ads.b bVar = this.b;
                if (bVar != null) {
                    bVar.f();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
