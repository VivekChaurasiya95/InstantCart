package org.mobilenativefoundation.store.store5.impl;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.flow.c0;
import kotlinx.coroutines.flow.internal.i;
import kotlinx.coroutines.t;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "org.mobilenativefoundation.store.store5.impl.SourceOfTruthWithBarrier$reader$1", f = "SourceOfTruthWithBarrier.kt", l = {68, 71, 72, 142, 142}, m = "invokeSuspend")
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u00030\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"", "Output", "Lkotlinx/coroutines/flow/h;", "Lorg/mobilenativefoundation/store/store5/m;", "", "<anonymous>", "(Lkotlinx/coroutines/flow/h;)V"}, k = 3, mv = {2, 0, 0})
final class SourceOfTruthWithBarrier$reader$1 extends SuspendLambda implements Function2<kotlinx.coroutines.flow.h, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public c0 f90584a;
    public long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f90585c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f90586d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f90587e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ t f90588f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SourceOfTruthWithBarrier$reader$1(com.bumptech.glide.f fVar, Object obj, t tVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f90587e = obj;
        this.f90588f = tVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        SourceOfTruthWithBarrier$reader$1 sourceOfTruthWithBarrier$reader$1 = new SourceOfTruthWithBarrier$reader$1(null, this.f90587e, this.f90588f, dVar);
        sourceOfTruthWithBarrier$reader$1.f90586d = obj;
        return sourceOfTruthWithBarrier$reader$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SourceOfTruthWithBarrier$reader$1) create((kotlinx.coroutines.flow.h) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f90585c;
        if (i2 == 0) {
            l.b(obj);
            this.f90586d = (kotlinx.coroutines.flow.h) this.f90586d;
            this.f90585c = 1;
            throw null;
        }
        if (i2 == 1) {
            l.b(obj);
            throw null;
        }
        try {
            if (i2 == 2) {
                long j2 = this.b;
                c0 c0Var = this.f90584a;
                kotlinx.coroutines.flow.h hVar = (kotlinx.coroutines.flow.h) this.f90586d;
                l.b(obj);
                i iVarV = kotlinx.coroutines.flow.i.v(c0Var, new SourceOfTruthWithBarrier$reader$1$invokeSuspend$$inlined$flatMapLatest$1(null, j2, null, this.f90587e));
                this.f90586d = c0Var;
                this.f90584a = null;
                this.f90585c = 3;
                if (kotlinx.coroutines.flow.i.j(hVar, iVarV, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i2 != 3) {
                    if (i2 == 4) {
                        l.b(obj);
                        return Unit.f87273a;
                    }
                    if (i2 != 5) {
                        defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    Throwable th = (Throwable) this.f90586d;
                    l.b(obj);
                    throw th;
                }
                l.b(obj);
            }
            this.f90586d = null;
            this.f90585c = 4;
            throw null;
        } catch (Throwable th2) {
            this.f90586d = th2;
            this.f90584a = null;
            this.f90585c = 5;
            throw null;
        }
    }
}
