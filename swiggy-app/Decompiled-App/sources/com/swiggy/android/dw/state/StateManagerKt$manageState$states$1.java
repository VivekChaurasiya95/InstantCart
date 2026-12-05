package com.swiggy.android.dw.state;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;
import kotlin.l;
import kotlinx.serialization.json.z;

/* JADX INFO: loaded from: classes4.dex */
@kotlin.coroutines.jvm.internal.c(c = "com.swiggy.android.dw.state.StateManagerKt$manageState$states$1", f = "StateManager.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lcom/swiggy/android/dw/state/j;", "current", "Lkotlinx/serialization/json/z;", "Lcom/swiggy/android/dw/state/StateData;", "data", "<anonymous>", "(Lcom/swiggy/android/dw/state/j;Lkotlinx/serialization/json/z;)Lcom/swiggy/android/dw/state/j;"}, k = 3, mv = {2, 2, 0})
final class StateManagerKt$manageState$states$1 extends SuspendLambda implements kotlin.jvm.functions.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ j f26315a;
    public /* synthetic */ z b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.swiggy.android.dw.schema.model.v2.state.c f26316c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StateManagerKt$manageState$states$1(com.swiggy.android.dw.schema.model.v2.state.c cVar, kotlin.coroutines.d dVar) {
        super(3, dVar);
        this.f26316c = cVar;
    }

    @Override // kotlin.jvm.functions.c
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        StateManagerKt$manageState$states$1 stateManagerKt$manageState$states$1 = new StateManagerKt$manageState$states$1(this.f26316c, (kotlin.coroutines.d) obj3);
        stateManagerKt$manageState$states$1.f26315a = (j) obj;
        stateManagerKt$manageState$states$1.b = (z) obj2;
        return stateManagerKt$manageState$states$1.invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        j jVar = this.f26315a;
        z zVar = this.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        return Intrinsics.e(zVar, jVar.b) ? jVar : new j(d.c(this.f26316c, jVar.f26336a, zVar), zVar);
    }
}
