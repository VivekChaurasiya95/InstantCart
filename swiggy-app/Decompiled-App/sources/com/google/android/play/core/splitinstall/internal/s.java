package com.google.android.play.core.splitinstall.internal;

/* JADX INFO: loaded from: classes4.dex */
public abstract class s implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.gms.tasks.i f22815a;

    public s() {
        this.f22815a = null;
    }

    public abstract void a();

    @Override // java.lang.Runnable
    public final void run() {
        try {
            a();
        } catch (Exception e2) {
            com.google.android.gms.tasks.i iVar = this.f22815a;
            if (iVar != null) {
                iVar.c(e2);
            }
        }
    }

    public s(com.google.android.gms.tasks.i iVar) {
        this.f22815a = iVar;
    }
}
