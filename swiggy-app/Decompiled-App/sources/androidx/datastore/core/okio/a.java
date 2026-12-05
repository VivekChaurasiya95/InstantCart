package androidx.datastore.core.okio;

import androidx.appcompat.app.w;
import androidx.datastore.core.s;
import com.facebook.internal.x;
import defpackage.e;
import java.io.Closeable;
import java.io.FileNotFoundException;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.l;
import okio.e0;
import okio.j0;
import okio.k0;
import okio.o;

/* JADX INFO: loaded from: classes3.dex */
public class a implements s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final o f10345a;
    public final e0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final w f10346c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final i.c f10347d;

    public a(o oVar, e0 e0Var, w wVar) {
        oVar.getClass();
        e0Var.getClass();
        this.f10345a = oVar;
        this.b = e0Var;
        this.f10346c = wVar;
        this.f10347d = new i.c(16);
    }

    /* JADX WARN: Code duplicated, block: B:48:0x009f A[Catch: FileNotFoundException -> 0x0099, TryCatch #6 {FileNotFoundException -> 0x0099, blocks: (B:48:0x009f, B:49:0x00a3, B:44:0x0095, B:41:0x0090), top: B:83:0x0090, inners: #4 }] */
    /* JADX WARN: Code duplicated, block: B:49:0x00a3 A[Catch: FileNotFoundException -> 0x0099, TRY_LEAVE, TryCatch #6 {FileNotFoundException -> 0x0099, blocks: (B:48:0x009f, B:49:0x00a3, B:44:0x0095, B:41:0x0090), top: B:83:0x0090, inners: #4 }] */
    /* JADX WARN: Code duplicated, block: B:52:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:70:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:77:0x007f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code duplicated, block: B:83:0x0090 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00cd, code lost:
    
        if (r8 == r1) goto L55;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v12, types: [androidx.datastore.core.okio.a] */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r7v0, types: [androidx.datastore.core.okio.a, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v19, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r7v24 */
    /* JADX WARN: Type inference failed for: r7v25 */
    /* JADX WARN: Type inference failed for: r7v6, types: [androidx.datastore.core.okio.a] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object f(a aVar, ContinuationImpl continuationImpl) throws Throwable {
        OkioReadScope$readData$1 okioReadScope$readData$1;
        ?? r2;
        k0 k0Var;
        Throwable th;
        o oVar;
        w wVar;
        e0 e0Var;
        Throwable th2;
        if (continuationImpl instanceof OkioReadScope$readData$1) {
            okioReadScope$readData$1 = (OkioReadScope$readData$1) continuationImpl;
            int i2 = okioReadScope$readData$1.f10328e;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                okioReadScope$readData$1.f10328e = i2 - Integer.MIN_VALUE;
            } else {
                okioReadScope$readData$1 = new OkioReadScope$readData$1(aVar, continuationImpl);
            }
        } else {
            okioReadScope$readData$1 = new OkioReadScope$readData$1(aVar, continuationImpl);
        }
        Object objA = okioReadScope$readData$1.f10326c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = okioReadScope$readData$1.f10328e;
        Throwable th3 = null;
        try {
            if (i3 == 0) {
                l.b(objA);
                if (((AtomicBoolean) aVar.f10347d.b).get()) {
                    e.f("This scope has already been closed.");
                    return null;
                }
                try {
                    k0 k0VarS = x.s(aVar.f10345a.source(aVar.b));
                    try {
                        w wVar2 = aVar.f10346c;
                        okioReadScope$readData$1.f10325a = aVar;
                        okioReadScope$readData$1.b = k0VarS;
                        okioReadScope$readData$1.f10328e = 1;
                        Object objA2 = ((in.swiggy.android.dataencryption.userdetails.e) wVar2.f330a).a(new j0(k0VarS));
                        if (objA2 != coroutineSingletons) {
                            k0Var = k0VarS;
                            objA = objA2;
                            if (k0Var != null) {
                                k0Var.close();
                            }
                            th2 = null;
                            if (th2 == null) {
                                throw th2;
                            }
                            objA.getClass();
                            return objA;
                        }
                        return coroutineSingletons;
                    } catch (Throwable th4) {
                        r2 = aVar;
                        k0Var = k0VarS;
                        th = th4;
                        if (k0Var != null) {
                            k0Var.close();
                        }
                        th2 = th;
                        objA = null;
                    }
                } catch (FileNotFoundException unused) {
                    oVar = aVar.f10345a;
                    wVar = aVar.f10346c;
                    e0Var = aVar.b;
                    if (oVar.exists(e0Var)) {
                        return new in.swiggy.android.dataencryption.userdetails.d();
                    }
                    k0 k0VarS2 = x.s(aVar.f10345a.source(e0Var));
                    okioReadScope$readData$1.f10325a = k0VarS2;
                    okioReadScope$readData$1.b = null;
                    okioReadScope$readData$1.f10328e = 2;
                    objA = ((in.swiggy.android.dataencryption.userdetails.e) wVar.f330a).a(new j0(k0VarS2));
                    aVar = k0VarS2;
                }
            } else {
                if (i3 == 1) {
                    k0Var = okioReadScope$readData$1.b;
                    r2 = (a) okioReadScope$readData$1.f10325a;
                    try {
                        l.b(objA);
                        if (k0Var != null) {
                            try {
                                k0Var.close();
                            } catch (Throwable th5) {
                                th2 = th5;
                            }
                        }
                        th2 = null;
                    } catch (Throwable th6) {
                        th = th6;
                        if (k0Var != null) {
                            try {
                                try {
                                    k0Var.close();
                                } catch (Throwable th7) {
                                    kotlin.e.a(th, th7);
                                }
                            } catch (FileNotFoundException unused2) {
                                aVar = r2;
                                oVar = aVar.f10345a;
                                wVar = aVar.f10346c;
                                e0Var = aVar.b;
                                if (oVar.exists(e0Var)) {
                                    return new in.swiggy.android.dataencryption.userdetails.d();
                                }
                                k0 k0VarS3 = x.s(aVar.f10345a.source(e0Var));
                                okioReadScope$readData$1.f10325a = k0VarS3;
                                okioReadScope$readData$1.b = null;
                                okioReadScope$readData$1.f10328e = 2;
                                objA = ((in.swiggy.android.dataencryption.userdetails.e) wVar.f330a).a(new j0(k0VarS3));
                                aVar = k0VarS3;
                            }
                        }
                        th2 = th;
                        objA = null;
                    }
                    if (th2 == null) {
                        throw th2;
                    }
                    objA.getClass();
                    return objA;
                }
                if (i3 != 2) {
                    e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                Closeable closeable = (Closeable) okioReadScope$readData$1.f10325a;
                l.b(objA);
                aVar = closeable;
                if (aVar != 0) {
                    try {
                        aVar.close();
                    } catch (Throwable th8) {
                        th3 = th8;
                    }
                }
            }
        } catch (Throwable th9) {
            if (aVar != 0) {
                try {
                    aVar.close();
                } catch (Throwable th10) {
                    kotlin.e.a(th9, th10);
                }
            }
            th3 = th9;
            objA = null;
        }
        if (th3 != null) {
            throw th3;
        }
        objA.getClass();
        return objA;
    }

    @Override // androidx.datastore.core.s
    public final Object a(kotlin.coroutines.d dVar) {
        return f(this, (ContinuationImpl) dVar);
    }

    @Override // androidx.datastore.core.b
    public final void close() {
        ((AtomicBoolean) this.f10347d.b).set(true);
    }
}
