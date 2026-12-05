package androidx.room.coroutines;

import android.database.SQLException;
import androidx.room.Transactor$SQLiteTransactionType;
import androidx.room.d0;
import in.swiggy.android.network.interceptors.v;
import java.io.Serializable;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.f0;
import kotlin.collections.r;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes3.dex */
public final class m implements d0, n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f11777a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final r f11778c = new r();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AtomicBoolean f11779d = new AtomicBoolean(false);

    public m(e eVar, boolean z) {
        this.f11777a = eVar;
        this.b = z;
    }

    @Override // androidx.room.d0
    public final Object a(Transactor$SQLiteTransactionType transactor$SQLiteTransactionType, Function2 function2, SuspendLambda suspendLambda) {
        if (this.f11779d.get()) {
            v.G(21, "Connection is recycled");
            throw null;
        }
        a aVar = (a) suspendLambda.getContext().get(a.b);
        if (aVar != null && aVar.f11749a == this) {
            return g(transactor$SQLiteTransactionType, function2, suspendLambda);
        }
        v.G(21, "Attempted to use connection on a different coroutine");
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // androidx.room.n
    public final Object b(String str, Function1 function1, ContinuationImpl continuationImpl) {
        PooledConnectionImpl$usePrepared$1 pooledConnectionImpl$usePrepared$1;
        e eVar;
        if (continuationImpl instanceof PooledConnectionImpl$usePrepared$1) {
            pooledConnectionImpl$usePrepared$1 = (PooledConnectionImpl$usePrepared$1) continuationImpl;
            int i2 = pooledConnectionImpl$usePrepared$1.f11743g;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                pooledConnectionImpl$usePrepared$1.f11743g = i2 - Integer.MIN_VALUE;
            } else {
                pooledConnectionImpl$usePrepared$1 = new PooledConnectionImpl$usePrepared$1(this, continuationImpl);
            }
        } else {
            pooledConnectionImpl$usePrepared$1 = new PooledConnectionImpl$usePrepared$1(this, continuationImpl);
        }
        Object obj = pooledConnectionImpl$usePrepared$1.f11741e;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = pooledConnectionImpl$usePrepared$1.f11743g;
        if (i3 == 0) {
            kotlin.l.b(obj);
            if (this.f11779d.get()) {
                v.G(21, "Connection is recycled");
                throw null;
            }
            a aVar = (a) pooledConnectionImpl$usePrepared$1.getContext().get(a.b);
            if (aVar == null || aVar.f11749a != this) {
                v.G(21, "Attempted to use connection on a different coroutine");
                throw null;
            }
            pooledConnectionImpl$usePrepared$1.f11738a = this;
            pooledConnectionImpl$usePrepared$1.b = str;
            pooledConnectionImpl$usePrepared$1.f11739c = function1;
            eVar = this.f11777a;
            pooledConnectionImpl$usePrepared$1.f11740d = eVar;
            pooledConnectionImpl$usePrepared$1.f11743g = 1;
            if (eVar.b.a(pooledConnectionImpl$usePrepared$1) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            e eVar2 = pooledConnectionImpl$usePrepared$1.f11740d;
            function1 = pooledConnectionImpl$usePrepared$1.f11739c;
            str = pooledConnectionImpl$usePrepared$1.b;
            m mVar = pooledConnectionImpl$usePrepared$1.f11738a;
            kotlin.l.b(obj);
            eVar = eVar2;
            this = mVar;
        }
        try {
            i iVar = new i(this, this.f11777a.u1(str));
            try {
                Object objInvoke = function1.invoke(iVar);
                com.google.android.gms.dynamite.f.S(iVar, null);
                eVar.e(null);
                return objInvoke;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    com.google.android.gms.dynamite.f.S(iVar, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            eVar.e(null);
            throw th3;
        }
    }

    @Override // androidx.room.d0
    public final Object c(SuspendLambda suspendLambda) {
        if (this.f11779d.get()) {
            v.G(21, "Connection is recycled");
            throw null;
        }
        a aVar = (a) suspendLambda.getContext().get(a.b);
        if (aVar != null && aVar.f11749a == this) {
            return Boolean.valueOf(!this.f11778c.isEmpty());
        }
        v.G(21, "Attempted to use connection on a different coroutine");
        throw null;
    }

    @Override // androidx.room.coroutines.n
    public final androidx.sqlite.a d() {
        return this.f11777a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public final Object e(Transactor$SQLiteTransactionType transactor$SQLiteTransactionType, ContinuationImpl continuationImpl) {
        PooledConnectionImpl$beginTransaction$1 pooledConnectionImpl$beginTransaction$1;
        e eVar;
        if (continuationImpl instanceof PooledConnectionImpl$beginTransaction$1) {
            pooledConnectionImpl$beginTransaction$1 = (PooledConnectionImpl$beginTransaction$1) continuationImpl;
            int i2 = pooledConnectionImpl$beginTransaction$1.f11727f;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                pooledConnectionImpl$beginTransaction$1.f11727f = i2 - Integer.MIN_VALUE;
            } else {
                pooledConnectionImpl$beginTransaction$1 = new PooledConnectionImpl$beginTransaction$1(this, continuationImpl);
            }
        } else {
            pooledConnectionImpl$beginTransaction$1 = new PooledConnectionImpl$beginTransaction$1(this, continuationImpl);
        }
        Object obj = pooledConnectionImpl$beginTransaction$1.f11725d;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = pooledConnectionImpl$beginTransaction$1.f11727f;
        if (i3 == 0) {
            kotlin.l.b(obj);
            pooledConnectionImpl$beginTransaction$1.f11723a = this;
            pooledConnectionImpl$beginTransaction$1.b = transactor$SQLiteTransactionType;
            eVar = this.f11777a;
            pooledConnectionImpl$beginTransaction$1.f11724c = eVar;
            pooledConnectionImpl$beginTransaction$1.f11727f = 1;
            if (eVar.b.a(pooledConnectionImpl$beginTransaction$1) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            e eVar2 = pooledConnectionImpl$beginTransaction$1.f11724c;
            transactor$SQLiteTransactionType = pooledConnectionImpl$beginTransaction$1.b;
            m mVar = pooledConnectionImpl$beginTransaction$1.f11723a;
            kotlin.l.b(obj);
            eVar = eVar2;
            this = mVar;
        }
        try {
            r rVar = this.f11778c;
            e eVar3 = this.f11777a;
            int size = rVar.size();
            if (rVar.isEmpty()) {
                int i4 = l.f11776a[transactor$SQLiteTransactionType.ordinal()];
                if (i4 == 1) {
                    v.k(eVar3, "BEGIN DEFERRED TRANSACTION");
                } else if (i4 == 2) {
                    v.k(eVar3, "BEGIN IMMEDIATE TRANSACTION");
                } else {
                    if (i4 != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    v.k(eVar3, "BEGIN EXCLUSIVE TRANSACTION");
                }
            } else {
                v.k(eVar3, "SAVEPOINT '" + size + '\'');
            }
            rVar.addLast(new k(size));
            Unit unit = Unit.f87273a;
            eVar.e(null);
            return unit;
        } catch (Throwable th) {
            eVar.e(null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object f(boolean z, ContinuationImpl continuationImpl) {
        PooledConnectionImpl$endTransaction$1 pooledConnectionImpl$endTransaction$1;
        e eVar;
        if (continuationImpl instanceof PooledConnectionImpl$endTransaction$1) {
            pooledConnectionImpl$endTransaction$1 = (PooledConnectionImpl$endTransaction$1) continuationImpl;
            int i2 = pooledConnectionImpl$endTransaction$1.f11732f;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                pooledConnectionImpl$endTransaction$1.f11732f = i2 - Integer.MIN_VALUE;
            } else {
                pooledConnectionImpl$endTransaction$1 = new PooledConnectionImpl$endTransaction$1(this, continuationImpl);
            }
        } else {
            pooledConnectionImpl$endTransaction$1 = new PooledConnectionImpl$endTransaction$1(this, continuationImpl);
        }
        Object obj = pooledConnectionImpl$endTransaction$1.f11730d;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = pooledConnectionImpl$endTransaction$1.f11732f;
        if (i3 == 0) {
            kotlin.l.b(obj);
            pooledConnectionImpl$endTransaction$1.f11728a = this;
            eVar = this.f11777a;
            pooledConnectionImpl$endTransaction$1.b = eVar;
            pooledConnectionImpl$endTransaction$1.f11729c = z;
            pooledConnectionImpl$endTransaction$1.f11732f = 1;
            if (eVar.b.a(pooledConnectionImpl$endTransaction$1) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            z = pooledConnectionImpl$endTransaction$1.f11729c;
            e eVar2 = pooledConnectionImpl$endTransaction$1.b;
            m mVar = pooledConnectionImpl$endTransaction$1.f11728a;
            kotlin.l.b(obj);
            eVar = eVar2;
            this = mVar;
        }
        try {
            r rVar = this.f11778c;
            e eVar3 = this.f11777a;
            if (rVar.isEmpty()) {
                throw new IllegalStateException("Not in a transaction");
            }
            k kVar = (k) f0.C(rVar);
            if (z) {
                kVar.getClass();
                if (rVar.isEmpty()) {
                    v.k(eVar3, "END TRANSACTION");
                } else {
                    v.k(eVar3, "RELEASE SAVEPOINT '" + kVar.f11775a + '\'');
                }
            } else if (rVar.isEmpty()) {
                v.k(eVar3, "ROLLBACK TRANSACTION");
            } else {
                v.k(eVar3, "ROLLBACK TRANSACTION TO SAVEPOINT '" + kVar.f11775a + '\'');
            }
            Unit unit = Unit.f87273a;
            eVar.e(null);
            return unit;
        } catch (Throwable th) {
            eVar.e(null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:42:0x0098  */
    /* JADX WARN: Code duplicated, block: B:46:0x00a4 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:57:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:59:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object g(Transactor$SQLiteTransactionType transactor$SQLiteTransactionType, Function2 function2, ContinuationImpl continuationImpl) throws Throwable {
        PooledConnectionImpl$transaction$1 pooledConnectionImpl$transaction$1;
        m mVar;
        int i2;
        SQLException e2;
        Throwable th;
        boolean z;
        if (continuationImpl instanceof PooledConnectionImpl$transaction$1) {
            pooledConnectionImpl$transaction$1 = (PooledConnectionImpl$transaction$1) continuationImpl;
            int i3 = pooledConnectionImpl$transaction$1.f11737f;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                pooledConnectionImpl$transaction$1.f11737f = i3 - Integer.MIN_VALUE;
            } else {
                pooledConnectionImpl$transaction$1 = new PooledConnectionImpl$transaction$1(this, continuationImpl);
            }
        } else {
            pooledConnectionImpl$transaction$1 = new PooledConnectionImpl$transaction$1(this, continuationImpl);
        }
        Object objInvoke = pooledConnectionImpl$transaction$1.f11735d;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i4 = pooledConnectionImpl$transaction$1.f11737f;
        try {
            if (i4 == 0) {
                kotlin.l.b(objInvoke);
                if (transactor$SQLiteTransactionType == null) {
                    transactor$SQLiteTransactionType = Transactor$SQLiteTransactionType.DEFERRED;
                }
                pooledConnectionImpl$transaction$1.f11733a = this;
                pooledConnectionImpl$transaction$1.b = (Serializable) function2;
                pooledConnectionImpl$transaction$1.f11737f = 1;
                if (e(transactor$SQLiteTransactionType, pooledConnectionImpl$transaction$1) != coroutineSingletons) {
                }
                return coroutineSingletons;
            }
            if (i4 == 1) {
                function2 = (Function2) pooledConnectionImpl$transaction$1.b;
                this = (m) pooledConnectionImpl$transaction$1.f11733a;
                kotlin.l.b(objInvoke);
            } else {
                if (i4 != 2) {
                    if (i4 == 3 || i4 == 4) {
                        Object obj = pooledConnectionImpl$transaction$1.f11733a;
                        kotlin.l.b(objInvoke);
                        return obj;
                    }
                    if (i4 != 5) {
                        defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    th = (Throwable) pooledConnectionImpl$transaction$1.b;
                    th = (Throwable) pooledConnectionImpl$transaction$1.f11733a;
                    try {
                        kotlin.l.b(objInvoke);
                        throw th;
                    } catch (SQLException e3) {
                        e2 = e3;
                        if (th != null) {
                            throw e2;
                        }
                        kotlin.e.a(th, e2);
                        throw th;
                    }
                }
                i2 = pooledConnectionImpl$transaction$1.f11734c;
                mVar = (m) pooledConnectionImpl$transaction$1.f11733a;
                try {
                    kotlin.l.b(objInvoke);
                    z = i2 != 0;
                    pooledConnectionImpl$transaction$1.f11733a = objInvoke;
                    pooledConnectionImpl$transaction$1.f11737f = 3;
                    if (mVar.f(z, pooledConnectionImpl$transaction$1) != coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    return objInvoke;
                } catch (Throwable th2) {
                    th = th2;
                    this = mVar;
                    try {
                        throw th;
                    } catch (Throwable th3) {
                        try {
                            pooledConnectionImpl$transaction$1.f11733a = th;
                            pooledConnectionImpl$transaction$1.b = th3;
                            pooledConnectionImpl$transaction$1.f11737f = 5;
                            if (this.f(false, pooledConnectionImpl$transaction$1) != coroutineSingletons) {
                                throw th3;
                            }
                        } catch (SQLException e4) {
                            e2 = e4;
                            th = th3;
                            if (th != null) {
                                throw e2;
                            }
                            kotlin.e.a(th, e2);
                            throw th;
                        }
                    }
                }
            }
            j jVar = new j(this);
            pooledConnectionImpl$transaction$1.f11733a = this;
            pooledConnectionImpl$transaction$1.b = null;
            pooledConnectionImpl$transaction$1.f11734c = 1;
            pooledConnectionImpl$transaction$1.f11737f = 2;
            objInvoke = function2.invoke(jVar, pooledConnectionImpl$transaction$1);
            if (objInvoke != coroutineSingletons) {
                mVar = this;
                i2 = 1;
                if (i2 != 0) {
                }
                pooledConnectionImpl$transaction$1.f11733a = objInvoke;
                pooledConnectionImpl$transaction$1.f11737f = 3;
                if (mVar.f(z, pooledConnectionImpl$transaction$1) != coroutineSingletons) {
                    return objInvoke;
                }
            }
            return coroutineSingletons;
        } catch (Throwable th4) {
            th = th4;
            throw th;
        }
    }
}
