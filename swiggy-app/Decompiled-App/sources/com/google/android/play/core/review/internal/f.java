package com.google.android.play.core.review.internal;

/* JADX INFO: loaded from: classes4.dex */
public abstract class f implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.gms.tasks.i f22731a;

    public f() {
        this.f22731a = null;
    }

    public abstract void a();

    @Override // java.lang.Runnable
    public final void run() {
        try {
            a();
        } catch (Exception e2) {
            com.google.android.gms.tasks.i iVar = this.f22731a;
            if (iVar != null) {
                iVar.c(e2);
            }
        }
    }

    public f(com.google.android.gms.tasks.i iVar) {
        this.f22731a = iVar;
    }
}
