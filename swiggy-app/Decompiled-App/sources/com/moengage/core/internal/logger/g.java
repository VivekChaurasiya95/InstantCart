package com.moengage.core.internal.logger;

import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Lazy f24176c = LazyKt.lazy(new com.moengage.core.internal.lifecycle.f(21));

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final b f24177d = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f24178a;
    public final Set b = Collections.synchronizedSet(new LinkedHashSet());

    public g(String str, Set set) {
        this.f24178a = str;
    }

    public static void a(g gVar, int i2, Throwable th, Function0 function0, Function0 function1, int i3) {
        if ((i3 & 1) != 0) {
            i2 = 5;
        }
        int i4 = i2;
        if ((i3 & 2) != 0) {
            th = null;
        }
        Throwable th2 = th;
        if ((i3 & 4) != 0) {
            function0 = new com.moengage.core.internal.lifecycle.f(22);
        }
        gVar.getClass();
        try {
            if (gVar.b.isEmpty()) {
                return;
            }
            Set set = gVar.b;
            set.getClass();
            synchronized (set) {
                for (d dVar : gVar.b) {
                    if (dVar.b(i4)) {
                        dVar.a(i4, gVar.f24178a, (String) function1.invoke(), (List) function0.invoke(), th2);
                    }
                }
            }
        } catch (Throwable unused) {
        }
    }

    public static final void b(Function0 function0) {
        com.moengage.firebase.a.q(0, null, null, function0, 7);
    }
}
