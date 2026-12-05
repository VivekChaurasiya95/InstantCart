package in.swiggy.android.imPdp.viewmodels;

import androidx.databinding.ObservableBoolean;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.imPdp.viewmodels.IMPdpItemViewModel$handleErrorResponse$1", f = "IMPdpItemViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class IMPdpItemViewModel$handleErrorResponse$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f52807a;
    public final /* synthetic */ u b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMPdpItemViewModel$handleErrorResponse$1(boolean z, u uVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f52807a = z;
        this.b = uVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new IMPdpItemViewModel$handleErrorResponse$1(this.f52807a, this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((IMPdpItemViewModel$handleErrorResponse$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        u uVar = this.b;
        ObservableBoolean observableBoolean = uVar.h3;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        if (this.f52807a) {
            uVar.u4().clear();
            uVar.n4().clear();
            observableBoolean.f(true);
            observableBoolean.b();
            uVar.Z2.f(false);
        }
        in.swiggy.android.instamart_widgets.pdp.productdetailscta.a aVarM4 = uVar.m4();
        if (aVarM4 == null) {
            return Unit.f87273a;
        }
        if (!uVar.u4().contains(aVarM4)) {
            uVar.u4().add(aVarM4);
        }
        aVarM4.f54831f.f(true);
        aVarM4.a();
        return Unit.f87273a;
    }
}
