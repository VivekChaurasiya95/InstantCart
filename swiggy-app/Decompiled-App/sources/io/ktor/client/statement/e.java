package io.ktor.client.statement;

import in.swiggy.android.dish.dishviewmodels.s;
import io.ktor.client.plugins.i;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.f;
import kotlinx.coroutines.h1;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes8.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final io.ktor.client.request.c f86098a;
    public final io.ktor.client.a b;

    public e(io.ktor.client.request.c cVar, io.ktor.client.a aVar) {
        cVar.getClass();
        aVar.getClass();
        this.f86098a = cVar;
        this.b = aVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(io.ktor.client.call.e eVar, Throwable th, ContinuationImpl continuationImpl) {
        HttpStatement$cleanup$2 httpStatement$cleanup$2;
        if (continuationImpl instanceof HttpStatement$cleanup$2) {
            httpStatement$cleanup$2 = (HttpStatement$cleanup$2) continuationImpl;
            int i2 = httpStatement$cleanup$2.f86074c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                httpStatement$cleanup$2.f86074c = i2 - Integer.MIN_VALUE;
            } else {
                httpStatement$cleanup$2 = new HttpStatement$cleanup$2(this, continuationImpl);
            }
        } else {
            httpStatement$cleanup$2 = new HttpStatement$cleanup$2(this, continuationImpl);
        }
        Object obj = httpStatement$cleanup$2.f86073a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = httpStatement$cleanup$2.f86074c;
        if (i3 == 0) {
            l.b(obj);
            h1 h1Var = (h1) n.r(eVar.getCoroutineContext());
            if (th == null) {
                h1Var.W(Unit.f87273a);
            } else if (th instanceof CancellationException) {
                h1Var.x((CancellationException) th);
            } else {
                h1Var.x(f.a("Exception occurred during request execution", th));
            }
            io.ktor.util.a aVar = i.f86019a;
            io.ktor.util.e attributes = eVar.J2().getAttributes();
            io.ktor.util.a aVar2 = i.b;
            attributes.getClass();
            aVar2.getClass();
            if (!attributes.c().containsKey(aVar2)) {
                try {
                    io.ktor.utils.io.n.a(eVar.a());
                } catch (Throwable unused) {
                }
            }
            httpStatement$cleanup$2.f86074c = 1;
            if (h1Var.M(httpStatement$cleanup$2) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        return Unit.f87273a;
    }

    /* JADX WARN: Code duplicated, block: B:51:0x00d4 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00b9, code lost:
    
        if (r12 == r1) goto L64;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [io.ktor.client.statement.e] */
    /* JADX WARN: Type inference failed for: r11v11 */
    /* JADX WARN: Type inference failed for: r11v12 */
    /* JADX WARN: Type inference failed for: r11v13 */
    /* JADX WARN: Type inference failed for: r11v3, types: [io.ktor.client.statement.e] */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r12v1, types: [kotlin.jvm.functions.Function2] */
    /* JADX WARN: Type inference failed for: r12v11 */
    /* JADX WARN: Type inference failed for: r12v15 */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v13 */
    /* JADX WARN: Type inference failed for: r13v14 */
    /* JADX WARN: Type inference failed for: r13v15 */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v3, types: [int] */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r13v8 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v3, types: [io.ktor.client.call.e, java.lang.Object, kotlinx.coroutines.d0] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v5, types: [io.ktor.client.call.e] */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8, types: [io.ktor.client.call.e] */
    /* JADX WARN: Type inference failed for: r5v9, types: [io.ktor.client.call.e] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Function2 function2, ContinuationImpl continuationImpl) throws Throwable {
        HttpStatement$execute$1 httpStatement$execute$1;
        ?? r13;
        ?? r12;
        Object obj;
        ?? r2;
        Object objInvoke;
        Object obj2;
        int i2;
        ?? r5;
        int i3;
        Throwable th;
        ?? r6;
        int i4;
        Object objA;
        if (continuationImpl instanceof HttpStatement$execute$1) {
            httpStatement$execute$1 = (HttpStatement$execute$1) continuationImpl;
            int i5 = httpStatement$execute$1.f86082i;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                httpStatement$execute$1.f86082i = i5 - Integer.MIN_VALUE;
            } else {
                httpStatement$execute$1 = new HttpStatement$execute$1(this, continuationImpl);
            }
        } else {
            httpStatement$execute$1 = new HttpStatement$execute$1(this, continuationImpl);
        }
        Object obj3 = httpStatement$execute$1.f86080g;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i6 = httpStatement$execute$1.f86082i;
        int i7 = 1;
        try {
            try {
                if (i6 == 0) {
                    l.b(obj3);
                    httpStatement$execute$1.f86075a = function2;
                    r13 = 0;
                    httpStatement$execute$1.f86078e = 0;
                    httpStatement$execute$1.f86079f = 0;
                    httpStatement$execute$1.f86082i = 1;
                    Object objC = c(httpStatement$execute$1);
                    if (objC != coroutineSingletons) {
                        i7 = 0;
                        obj = objC;
                        r12 = function2;
                    }
                    return coroutineSingletons;
                }
                if (i6 == 1) {
                    int i8 = httpStatement$execute$1.f86079f;
                    int i9 = httpStatement$execute$1.f86078e;
                    Function2 function3 = (Function2) httpStatement$execute$1.f86075a;
                    l.b(obj3);
                    r13 = i8;
                    r12 = function3;
                    i7 = i9;
                    obj = obj3;
                } else {
                    if (i6 != 2 && i6 != 3) {
                        if (i6 == 4) {
                            Object obj4 = httpStatement$execute$1.f86076c;
                            l.b(obj3);
                            return obj4;
                        }
                        if (i6 != 5) {
                            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        Throwable th2 = httpStatement$execute$1.f86077d;
                        l.b(obj3);
                        throw th2;
                    }
                    i2 = httpStatement$execute$1.f86079f;
                    i4 = httpStatement$execute$1.f86078e;
                    r6 = httpStatement$execute$1.b;
                    try {
                        l.b(obj3);
                        i3 = i4;
                        r5 = r6;
                        obj2 = obj3;
                    } catch (Throwable th3) {
                        th = th3;
                        try {
                            throw th;
                        } catch (Throwable th4) {
                            httpStatement$execute$1.f86075a = null;
                            httpStatement$execute$1.b = null;
                            httpStatement$execute$1.f86076c = null;
                            httpStatement$execute$1.f86077d = th4;
                            httpStatement$execute$1.f86078e = i4;
                            httpStatement$execute$1.f86079f = i2;
                            httpStatement$execute$1.f86082i = 5;
                            if (this.a(r6, th, httpStatement$execute$1) != coroutineSingletons) {
                                throw th4;
                            }
                        }
                    }
                }
                httpStatement$execute$1.f86075a = null;
                httpStatement$execute$1.b = null;
                httpStatement$execute$1.f86076c = obj2;
                httpStatement$execute$1.f86078e = i3;
                httpStatement$execute$1.f86079f = i2;
                httpStatement$execute$1.f86082i = 4;
                objA = a(r5, null, httpStatement$execute$1);
                r2 = i3;
                this = objA;
                r13 = obj2;
                if (objA != coroutineSingletons) {
                    return obj2;
                }
                return coroutineSingletons;
                if (a.f86087a) {
                    CoroutineContext.Element element = r2.getCoroutineContext().get(kotlin.coroutines.f.i1);
                    element.getClass();
                    HttpStatement$execute$2$1 httpStatement$execute$2$1 = new HttpStatement$execute$2$1(r12, r2, null);
                    httpStatement$execute$1.f86075a = null;
                    httpStatement$execute$1.b = r2;
                    httpStatement$execute$1.f86078e = i7;
                    httpStatement$execute$1.f86079f = r13;
                    httpStatement$execute$1.f86082i = 2;
                    objInvoke = n.D(element, httpStatement$execute$2$1, httpStatement$execute$1);
                    if (objInvoke == coroutineSingletons) {
                        r2 = r2;
                        this = this;
                        r13 = r13;
                    } else {
                        ?? r7 = r13;
                        obj2 = objInvoke;
                        i2 = r7 == true ? 1 : 0;
                        r5 = r2;
                        i3 = i7;
                        httpStatement$execute$1.f86075a = null;
                        httpStatement$execute$1.b = null;
                        httpStatement$execute$1.f86076c = obj2;
                        httpStatement$execute$1.f86078e = i3;
                        httpStatement$execute$1.f86079f = i2;
                        httpStatement$execute$1.f86082i = 4;
                        objA = a(r5, null, httpStatement$execute$1);
                        r2 = i3;
                        this = objA;
                        r13 = obj2;
                        if (objA != coroutineSingletons) {
                            return obj2;
                        }
                    }
                } else {
                    httpStatement$execute$1.f86075a = null;
                    httpStatement$execute$1.b = r2;
                    httpStatement$execute$1.f86078e = i7;
                    httpStatement$execute$1.f86079f = r13;
                    httpStatement$execute$1.f86082i = 3;
                    objInvoke = r12.invoke(r2, httpStatement$execute$1);
                    r2 = r2;
                    this = this;
                    r13 = r13;
                }
                return coroutineSingletons;
            } catch (Throwable th5) {
                ?? r8 = r13;
                th = th5;
                i2 = r8 == true ? 1 : 0;
                r6 = r2;
                i4 = i7;
                throw th;
            }
            r2 = (io.ktor.client.call.e) obj;
        } catch (CancellationException e2) {
            throw s.e0(e2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(ContinuationImpl continuationImpl) throws Throwable {
        HttpStatement$fetchStreamingResponse$1 httpStatement$fetchStreamingResponse$1;
        if (continuationImpl instanceof HttpStatement$fetchStreamingResponse$1) {
            httpStatement$fetchStreamingResponse$1 = (HttpStatement$fetchStreamingResponse$1) continuationImpl;
            int i2 = httpStatement$fetchStreamingResponse$1.f86086c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                httpStatement$fetchStreamingResponse$1.f86086c = i2 - Integer.MIN_VALUE;
            } else {
                httpStatement$fetchStreamingResponse$1 = new HttpStatement$fetchStreamingResponse$1(this, continuationImpl);
            }
        } else {
            httpStatement$fetchStreamingResponse$1 = new HttpStatement$fetchStreamingResponse$1(this, continuationImpl);
        }
        Object objA = httpStatement$fetchStreamingResponse$1.f86085a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = httpStatement$fetchStreamingResponse$1.f86086c;
        try {
            if (i3 == 0) {
                l.b(objA);
                io.ktor.client.request.c cVar = new io.ktor.client.request.c();
                io.ktor.client.request.c cVar2 = this.f86098a;
                cVar2.getClass();
                cVar.f86051e = cVar2.f86051e;
                cVar.b(cVar2);
                io.ktor.util.a aVar = i.f86019a;
                cVar.f86052f.e(i.f86019a, Unit.f87273a);
                io.ktor.client.a aVar2 = this.b;
                httpStatement$fetchStreamingResponse$1.f86086c = 1;
                objA = aVar2.a(cVar, httpStatement$fetchStreamingResponse$1);
                if (objA == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i3 != 1) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                l.b(objA);
            }
            return ((io.ktor.client.call.a) objA).d();
        } catch (CancellationException e2) {
            throw s.e0(e2);
        }
    }

    public final String toString() {
        return "HttpStatement[" + this.f86098a.f86048a + ']';
    }
}
