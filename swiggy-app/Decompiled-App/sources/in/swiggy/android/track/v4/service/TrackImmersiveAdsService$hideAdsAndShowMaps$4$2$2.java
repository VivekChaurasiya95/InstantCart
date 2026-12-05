package in.swiggy.android.track.v4.service;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.track.v4.service.TrackImmersiveAdsService$hideAdsAndShowMaps$4$2$2", f = "TrackImmersiveAdsService.kt", l = {1148, 1151, 1154, 1157, 1160}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class TrackImmersiveAdsService$hideAdsAndShowMaps$4$2$2 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f67031a;
    public final /* synthetic */ in.swiggy.android.track.v4.viewmodels.p b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TrackImmersiveAdsService$hideAdsAndShowMaps$4$2$2(in.swiggy.android.track.v4.viewmodels.p pVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = pVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new TrackImmersiveAdsService$hideAdsAndShowMaps$4$2$2(this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((TrackImmersiveAdsService$hideAdsAndShowMaps$4$2$2) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0079  */
    /* JADX WARN: Code duplicated, block: B:28:0x008f  */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00a2, code lost:
    
        if (kotlinx.coroutines.n.D(r10, r1, r9) == r0) goto L30;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        CoroutineContext coroutineContextQ;
        TrackImmersiveAdsService$hideAdsAndShowMaps$4$2$2$invokeSuspend$$inlined$uiWith$2 trackImmersiveAdsService$hideAdsAndShowMaps$4$2$2$invokeSuspend$$inlined$uiWith$2;
        CoroutineContext coroutineContextQ2;
        TrackImmersiveAdsService$hideAdsAndShowMaps$4$2$2$invokeSuspend$$inlined$uiWith$3 trackImmersiveAdsService$hideAdsAndShowMaps$4$2$2$invokeSuspend$$inlined$uiWith$3;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f67031a;
        in.swiggy.android.track.v4.viewmodels.p pVar = this.b;
        if (i2 == 0) {
            kotlin.l.b(obj);
            CoroutineContext coroutineContextQ3 = com.google.android.gms.internal.mlkit_genai_prompt.a.q(in.swiggy.android.commons.utils.f.c());
            TrackImmersiveAdsService$hideAdsAndShowMaps$4$2$2$invokeSuspend$$inlined$uiWith$1 trackImmersiveAdsService$hideAdsAndShowMaps$4$2$2$invokeSuspend$$inlined$uiWith$1 = new TrackImmersiveAdsService$hideAdsAndShowMaps$4$2$2$invokeSuspend$$inlined$uiWith$1(pVar, null);
            this.f67031a = 1;
            if (kotlinx.coroutines.n.D(coroutineContextQ3, trackImmersiveAdsService$hideAdsAndShowMaps$4$2$2$invokeSuspend$$inlined$uiWith$1, this) != coroutineSingletons) {
            }
            return coroutineSingletons;
        }
        if (i2 == 1) {
            kotlin.l.b(obj);
        } else {
            if (i2 == 2) {
                kotlin.l.b(obj);
                coroutineContextQ = com.google.android.gms.internal.mlkit_genai_prompt.a.q(in.swiggy.android.commons.utils.f.c());
                trackImmersiveAdsService$hideAdsAndShowMaps$4$2$2$invokeSuspend$$inlined$uiWith$2 = new TrackImmersiveAdsService$hideAdsAndShowMaps$4$2$2$invokeSuspend$$inlined$uiWith$2(pVar, null);
                this.f67031a = 3;
                if (kotlinx.coroutines.n.D(coroutineContextQ, trackImmersiveAdsService$hideAdsAndShowMaps$4$2$2$invokeSuspend$$inlined$uiWith$2, this) != coroutineSingletons) {
                    coroutineContextQ2 = com.google.android.gms.internal.mlkit_genai_prompt.a.q(in.swiggy.android.commons.utils.f.c());
                    trackImmersiveAdsService$hideAdsAndShowMaps$4$2$2$invokeSuspend$$inlined$uiWith$3 = new TrackImmersiveAdsService$hideAdsAndShowMaps$4$2$2$invokeSuspend$$inlined$uiWith$3(pVar, null);
                    this.f67031a = 4;
                    if (kotlinx.coroutines.n.D(coroutineContextQ2, trackImmersiveAdsService$hideAdsAndShowMaps$4$2$2$invokeSuspend$$inlined$uiWith$3, this) != coroutineSingletons) {
                        CoroutineContext coroutineContextQ4 = com.google.android.gms.internal.mlkit_genai_prompt.a.q(in.swiggy.android.commons.utils.f.c());
                        TrackImmersiveAdsService$hideAdsAndShowMaps$4$2$2$invokeSuspend$$inlined$uiWith$4 trackImmersiveAdsService$hideAdsAndShowMaps$4$2$2$invokeSuspend$$inlined$uiWith$4 = new TrackImmersiveAdsService$hideAdsAndShowMaps$4$2$2$invokeSuspend$$inlined$uiWith$4(pVar, null);
                        this.f67031a = 5;
                    }
                }
                return coroutineSingletons;
            }
            if (i2 == 3) {
                kotlin.l.b(obj);
                coroutineContextQ2 = com.google.android.gms.internal.mlkit_genai_prompt.a.q(in.swiggy.android.commons.utils.f.c());
                trackImmersiveAdsService$hideAdsAndShowMaps$4$2$2$invokeSuspend$$inlined$uiWith$3 = new TrackImmersiveAdsService$hideAdsAndShowMaps$4$2$2$invokeSuspend$$inlined$uiWith$3(pVar, null);
                this.f67031a = 4;
                if (kotlinx.coroutines.n.D(coroutineContextQ2, trackImmersiveAdsService$hideAdsAndShowMaps$4$2$2$invokeSuspend$$inlined$uiWith$3, this) != coroutineSingletons) {
                    CoroutineContext coroutineContextQ5 = com.google.android.gms.internal.mlkit_genai_prompt.a.q(in.swiggy.android.commons.utils.f.c());
                    TrackImmersiveAdsService$hideAdsAndShowMaps$4$2$2$invokeSuspend$$inlined$uiWith$4 trackImmersiveAdsService$hideAdsAndShowMaps$4$2$2$invokeSuspend$$inlined$uiWith$5 = new TrackImmersiveAdsService$hideAdsAndShowMaps$4$2$2$invokeSuspend$$inlined$uiWith$4(pVar, null);
                    this.f67031a = 5;
                }
                return coroutineSingletons;
            }
            if (i2 == 4) {
                kotlin.l.b(obj);
                CoroutineContext coroutineContextQ6 = com.google.android.gms.internal.mlkit_genai_prompt.a.q(in.swiggy.android.commons.utils.f.c());
                TrackImmersiveAdsService$hideAdsAndShowMaps$4$2$2$invokeSuspend$$inlined$uiWith$4 trackImmersiveAdsService$hideAdsAndShowMaps$4$2$2$invokeSuspend$$inlined$uiWith$6 = new TrackImmersiveAdsService$hideAdsAndShowMaps$4$2$2$invokeSuspend$$inlined$uiWith$4(pVar, null);
                this.f67031a = 5;
            } else {
                if (i2 != 5) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.l.b(obj);
            }
        }
        return Unit.f87273a;
        CoroutineContext coroutineContextI = com.google.android.gms.internal.mlkit_genai_prompt.a.i(in.swiggy.android.commons.utils.f.c());
        TrackImmersiveAdsService$hideAdsAndShowMaps$4$2$2$invokeSuspend$$inlined$ioWith$1 trackImmersiveAdsService$hideAdsAndShowMaps$4$2$2$invokeSuspend$$inlined$ioWith$1 = new TrackImmersiveAdsService$hideAdsAndShowMaps$4$2$2$invokeSuspend$$inlined$ioWith$1(2, null);
        this.f67031a = 2;
        if (kotlinx.coroutines.n.D(coroutineContextI, trackImmersiveAdsService$hideAdsAndShowMaps$4$2$2$invokeSuspend$$inlined$ioWith$1, this) != coroutineSingletons) {
            coroutineContextQ = com.google.android.gms.internal.mlkit_genai_prompt.a.q(in.swiggy.android.commons.utils.f.c());
            trackImmersiveAdsService$hideAdsAndShowMaps$4$2$2$invokeSuspend$$inlined$uiWith$2 = new TrackImmersiveAdsService$hideAdsAndShowMaps$4$2$2$invokeSuspend$$inlined$uiWith$2(pVar, null);
            this.f67031a = 3;
            if (kotlinx.coroutines.n.D(coroutineContextQ, trackImmersiveAdsService$hideAdsAndShowMaps$4$2$2$invokeSuspend$$inlined$uiWith$2, this) != coroutineSingletons) {
                coroutineContextQ2 = com.google.android.gms.internal.mlkit_genai_prompt.a.q(in.swiggy.android.commons.utils.f.c());
                trackImmersiveAdsService$hideAdsAndShowMaps$4$2$2$invokeSuspend$$inlined$uiWith$3 = new TrackImmersiveAdsService$hideAdsAndShowMaps$4$2$2$invokeSuspend$$inlined$uiWith$3(pVar, null);
                this.f67031a = 4;
                if (kotlinx.coroutines.n.D(coroutineContextQ2, trackImmersiveAdsService$hideAdsAndShowMaps$4$2$2$invokeSuspend$$inlined$uiWith$3, this) != coroutineSingletons) {
                    CoroutineContext coroutineContextQ7 = com.google.android.gms.internal.mlkit_genai_prompt.a.q(in.swiggy.android.commons.utils.f.c());
                    TrackImmersiveAdsService$hideAdsAndShowMaps$4$2$2$invokeSuspend$$inlined$uiWith$4 trackImmersiveAdsService$hideAdsAndShowMaps$4$2$2$invokeSuspend$$inlined$uiWith$7 = new TrackImmersiveAdsService$hideAdsAndShowMaps$4$2$2$invokeSuspend$$inlined$uiWith$4(pVar, null);
                    this.f67031a = 5;
                }
            }
        }
        return coroutineSingletons;
    }
}
