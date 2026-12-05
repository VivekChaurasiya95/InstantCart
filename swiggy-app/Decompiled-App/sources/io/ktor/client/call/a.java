package io.ktor.client.call;

import io.ktor.client.plugins.i;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.a0;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.q;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.n;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public class a implements d0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f85813d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final io.ktor.util.a f85814e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final io.ktor.client.a f85815a;
    public io.ktor.client.request.b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public e f85816c;

    @NotNull
    private volatile /* synthetic */ int received = 0;

    static {
        a0 a0VarC;
        f fVarA = q.a(Object.class);
        try {
            a0VarC = q.c(Object.class);
        } catch (Throwable unused) {
            a0VarC = null;
        }
        f85814e = new io.ktor.util.a("CustomResponse", new io.ktor.util.reflect.a(fVarA, a0VarC));
        f85813d = AtomicIntegerFieldUpdater.newUpdater(a.class, "received");
    }

    public a(io.ktor.client.a aVar) {
        this.f85815a = aVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00b7, code lost:
    
        if (r8 == r1) goto L43;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(io.ktor.util.reflect.a aVar, ContinuationImpl continuationImpl) {
        HttpClientCall$bodyNullable$1 httpClientCall$bodyNullable$1;
        if (continuationImpl instanceof HttpClientCall$bodyNullable$1) {
            httpClientCall$bodyNullable$1 = (HttpClientCall$bodyNullable$1) continuationImpl;
            int i2 = httpClientCall$bodyNullable$1.f85809d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                httpClientCall$bodyNullable$1.f85809d = i2 - Integer.MIN_VALUE;
            } else {
                httpClientCall$bodyNullable$1 = new HttpClientCall$bodyNullable$1(this, continuationImpl);
            }
        } else {
            httpClientCall$bodyNullable$1 = new HttpClientCall$bodyNullable$1(this, continuationImpl);
        }
        Object objD = httpClientCall$bodyNullable$1.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = httpClientCall$bodyNullable$1.f85809d;
        try {
            if (i3 != 0) {
                if (i3 == 1) {
                    aVar = httpClientCall$bodyNullable$1.f85807a;
                    l.b(objD);
                } else {
                    if (i3 != 2) {
                        defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    aVar = httpClientCall$bodyNullable$1.f85807a;
                    l.b(objD);
                }
                Object obj = ((io.ktor.client.statement.c) objD).b;
                Object obj2 = Intrinsics.e(obj, io.ktor.http.content.a.f86186a) ? null : obj;
                if (obj2 != null && !com.facebook.appevents.internal.e.u(aVar.f86303a).isInstance(obj2)) {
                    throw new NoTransformationFoundException(d(), q.a(obj2.getClass()), aVar.f86303a);
                }
                return obj2;
            }
            l.b(objD);
            if (com.facebook.appevents.internal.e.u(aVar.f86303a).isInstance(d())) {
                return d();
            }
            if (!b()) {
                e eVarD = d();
                io.ktor.util.a aVar2 = i.f86019a;
                io.ktor.util.e attributes = eVarD.J2().getAttributes();
                io.ktor.util.a aVar3 = i.b;
                attributes.getClass();
                aVar3.getClass();
                if (!attributes.c().containsKey(aVar3) && !f85813d.compareAndSet(this, 0, 1)) {
                    throw new DoubleReceiveException(this);
                }
            }
            objD = getAttributes().d(f85814e);
            if (objD == null) {
                httpClientCall$bodyNullable$1.f85807a = aVar;
                httpClientCall$bodyNullable$1.f85809d = 1;
                objD = d().a();
                if (objD == coroutineSingletons) {
                }
            }
            return coroutineSingletons;
            io.ktor.client.statement.c cVar = new io.ktor.client.statement.c(aVar, objD);
            io.ktor.client.statement.b bVar = this.f85815a.f85794e;
            httpClientCall$bodyNullable$1.f85807a = aVar;
            httpClientCall$bodyNullable$1.f85809d = 2;
            objD = bVar.a(this, cVar, httpClientCall$bodyNullable$1);
        } catch (Throwable th) {
            n.h(d(), kotlinx.coroutines.f.a("Receive failed", th));
            throw th;
        }
    }

    public boolean b() {
        return false;
    }

    public final io.ktor.client.request.b c() {
        io.ktor.client.request.b bVar = this.b;
        if (bVar != null) {
            return bVar;
        }
        Intrinsics.l("request");
        throw null;
    }

    public final e d() {
        e eVar = this.f85816c;
        if (eVar != null) {
            return eVar;
        }
        Intrinsics.l("response");
        throw null;
    }

    public final io.ktor.util.e getAttributes() {
        return c().getAttributes();
    }

    @Override // kotlinx.coroutines.d0
    public final CoroutineContext getCoroutineContext() {
        return d().getCoroutineContext();
    }

    public final String toString() {
        return "HttpClientCall[" + c().getUrl() + ", " + d().d() + ']';
    }
}
