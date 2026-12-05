package in.swiggy.android.imOverlay.viewmodels;

import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import in.swiggy.android.tejas.commons.error.s;
import in.swiggy.android.viewmodelfactoryutils.error.j;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.j0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.imOverlay.viewmodels.MiniOverlayViewModel$handleErrorResponse$1", f = "MiniOverlayViewModel.kt", l = {386}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class MiniOverlayViewModel$handleErrorResponse$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f52699a;
    public final /* synthetic */ g b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ s f52700c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Integer f52701d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MiniOverlayViewModel$handleErrorResponse$1(g gVar, s sVar, Integer num, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = gVar;
        this.f52700c = sVar;
        this.f52701d = num;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new MiniOverlayViewModel$handleErrorResponse$1(this.b, this.f52700c, this.f52701d, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MiniOverlayViewModel$handleErrorResponse$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f52699a;
        g gVar = this.b;
        if (i2 == 0) {
            l.b(obj);
            j0 j0Var = gVar.Z;
            in.swiggy.android.commons.utils.l lVar = new in.swiggy.android.commons.utils.l(in.swiggy.android.imOverlay.action.b.f52518a);
            this.f52699a = 1;
            if (j0Var.emit(lVar, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        in.swiggy.android.viewmodelfactoryutils.d dVarD = ((j) gVar.W.getF87262a()).d(this.f52700c, new in.swiggy.android.logging.error.a("item-description-instamart", "mReferrer", null), this.f52701d);
        ObservableBoolean observableBoolean = gVar.Q;
        ObservableArrayList observableArrayList = gVar.P;
        observableBoolean.f(true);
        observableArrayList.clear();
        observableArrayList.add(dVarD);
        return Unit.f87273a;
    }
}
