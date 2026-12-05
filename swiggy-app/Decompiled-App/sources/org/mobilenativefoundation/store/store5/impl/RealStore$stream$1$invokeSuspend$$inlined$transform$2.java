package org.mobilenativefoundation.store.store5.impl;

import androidx.compose.foundation.l0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "org.mobilenativefoundation.store.store5.impl.RealStore$stream$1$invokeSuspend$$inlined$transform$2", f = "RealStore.kt", l = {36}, m = "invokeSuspend")
@Metadata(d1 = {"\u0000\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00010\u0002H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "R", "Lkotlinx/coroutines/flow/h;", "", "<anonymous>", "(Lkotlinx/coroutines/flow/h;)V"}, k = 3, mv = {2, 0, 0})
public final class RealStore$stream$1$invokeSuspend$$inlined$transform$2 extends SuspendLambda implements Function2<kotlinx.coroutines.flow.h, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f90561a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.flow.g f90562c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f90563d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c f90564e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ org.mobilenativefoundation.store.store5.h f90565f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RealStore$stream$1$invokeSuspend$$inlined$transform$2(kotlinx.coroutines.flow.g gVar, kotlin.coroutines.d dVar, Object obj, c cVar, org.mobilenativefoundation.store.store5.h hVar) {
        super(2, dVar);
        this.f90562c = gVar;
        this.f90563d = obj;
        this.f90564e = cVar;
        this.f90565f = hVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        RealStore$stream$1$invokeSuspend$$inlined$transform$2 realStore$stream$1$invokeSuspend$$inlined$transform$2 = new RealStore$stream$1$invokeSuspend$$inlined$transform$2(this.f90562c, dVar, this.f90563d, this.f90564e, this.f90565f);
        realStore$stream$1$invokeSuspend$$inlined$transform$2.b = obj;
        return realStore$stream$1$invokeSuspend$$inlined$transform$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((RealStore$stream$1$invokeSuspend$$inlined$transform$2) create((kotlinx.coroutines.flow.h) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f90561a;
        if (i2 == 0) {
            l.b(obj);
            l0 l0Var = new l0((kotlinx.coroutines.flow.h) this.b, this.f90563d, this.f90564e, this.f90565f, 7);
            this.f90561a = 1;
            if (this.f90562c.collect(l0Var, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        return Unit.f87273a;
    }
}
