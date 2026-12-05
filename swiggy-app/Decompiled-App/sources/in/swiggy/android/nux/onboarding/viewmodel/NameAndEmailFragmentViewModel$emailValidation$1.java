package in.swiggy.android.nux.onboarding.viewmodel;

import androidx.databinding.ObservableField;
import com.payu.threedsui.constants.UIConstant;
import in.swiggy.address.formV2.statemanagers.q;
import in.swiggy.android.composer.common.m;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.q0;
import kotlinx.coroutines.o0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.nux.onboarding.viewmodel.NameAndEmailFragmentViewModel$emailValidation$1", f = "NameAndEmailFragmentViewModel.kt", l = {415}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class NameAndEmailFragmentViewModel$emailValidation$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f60923a;
    public final /* synthetic */ f b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NameAndEmailFragmentViewModel$emailValidation$1(f fVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = fVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new NameAndEmailFragmentViewModel$emailValidation$1(this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((NameAndEmailFragmentViewModel$emailValidation$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f60923a;
        if (i2 == 0) {
            l.b(obj);
            f fVar = this.b;
            ObservableField observableField = fVar.C;
            observableField.getClass();
            q0 q0VarA = kotlinx.coroutines.flow.i.a("");
            observableField.z(new m(observableField, q0VarA, 13));
            kotlinx.coroutines.flow.g gVarD = kotlinx.coroutines.flow.m.d(new q(q0VarA, 2), UIConstant.DOUBLE_CLICK_TIME_INTERVAL);
            kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
            kotlinx.coroutines.flow.g gVarN = kotlinx.coroutines.flow.i.n(gVarD, kotlinx.coroutines.internal.m.f88127a);
            in.swiggy.android.foodcart.fragments.d dVar = new in.swiggy.android.foodcart.fragments.d(fVar, 14);
            this.f60923a = 1;
            if (gVarN.collect(dVar, this) == coroutineSingletons) {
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
