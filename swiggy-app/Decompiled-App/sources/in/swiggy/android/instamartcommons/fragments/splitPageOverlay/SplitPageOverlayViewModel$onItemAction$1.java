package in.swiggy.android.instamartcommons.fragments.splitPageOverlay;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.instamartcommons.fragments.splitPageOverlay.SplitPageOverlayViewModel$onItemAction$1", f = "SplitPageOverlayViewModel.kt", l = {681}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class SplitPageOverlayViewModel$onItemAction$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f55090a;
    public final /* synthetic */ h b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.listingkit.actions.c f55091c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.mvvm.base.a f55092d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SplitPageOverlayViewModel$onItemAction$1(h hVar, in.swiggy.android.listingkit.actions.c cVar, in.swiggy.android.mvvm.base.a aVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = hVar;
        this.f55091c = cVar;
        this.f55092d = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new SplitPageOverlayViewModel$onItemAction$1(this.b, this.f55091c, this.f55092d, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SplitPageOverlayViewModel$onItemAction$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f55090a;
        if (i2 == 0) {
            l.b(obj);
            dagger.a aVar = this.b.I;
            if (aVar == null) {
                Intrinsics.l("stackedContainerOnDemandUseCase");
                throw null;
            }
            in.swiggy.android.mxn.feature.stackedwidget.lazyload.c cVar = (in.swiggy.android.mxn.feature.stackedwidget.lazyload.c) aVar.get();
            this.f55090a = 1;
            if (cVar.b(this.f55091c, this.f55092d, this) == coroutineSingletons) {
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
