package com.google.android.play.integrity.internal;

/* JADX INFO: loaded from: classes.dex */
public abstract class u implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.gms.tasks.i f22894a;

    public u() {
        this.f22894a = null;
    }

    public void a(Exception exc) {
        com.google.android.gms.tasks.i iVar = this.f22894a;
        if (iVar != null) {
            iVar.c(exc);
        }
    }

    public abstract void b();

    @Override // java.lang.Runnable
    public final void run() {
        try {
            b();
        } catch (Exception e2) {
            a(e2);
        }
    }

    public u(com.google.android.gms.tasks.i iVar) {
        this.f22894a = iVar;
    }
}
