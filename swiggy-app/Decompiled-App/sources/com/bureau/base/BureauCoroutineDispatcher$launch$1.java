package com.bureau.base;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.k;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "com.bureau.base.BureauCoroutineDispatcher$launch$1", f = "BureauCoroutineDispatcher.kt", l = {14, 15}, m = "invokeSuspend")
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"T", "Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {1, 6, 0})
final class BureauCoroutineDispatcher$launch$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f15665a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Function2 f15666c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BureauCoroutineDispatcher$launch$1(Function2 function2, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f15666c = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        BureauCoroutineDispatcher$launch$1 bureauCoroutineDispatcher$launch$1 = new BureauCoroutineDispatcher$launch$1(this.f15666c, dVar);
        bureauCoroutineDispatcher$launch$1.b = obj;
        return bureauCoroutineDispatcher$launch$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((BureauCoroutineDispatcher$launch$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f15665a;
        try {
            if (i2 != 0) {
                if (i2 == 1) {
                    l.b(obj);
                } else {
                    if (i2 != 2) {
                        defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    l.b(obj);
                }
                return Unit.f87273a;
            }
            l.b(obj);
            d0 d0Var = (d0) this.b;
            Function2 function2 = this.f15666c;
            k kVar = Result.b;
            this.f15665a = 1;
            obj = function2.invoke(d0Var, this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
            k kVar2 = Result.b;
        } catch (Throwable th) {
            k kVar3 = Result.b;
            obj = new Result.Failure(th);
        }
        Result.a(obj);
        return Unit.f87273a;
    }
}
