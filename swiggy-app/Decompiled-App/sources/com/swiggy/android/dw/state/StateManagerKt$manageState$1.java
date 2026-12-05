package com.swiggy.android.dw.state;

import com.google.android.exoplayer2.util.r;
import com.swiggy.android.dw.schema.model.v2.l;
import defpackage.w;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.o;
import kotlinx.coroutines.flow.p;
import kotlinx.coroutines.flow.q0;
import org.bouncycastle.crypto.params.Ed448PrivateKeyParameters;

/* JADX INFO: loaded from: classes4.dex */
@kotlin.coroutines.jvm.internal.c(c = "com.swiggy.android.dw.state.StateManagerKt$manageState$1", f = "StateManager.kt", l = {Ed448PrivateKeyParameters.SIGNATURE_SIZE}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class StateManagerKt$manageState$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f26306a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ l f26307c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o f26308d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l f26309e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.swiggy.android.dw.schema.model.v2.state.c f26310f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ r f26311g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ q0 f26312h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StateManagerKt$manageState$1(l lVar, o oVar, l lVar2, com.swiggy.android.dw.schema.model.v2.state.c cVar, r rVar, q0 q0Var, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f26307c = lVar;
        this.f26308d = oVar;
        this.f26309e = lVar2;
        this.f26310f = cVar;
        this.f26311g = rVar;
        this.f26312h = q0Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        StateManagerKt$manageState$1 stateManagerKt$manageState$1 = new StateManagerKt$manageState$1(this.f26307c, this.f26308d, this.f26309e, this.f26310f, this.f26311g, this.f26312h, dVar);
        stateManagerKt$manageState$1.b = obj;
        return stateManagerKt$manageState$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((StateManagerKt$manageState$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        d0 d0Var = (d0) this.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f26306a;
        if (i2 == 0) {
            Ref$ObjectRef ref$ObjectRefZ = w.z(obj);
            ref$ObjectRefZ.f87429a = this.f26307c;
            c cVar = new c(this.f26309e, this.f26310f, this.f26311g, d0Var, ref$ObjectRefZ, this.f26312h);
            this.b = null;
            this.f26306a = 1;
            Object objCollect = this.f26308d.collect(new p(new Ref$IntRef(), cVar, 2), this);
            if (objCollect != CoroutineSingletons.COROUTINE_SUSPENDED) {
                objCollect = Unit.f87273a;
            }
            if (objCollect == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        return Unit.f87273a;
    }
}
