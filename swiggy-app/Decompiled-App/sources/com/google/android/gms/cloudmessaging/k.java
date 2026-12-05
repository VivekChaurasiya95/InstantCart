package com.google.android.gms.cloudmessaging;

import android.os.Bundle;
import android.util.Log;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;

/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f20552a;
    public final com.google.android.gms.tasks.i b = new com.google.android.gms.tasks.i();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f20553c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Bundle f20554d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f20555e;

    public k(int i2, int i3, Bundle bundle, int i4) {
        this.f20555e = i4;
        this.f20552a = i2;
        this.f20553c = i3;
        this.f20554d = bundle;
    }

    public final boolean a() {
        switch (this.f20555e) {
            case 0:
                return true;
            default:
                return false;
        }
    }

    public final void b(zzt zztVar) {
        if (Log.isLoggable("MessengerIpcClient", 3)) {
            LogInstrumentation.d("MessengerIpcClient", "Failing " + toString() + " with " + zztVar.toString());
        }
        this.b.a(zztVar);
    }

    public final void c(Bundle bundle) {
        if (Log.isLoggable("MessengerIpcClient", 3)) {
            LogInstrumentation.d("MessengerIpcClient", "Finishing " + toString() + " with " + String.valueOf(bundle));
        }
        this.b.b(bundle);
    }

    public final String toString() {
        return "Request { what=" + this.f20553c + " id=" + this.f20552a + " oneWay=" + a() + "}";
    }
}
