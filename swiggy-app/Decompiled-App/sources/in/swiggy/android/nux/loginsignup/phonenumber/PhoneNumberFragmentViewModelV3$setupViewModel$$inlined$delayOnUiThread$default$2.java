package in.swiggy.android.nux.loginsignup.phonenumber;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.nux.loginsignup.phonenumber.PhoneNumberFragmentViewModelV3$setupViewModel$$inlined$delayOnUiThread$default$2", f = "PhoneNumberFragmentViewModelV3.kt", l = {138}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
public final class PhoneNumberFragmentViewModelV3$setupViewModel$$inlined$delayOnUiThread$default$2 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f60767a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ k f60768c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PhoneNumberFragmentViewModelV3$setupViewModel$$inlined$delayOnUiThread$default$2(kotlin.coroutines.d dVar, k kVar) {
        super(2, dVar);
        this.f60768c = kVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        PhoneNumberFragmentViewModelV3$setupViewModel$$inlined$delayOnUiThread$default$2 phoneNumberFragmentViewModelV3$setupViewModel$$inlined$delayOnUiThread$default$2 = new PhoneNumberFragmentViewModelV3$setupViewModel$$inlined$delayOnUiThread$default$2(dVar, this.f60768c);
        phoneNumberFragmentViewModelV3$setupViewModel$$inlined$delayOnUiThread$default$2.b = obj;
        return phoneNumberFragmentViewModelV3$setupViewModel$$inlined$delayOnUiThread$default$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((PhoneNumberFragmentViewModelV3$setupViewModel$$inlined$delayOnUiThread$default$2) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        d0 d0Var = (d0) this.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f60767a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            this.b = d0Var;
            this.f60767a = 1;
            if (kotlinx.coroutines.n.l(1000L, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        this.f60768c.C1.f(true);
        return Unit.f87273a;
    }
}
