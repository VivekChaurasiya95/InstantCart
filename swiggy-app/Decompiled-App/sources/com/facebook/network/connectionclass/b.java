package com.facebook.network.connectionclass;

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f16362a;

    static {
        c cVar = new c();
        cVar.f16363a = new f();
        cVar.b = false;
        cVar.f16364c = new AtomicReference(ConnectionQuality.UNKNOWN);
        cVar.f16366e = new ArrayList();
        f16362a = cVar;
    }
}
