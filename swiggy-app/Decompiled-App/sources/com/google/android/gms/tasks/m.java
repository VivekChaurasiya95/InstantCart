package com.google.android.gms.tasks;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class m implements o, f, e, d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21812a;
    public final Executor b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c f21813c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final q f21814d;

    public /* synthetic */ m(Executor executor, c cVar, q qVar, int i2) {
        this.f21812a = i2;
        this.b = executor;
        this.f21813c = cVar;
        this.f21814d = qVar;
    }

    @Override // com.google.android.gms.tasks.o
    public final void a(Task task) {
        switch (this.f21812a) {
            case 0:
                this.b.execute(new androidx.emoji.text.h(7, this, task));
                break;
            default:
                this.b.execute(new androidx.emoji.text.h(8, this, task));
                break;
        }
    }

    @Override // com.google.android.gms.tasks.d
    public void onCanceled() {
        this.f21814d.x();
    }

    @Override // com.google.android.gms.tasks.e
    public void onFailure(Exception exc) {
        this.f21814d.w(exc);
    }

    @Override // com.google.android.gms.tasks.f
    public void onSuccess(Object obj) {
        this.f21814d.u(obj);
    }

    @Override // com.google.android.gms.tasks.o
    public final void zzb() {
        switch (this.f21812a) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }
}
