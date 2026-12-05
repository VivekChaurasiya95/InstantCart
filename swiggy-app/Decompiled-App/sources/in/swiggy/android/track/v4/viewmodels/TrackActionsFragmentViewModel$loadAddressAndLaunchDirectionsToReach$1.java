package in.swiggy.android.track.v4.viewmodels;

import in.swiggy.android.tejas.feature.address.model.Address;
import in.swiggy.android.track.v4.navigation.j1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.track.v4.viewmodels.TrackActionsFragmentViewModel$loadAddressAndLaunchDirectionsToReach$1", f = "TrackActionsFragmentViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lin/swiggy/android/tejas/f;", "Lin/swiggy/android/tejas/commons/api/models/a;", "Lin/swiggy/android/tejas/feature/address/model/Address;", "response", "", "<anonymous>", "(Lin/swiggy/android/tejas/f;)V"}, k = 3, mv = {2, 2, 0})
final class TrackActionsFragmentViewModel$loadAddressAndLaunchDirectionsToReach$1 extends SuspendLambda implements Function2<in.swiggy.android.tejas.f, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f67353a;
    public final /* synthetic */ i b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TrackActionsFragmentViewModel$loadAddressAndLaunchDirectionsToReach$1(i iVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = iVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        TrackActionsFragmentViewModel$loadAddressAndLaunchDirectionsToReach$1 trackActionsFragmentViewModel$loadAddressAndLaunchDirectionsToReach$1 = new TrackActionsFragmentViewModel$loadAddressAndLaunchDirectionsToReach$1(this.b, dVar);
        trackActionsFragmentViewModel$loadAddressAndLaunchDirectionsToReach$1.f67353a = obj;
        return trackActionsFragmentViewModel$loadAddressAndLaunchDirectionsToReach$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((TrackActionsFragmentViewModel$loadAddressAndLaunchDirectionsToReach$1) create((in.swiggy.android.tejas.f) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        in.swiggy.android.tejas.f fVar = (in.swiggy.android.tejas.f) this.f67353a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        if (fVar instanceof in.swiggy.android.tejas.h) {
            Address address = (Address) ((in.swiggy.android.tejas.commons.api.models.a) ((in.swiggy.android.tejas.h) fVar).c()).getData();
            if (address == null) {
                return Unit.f87273a;
            }
            i iVar = this.b;
            in.swiggy.android.track.v4.navigation.b bVar = iVar.f67504e;
            String str = iVar.v;
            bVar.getClass();
            str.getClass();
            bVar.f66852a.setValue(new in.swiggy.android.commons.utils.l(new j1(address, str)));
        }
        return Unit.f87273a;
    }
}
