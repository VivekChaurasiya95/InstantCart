package in.swiggy.android.track.v4.viewmodels.immersiveads;

import com.google.android.gms.ads.nativead.NativeAd;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.track.v4.viewmodels.immersiveads.TrackAdPlaceholderWrapperViewModel$startGoogleAdLoading$2$1", f = "TrackAdPlaceholderWrapperViewModel.kt", l = {40}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class TrackAdPlaceholderWrapperViewModel$startGoogleAdLoading$2$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f67513a;
    public final /* synthetic */ in.swiggy.android.mxn.ads.c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ a f67514c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TrackAdPlaceholderWrapperViewModel$startGoogleAdLoading$2$1(in.swiggy.android.mxn.ads.c cVar, a aVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = cVar;
        this.f67514c = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new TrackAdPlaceholderWrapperViewModel$startGoogleAdLoading$2$1(this.b, this.f67514c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((TrackAdPlaceholderWrapperViewModel$startGoogleAdLoading$2$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f67513a;
        a aVar = this.f67514c;
        if (i2 == 0) {
            kotlin.l.b(obj);
            String str = aVar.p;
            this.f67513a = 1;
            obj = this.b.d(str, this);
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
        NativeAd nativeAd = (NativeAd) obj;
        if (nativeAd != null) {
            aVar.k(nativeAd);
        }
        return Unit.f87273a;
    }
}
