package com.google.android.gms.tasks;

import java.util.concurrent.ExecutionException;

/* JADX INFO: loaded from: classes.dex */
public final class k implements f, e, d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f21804a = new Object();
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final q f21805c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f21806d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f21807e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f21808f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Exception f21809g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f21810h;

    public k(int i2, q qVar) {
        this.b = i2;
        this.f21805c = qVar;
    }

    public final void a() {
        int i2 = this.f21806d;
        int i3 = this.f21807e;
        int i4 = i2 + i3 + this.f21808f;
        int i5 = this.b;
        if (i4 == i5) {
            Exception exc = this.f21809g;
            q qVar = this.f21805c;
            if (exc != null) {
                int length = String.valueOf(i3).length();
                qVar.w(new ExecutionException(androidx.compose.ui.unit.a.h(i3, i5, " out of ", " underlying tasks failed", new StringBuilder(String.valueOf(i5).length() + length + 8 + 24)), this.f21809g));
            } else if (this.f21810h) {
                qVar.x();
            } else {
                qVar.u(null);
            }
        }
    }

    @Override // com.google.android.gms.tasks.d
    public final void onCanceled() {
        synchronized (this.f21804a) {
            this.f21808f++;
            this.f21810h = true;
            a();
        }
    }

    @Override // com.google.android.gms.tasks.e
    public final void onFailure(Exception exc) {
        synchronized (this.f21804a) {
            this.f21807e++;
            this.f21809g = exc;
            a();
        }
    }

    @Override // com.google.android.gms.tasks.f
    public final void onSuccess(Object obj) {
        synchronized (this.f21804a) {
            this.f21806d++;
            a();
        }
    }
}
