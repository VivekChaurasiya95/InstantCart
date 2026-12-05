package com.facebook.internal.instrument.crashshield;

import coil3.network.g;
import com.facebook.internal.instrument.InstrumentData$Type;
import com.facebook.k;
import com.facebook.w;
import com.payu.otpparser.d;
import java.util.Collections;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Set f16296a = Collections.newSetFromMap(new WeakHashMap());
    public static boolean b;

    public static final void a(Throwable th, Object obj) {
        obj.getClass();
        if (b) {
            f16296a.add(obj);
            k kVar = k.f16347a;
            if (w.c()) {
                d.E(th);
                g.t(th, InstrumentData$Type.CrashShield).b();
            }
        }
    }
}
