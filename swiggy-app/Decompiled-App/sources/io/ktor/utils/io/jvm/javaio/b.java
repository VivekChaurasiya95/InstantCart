package io.ktor.utils.io.jvm.javaio;

import defpackage.e;
import io.ktor.utils.io.ClosedByteChannelException;
import io.ktor.utils.io.m;
import io.ktor.utils.io.s;
import java.util.concurrent.CancellationException;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.l;
import kotlinx.coroutines.a0;
import kotlinx.coroutines.c0;
import kotlinx.coroutines.f;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.h1;
import kotlinx.coroutines.n;
import kotlinx.coroutines.w;
import kotlinx.io.c;

/* JADX INFO: loaded from: classes8.dex */
public final class b implements m {
    public final c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public s f86406c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final kotlinx.io.b f86407d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final h1 f86408e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final CoroutineContext f86409f;

    public b(c cVar, CoroutineContext coroutineContext) {
        coroutineContext.getClass();
        this.b = cVar;
        this.f86407d = new kotlinx.io.b();
        h1 h1Var = new h1((g1) coroutineContext.get(a0.b));
        this.f86408e = h1Var;
        this.f86409f = coroutineContext.plus(h1Var).plus(new c0("RawSourceChannel"));
        h1Var.Q(new in.swiggy.dls.componentkit.orderitemcard.ui.c(this, 18), true, true);
    }

    @Override // io.ktor.utils.io.m, io.ktor.utils.io.o
    public final void b(Throwable th) {
        if (this.f86406c != null) {
            return;
        }
        CancellationException cancellationExceptionA = null;
        if (th != null) {
            cancellationExceptionA = th instanceof CancellationException ? (CancellationException) th : null;
            if (cancellationExceptionA == null) {
                String message = th.getMessage();
                if (message == null) {
                    message = "Channel was cancelled";
                }
                cancellationExceptionA = f.a(message, th);
            }
        }
        this.f86408e.e(cancellationExceptionA);
        if (this.f86406c != null) {
            return;
        }
        this.f86406c = new s(cancellationExceptionA);
        this.b.close();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.ktor.utils.io.m, io.ktor.utils.io.o
    public final Throwable c() {
        Throwable th;
        s sVar = this.f86406c;
        if (sVar == null || (th = sVar.f86420a) == 0) {
            return null;
        }
        if (th instanceof w) {
            return ((w) th).a();
        }
        return th instanceof CancellationException ? f.a(((CancellationException) th).getMessage(), th) : new ClosedByteChannelException(th);
    }

    @Override // io.ktor.utils.io.m
    public final kotlinx.io.b f() {
        return this.f86407d;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // io.ktor.utils.io.m
    public final Object g(int i2, ContinuationImpl continuationImpl) throws Throwable {
        RawSourceChannel$awaitContent$1 rawSourceChannel$awaitContent$1;
        if (continuationImpl instanceof RawSourceChannel$awaitContent$1) {
            rawSourceChannel$awaitContent$1 = (RawSourceChannel$awaitContent$1) continuationImpl;
            int i3 = rawSourceChannel$awaitContent$1.f86403d;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                rawSourceChannel$awaitContent$1.f86403d = i3 - Integer.MIN_VALUE;
            } else {
                rawSourceChannel$awaitContent$1 = new RawSourceChannel$awaitContent$1(this, continuationImpl);
            }
        } else {
            rawSourceChannel$awaitContent$1 = new RawSourceChannel$awaitContent$1(this, continuationImpl);
        }
        Object obj = rawSourceChannel$awaitContent$1.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i4 = rawSourceChannel$awaitContent$1.f86403d;
        kotlinx.io.b bVar = this.f86407d;
        if (i4 == 0) {
            l.b(obj);
            if (this.f86406c != null) {
                Throwable thC = c();
                if (thC == null) {
                    return Boolean.valueOf(bVar.f88432c >= ((long) i2));
                }
                throw thC;
            }
            RawSourceChannel$awaitContent$2 rawSourceChannel$awaitContent$2 = new RawSourceChannel$awaitContent$2(this, i2, null);
            rawSourceChannel$awaitContent$1.f86401a = i2;
            rawSourceChannel$awaitContent$1.f86403d = 1;
            if (n.D(this.f86409f, rawSourceChannel$awaitContent$2, rawSourceChannel$awaitContent$1) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i4 != 1) {
                e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i2 = rawSourceChannel$awaitContent$1.f86401a;
            l.b(obj);
        }
        return Boolean.valueOf(bVar.f88432c >= ((long) i2));
    }

    @Override // io.ktor.utils.io.m
    public final boolean h() {
        return this.f86406c != null && this.f86407d.g();
    }
}
