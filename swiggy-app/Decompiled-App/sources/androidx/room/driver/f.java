package androidx.room.driver;

import android.database.sqlite.SQLiteDatabase;
import androidx.room.Transactor$SQLiteTransactionType;
import androidx.room.coroutines.n;
import androidx.room.d0;
import androidx.work.impl.model.p;
import java.lang.reflect.Method;
import kotlin.Lazy;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.l;

/* JADX INFO: loaded from: classes.dex */
public final class f implements d0, n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f11789a;

    public f(a aVar) {
        this.f11789a = aVar;
    }

    @Override // androidx.room.d0
    public final Object a(Transactor$SQLiteTransactionType transactor$SQLiteTransactionType, Function2 function2, SuspendLambda suspendLambda) {
        return e(transactor$SQLiteTransactionType, function2, suspendLambda);
    }

    @Override // androidx.room.n
    public final Object b(String str, Function1 function1, ContinuationImpl continuationImpl) {
        i iVarU1 = this.f11789a.u1(str);
        try {
            Object objInvoke = function1.invoke(iVarU1);
            com.google.android.gms.dynamite.f.S(iVarU1, null);
            return objInvoke;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                com.google.android.gms.dynamite.f.S(iVarU1, th);
                throw th2;
            }
        }
    }

    @Override // androidx.room.d0
    public final Object c(SuspendLambda suspendLambda) {
        return Boolean.valueOf(this.f11789a.f11784a.s());
    }

    @Override // androidx.room.coroutines.n
    public final androidx.sqlite.a d() {
        return this.f11789a;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x009d  */
    /* JADX WARN: Code duplicated, block: B:50:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e(Transactor$SQLiteTransactionType transactor$SQLiteTransactionType, Function2 function2, ContinuationImpl continuationImpl) throws Throwable {
        SupportSQLitePooledConnection$transaction$1 supportSQLitePooledConnection$transaction$1;
        f fVar;
        androidx.sqlite.db.framework.b bVar;
        if (continuationImpl instanceof SupportSQLitePooledConnection$transaction$1) {
            supportSQLitePooledConnection$transaction$1 = (SupportSQLitePooledConnection$transaction$1) continuationImpl;
            int i2 = supportSQLitePooledConnection$transaction$1.f11783e;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                supportSQLitePooledConnection$transaction$1.f11783e = i2 - Integer.MIN_VALUE;
            } else {
                supportSQLitePooledConnection$transaction$1 = new SupportSQLitePooledConnection$transaction$1(this, continuationImpl);
            }
        } else {
            supportSQLitePooledConnection$transaction$1 = new SupportSQLitePooledConnection$transaction$1(this, continuationImpl);
        }
        Object obj = supportSQLitePooledConnection$transaction$1.f11781c;
        Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = supportSQLitePooledConnection$transaction$1.f11783e;
        if (i3 == 0) {
            l.b(obj);
            androidx.sqlite.db.framework.b bVar2 = this.f11789a.f11784a;
            bVar2.s();
            int i4 = e.f11788a[transactor$SQLiteTransactionType.ordinal()];
            if (i4 == 1) {
                SQLiteDatabase sQLiteDatabase = bVar2.f12000a;
                Lazy lazy = androidx.sqlite.db.framework.b.f11999e;
                if (((Method) lazy.getF87262a()) != null) {
                    Lazy lazy2 = androidx.sqlite.db.framework.b.f11998d;
                    if (((Method) lazy2.getF87262a()) != null) {
                        Method method = (Method) lazy.getF87262a();
                        method.getClass();
                        Method method2 = (Method) lazy2.getF87262a();
                        method2.getClass();
                        Object objInvoke = method2.invoke(sQLiteDatabase, null);
                        if (objInvoke != null) {
                            method.invoke(objInvoke, 0, null, 0, null);
                        } else {
                            defpackage.e.f("Required value was null.");
                        }
                    } else {
                        bVar2.a();
                    }
                } else {
                    bVar2.a();
                }
            } else if (i4 == 2) {
                bVar2.d();
            } else {
                if (i4 != 3) {
                    p.j();
                    return null;
                }
                bVar2.a();
            }
            try {
                Object dVar = new d(this);
                supportSQLitePooledConnection$transaction$1.f11780a = this;
                supportSQLitePooledConnection$transaction$1.b = bVar2;
                supportSQLitePooledConnection$transaction$1.f11783e = 1;
                Object objInvoke2 = function2.invoke(dVar, supportSQLitePooledConnection$transaction$1);
                if (objInvoke2 == obj2) {
                    return obj2;
                }
                fVar = this;
                bVar = bVar2;
                obj = objInvoke2;
            } catch (Throwable th) {
                th = th;
                fVar = this;
                bVar = bVar2;
                bVar.k();
                if (!bVar.s()) {
                    fVar.getClass();
                }
                throw th;
            }
        } else {
            if (i3 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            bVar = supportSQLitePooledConnection$transaction$1.b;
            fVar = supportSQLitePooledConnection$transaction$1.f11780a;
            try {
                l.b(obj);
            } catch (Throwable th2) {
                th = th2;
                bVar.k();
                if (!bVar.s()) {
                    fVar.getClass();
                }
                throw th;
            }
        }
        bVar.v();
        bVar.k();
        if (!bVar.s()) {
            fVar.getClass();
        }
        return obj;
    }
}
