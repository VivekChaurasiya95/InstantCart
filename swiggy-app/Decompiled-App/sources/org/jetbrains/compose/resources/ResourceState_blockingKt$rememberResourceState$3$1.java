package org.jetbrains.compose.resources;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "org.jetbrains.compose.resources.ResourceState_blockingKt$rememberResourceState$3$1", f = "ResourceState.blocking.kt", l = {46}, m = "invokeSuspend", v = 2)
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n"}, d2 = {"T", "Lkotlinx/coroutines/d0;", "<anonymous>"}, k = 3, mv = {2, 3, 0})
final class ResourceState_blockingKt$rememberResourceState$3$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<Object>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f90124a;
    public final /* synthetic */ Function2 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ l f90125c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ResourceState_blockingKt$rememberResourceState$3$1(Function2 function2, l lVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = function2;
        this.f90125c = lVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new ResourceState_blockingKt$rememberResourceState$3$1(this.b, this.f90125c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ResourceState_blockingKt$rememberResourceState$3$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f90124a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            this.f90124a = 1;
            Object objInvoke = this.b.invoke(this.f90125c, this);
            return objInvoke == coroutineSingletons ? coroutineSingletons : objInvoke;
        }
        if (i2 == 1) {
            kotlin.l.b(obj);
            return obj;
        }
        defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
        return null;
    }
}
