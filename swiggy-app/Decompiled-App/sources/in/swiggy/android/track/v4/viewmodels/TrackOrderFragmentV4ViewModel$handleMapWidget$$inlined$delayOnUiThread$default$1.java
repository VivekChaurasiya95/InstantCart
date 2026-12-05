package in.swiggy.android.track.v4.viewmodels;

import androidx.lifecycle.MutableLiveData;
import in.swiggy.android.track.v4.navigation.e1;
import in.swiggy.android.track.v4.navigation.u0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.track.v4.viewmodels.TrackOrderFragmentV4ViewModel$handleMapWidget$$inlined$delayOnUiThread$default$1", f = "TrackOrderFragmentV4ViewModel.kt", l = {138}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
public final class TrackOrderFragmentV4ViewModel$handleMapWidget$$inlined$delayOnUiThread$default$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f67379a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f67380c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p f67381d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f67382e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TrackOrderFragmentV4ViewModel$handleMapWidget$$inlined$delayOnUiThread$default$1(kotlin.coroutines.d dVar, boolean z, p pVar, boolean z2) {
        super(2, dVar);
        this.f67380c = z;
        this.f67381d = pVar;
        this.f67382e = z2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        TrackOrderFragmentV4ViewModel$handleMapWidget$$inlined$delayOnUiThread$default$1 trackOrderFragmentV4ViewModel$handleMapWidget$$inlined$delayOnUiThread$default$1 = new TrackOrderFragmentV4ViewModel$handleMapWidget$$inlined$delayOnUiThread$default$1(dVar, this.f67380c, this.f67381d, this.f67382e);
        trackOrderFragmentV4ViewModel$handleMapWidget$$inlined$delayOnUiThread$default$1.b = obj;
        return trackOrderFragmentV4ViewModel$handleMapWidget$$inlined$delayOnUiThread$default$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((TrackOrderFragmentV4ViewModel$handleMapWidget$$inlined$delayOnUiThread$default$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        p pVar = this.f67381d;
        MutableLiveData mutableLiveData = pVar.b2;
        d0 d0Var = (d0) this.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f67379a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            this.b = d0Var;
            this.f67379a = 1;
            if (kotlinx.coroutines.n.l(300L, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        boolean z = this.f67380c;
        if ((!z && pVar.e1 == 6) || (z && pVar.D4())) {
            mutableLiveData.setValue(new in.swiggy.android.commons.utils.l(new e1(pVar.p1)));
            if (pVar.K2.f66475a && pVar.D4() && !this.f67382e) {
                mutableLiveData.setValue(new in.swiggy.android.commons.utils.l(new u0(pVar.p1)));
            }
        }
        return Unit.f87273a;
    }
}
