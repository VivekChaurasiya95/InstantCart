package com.moengage.core.internal.executor;

import androidx.compose.foundation.text.c0;
import androidx.compose.foundation.w;
import androidx.work.impl.model.m;
import androidx.work.impl.model.p;
import java.util.HashSet;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.k;

/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.moengage.core.internal.logger.g f24090a;
    public final HashSet b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final m f24091c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final w f24092d;

    public h(com.moengage.core.internal.logger.g gVar, final com.google.android.gms.common.util.concurrent.a aVar) {
        gVar.getClass();
        this.f24090a = gVar;
        this.b = new HashSet();
        m mVar = new m();
        final int i2 = 0;
        mVar.f12634a = LazyKt.lazy(new Function0() { // from class: com.moengage.core.internal.executor.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Object objNewCachedThreadPool;
                Object objNewCachedThreadPool2;
                int i3 = i2;
                com.google.android.gms.common.util.concurrent.a aVar2 = aVar;
                switch (i3) {
                    case 0:
                        int i4 = d.f24084a[ExecutorServiceType.UNRESTRICTED_POOL_SIZE.ordinal()];
                        if (i4 == 1) {
                            objNewCachedThreadPool = Executors.newCachedThreadPool(aVar2);
                        } else if (i4 == 2) {
                            objNewCachedThreadPool = Executors.newFixedThreadPool(Integer.MAX_VALUE, aVar2);
                        } else {
                            if (i4 != 3) {
                                p.j();
                                return null;
                            }
                            objNewCachedThreadPool = Executors.newScheduledThreadPool(Integer.MAX_VALUE, aVar2);
                        }
                        if (objNewCachedThreadPool != null) {
                            return objNewCachedThreadPool;
                        }
                        com.google.gson.internal.c.s("null cannot be cast to non-null type java.util.concurrent.ExecutorService");
                        return null;
                    default:
                        int i5 = d.f24084a[ExecutorServiceType.RESTRICTED_POOL_SIZE.ordinal()];
                        if (i5 == 1) {
                            objNewCachedThreadPool2 = Executors.newCachedThreadPool(aVar2);
                        } else if (i5 == 2) {
                            objNewCachedThreadPool2 = Executors.newFixedThreadPool(1, aVar2);
                        } else {
                            if (i5 != 3) {
                                p.j();
                                return null;
                            }
                            objNewCachedThreadPool2 = Executors.newScheduledThreadPool(1, aVar2);
                        }
                        if (objNewCachedThreadPool2 != null) {
                            return objNewCachedThreadPool2;
                        }
                        com.google.gson.internal.c.s("null cannot be cast to non-null type java.util.concurrent.ExecutorService");
                        return null;
                }
            }
        });
        final int i3 = 1;
        mVar.b = LazyKt.lazy(new Function0() { // from class: com.moengage.core.internal.executor.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Object objNewCachedThreadPool;
                Object objNewCachedThreadPool2;
                int i4 = i3;
                com.google.android.gms.common.util.concurrent.a aVar2 = aVar;
                switch (i4) {
                    case 0:
                        int i5 = d.f24084a[ExecutorServiceType.UNRESTRICTED_POOL_SIZE.ordinal()];
                        if (i5 == 1) {
                            objNewCachedThreadPool = Executors.newCachedThreadPool(aVar2);
                        } else if (i5 == 2) {
                            objNewCachedThreadPool = Executors.newFixedThreadPool(Integer.MAX_VALUE, aVar2);
                        } else {
                            if (i5 != 3) {
                                p.j();
                                return null;
                            }
                            objNewCachedThreadPool = Executors.newScheduledThreadPool(Integer.MAX_VALUE, aVar2);
                        }
                        if (objNewCachedThreadPool != null) {
                            return objNewCachedThreadPool;
                        }
                        com.google.gson.internal.c.s("null cannot be cast to non-null type java.util.concurrent.ExecutorService");
                        return null;
                    default:
                        int i6 = d.f24084a[ExecutorServiceType.RESTRICTED_POOL_SIZE.ordinal()];
                        if (i6 == 1) {
                            objNewCachedThreadPool2 = Executors.newCachedThreadPool(aVar2);
                        } else if (i6 == 2) {
                            objNewCachedThreadPool2 = Executors.newFixedThreadPool(1, aVar2);
                        } else {
                            if (i6 != 3) {
                                p.j();
                                return null;
                            }
                            objNewCachedThreadPool2 = Executors.newScheduledThreadPool(1, aVar2);
                        }
                        if (objNewCachedThreadPool2 != null) {
                            return objNewCachedThreadPool2;
                        }
                        com.google.gson.internal.c.s("null cannot be cast to non-null type java.util.concurrent.ExecutorService");
                        return null;
                }
            }
        });
        this.f24091c = mVar;
        this.f24092d = new w(this, 16);
    }

    public final boolean a(e eVar) {
        if (!eVar.b) {
            return true;
        }
        boolean zContains = this.b.contains(eVar.f24085a);
        com.moengage.core.internal.logger.g.a(this.f24090a, 0, null, null, new c0(this, eVar, zContains, 3), 7);
        return !zContains;
    }

    public final void b(androidx.activity.compose.g gVar) {
        Object failure;
        com.moengage.core.internal.logger.g.a(this.f24090a, 0, null, null, new com.moengage.core.internal.debugger.crashtracker.a(this, 6), 7);
        m mVar = this.f24091c;
        mVar.getClass();
        int i2 = 4;
        int i3 = 0;
        try {
            k kVar = Result.b;
            Lazy lazy = com.moengage.core.internal.logger.g.f24176c;
            com.moengage.firebase.a.q(0, null, null, new b(mVar, i2), 7);
            ((ExecutorService) ((Lazy) mVar.f12634a).getF87262a()).shutdownNow();
            ((ExecutorService) ((Lazy) mVar.b).getF87262a()).shutdownNow();
            com.moengage.core.internal.global.b.a().execute(new com.moengage.campaigns.core.internal.ulink.d(2, mVar, gVar));
            failure = Unit.f87273a;
        } catch (Throwable th) {
            k kVar2 = Result.b;
            failure = new Result.Failure(th);
        }
        Throwable thA = Result.a(failure);
        if (thA != null) {
            Lazy lazy2 = com.moengage.core.internal.logger.g.f24176c;
            com.moengage.firebase.a.q(1, thA, null, new b(mVar, i3), 4);
        }
    }

    public final boolean c(e eVar) {
        try {
            boolean zA = a(eVar);
            int i2 = 1;
            com.moengage.core.internal.logger.g gVar = this.f24090a;
            if (!zA) {
                com.moengage.core.internal.logger.g.a(gVar, 0, null, null, new f(this, eVar, 1), 7);
                return false;
            }
            com.moengage.core.internal.logger.g.a(gVar, 0, null, null, new f(this, eVar, 0), 7);
            this.b.add(eVar.f24085a);
            m mVar = this.f24091c;
            w wVar = this.f24092d;
            mVar.getClass();
            wVar.getClass();
            return mVar.b(new c(eVar, wVar, i2));
        } catch (Throwable th) {
            com.moengage.core.internal.logger.g.a(this.f24090a, 1, th, null, new g(this, 0), 4);
            return false;
        }
    }

    public final void d(Runnable runnable) {
        try {
            this.f24091c.b(runnable);
        } catch (Throwable th) {
            com.moengage.core.internal.logger.g.a(this.f24090a, 1, th, null, new com.moengage.core.internal.data.userattributes.f(this, 25), 4);
        }
    }

    public final boolean e(e eVar) {
        int i2 = 0;
        try {
            boolean zA = a(eVar);
            com.moengage.core.internal.logger.g gVar = this.f24090a;
            if (!zA) {
                com.moengage.core.internal.logger.g.a(gVar, 0, null, null, new f(this, eVar, 3), 7);
                return false;
            }
            com.moengage.core.internal.logger.g.a(gVar, 0, null, null, new f(this, eVar, 2), 7);
            this.b.add(eVar.f24085a);
            m mVar = this.f24091c;
            w wVar = this.f24092d;
            mVar.getClass();
            wVar.getClass();
            return mVar.p(new c(eVar, wVar, i2));
        } catch (Throwable th) {
            com.moengage.core.internal.logger.g.a(this.f24090a, 1, th, null, new g(this, 1), 4);
            return false;
        }
    }

    public final void f(Runnable runnable) {
        try {
            this.f24091c.p(runnable);
        } catch (Throwable th) {
            com.moengage.core.internal.logger.g.a(this.f24090a, 1, th, null, new com.moengage.core.internal.data.userattributes.f(this, 24), 4);
        }
    }
}
