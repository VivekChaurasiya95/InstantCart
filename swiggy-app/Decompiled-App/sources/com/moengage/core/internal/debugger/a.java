package com.moengage.core.internal.debugger;

import com.google.firebase.crashlytics.FirebaseCrashlytics;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24071a;
    public final /* synthetic */ Throwable b;

    public /* synthetic */ a(Throwable th, int i2) {
        this.f24071a = i2;
        this.b = th;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        int i2 = this.f24071a;
        Throwable th = this.b;
        switch (i2) {
            case 0:
                throw th;
            default:
                try {
                    FirebaseCrashlytics.getInstance().recordException(th);
                    return;
                } catch (Throwable unused) {
                    return;
                }
        }
    }
}
