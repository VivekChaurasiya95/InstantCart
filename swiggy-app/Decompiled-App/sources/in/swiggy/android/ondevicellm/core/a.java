package in.swiggy.android.ondevicellm.core;

import androidx.concurrent.futures.q;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.g;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.k;
import kotlin.l;
import kotlinx.coroutines.i0;
import kotlinx.coroutines.j0;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.scheduling.d;
import kotlinx.coroutines.scheduling.e;
import kotlinx.coroutines.t;
import kotlinx.coroutines.w1;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f61098a = new a();
    public static final AtomicBoolean b = new AtomicBoolean(false);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final AtomicBoolean f61099c = new AtomicBoolean(false);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final AtomicBoolean f61100d = new AtomicBoolean(false);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final q f61101e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static volatile j0 f61102f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static volatile c f61103g;

    static {
        w1 w1VarD = n.d();
        e eVar = o0.f88175a;
        f61101e = n.a(g.c(w1VarD, d.f88225a));
    }

    public final c a() {
        c cVar;
        c cVar2 = f61103g;
        if (cVar2 != null) {
            return cVar2;
        }
        synchronized (this) {
            cVar = f61103g;
            if (cVar == null) {
                cVar = new c();
                f61103g = cVar;
            }
        }
        return cVar;
    }

    public final i0 b() {
        synchronized (this) {
            if (f61100d.get()) {
                Boolean bool = Boolean.TRUE;
                t tVar = new t();
                tVar.W(bool);
                return tVar;
            }
            j0 j0Var = f61102f;
            if (j0Var != null) {
                if (!j0Var.a()) {
                    j0Var = null;
                }
                if (j0Var != null) {
                    return j0Var;
                }
            }
            j0 j0VarE = n.e(f61101e, null, null, new OnDeviceLlm$prepareInBackground$1$3(2, null), 3);
            f61102f = j0VarE;
            return j0VarE;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(ContinuationImpl continuationImpl) {
        OnDeviceLlm$warmUpOnce$1 onDeviceLlm$warmUpOnce$1;
        Object failure;
        if (continuationImpl instanceof OnDeviceLlm$warmUpOnce$1) {
            onDeviceLlm$warmUpOnce$1 = (OnDeviceLlm$warmUpOnce$1) continuationImpl;
            int i2 = onDeviceLlm$warmUpOnce$1.f61077c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                onDeviceLlm$warmUpOnce$1.f61077c = i2 - Integer.MIN_VALUE;
            } else {
                onDeviceLlm$warmUpOnce$1 = new OnDeviceLlm$warmUpOnce$1(this, continuationImpl);
            }
        } else {
            onDeviceLlm$warmUpOnce$1 = new OnDeviceLlm$warmUpOnce$1(this, continuationImpl);
        }
        Object obj = onDeviceLlm$warmUpOnce$1.f61076a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = onDeviceLlm$warmUpOnce$1.f61077c;
        AtomicBoolean atomicBoolean = f61099c;
        try {
            if (i3 == 0) {
                l.b(obj);
                if (atomicBoolean.compareAndSet(false, true)) {
                    k kVar = Result.b;
                    c cVarA = a();
                    onDeviceLlm$warmUpOnce$1.f61077c = 1;
                    if (cVarA.e(onDeviceLlm$warmUpOnce$1) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                }
                return Unit.f87273a;
            }
            if (i3 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
            failure = Unit.f87273a;
            k kVar2 = Result.b;
        } catch (Throwable th) {
            k kVar3 = Result.b;
            failure = new Result.Failure(th);
        }
        if (Result.a(failure) != null) {
            atomicBoolean.set(false);
        }
        return Unit.f87273a;
    }
}
