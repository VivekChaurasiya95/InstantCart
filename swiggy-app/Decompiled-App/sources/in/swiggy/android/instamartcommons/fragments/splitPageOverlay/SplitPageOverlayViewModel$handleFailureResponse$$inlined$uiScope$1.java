package in.swiggy.android.instamartcommons.fragments.splitPageOverlay;

import in.swiggy.android.tejas.commons.error.s;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.instamartcommons.fragments.splitPageOverlay.SplitPageOverlayViewModel$handleFailureResponse$$inlined$uiScope$1", f = "SplitPageOverlayViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
public final class SplitPageOverlayViewModel$handleFailureResponse$$inlined$uiScope$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f55074a;
    public final /* synthetic */ h b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ s f55075c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Integer f55076d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SplitPageOverlayViewModel$handleFailureResponse$$inlined$uiScope$1(kotlin.coroutines.d dVar, h hVar, s sVar, Integer num) {
        super(2, dVar);
        this.b = hVar;
        this.f55075c = sVar;
        this.f55076d = num;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        SplitPageOverlayViewModel$handleFailureResponse$$inlined$uiScope$1 splitPageOverlayViewModel$handleFailureResponse$$inlined$uiScope$1 = new SplitPageOverlayViewModel$handleFailureResponse$$inlined$uiScope$1(dVar, this.b, this.f55075c, this.f55076d);
        splitPageOverlayViewModel$handleFailureResponse$$inlined$uiScope$1.f55074a = obj;
        return splitPageOverlayViewModel$handleFailureResponse$$inlined$uiScope$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SplitPageOverlayViewModel$handleFailureResponse$$inlined$uiScope$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String str;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        h hVar = this.b;
        hVar.S.f(true);
        SplitPageOverlayBundle splitPageOverlayBundleR3 = hVar.R3();
        if (splitPageOverlayBundleR3 == null || (str = splitPageOverlayBundleR3.f55071h) == null) {
            str = "";
        }
        ((in.swiggy.android.viewmodelfactoryutils.error.j) hVar.O.getF87262a()).d(this.f55075c, new in.swiggy.android.logging.error.a(str, "mReferrer", null), this.f55076d);
        return Unit.f87273a;
    }
}
