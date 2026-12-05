package in.swiggy.android.searchresults.instamart.ui;

import androidx.work.impl.model.p;
import defpackage.e;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.c;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes7.dex */
@c(c = "in.swiggy.android.searchresults.instamart.ui.IMFeedbackFragment$onViewCreated$$inlined$launch$1", f = "IMFeedbackFragment.kt", l = {156}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
public final class IMFeedbackFragment$onViewCreated$$inlined$launch$1 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f64033a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ IMFeedbackFragment f64034c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMFeedbackFragment$onViewCreated$$inlined$launch$1(d dVar, IMFeedbackFragment iMFeedbackFragment) {
        super(2, dVar);
        this.f64034c = iMFeedbackFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        IMFeedbackFragment$onViewCreated$$inlined$launch$1 iMFeedbackFragment$onViewCreated$$inlined$launch$1 = new IMFeedbackFragment$onViewCreated$$inlined$launch$1(dVar, this.f64034c);
        iMFeedbackFragment$onViewCreated$$inlined$launch$1.b = obj;
        return iMFeedbackFragment$onViewCreated$$inlined$launch$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((IMFeedbackFragment$onViewCreated$$inlined$launch$1) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f64033a;
        if (i2 == 0) {
            l.b(obj);
            IMFeedbackFragment iMFeedbackFragment = this.f64034c;
            q0 q0Var = ((in.swiggy.android.searchresults.instamartfeedback.d) iMFeedbackFragment.E1()).q;
            in.swiggy.android.foodcart.fragments.d dVar = new in.swiggy.android.foodcart.fragments.d(iMFeedbackFragment, 16);
            this.b = null;
            this.f64033a = 1;
            if (q0Var.collect(dVar, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        p.e();
        return null;
    }
}
