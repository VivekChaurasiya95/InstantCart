package in.swiggy.android.activities;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.activities.AddressActivityV5$observeNavigationStateChanges$1", f = "AddressActivityV5.kt", l = {318}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class AddressActivityV5$observeNavigationStateChanges$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f29750a;
    public final /* synthetic */ AddressActivityV5 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AddressActivityV5$observeNavigationStateChanges$1(AddressActivityV5 addressActivityV5, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = addressActivityV5;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new AddressActivityV5$observeNavigationStateChanges$1(this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((AddressActivityV5$observeNavigationStateChanges$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f29750a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            int i3 = AddressActivityV5.y;
            AddressActivityV5 addressActivityV5 = this.b;
            kotlinx.coroutines.flow.d0 d0Var = addressActivityV5.C0().s;
            androidx.compose.material.k0 k0Var = new androidx.compose.material.k0(addressActivityV5, 6);
            this.f29750a = 1;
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
