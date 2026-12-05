package com.airbnb.lottie;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public abstract class d {
    public static com.airbnb.lottie.network.c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static volatile com.airbnb.lottie.network.f f14274c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static volatile com.airbnb.lottie.network.d f14275d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static AsyncUpdates f14273a = AsyncUpdates.AUTOMATIC;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static com.moengage.pushbase.a f14276e = new com.moengage.pushbase.a(9);

    public static com.airbnb.lottie.network.d a(Context context) {
        com.airbnb.lottie.network.d dVar;
        Context applicationContext = context.getApplicationContext();
        com.airbnb.lottie.network.d dVar2 = f14275d;
        if (dVar2 != null) {
            return dVar2;
        }
        synchronized (com.airbnb.lottie.network.d.class) {
            try {
                dVar = f14275d;
                if (dVar == null) {
                    dVar = new com.airbnb.lottie.network.d(new c(applicationContext), 0);
                    f14275d = dVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return dVar;
    }
}
