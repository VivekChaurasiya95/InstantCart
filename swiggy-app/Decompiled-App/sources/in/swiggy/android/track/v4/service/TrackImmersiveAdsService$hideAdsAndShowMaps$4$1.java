package in.swiggy.android.track.v4.service;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.track.v4.service.TrackImmersiveAdsService$hideAdsAndShowMaps$4$1", f = "TrackImmersiveAdsService.kt", l = {722, 1148}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class TrackImmersiveAdsService$hideAdsAndShowMaps$4$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f67025a;
    public final /* synthetic */ boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.track.v4.viewmodels.p f67026c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l f67027d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TrackImmersiveAdsService$hideAdsAndShowMaps$4$1(l lVar, in.swiggy.android.track.v4.viewmodels.p pVar, kotlin.coroutines.d dVar, boolean z) {
        super(2, dVar);
        this.b = z;
        this.f67026c = pVar;
        this.f67027d = lVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new TrackImmersiveAdsService$hideAdsAndShowMaps$4$1(this.f67027d, this.f67026c, dVar, this.b);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((TrackImmersiveAdsService$hideAdsAndShowMaps$4$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x004d, code lost:
    
        if (kotlinx.coroutines.n.D(r8, r1, r7) == r0) goto L21;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f67025a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            long j2 = this.b ? 400L : 0L;
            this.f67025a = 1;
            if (kotlinx.coroutines.n.l(j2, this) != coroutineSingletons) {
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
        return Unit.f87273a;
        if (!this.f67026c.K2.f66480g) {
            CoroutineContext coroutineContextQ = com.google.android.gms.internal.mlkit_genai_prompt.a.q(in.swiggy.android.commons.utils.f.c());
            TrackImmersiveAdsService$hideAdsAndShowMaps$4$1$invokeSuspend$$inlined$uiWith$1 trackImmersiveAdsService$hideAdsAndShowMaps$4$1$invokeSuspend$$inlined$uiWith$1 = new TrackImmersiveAdsService$hideAdsAndShowMaps$4$1$invokeSuspend$$inlined$uiWith$1(this.f67027d, null);
            this.f67025a = 2;
        }
        return Unit.f87273a;
    }
}
