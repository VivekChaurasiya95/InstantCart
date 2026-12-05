package androidx.navigationevent;

import android.os.Build;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;

/* JADX INFO: loaded from: classes.dex */
public abstract class r extends h {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final OnBackInvokedDispatcher f11276c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f11277d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final OnBackInvokedCallback f11278e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f11279f;

    public r(OnBackInvokedDispatcher onBackInvokedDispatcher, int i2) {
        this.f11276c = onBackInvokedDispatcher;
        this.f11277d = i2;
        this.f11278e = Build.VERSION.SDK_INT == 33 ? new OnBackInvokedCallback() { // from class: androidx.navigationevent.p
            public final void onBackInvoked() {
                this.f11274a.a();
            }
        } : new q(this);
    }

    @Override // androidx.navigationevent.h
    public final void b(boolean z) {
        d(z);
    }

    @Override // androidx.navigationevent.h
    public final void c() {
        d(false);
    }

    public final void d(boolean z) {
        if (z && !this.f11279f) {
            this.f11276c.registerOnBackInvokedCallback(this.f11277d, this.f11278e);
            this.f11279f = true;
        } else {
            if (z || !this.f11279f) {
                return;
            }
            this.f11276c.unregisterOnBackInvokedCallback(this.f11278e);
            this.f11279f = false;
        }
    }
}
