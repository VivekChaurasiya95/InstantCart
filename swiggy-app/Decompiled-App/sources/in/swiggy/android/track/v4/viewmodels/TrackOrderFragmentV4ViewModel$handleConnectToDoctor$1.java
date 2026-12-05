package in.swiggy.android.track.v4.viewmodels;

import androidx.lifecycle.MutableLiveData;
import in.swiggy.android.tejas.feature.relayvendor.RelayVendorRequest;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.z;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.track.v4.viewmodels.TrackOrderFragmentV4ViewModel$handleConnectToDoctor$1", f = "TrackOrderFragmentV4ViewModel.kt", l = {720}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class TrackOrderFragmentV4ViewModel$handleConnectToDoctor$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f67360a;
    public final /* synthetic */ p b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ RelayVendorRequest f67361c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TrackOrderFragmentV4ViewModel$handleConnectToDoctor$1(p pVar, RelayVendorRequest relayVendorRequest, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = pVar;
        this.f67361c = relayVendorRequest;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new TrackOrderFragmentV4ViewModel$handleConnectToDoctor$1(this.b, this.f67361c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((TrackOrderFragmentV4ViewModel$handleConnectToDoctor$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        p pVar = this.b;
        MutableLiveData mutableLiveData = pVar.Y1;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f67360a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            mutableLiveData.setValue(Boolean.TRUE);
            z zVarR0 = pVar.r.R0();
            TrackOrderFragmentV4ViewModel$handleConnectToDoctor$1$result$1 trackOrderFragmentV4ViewModel$handleConnectToDoctor$1$result$1 = new TrackOrderFragmentV4ViewModel$handleConnectToDoctor$1$result$1(pVar, this.f67361c, null);
            this.f67360a = 1;
            obj = kotlinx.coroutines.n.D(zVarR0, trackOrderFragmentV4ViewModel$handleConnectToDoctor$1$result$1, this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        mutableLiveData.setValue(Boolean.FALSE);
        if (zBooleanValue) {
            pVar.K4();
        }
        return Unit.f87273a;
    }
}
