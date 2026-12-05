package io.ktor.utils.io;

import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes8.dex */
public final class t implements m {
    public final m b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final kotlinx.io.b f86421c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f86422d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f86423e;

    public t(m mVar) {
        mVar.getClass();
        this.b = mVar;
        this.f86421c = new kotlinx.io.b();
    }

    public final void a() {
        d();
        this.f86422d += this.f86421c.r(this.b.f());
    }

    @Override // io.ktor.utils.io.m, io.ktor.utils.io.o
    public final void b(Throwable th) {
        this.b.b(th);
    }

    @Override // io.ktor.utils.io.m, io.ktor.utils.io.o
    public final Throwable c() {
        return this.b.c();
    }

    public final void d() {
        long j2 = this.f86423e;
        long j3 = this.f86422d;
        long j4 = this.f86421c.f88432c;
        this.f86423e = (j3 - j4) + j2;
        this.f86422d = j4;
    }

    @Override // io.ktor.utils.io.m
    public final kotlinx.io.b f() {
        a();
        return this.f86421c;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // io.ktor.utils.io.m
    public final Object g(int i2, ContinuationImpl continuationImpl) {
        CountedByteReadChannel$awaitContent$1 countedByteReadChannel$awaitContent$1;
        if (continuationImpl instanceof CountedByteReadChannel$awaitContent$1) {
            countedByteReadChannel$awaitContent$1 = (CountedByteReadChannel$awaitContent$1) continuationImpl;
            int i3 = countedByteReadChannel$awaitContent$1.f86377c;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                countedByteReadChannel$awaitContent$1.f86377c = i3 - Integer.MIN_VALUE;
            } else {
                countedByteReadChannel$awaitContent$1 = new CountedByteReadChannel$awaitContent$1(this, continuationImpl);
            }
        } else {
            countedByteReadChannel$awaitContent$1 = new CountedByteReadChannel$awaitContent$1(this, continuationImpl);
        }
        Object objG = countedByteReadChannel$awaitContent$1.f86376a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i4 = countedByteReadChannel$awaitContent$1.f86377c;
        if (i4 == 0) {
            kotlin.l.b(objG);
            a();
            if (this.f86421c.f88432c >= i2) {
                return Boolean.TRUE;
            }
            countedByteReadChannel$awaitContent$1.f86377c = 1;
            objG = this.b.g(i2, countedByteReadChannel$awaitContent$1);
            if (objG == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i4 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(objG);
        }
        if (!((Boolean) objG).booleanValue()) {
            return Boolean.FALSE;
        }
        a();
        return Boolean.TRUE;
    }

    @Override // io.ktor.utils.io.m
    public final boolean h() {
        return this.f86421c.g() && this.b.h();
    }
}
