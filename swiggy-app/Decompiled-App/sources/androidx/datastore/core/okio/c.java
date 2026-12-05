package androidx.datastore.core.okio;

import androidx.datastore.core.t;
import androidx.datastore.core.w;
import com.newrelic.agent.android.payload.AbstractFileStore;
import defpackage.e;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import okio.e0;
import okio.o;

/* JADX INFO: loaded from: classes3.dex */
public final class c implements w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final o f10354a;
    public final e0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.appcompat.app.w f10355c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final t f10356d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Function0 f10357e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final i.c f10358f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final kotlinx.coroutines.sync.c f10359g;

    public c(o oVar, e0 e0Var, androidx.appcompat.app.w wVar, t tVar, Function0 function0) {
        oVar.getClass();
        e0Var.getClass();
        tVar.getClass();
        this.f10354a = oVar;
        this.b = e0Var;
        this.f10355c = wVar;
        this.f10356d = tVar;
        this.f10357e = function0;
        this.f10358f = new i.c(16);
        this.f10359g = kotlinx.coroutines.sync.d.a();
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0079 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:31:0x007b  */
    /* JADX WARN: Code duplicated, block: B:50:0x0081 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [kotlin.jvm.functions.c] */
    /* JADX WARN: Type inference failed for: r11v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v11 */
    /* JADX WARN: Type inference failed for: r11v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v13 */
    /* JADX WARN: Type inference failed for: r11v15 */
    /* JADX WARN: Type inference failed for: r11v17 */
    /* JADX WARN: Type inference failed for: r11v18 */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v3 */
    @Override // androidx.datastore.core.w
    public final Object b(kotlin.jvm.functions.c cVar, ContinuationImpl continuationImpl) throws Throwable {
        OkioStorageConnection$readScope$1 okioStorageConnection$readScope$1;
        Throwable th;
        a aVar;
        c cVar2;
        boolean z;
        ?? r11;
        if (continuationImpl instanceof OkioStorageConnection$readScope$1) {
            okioStorageConnection$readScope$1 = (OkioStorageConnection$readScope$1) continuationImpl;
            int i2 = okioStorageConnection$readScope$1.f10333f;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                okioStorageConnection$readScope$1.f10333f = i2 - Integer.MIN_VALUE;
            } else {
                okioStorageConnection$readScope$1 = new OkioStorageConnection$readScope$1(this, continuationImpl);
            }
        } else {
            okioStorageConnection$readScope$1 = new OkioStorageConnection$readScope$1(this, continuationImpl);
        }
        ?? r12 = okioStorageConnection$readScope$1.f10331d;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = okioStorageConnection$readScope$1.f10333f;
        try {
            if (i3 == 0) {
                l.b(r12);
                if (((AtomicBoolean) this.f10358f.b).get()) {
                    e.f("StorageConnection has already been disposed.");
                    return null;
                }
                boolean zG = this.f10359g.g();
                a aVar2 = new a(this.f10354a, this.b, this.f10355c);
                try {
                    Boolean boolValueOf = Boolean.valueOf(zG);
                    okioStorageConnection$readScope$1.f10329a = this;
                    okioStorageConnection$readScope$1.b = aVar2;
                    okioStorageConnection$readScope$1.f10330c = zG;
                    okioStorageConnection$readScope$1.f10333f = 1;
                    Object objInvoke = cVar.invoke(aVar2, boolValueOf, okioStorageConnection$readScope$1);
                    if (objInvoke == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    cVar2 = this;
                    z = zG ? 1 : 0;
                    r11 = objInvoke;
                    aVar = aVar2;
                    aVar.close();
                    th = null;
                    if (th != null) {
                        throw th;
                    }
                    if (z) {
                        cVar2.f10359g.e(null);
                    }
                    return r11;
                } catch (Throwable th2) {
                    th = th2;
                    aVar = aVar2;
                    r12 = zG;
                    aVar.close();
                    throw th;
                }
            }
            if (i3 != 1) {
                e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            z = okioStorageConnection$readScope$1.f10330c;
            aVar = okioStorageConnection$readScope$1.b;
            cVar2 = okioStorageConnection$readScope$1.f10329a;
            try {
                l.b(r12);
                r11 = r12;
                try {
                    aVar.close();
                    th = null;
                } catch (Throwable th3) {
                    th = th3;
                }
                if (th != null) {
                    if (z) {
                        cVar2.f10359g.e(null);
                    }
                    return r11;
                }
                try {
                    throw th;
                } catch (Throwable th4) {
                    th = th4;
                    r12 = z;
                    this = cVar2;
                }
            } catch (Throwable th5) {
                r12 = z ? 1 : 0;
                this = cVar2;
                th = th5;
                try {
                    aVar.close();
                    throw th;
                } catch (Throwable th6) {
                    kotlin.e.a(th, th6);
                    throw th;
                }
            }
        } catch (Throwable th7) {
            th = th7;
        }
        if (r12 != 0) {
            this.f10359g.e(null);
        }
        throw th;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00bf A[Catch: all -> 0x00cf, IOException -> 0x00d2, TRY_ENTER, TryCatch #9 {IOException -> 0x00d2, all -> 0x00cf, blocks: (B:38:0x00bf, B:40:0x00c7, B:48:0x00db, B:55:0x00ea, B:54:0x00e7), top: B:73:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:40:0x00c7 A[Catch: all -> 0x00cf, IOException -> 0x00d2, TRY_LEAVE, TryCatch #9 {IOException -> 0x00d2, all -> 0x00cf, blocks: (B:38:0x00bf, B:40:0x00c7, B:48:0x00db, B:55:0x00ea, B:54:0x00e7), top: B:73:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x00db A[Catch: all -> 0x00cf, IOException -> 0x00d2, TRY_ENTER, TRY_LEAVE, TryCatch #9 {IOException -> 0x00d2, all -> 0x00cf, blocks: (B:38:0x00bf, B:40:0x00c7, B:48:0x00db, B:55:0x00ea, B:54:0x00e7), top: B:73:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [okio.o] */
    /* JADX WARN: Type inference failed for: r0v3, types: [okio.o] */
    /* JADX WARN: Type inference failed for: r11v1, types: [okio.e0] */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v11 */
    /* JADX WARN: Type inference failed for: r12v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r12v4, types: [kotlinx.coroutines.sync.a] */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v3, types: [androidx.datastore.core.okio.c] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // androidx.datastore.core.w
    public final Object c(Function2 function2, ContinuationImpl continuationImpl) throws Throwable {
        OkioStorageConnection$writeScope$1 okioStorageConnection$writeScope$1;
        ?? r11;
        ?? r1;
        Function2 function3;
        e0 e0Var;
        kotlinx.coroutines.sync.a aVar;
        o oVar;
        e0 e0VarE;
        d dVar;
        androidx.datastore.core.b bVar;
        Throwable th;
        c cVar;
        kotlinx.coroutines.sync.a aVar2;
        e0 e0Var2;
        if (continuationImpl instanceof OkioStorageConnection$writeScope$1) {
            OkioStorageConnection$writeScope$1 okioStorageConnection$writeScope$2 = (OkioStorageConnection$writeScope$1) continuationImpl;
            int i2 = okioStorageConnection$writeScope$2.f10339g;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                okioStorageConnection$writeScope$2.f10339g = i2 - Integer.MIN_VALUE;
                okioStorageConnection$writeScope$1 = okioStorageConnection$writeScope$2;
            } else {
                okioStorageConnection$writeScope$1 = new OkioStorageConnection$writeScope$1(this, continuationImpl);
            }
        } else {
            okioStorageConnection$writeScope$1 = new OkioStorageConnection$writeScope$1(this, continuationImpl);
        }
        ?? r12 = okioStorageConnection$writeScope$1.f10337e;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = okioStorageConnection$writeScope$1.f10339g;
        try {
            try {
                try {
                    try {
                        if (i3 == 0) {
                            l.b(r12);
                            if (((AtomicBoolean) this.f10358f.b).get()) {
                                e.f("StorageConnection has already been disposed.");
                                return null;
                            }
                            e0 e0VarC = this.b.c();
                            if (e0VarC == null) {
                                e.f("must have a parent path");
                                return null;
                            }
                            this.f10354a.createDirectories(e0VarC, false);
                            okioStorageConnection$writeScope$1.f10334a = this;
                            okioStorageConnection$writeScope$1.b = function2;
                            okioStorageConnection$writeScope$1.f10335c = e0VarC;
                            kotlinx.coroutines.sync.c cVar2 = this.f10359g;
                            okioStorageConnection$writeScope$1.f10336d = cVar2;
                            okioStorageConnection$writeScope$1.f10339g = 1;
                            if (cVar2.a(okioStorageConnection$writeScope$1) != coroutineSingletons) {
                                function3 = function2;
                                e0Var = e0VarC;
                                aVar = cVar2;
                            }
                            return coroutineSingletons;
                        }
                        if (i3 != 1) {
                            if (i3 != 2) {
                                e.f("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            bVar = (androidx.datastore.core.b) okioStorageConnection$writeScope$1.f10336d;
                            e0 e0Var3 = okioStorageConnection$writeScope$1.f10335c;
                            kotlinx.coroutines.sync.a aVar3 = (kotlinx.coroutines.sync.a) okioStorageConnection$writeScope$1.b;
                            cVar = okioStorageConnection$writeScope$1.f10334a;
                            try {
                                l.b(r12);
                                aVar2 = aVar3;
                                e0Var2 = e0Var3;
                                try {
                                    bVar.close();
                                    th = null;
                                } catch (Throwable th2) {
                                    th = th2;
                                }
                                if (th == null) {
                                    throw th;
                                }
                                if (cVar.f10354a.exists(e0Var2)) {
                                    cVar.f10354a.atomicMove(e0Var2, cVar.b);
                                }
                                aVar2.e(null);
                                return Unit.f87273a;
                            } catch (Throwable th3) {
                                th = th3;
                                try {
                                    bVar.close();
                                } catch (Throwable th4) {
                                    kotlin.e.a(th, th4);
                                }
                                throw th;
                            }
                        }
                        kotlinx.coroutines.sync.a aVar4 = (kotlinx.coroutines.sync.a) okioStorageConnection$writeScope$1.f10336d;
                        e0Var = okioStorageConnection$writeScope$1.f10335c;
                        Function2 function4 = (Function2) okioStorageConnection$writeScope$1.b;
                        c cVar3 = okioStorageConnection$writeScope$1.f10334a;
                        l.b(r12);
                        aVar = aVar4;
                        this = cVar3;
                        function3 = function4;
                        okioStorageConnection$writeScope$1.f10334a = this;
                        okioStorageConnection$writeScope$1.b = aVar;
                        okioStorageConnection$writeScope$1.f10335c = e0VarE;
                        okioStorageConnection$writeScope$1.f10336d = dVar;
                        okioStorageConnection$writeScope$1.f10339g = 2;
                        if (function3.invoke(dVar, okioStorageConnection$writeScope$1) != coroutineSingletons) {
                            cVar = this;
                            bVar = dVar;
                            aVar2 = aVar;
                            e0Var2 = e0VarE;
                            bVar.close();
                            th = null;
                            if (th == null) {
                                throw th;
                            }
                            if (cVar.f10354a.exists(e0Var2)) {
                                cVar.f10354a.atomicMove(e0Var2, cVar.b);
                            }
                            aVar2.e(null);
                            return Unit.f87273a;
                        }
                        return coroutineSingletons;
                    } catch (Throwable th5) {
                        bVar = dVar;
                        th = th5;
                        bVar.close();
                        throw th;
                    }
                    oVar.delete(e0VarE, false);
                    dVar = new d(oVar, e0VarE, this.f10355c);
                } catch (IOException e2) {
                    r1 = this;
                    e = e2;
                    r11 = e0VarE;
                    if (!r1.f10354a.exists(r11)) {
                        throw e;
                    }
                    try {
                        r1.f10354a.delete(r11);
                        throw e;
                    } catch (IOException unused) {
                        throw e;
                    }
                }
                e0 e0Var4 = this.b;
                oVar = this.f10354a;
                e0VarE = e0Var.e(e0Var4.b().concat(AbstractFileStore.TMP_SUFFIX));
            } catch (Throwable th6) {
                th = th6;
                r12.e(null);
                throw th;
            }
        } catch (IOException e3) {
            e = e3;
            r1 = okioStorageConnection$writeScope$1;
            r11 = function2;
        } catch (Throwable th7) {
            th = th7;
            r12 = AbstractFileStore.TMP_SUFFIX;
            r12.e(null);
            throw th;
        }
    }

    @Override // androidx.datastore.core.b
    public final void close() {
        ((AtomicBoolean) this.f10358f.b).set(true);
        ((OkioStorage$createConnection$2) this.f10357e).invoke();
    }

    @Override // androidx.datastore.core.w
    public final t e() {
        return this.f10356d;
    }
}
