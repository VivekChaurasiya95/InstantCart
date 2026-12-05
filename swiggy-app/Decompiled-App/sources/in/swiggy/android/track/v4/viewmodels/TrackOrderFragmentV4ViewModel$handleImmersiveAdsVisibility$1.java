package in.swiggy.android.track.v4.viewmodels;

import androidx.lifecycle.MutableLiveData;
import in.swiggy.android.track.v4.data.mapwidget.model.TrackDisplayState;
import in.swiggy.android.track.v4.navigation.t0;
import in.swiggy.android.track.v4.navigation.x;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.track.v4.viewmodels.TrackOrderFragmentV4ViewModel$handleImmersiveAdsVisibility$1", f = "TrackOrderFragmentV4ViewModel.kt", l = {2324, 2326}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class TrackOrderFragmentV4ViewModel$handleImmersiveAdsVisibility$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f67374a;
    public final /* synthetic */ p b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f67375c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TrackDisplayState f67376d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f67377e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f67378f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TrackOrderFragmentV4ViewModel$handleImmersiveAdsVisibility$1(p pVar, boolean z, TrackDisplayState trackDisplayState, long j2, String str, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = pVar;
        this.f67375c = z;
        this.f67376d = trackDisplayState;
        this.f67377e = j2;
        this.f67378f = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new TrackOrderFragmentV4ViewModel$handleImmersiveAdsVisibility$1(this.b, this.f67375c, this.f67376d, this.f67377e, this.f67378f, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((TrackOrderFragmentV4ViewModel$handleImmersiveAdsVisibility$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0048, code lost:
    
        if (kotlinx.coroutines.n.l(r10, r12) == r4) goto L22;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        p pVar = this.b;
        MutableLiveData mutableLiveData = pVar.b2;
        in.swiggy.android.track.v4.data.immersiveads.model.a aVar = pVar.K2;
        Lazy lazy = pVar.R2;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f67374a;
        boolean z = this.f67375c;
        TrackDisplayState trackDisplayState = this.f67376d;
        if (i2 == 0) {
            kotlin.l.b(obj);
            u1 u1Var = pVar.B2;
            if (u1Var != null) {
                this.f67374a = 1;
                if (u1Var.M(this) != coroutineSingletons) {
                }
            }
            return coroutineSingletons;
        }
        if (i2 == 1) {
            kotlin.l.b(obj);
        } else {
            if (i2 != 2) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        if (!((Boolean) lazy.getF87262a()).booleanValue() ? aVar.f66479f != trackDisplayState : !((pVar.D4() && trackDisplayState == TrackDisplayState.TRACK_DISPLAY_STATE_MAPS) || (!pVar.D4() && trackDisplayState == TrackDisplayState.TRACK_DISPLAY_STATE_IMMERSIVE_ADS))) {
            if (((!pVar.D4() || trackDisplayState != TrackDisplayState.TRACK_DISPLAY_STATE_MAPS) && (pVar.D4() || trackDisplayState != TrackDisplayState.TRACK_DISPLAY_STATE_IMMERSIVE_ADS)) || z) {
                mutableLiveData.setValue(new in.swiggy.android.commons.utils.l(x.f66907a));
                mutableLiveData.setValue(new in.swiggy.android.commons.utils.l(new t0(trackDisplayState, !trackDisplayState.isStateImmersiveAds())));
            }
        }
        if (((Boolean) lazy.getF87262a()).booleanValue()) {
            String str = this.f67378f;
            if (str == null) {
                str = "NONE";
            }
            aVar.getClass();
            aVar.f66483j = str;
        } else {
            aVar.f66479f = trackDisplayState;
        }
        return Unit.f87273a;
        long j2 = (z && trackDisplayState == TrackDisplayState.TRACK_DISPLAY_STATE_MAPS_WITH_AUTO_SWITCH) ? this.f67377e : 0L;
        this.f67374a = 2;
    }
}
