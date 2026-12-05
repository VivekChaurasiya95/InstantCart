package androidx.room.coroutines;

import android.database.SQLException;
import in.swiggy.android.network.interceptors.v;
import java.io.Serializable;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.time.DurationUnit;

/* JADX INFO: loaded from: classes3.dex */
public final class d implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h f11752a;
    public final h b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ThreadLocal f11753c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AtomicBoolean f11754d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f11755e;

    public d(final in.swiggy.android.web.intentChooser.a aVar, final String str, int i2) {
        str.getClass();
        this.f11753c = new ThreadLocal();
        final int i3 = 0;
        this.f11754d = new AtomicBoolean(false);
        kotlin.time.e eVar = kotlin.time.f.b;
        this.f11755e = com.google.android.play.core.appupdate.b.J0(30, DurationUnit.SECONDS);
        if (i2 <= 0) {
            com.google.gson.internal.c.t("Maximum number of readers must be greater than 0");
            throw null;
        }
        this.f11752a = new h(i2, new Function0() { // from class: androidx.room.coroutines.c
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                String str2 = str;
                in.swiggy.android.web.intentChooser.a aVar2 = aVar;
                switch (i4) {
                    case 0:
                        androidx.sqlite.a aVarL = aVar2.l(str2);
                        v.k(aVarL, "PRAGMA query_only = 1");
                        return aVarL;
                    default:
                        return aVar2.l(str2);
                }
            }
        });
        final int i4 = 1;
        this.b = new h(1, new Function0() { // from class: androidx.room.coroutines.c
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i5 = i4;
                String str2 = str;
                in.swiggy.android.web.intentChooser.a aVar2 = aVar;
                switch (i5) {
                    case 0:
                        androidx.sqlite.a aVarL = aVar2.l(str2);
                        v.k(aVarL, "PRAGMA query_only = 1");
                        return aVarL;
                    default:
                        return aVar2.l(str2);
                }
            }
        });
    }

    /* JADX WARN: Code duplicated, block: B:103:0x0184 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:67:0x0135  */
    /* JADX WARN: Code duplicated, block: B:70:0x0141 A[Catch: all -> 0x006b, TRY_LEAVE, TryCatch #3 {all -> 0x006b, blocks: (B:22:0x0063, B:63:0x011a, B:68:0x0136, B:70:0x0141, B:81:0x018f, B:82:0x0196), top: B:109:0x0063 }] */
    /* JADX WARN: Code duplicated, block: B:73:0x0171  */
    /* JADX WARN: Code duplicated, block: B:76:0x0179 A[Catch: all -> 0x018e, TRY_LEAVE, TryCatch #7 {all -> 0x018e, blocks: (B:74:0x0173, B:76:0x0179, B:78:0x0184, B:79:0x0187), top: B:116:0x0173 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Code duplicated, block: B:81:0x018f A[Catch: all -> 0x006b, TRY_ENTER, TryCatch #3 {all -> 0x006b, blocks: (B:22:0x0063, B:63:0x011a, B:68:0x0136, B:70:0x0141, B:81:0x018f, B:82:0x0196), top: B:109:0x0063 }] */
    @Override // androidx.room.coroutines.b
    public final Object N0(boolean z, Function2 function2, ContinuationImpl continuationImpl) throws Throwable {
        ConnectionPoolImpl$useConnection$1 connectionPoolImpl$useConnection$1;
        Ref$ObjectRef ref$ObjectRef;
        Throwable th;
        h hVar;
        Object objB;
        h hVar2;
        CoroutineContext coroutineContext;
        d dVar;
        boolean z2;
        Ref$ObjectRef ref$ObjectRef2;
        boolean z3;
        Object obj;
        Ref$ObjectRef ref$ObjectRef3;
        m mVar;
        e eVar;
        Function2 function3 = function2;
        if (continuationImpl instanceof ConnectionPoolImpl$useConnection$1) {
            connectionPoolImpl$useConnection$1 = (ConnectionPoolImpl$useConnection$1) continuationImpl;
            int i2 = connectionPoolImpl$useConnection$1.f11703j;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                connectionPoolImpl$useConnection$1.f11703j = i2 - Integer.MIN_VALUE;
            } else {
                connectionPoolImpl$useConnection$1 = new ConnectionPoolImpl$useConnection$1(this, continuationImpl);
            }
        } else {
            connectionPoolImpl$useConnection$1 = new ConnectionPoolImpl$useConnection$1(this, continuationImpl);
        }
        Object objD = connectionPoolImpl$useConnection$1.f11701h;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = connectionPoolImpl$useConnection$1.f11703j;
        int i4 = 2;
        if (i3 == 0) {
            kotlin.l.b(objD);
            if (this.f11754d.get()) {
                v.G(21, "Connection pool is closed");
                throw null;
            }
            ThreadLocal threadLocal = this.f11753c;
            m mVar2 = (m) threadLocal.get();
            in.swiggy.android.discovery.sheets.a aVar = a.b;
            if (mVar2 == null) {
                a aVar2 = (a) connectionPoolImpl$useConnection$1.getContext().get(aVar);
                mVar2 = aVar2 != null ? aVar2.f11749a : null;
            }
            if (mVar2 == null) {
                h hVar3 = z ? this.f11752a : this.b;
                ref$ObjectRef = new Ref$ObjectRef();
                try {
                    CoroutineContext context = connectionPoolImpl$useConnection$1.getContext();
                    long j2 = this.f11755e;
                    androidx.compose.foundation.contextmenu.j jVar = new androidx.compose.foundation.contextmenu.j(this, z, i4);
                    connectionPoolImpl$useConnection$1.f11695a = this;
                    connectionPoolImpl$useConnection$1.b = (Serializable) function3;
                    connectionPoolImpl$useConnection$1.f11696c = hVar3;
                    connectionPoolImpl$useConnection$1.f11697d = ref$ObjectRef;
                    connectionPoolImpl$useConnection$1.f11698e = context;
                    connectionPoolImpl$useConnection$1.f11699f = ref$ObjectRef;
                    connectionPoolImpl$useConnection$1.f11700g = z;
                    connectionPoolImpl$useConnection$1.f11703j = 3;
                    objB = hVar3.b(j2, jVar, connectionPoolImpl$useConnection$1);
                    if (objB != coroutineSingletons) {
                        hVar2 = hVar3;
                        coroutineContext = context;
                        dVar = this;
                        z2 = z;
                        ref$ObjectRef2 = ref$ObjectRef;
                        e eVar2 = (e) objB;
                        eVar2.getClass();
                        coroutineContext.getClass();
                        eVar2.f11757c = coroutineContext;
                        eVar2.f11758d = new Throwable();
                        if (dVar.f11752a == dVar.b) {
                            z3 = false;
                        } else {
                            z3 = false;
                        }
                        ref$ObjectRef2.f87429a = new m(eVar2, z3);
                        obj = ref$ObjectRef.f87429a;
                        if (obj != null) {
                            throw new IllegalArgumentException("Required value was null.");
                        }
                        m mVar3 = (m) obj;
                        a aVar3 = new a(mVar3);
                        ThreadLocal threadLocal2 = dVar.f11753c;
                        threadLocal2.getClass();
                        CoroutineContext coroutineContextC = kotlin.coroutines.g.c(aVar3, new kotlinx.coroutines.internal.v(mVar3, threadLocal2));
                        ConnectionPoolImpl$useConnection$4 connectionPoolImpl$useConnection$4 = new ConnectionPoolImpl$useConnection$4(function3, ref$ObjectRef, null);
                        connectionPoolImpl$useConnection$1.f11695a = hVar2;
                        connectionPoolImpl$useConnection$1.b = ref$ObjectRef;
                        connectionPoolImpl$useConnection$1.f11696c = null;
                        connectionPoolImpl$useConnection$1.f11697d = null;
                        connectionPoolImpl$useConnection$1.f11698e = null;
                        connectionPoolImpl$useConnection$1.f11699f = null;
                        connectionPoolImpl$useConnection$1.f11703j = 4;
                        objD = kotlinx.coroutines.n.D(coroutineContextC, connectionPoolImpl$useConnection$4, connectionPoolImpl$useConnection$1);
                        if (objD != coroutineSingletons) {
                            ref$ObjectRef3 = ref$ObjectRef;
                            hVar = hVar2;
                            mVar = (m) ref$ObjectRef3.f87429a;
                            if (mVar != null) {
                                eVar = mVar.f11777a;
                                if (mVar.f11779d.compareAndSet(false, true)) {
                                    v.k(eVar, "ROLLBACK TRANSACTION");
                                }
                                eVar.f11757c = null;
                                eVar.f11758d = null;
                                hVar.e(eVar);
                            }
                            return objD;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    hVar = hVar3;
                }
            } else {
                if (!z && mVar2.b) {
                    v.G(1, "Cannot upgrade connection from reader to writer");
                    throw null;
                }
                if (connectionPoolImpl$useConnection$1.getContext().get(aVar) == null) {
                    a aVar4 = new a(mVar2);
                    threadLocal.getClass();
                    CoroutineContext coroutineContextC2 = kotlin.coroutines.g.c(aVar4, new kotlinx.coroutines.internal.v(mVar2, threadLocal));
                    ConnectionPoolImpl$useConnection$2 connectionPoolImpl$useConnection$2 = new ConnectionPoolImpl$useConnection$2(function3, mVar2, null);
                    connectionPoolImpl$useConnection$1.f11703j = 1;
                    Object objD2 = kotlinx.coroutines.n.D(coroutineContextC2, connectionPoolImpl$useConnection$2, connectionPoolImpl$useConnection$1);
                    if (objD2 != coroutineSingletons) {
                        return objD2;
                    }
                } else {
                    connectionPoolImpl$useConnection$1.f11703j = 2;
                    Object objInvoke = function3.invoke(mVar2, connectionPoolImpl$useConnection$1);
                    if (objInvoke != coroutineSingletons) {
                        return objInvoke;
                    }
                }
            }
            return coroutineSingletons;
        }
        if (i3 == 1) {
            kotlin.l.b(objD);
            return objD;
        }
        if (i3 == 2) {
            kotlin.l.b(objD);
            return objD;
        }
        if (i3 == 3) {
            z2 = connectionPoolImpl$useConnection$1.f11700g;
            ref$ObjectRef2 = connectionPoolImpl$useConnection$1.f11699f;
            CoroutineContext coroutineContext2 = connectionPoolImpl$useConnection$1.f11698e;
            ref$ObjectRef = connectionPoolImpl$useConnection$1.f11697d;
            hVar2 = connectionPoolImpl$useConnection$1.f11696c;
            Function2 function4 = (Function2) connectionPoolImpl$useConnection$1.b;
            dVar = (d) connectionPoolImpl$useConnection$1.f11695a;
            try {
                kotlin.l.b(objD);
                objB = objD;
                coroutineContext = coroutineContext2;
                function3 = function4;
                e eVar3 = (e) objB;
                eVar3.getClass();
                coroutineContext.getClass();
                eVar3.f11757c = coroutineContext;
                eVar3.f11758d = new Throwable();
                if (dVar.f11752a == dVar.b && z2) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                ref$ObjectRef2.f87429a = new m(eVar3, z3);
                obj = ref$ObjectRef.f87429a;
                if (obj != null) {
                    throw new IllegalArgumentException("Required value was null.");
                }
                m mVar4 = (m) obj;
                a aVar5 = new a(mVar4);
                ThreadLocal threadLocal3 = dVar.f11753c;
                threadLocal3.getClass();
                CoroutineContext coroutineContextC3 = kotlin.coroutines.g.c(aVar5, new kotlinx.coroutines.internal.v(mVar4, threadLocal3));
                ConnectionPoolImpl$useConnection$4 connectionPoolImpl$useConnection$5 = new ConnectionPoolImpl$useConnection$4(function3, ref$ObjectRef, null);
                connectionPoolImpl$useConnection$1.f11695a = hVar2;
                connectionPoolImpl$useConnection$1.b = ref$ObjectRef;
                connectionPoolImpl$useConnection$1.f11696c = null;
                connectionPoolImpl$useConnection$1.f11697d = null;
                connectionPoolImpl$useConnection$1.f11698e = null;
                connectionPoolImpl$useConnection$1.f11699f = null;
                connectionPoolImpl$useConnection$1.f11703j = 4;
                objD = kotlinx.coroutines.n.D(coroutineContextC3, connectionPoolImpl$useConnection$5, connectionPoolImpl$useConnection$1);
                if (objD != coroutineSingletons) {
                    ref$ObjectRef3 = ref$ObjectRef;
                    hVar = hVar2;
                    mVar = (m) ref$ObjectRef3.f87429a;
                    if (mVar != null) {
                        eVar = mVar.f11777a;
                        if (mVar.f11779d.compareAndSet(false, true)) {
                            v.k(eVar, "ROLLBACK TRANSACTION");
                        }
                        eVar.f11757c = null;
                        eVar.f11758d = null;
                        hVar.e(eVar);
                    }
                    return objD;
                }
                return coroutineSingletons;
            } catch (Throwable th3) {
                th = th3;
                hVar = hVar2;
            }
        } else {
            if (i3 != 4) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ref$ObjectRef3 = (Ref$ObjectRef) connectionPoolImpl$useConnection$1.b;
            hVar = (h) connectionPoolImpl$useConnection$1.f11695a;
            try {
                kotlin.l.b(objD);
                try {
                    mVar = (m) ref$ObjectRef3.f87429a;
                    if (mVar != null) {
                        eVar = mVar.f11777a;
                        if (mVar.f11779d.compareAndSet(false, true)) {
                            try {
                                v.k(eVar, "ROLLBACK TRANSACTION");
                            } catch (SQLException unused) {
                            }
                        }
                        eVar.f11757c = null;
                        eVar.f11758d = null;
                        hVar.e(eVar);
                    }
                } catch (Throwable unused2) {
                }
                return objD;
            } catch (Throwable th4) {
                ref$ObjectRef = ref$ObjectRef3;
                th = th4;
            }
        }
        try {
            throw th;
        } catch (Throwable th5) {
            try {
                m mVar5 = (m) ref$ObjectRef.f87429a;
                if (mVar5 == null) {
                    throw th5;
                }
                if (mVar5.f11779d.compareAndSet(false, true)) {
                    try {
                        v.k(mVar5.f11777a, "ROLLBACK TRANSACTION");
                    } catch (SQLException unused3) {
                    }
                }
                e eVar4 = mVar5.f11777a;
                eVar4.f11757c = null;
                eVar4.f11758d = null;
                hVar.e(eVar4);
                throw th5;
            } catch (Throwable th6) {
                kotlin.e.a(th, th6);
                throw th5;
            }
        }
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        if (this.f11754d.compareAndSet(false, true)) {
            this.f11752a.c();
            this.b.c();
        }
    }

    public d(in.swiggy.android.web.intentChooser.a aVar) {
        this.f11753c = new ThreadLocal();
        this.f11754d = new AtomicBoolean(false);
        kotlin.time.e eVar = kotlin.time.f.b;
        this.f11755e = com.google.android.play.core.appupdate.b.J0(30, DurationUnit.SECONDS);
        h hVar = new h(1, new androidx.activity.e(aVar, 24));
        this.f11752a = hVar;
        this.b = hVar;
    }
}
