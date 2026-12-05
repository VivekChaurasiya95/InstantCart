package io.ktor.utils.io.jvm.javaio;

import io.ktor.utils.io.j;
import java.io.EOFException;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.c;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes8.dex */
@c(c = "io.ktor.utils.io.jvm.javaio.RawSourceChannel$awaitContent$2", f = "Reading.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 3, 0})
final class RawSourceChannel$awaitContent$2 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b f86404a;
    public final /* synthetic */ int b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RawSourceChannel$awaitContent$2(b bVar, int i2, d dVar) {
        super(2, dVar);
        this.f86404a = bVar;
        this.b = i2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        return new RawSourceChannel$awaitContent$2(this.f86404a, this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((RawSourceChannel$awaitContent$2) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        b bVar = this.f86404a;
        kotlinx.io.c cVar = bVar.b;
        kotlinx.io.b bVar2 = bVar.f86407d;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        long jA0 = 0;
        while (bVar2.f88432c < this.b && jA0 >= 0) {
            try {
                jA0 = cVar.A0(bVar2, Long.MAX_VALUE);
            } catch (EOFException unused) {
                jA0 = -1;
            } catch (IOException e2) {
                Throwable thC = bVar.c();
                if (thC == null) {
                    throw e2;
                }
                throw thC;
            }
        }
        if (jA0 == -1) {
            cVar.close();
            bVar.f86408e.i0();
            Throwable thC2 = bVar.c();
            if (thC2 != null) {
                throw thC2;
            }
            bVar.f86406c = j.f86399a;
        }
        return Unit.f87273a;
    }
}
