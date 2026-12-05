package in.swiggy.android.track.viewmodels;

import in.swiggy.android.commons.utils.w;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.payment.f;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.c;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes7.dex */
@c(c = "in.swiggy.android.track.viewmodels.TrackOrderActivityViewModel$initiateOrderCancellation$1$invokeSuspend$$inlined$uiScope$4", f = "TrackOrderActivityViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
public final class TrackOrderActivityViewModel$initiateOrderCancellation$1$invokeSuspend$$inlined$uiScope$4 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f67830a;
    public final /* synthetic */ Exception b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ b f67831c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TrackOrderActivityViewModel$initiateOrderCancellation$1$invokeSuspend$$inlined$uiScope$4(d dVar, Exception exc, b bVar) {
        super(2, dVar);
        this.b = exc;
        this.f67831c = bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        TrackOrderActivityViewModel$initiateOrderCancellation$1$invokeSuspend$$inlined$uiScope$4 trackOrderActivityViewModel$initiateOrderCancellation$1$invokeSuspend$$inlined$uiScope$4 = new TrackOrderActivityViewModel$initiateOrderCancellation$1$invokeSuspend$$inlined$uiScope$4(dVar, this.b, this.f67831c);
        trackOrderActivityViewModel$initiateOrderCancellation$1$invokeSuspend$$inlined$uiScope$4.f67830a = obj;
        return trackOrderActivityViewModel$initiateOrderCancellation$1$invokeSuspend$$inlined$uiScope$4;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((TrackOrderActivityViewModel$initiateOrderCancellation$1$invokeSuspend$$inlined$uiScope$4) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        w.l("TrackOrderFragmentV4ViewModel", this.b);
        b bVar = this.f67831c;
        dagger.a aVar = bVar.f67850k;
        if (aVar == null) {
            Intrinsics.l("resourcesService");
            throw null;
        }
        bVar.f67852m.setValue(new in.swiggy.android.commons.utils.l(new in.swiggy.android.track.v4.navigation.c(((k) aVar.get()).getString(f.something_went_wrong_try_again))));
        return Unit.f87273a;
    }
}
