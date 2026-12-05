package in.swiggy.android.activities;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.activities.RequestAddressActivity$observeNavigationStateChanges$1", f = "RequestAddressActivity.kt", l = {111}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class RequestAddressActivity$observeNavigationStateChanges$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f29818a;
    public final /* synthetic */ RequestAddressActivity b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RequestAddressActivity$observeNavigationStateChanges$1(RequestAddressActivity requestAddressActivity, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = requestAddressActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new RequestAddressActivity$observeNavigationStateChanges$1(this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((RequestAddressActivity$observeNavigationStateChanges$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f29818a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            int i3 = RequestAddressActivity.s;
            RequestAddressActivity requestAddressActivity = this.b;
            kotlinx.coroutines.flow.d0 d0Var = requestAddressActivity.C0().f28377f;
            androidx.compose.material.k0 k0Var = new androidx.compose.material.k0(requestAddressActivity, 8);
            this.f29818a = 1;
            if (d0Var.f87958a.collect(k0Var, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        androidx.work.impl.model.p.e();
        return null;
    }
}
