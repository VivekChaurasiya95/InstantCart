package in.swiggy.android.track.v4.viewmodels;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.track.v4.viewmodels.TrackOrderFragmentV4ViewModel$handleStatusCardGradientWithDelay$$inlined$ioWith$1", f = "TrackOrderFragmentV4ViewModel.kt", l = {66}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n"}, d2 = {"T", "Lkotlinx/coroutines/d0;", "<anonymous>"}, k = 3, mv = {2, 2, 0})
public final class TrackOrderFragmentV4ViewModel$handleStatusCardGradientWithDelay$$inlined$ioWith$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f67400a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f67401c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TrackOrderFragmentV4ViewModel$handleStatusCardGradientWithDelay$$inlined$ioWith$1(long j2, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f67401c = j2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        TrackOrderFragmentV4ViewModel$handleStatusCardGradientWithDelay$$inlined$ioWith$1 trackOrderFragmentV4ViewModel$handleStatusCardGradientWithDelay$$inlined$ioWith$1 = new TrackOrderFragmentV4ViewModel$handleStatusCardGradientWithDelay$$inlined$ioWith$1(this.f67401c, dVar);
        trackOrderFragmentV4ViewModel$handleStatusCardGradientWithDelay$$inlined$ioWith$1.b = obj;
        return trackOrderFragmentV4ViewModel$handleStatusCardGradientWithDelay$$inlined$ioWith$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((TrackOrderFragmentV4ViewModel$handleStatusCardGradientWithDelay$$inlined$ioWith$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f67400a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            this.b = null;
            this.f67400a = 1;
            if (kotlinx.coroutines.n.l(this.f67401c, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        return Unit.f87273a;
    }
}
