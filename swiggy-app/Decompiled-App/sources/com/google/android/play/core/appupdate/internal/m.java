package com.google.android.play.core.appupdate.internal;

/* JADX INFO: loaded from: classes4.dex */
public abstract class m implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.gms.tasks.i f22645a;

    public m() {
        this.f22645a = null;
    }

    public abstract void a();

    public final com.google.android.gms.tasks.i b() {
        return this.f22645a;
    }

    public final void c(Exception exc) {
        com.google.android.gms.tasks.i iVar = this.f22645a;
        if (iVar != null) {
            iVar.c(exc);
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            a();
        } catch (Exception e2) {
            c(e2);
        }
    }

    public m(com.google.android.gms.tasks.i iVar) {
        this.f22645a = iVar;
    }
}
