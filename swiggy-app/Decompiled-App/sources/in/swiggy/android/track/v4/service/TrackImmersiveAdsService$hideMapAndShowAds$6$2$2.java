package in.swiggy.android.track.v4.service;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.track.v4.service.TrackImmersiveAdsService$hideMapAndShowAds$6$2$2", f = "TrackImmersiveAdsService.kt", l = {1148, 1151, 1154, 1157, 1160, 1163, 1166, 1169, 1172, 1175, 1178}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class TrackImmersiveAdsService$hideMapAndShowAds$6$2$2 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f67054a;
    public final /* synthetic */ in.swiggy.android.track.v4.viewmodels.p b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ l f67055c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.track.v4.viewmodels.p f67056d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f67057e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TrackImmersiveAdsService$hideMapAndShowAds$6$2$2(in.swiggy.android.track.v4.viewmodels.p pVar, l lVar, in.swiggy.android.track.v4.viewmodels.p pVar2, boolean z, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = pVar;
        this.f67055c = lVar;
        this.f67056d = pVar2;
        this.f67057e = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new TrackImmersiveAdsService$hideMapAndShowAds$6$2$2(this.b, this.f67055c, this.f67056d, this.f67057e, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((TrackImmersiveAdsService$hideMapAndShowAds$6$2$2) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x007c  */
    /* JADX WARN: Code duplicated, block: B:26:0x0094  */
    /* JADX WARN: Code duplicated, block: B:29:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:32:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:35:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:38:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:41:0x010b  */
    /* JADX WARN: Code duplicated, block: B:44:0x0123  */
    /* JADX WARN: Code duplicated, block: B:47:0x013b  */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0150, code lost:
    
        if (kotlinx.coroutines.n.D(r10, r1, r9) == r0) goto L49;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        CoroutineContext coroutineContextQ;
        TrackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$uiWith$1 trackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$uiWith$1;
        CoroutineContext coroutineContextI;
        TrackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$ioWith$2 trackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$ioWith$2;
        CoroutineContext coroutineContextQ2;
        TrackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$uiWith$2 trackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$uiWith$2;
        CoroutineContext coroutineContextI2;
        TrackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$ioWith$3 trackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$ioWith$3;
        CoroutineContext coroutineContextQ3;
        TrackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$uiWith$3 trackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$uiWith$3;
        CoroutineContext coroutineContextQ4;
        TrackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$uiWith$4 trackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$uiWith$4;
        CoroutineContext coroutineContextQ5;
        TrackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$uiWith$5 trackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$uiWith$5;
        CoroutineContext coroutineContextQ6;
        TrackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$uiWith$6 trackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$uiWith$6;
        CoroutineContext coroutineContextQ7;
        TrackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$uiWith$7 trackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$uiWith$7;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f67054a;
        boolean z = this.f67057e;
        l lVar = this.f67055c;
        in.swiggy.android.track.v4.viewmodels.p pVar = this.b;
        in.swiggy.android.track.v4.viewmodels.p pVar2 = this.f67056d;
        switch (i2) {
            case 0:
                kotlin.l.b(obj);
                CoroutineContext coroutineContextI3 = com.google.android.gms.internal.mlkit_genai_prompt.a.i(in.swiggy.android.commons.utils.f.c());
                TrackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$ioWith$1 trackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$ioWith$1 = new TrackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$ioWith$1(2, null);
                this.f67054a = 1;
                if (kotlinx.coroutines.n.D(coroutineContextI3, trackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$ioWith$1, this) != coroutineSingletons) {
                    coroutineContextQ = com.google.android.gms.internal.mlkit_genai_prompt.a.q(in.swiggy.android.commons.utils.f.c());
                    trackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$uiWith$1 = new TrackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$uiWith$1(lVar, pVar, null);
                    this.f67054a = 2;
                    if (kotlinx.coroutines.n.D(coroutineContextQ, trackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$uiWith$1, this) != coroutineSingletons) {
                        coroutineContextI = com.google.android.gms.internal.mlkit_genai_prompt.a.i(in.swiggy.android.commons.utils.f.c());
                        trackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$ioWith$2 = new TrackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$ioWith$2(pVar, null);
                        this.f67054a = 3;
                        if (kotlinx.coroutines.n.D(coroutineContextI, trackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$ioWith$2, this) != coroutineSingletons) {
                            coroutineContextQ2 = com.google.android.gms.internal.mlkit_genai_prompt.a.q(in.swiggy.android.commons.utils.f.c());
                            trackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$uiWith$2 = new TrackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$uiWith$2(pVar2, null);
                            this.f67054a = 4;
                            if (kotlinx.coroutines.n.D(coroutineContextQ2, trackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$uiWith$2, this) != coroutineSingletons) {
                                coroutineContextI2 = com.google.android.gms.internal.mlkit_genai_prompt.a.i(in.swiggy.android.commons.utils.f.c());
                                trackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$ioWith$3 = new TrackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$ioWith$3(2, null);
                                this.f67054a = 5;
                                if (kotlinx.coroutines.n.D(coroutineContextI2, trackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$ioWith$3, this) != coroutineSingletons) {
                                    coroutineContextQ3 = com.google.android.gms.internal.mlkit_genai_prompt.a.q(in.swiggy.android.commons.utils.f.c());
                                    trackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$uiWith$3 = new TrackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$uiWith$3(pVar2, null);
                                    this.f67054a = 6;
                                    if (kotlinx.coroutines.n.D(coroutineContextQ3, trackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$uiWith$3, this) != coroutineSingletons) {
                                        coroutineContextQ4 = com.google.android.gms.internal.mlkit_genai_prompt.a.q(in.swiggy.android.commons.utils.f.c());
                                        trackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$uiWith$4 = new TrackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$uiWith$4(pVar2, null);
                                        this.f67054a = 7;
                                        if (kotlinx.coroutines.n.D(coroutineContextQ4, trackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$uiWith$4, this) != coroutineSingletons) {
                                            coroutineContextQ5 = com.google.android.gms.internal.mlkit_genai_prompt.a.q(in.swiggy.android.commons.utils.f.c());
                                            trackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$uiWith$5 = new TrackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$uiWith$5(pVar2, null);
                                            this.f67054a = 8;
                                            if (kotlinx.coroutines.n.D(coroutineContextQ5, trackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$uiWith$5, this) != coroutineSingletons) {
                                                coroutineContextQ6 = com.google.android.gms.internal.mlkit_genai_prompt.a.q(in.swiggy.android.commons.utils.f.c());
                                                trackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$uiWith$6 = new TrackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$uiWith$6(pVar2, null);
                                                this.f67054a = 9;
                                                if (kotlinx.coroutines.n.D(coroutineContextQ6, trackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$uiWith$6, this) != coroutineSingletons) {
                                                    coroutineContextQ7 = com.google.android.gms.internal.mlkit_genai_prompt.a.q(in.swiggy.android.commons.utils.f.c());
                                                    trackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$uiWith$7 = new TrackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$uiWith$7(pVar2, null, z);
                                                    this.f67054a = 10;
                                                    if (kotlinx.coroutines.n.D(coroutineContextQ7, trackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$uiWith$7, this) != coroutineSingletons) {
                                                        CoroutineContext coroutineContextI4 = com.google.android.gms.internal.mlkit_genai_prompt.a.i(in.swiggy.android.commons.utils.f.c());
                                                        TrackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$ioWith$4 trackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$ioWith$4 = new TrackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$ioWith$4(null, lVar, z);
                                                        this.f67054a = 11;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    break;
                }
                return coroutineSingletons;
            case 1:
                kotlin.l.b(obj);
                coroutineContextQ = com.google.android.gms.internal.mlkit_genai_prompt.a.q(in.swiggy.android.commons.utils.f.c());
                trackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$uiWith$1 = new TrackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$uiWith$1(lVar, pVar, null);
                this.f67054a = 2;
                if (kotlinx.coroutines.n.D(coroutineContextQ, trackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$uiWith$1, this) != coroutineSingletons) {
                    coroutineContextI = com.google.android.gms.internal.mlkit_genai_prompt.a.i(in.swiggy.android.commons.utils.f.c());
                    trackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$ioWith$2 = new TrackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$ioWith$2(pVar, null);
                    this.f67054a = 3;
                    if (kotlinx.coroutines.n.D(coroutineContextI, trackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$ioWith$2, this) != coroutineSingletons) {
                        coroutineContextQ2 = com.google.android.gms.internal.mlkit_genai_prompt.a.q(in.swiggy.android.commons.utils.f.c());
                        trackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$uiWith$2 = new TrackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$uiWith$2(pVar2, null);
                        this.f67054a = 4;
                        if (kotlinx.coroutines.n.D(coroutineContextQ2, trackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$uiWith$2, this) != coroutineSingletons) {
                            coroutineContextI2 = com.google.android.gms.internal.mlkit_genai_prompt.a.i(in.swiggy.android.commons.utils.f.c());
                            trackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$ioWith$3 = new TrackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$ioWith$3(2, null);
                            this.f67054a = 5;
                            if (kotlinx.coroutines.n.D(coroutineContextI2, trackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$ioWith$3, this) != coroutineSingletons) {
                                coroutineContextQ3 = com.google.android.gms.internal.mlkit_genai_prompt.a.q(in.swiggy.android.commons.utils.f.c());
                                trackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$uiWith$3 = new TrackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$uiWith$3(pVar2, null);
                                this.f67054a = 6;
                                if (kotlinx.coroutines.n.D(coroutineContextQ3, trackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$uiWith$3, this) != coroutineSingletons) {
                                    coroutineContextQ4 = com.google.android.gms.internal.mlkit_genai_prompt.a.q(in.swiggy.android.commons.utils.f.c());
                                    trackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$uiWith$4 = new TrackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$uiWith$4(pVar2, null);
                                    this.f67054a = 7;
                                    if (kotlinx.coroutines.n.D(coroutineContextQ4, trackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$uiWith$4, this) != coroutineSingletons) {
                                        coroutineContextQ5 = com.google.android.gms.internal.mlkit_genai_prompt.a.q(in.swiggy.android.commons.utils.f.c());
                                        trackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$uiWith$5 = new TrackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$uiWith$5(pVar2, null);
                                        this.f67054a = 8;
                                        if (kotlinx.coroutines.n.D(coroutineContextQ5, trackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$uiWith$5, this) != coroutineSingletons) {
                                            coroutineContextQ6 = com.google.android.gms.internal.mlkit_genai_prompt.a.q(in.swiggy.android.commons.utils.f.c());
                                            trackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$uiWith$6 = new TrackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$uiWith$6(pVar2, null);
                                            this.f67054a = 9;
                                            if (kotlinx.coroutines.n.D(coroutineContextQ6, trackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$uiWith$6, this) != coroutineSingletons) {
                                                coroutineContextQ7 = com.google.android.gms.internal.mlkit_genai_prompt.a.q(in.swiggy.android.commons.utils.f.c());
                                                trackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$uiWith$7 = new TrackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$uiWith$7(pVar2, null, z);
                                                this.f67054a = 10;
                                                if (kotlinx.coroutines.n.D(coroutineContextQ7, trackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$uiWith$7, this) != coroutineSingletons) {
                                                    CoroutineContext coroutineContextI5 = com.google.android.gms.internal.mlkit_genai_prompt.a.i(in.swiggy.android.commons.utils.f.c());
                                                    TrackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$ioWith$4 trackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$ioWith$5 = new TrackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$ioWith$4(null, lVar, z);
                                                    this.f67054a = 11;
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    break;
                }
                return coroutineSingletons;
            case 2:
                kotlin.l.b(obj);
                coroutineContextI = com.google.android.gms.internal.mlkit_genai_prompt.a.i(in.swiggy.android.commons.utils.f.c());
                trackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$ioWith$2 = new TrackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$ioWith$2(pVar, null);
                this.f67054a = 3;
                if (kotlinx.coroutines.n.D(coroutineContextI, trackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$ioWith$2, this) != coroutineSingletons) {
                    coroutineContextQ2 = com.google.android.gms.internal.mlkit_genai_prompt.a.q(in.swiggy.android.commons.utils.f.c());
                    trackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$uiWith$2 = new TrackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$uiWith$2(pVar2, null);
                    this.f67054a = 4;
                    if (kotlinx.coroutines.n.D(coroutineContextQ2, trackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$uiWith$2, this) != coroutineSingletons) {
                        coroutineContextI2 = com.google.android.gms.internal.mlkit_genai_prompt.a.i(in.swiggy.android.commons.utils.f.c());
                        trackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$ioWith$3 = new TrackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$ioWith$3(2, null);
                        this.f67054a = 5;
                        if (kotlinx.coroutines.n.D(coroutineContextI2, trackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$ioWith$3, this) != coroutineSingletons) {
                            coroutineContextQ3 = com.google.android.gms.internal.mlkit_genai_prompt.a.q(in.swiggy.android.commons.utils.f.c());
                            trackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$uiWith$3 = new TrackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$uiWith$3(pVar2, null);
                            this.f67054a = 6;
                            if (kotlinx.coroutines.n.D(coroutineContextQ3, trackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$uiWith$3, this) != coroutineSingletons) {
                                coroutineContextQ4 = com.google.android.gms.internal.mlkit_genai_prompt.a.q(in.swiggy.android.commons.utils.f.c());
                                trackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$uiWith$4 = new TrackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$uiWith$4(pVar2, null);
                                this.f67054a = 7;
                                if (kotlinx.coroutines.n.D(coroutineContextQ4, trackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$uiWith$4, this) != coroutineSingletons) {
                                    coroutineContextQ5 = com.google.android.gms.internal.mlkit_genai_prompt.a.q(in.swiggy.android.commons.utils.f.c());
                                    trackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$uiWith$5 = new TrackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$uiWith$5(pVar2, null);
                                    this.f67054a = 8;
                                    if (kotlinx.coroutines.n.D(coroutineContextQ5, trackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$uiWith$5, this) != coroutineSingletons) {
                                        coroutineContextQ6 = com.google.android.gms.internal.mlkit_genai_prompt.a.q(in.swiggy.android.commons.utils.f.c());
                                        trackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$uiWith$6 = new TrackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$uiWith$6(pVar2, null);
                                        this.f67054a = 9;
                                        if (kotlinx.coroutines.n.D(coroutineContextQ6, trackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$uiWith$6, this) != coroutineSingletons) {
                                            coroutineContextQ7 = com.google.android.gms.internal.mlkit_genai_prompt.a.q(in.swiggy.android.commons.utils.f.c());
                                            trackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$uiWith$7 = new TrackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$uiWith$7(pVar2, null, z);
                                            this.f67054a = 10;
                                            if (kotlinx.coroutines.n.D(coroutineContextQ7, trackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$uiWith$7, this) != coroutineSingletons) {
                                                CoroutineContext coroutineContextI6 = com.google.android.gms.internal.mlkit_genai_prompt.a.i(in.swiggy.android.commons.utils.f.c());
                                                TrackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$ioWith$4 trackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$ioWith$6 = new TrackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$ioWith$4(null, lVar, z);
                                                this.f67054a = 11;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    break;
                }
                return coroutineSingletons;
            case 3:
                kotlin.l.b(obj);
                coroutineContextQ2 = com.google.android.gms.internal.mlkit_genai_prompt.a.q(in.swiggy.android.commons.utils.f.c());
                trackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$uiWith$2 = new TrackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$uiWith$2(pVar2, null);
                this.f67054a = 4;
                if (kotlinx.coroutines.n.D(coroutineContextQ2, trackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$uiWith$2, this) != coroutineSingletons) {
                    coroutineContextI2 = com.google.android.gms.internal.mlkit_genai_prompt.a.i(in.swiggy.android.commons.utils.f.c());
                    trackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$ioWith$3 = new TrackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$ioWith$3(2, null);
                    this.f67054a = 5;
                    if (kotlinx.coroutines.n.D(coroutineContextI2, trackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$ioWith$3, this) != coroutineSingletons) {
                        coroutineContextQ3 = com.google.android.gms.internal.mlkit_genai_prompt.a.q(in.swiggy.android.commons.utils.f.c());
                        trackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$uiWith$3 = new TrackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$uiWith$3(pVar2, null);
                        this.f67054a = 6;
                        if (kotlinx.coroutines.n.D(coroutineContextQ3, trackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$uiWith$3, this) != coroutineSingletons) {
                            coroutineContextQ4 = com.google.android.gms.internal.mlkit_genai_prompt.a.q(in.swiggy.android.commons.utils.f.c());
                            trackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$uiWith$4 = new TrackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$uiWith$4(pVar2, null);
                            this.f67054a = 7;
                            if (kotlinx.coroutines.n.D(coroutineContextQ4, trackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$uiWith$4, this) != coroutineSingletons) {
                                coroutineContextQ5 = com.google.android.gms.internal.mlkit_genai_prompt.a.q(in.swiggy.android.commons.utils.f.c());
                                trackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$uiWith$5 = new TrackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$uiWith$5(pVar2, null);
                                this.f67054a = 8;
                                if (kotlinx.coroutines.n.D(coroutineContextQ5, trackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$uiWith$5, this) != coroutineSingletons) {
                                    coroutineContextQ6 = com.google.android.gms.internal.mlkit_genai_prompt.a.q(in.swiggy.android.commons.utils.f.c());
                                    trackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$uiWith$6 = new TrackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$uiWith$6(pVar2, null);
                                    this.f67054a = 9;
                                    if (kotlinx.coroutines.n.D(coroutineContextQ6, trackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$uiWith$6, this) != coroutineSingletons) {
                                        coroutineContextQ7 = com.google.android.gms.internal.mlkit_genai_prompt.a.q(in.swiggy.android.commons.utils.f.c());
                                        trackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$uiWith$7 = new TrackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$uiWith$7(pVar2, null, z);
                                        this.f67054a = 10;
                                        if (kotlinx.coroutines.n.D(coroutineContextQ7, trackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$uiWith$7, this) != coroutineSingletons) {
                                            CoroutineContext coroutineContextI7 = com.google.android.gms.internal.mlkit_genai_prompt.a.i(in.swiggy.android.commons.utils.f.c());
                                            TrackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$ioWith$4 trackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$ioWith$7 = new TrackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$ioWith$4(null, lVar, z);
                                            this.f67054a = 11;
                                        }
                                    }
                                }
                            }
                        }
                    }
                    break;
                }
                return coroutineSingletons;
            case 4:
                kotlin.l.b(obj);
                coroutineContextI2 = com.google.android.gms.internal.mlkit_genai_prompt.a.i(in.swiggy.android.commons.utils.f.c());
                trackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$ioWith$3 = new TrackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$ioWith$3(2, null);
                this.f67054a = 5;
                if (kotlinx.coroutines.n.D(coroutineContextI2, trackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$ioWith$3, this) != coroutineSingletons) {
                    coroutineContextQ3 = com.google.android.gms.internal.mlkit_genai_prompt.a.q(in.swiggy.android.commons.utils.f.c());
                    trackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$uiWith$3 = new TrackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$uiWith$3(pVar2, null);
                    this.f67054a = 6;
                    if (kotlinx.coroutines.n.D(coroutineContextQ3, trackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$uiWith$3, this) != coroutineSingletons) {
                        coroutineContextQ4 = com.google.android.gms.internal.mlkit_genai_prompt.a.q(in.swiggy.android.commons.utils.f.c());
                        trackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$uiWith$4 = new TrackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$uiWith$4(pVar2, null);
                        this.f67054a = 7;
                        if (kotlinx.coroutines.n.D(coroutineContextQ4, trackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$uiWith$4, this) != coroutineSingletons) {
                            coroutineContextQ5 = com.google.android.gms.internal.mlkit_genai_prompt.a.q(in.swiggy.android.commons.utils.f.c());
                            trackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$uiWith$5 = new TrackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$uiWith$5(pVar2, null);
                            this.f67054a = 8;
                            if (kotlinx.coroutines.n.D(coroutineContextQ5, trackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$uiWith$5, this) != coroutineSingletons) {
                                coroutineContextQ6 = com.google.android.gms.internal.mlkit_genai_prompt.a.q(in.swiggy.android.commons.utils.f.c());
                                trackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$uiWith$6 = new TrackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$uiWith$6(pVar2, null);
                                this.f67054a = 9;
                                if (kotlinx.coroutines.n.D(coroutineContextQ6, trackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$uiWith$6, this) != coroutineSingletons) {
                                    coroutineContextQ7 = com.google.android.gms.internal.mlkit_genai_prompt.a.q(in.swiggy.android.commons.utils.f.c());
                                    trackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$uiWith$7 = new TrackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$uiWith$7(pVar2, null, z);
                                    this.f67054a = 10;
                                    if (kotlinx.coroutines.n.D(coroutineContextQ7, trackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$uiWith$7, this) != coroutineSingletons) {
                                        CoroutineContext coroutineContextI8 = com.google.android.gms.internal.mlkit_genai_prompt.a.i(in.swiggy.android.commons.utils.f.c());
                                        TrackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$ioWith$4 trackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$ioWith$8 = new TrackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$ioWith$4(null, lVar, z);
                                        this.f67054a = 11;
                                    }
                                }
                            }
                        }
                    }
                    break;
                }
                return coroutineSingletons;
            case 5:
                kotlin.l.b(obj);
                coroutineContextQ3 = com.google.android.gms.internal.mlkit_genai_prompt.a.q(in.swiggy.android.commons.utils.f.c());
                trackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$uiWith$3 = new TrackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$uiWith$3(pVar2, null);
                this.f67054a = 6;
                if (kotlinx.coroutines.n.D(coroutineContextQ3, trackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$uiWith$3, this) != coroutineSingletons) {
                    coroutineContextQ4 = com.google.android.gms.internal.mlkit_genai_prompt.a.q(in.swiggy.android.commons.utils.f.c());
                    trackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$uiWith$4 = new TrackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$uiWith$4(pVar2, null);
                    this.f67054a = 7;
                    if (kotlinx.coroutines.n.D(coroutineContextQ4, trackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$uiWith$4, this) != coroutineSingletons) {
                        coroutineContextQ5 = com.google.android.gms.internal.mlkit_genai_prompt.a.q(in.swiggy.android.commons.utils.f.c());
                        trackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$uiWith$5 = new TrackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$uiWith$5(pVar2, null);
                        this.f67054a = 8;
                        if (kotlinx.coroutines.n.D(coroutineContextQ5, trackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$uiWith$5, this) != coroutineSingletons) {
                            coroutineContextQ6 = com.google.android.gms.internal.mlkit_genai_prompt.a.q(in.swiggy.android.commons.utils.f.c());
                            trackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$uiWith$6 = new TrackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$uiWith$6(pVar2, null);
                            this.f67054a = 9;
                            if (kotlinx.coroutines.n.D(coroutineContextQ6, trackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$uiWith$6, this) != coroutineSingletons) {
                                coroutineContextQ7 = com.google.android.gms.internal.mlkit_genai_prompt.a.q(in.swiggy.android.commons.utils.f.c());
                                trackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$uiWith$7 = new TrackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$uiWith$7(pVar2, null, z);
                                this.f67054a = 10;
                                if (kotlinx.coroutines.n.D(coroutineContextQ7, trackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$uiWith$7, this) != coroutineSingletons) {
                                    CoroutineContext coroutineContextI9 = com.google.android.gms.internal.mlkit_genai_prompt.a.i(in.swiggy.android.commons.utils.f.c());
                                    TrackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$ioWith$4 trackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$ioWith$9 = new TrackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$ioWith$4(null, lVar, z);
                                    this.f67054a = 11;
                                }
                            }
                        }
                    }
                    break;
                }
                return coroutineSingletons;
            case 6:
                kotlin.l.b(obj);
                coroutineContextQ4 = com.google.android.gms.internal.mlkit_genai_prompt.a.q(in.swiggy.android.commons.utils.f.c());
                trackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$uiWith$4 = new TrackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$uiWith$4(pVar2, null);
                this.f67054a = 7;
                if (kotlinx.coroutines.n.D(coroutineContextQ4, trackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$uiWith$4, this) != coroutineSingletons) {
                    coroutineContextQ5 = com.google.android.gms.internal.mlkit_genai_prompt.a.q(in.swiggy.android.commons.utils.f.c());
                    trackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$uiWith$5 = new TrackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$uiWith$5(pVar2, null);
                    this.f67054a = 8;
                    if (kotlinx.coroutines.n.D(coroutineContextQ5, trackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$uiWith$5, this) != coroutineSingletons) {
                        coroutineContextQ6 = com.google.android.gms.internal.mlkit_genai_prompt.a.q(in.swiggy.android.commons.utils.f.c());
                        trackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$uiWith$6 = new TrackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$uiWith$6(pVar2, null);
                        this.f67054a = 9;
                        if (kotlinx.coroutines.n.D(coroutineContextQ6, trackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$uiWith$6, this) != coroutineSingletons) {
                            coroutineContextQ7 = com.google.android.gms.internal.mlkit_genai_prompt.a.q(in.swiggy.android.commons.utils.f.c());
                            trackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$uiWith$7 = new TrackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$uiWith$7(pVar2, null, z);
                            this.f67054a = 10;
                            if (kotlinx.coroutines.n.D(coroutineContextQ7, trackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$uiWith$7, this) != coroutineSingletons) {
                                CoroutineContext coroutineContextI10 = com.google.android.gms.internal.mlkit_genai_prompt.a.i(in.swiggy.android.commons.utils.f.c());
                                TrackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$ioWith$4 trackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$ioWith$10 = new TrackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$ioWith$4(null, lVar, z);
                                this.f67054a = 11;
                            }
                        }
                    }
                    break;
                }
                return coroutineSingletons;
            case 7:
                kotlin.l.b(obj);
                coroutineContextQ5 = com.google.android.gms.internal.mlkit_genai_prompt.a.q(in.swiggy.android.commons.utils.f.c());
                trackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$uiWith$5 = new TrackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$uiWith$5(pVar2, null);
                this.f67054a = 8;
                if (kotlinx.coroutines.n.D(coroutineContextQ5, trackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$uiWith$5, this) != coroutineSingletons) {
                    coroutineContextQ6 = com.google.android.gms.internal.mlkit_genai_prompt.a.q(in.swiggy.android.commons.utils.f.c());
                    trackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$uiWith$6 = new TrackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$uiWith$6(pVar2, null);
                    this.f67054a = 9;
                    if (kotlinx.coroutines.n.D(coroutineContextQ6, trackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$uiWith$6, this) != coroutineSingletons) {
                        coroutineContextQ7 = com.google.android.gms.internal.mlkit_genai_prompt.a.q(in.swiggy.android.commons.utils.f.c());
                        trackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$uiWith$7 = new TrackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$uiWith$7(pVar2, null, z);
                        this.f67054a = 10;
                        if (kotlinx.coroutines.n.D(coroutineContextQ7, trackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$uiWith$7, this) != coroutineSingletons) {
                            CoroutineContext coroutineContextI11 = com.google.android.gms.internal.mlkit_genai_prompt.a.i(in.swiggy.android.commons.utils.f.c());
                            TrackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$ioWith$4 trackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$ioWith$11 = new TrackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$ioWith$4(null, lVar, z);
                            this.f67054a = 11;
                        }
                    }
                    break;
                }
                return coroutineSingletons;
            case 8:
                kotlin.l.b(obj);
                coroutineContextQ6 = com.google.android.gms.internal.mlkit_genai_prompt.a.q(in.swiggy.android.commons.utils.f.c());
                trackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$uiWith$6 = new TrackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$uiWith$6(pVar2, null);
                this.f67054a = 9;
                if (kotlinx.coroutines.n.D(coroutineContextQ6, trackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$uiWith$6, this) != coroutineSingletons) {
                    coroutineContextQ7 = com.google.android.gms.internal.mlkit_genai_prompt.a.q(in.swiggy.android.commons.utils.f.c());
                    trackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$uiWith$7 = new TrackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$uiWith$7(pVar2, null, z);
                    this.f67054a = 10;
                    if (kotlinx.coroutines.n.D(coroutineContextQ7, trackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$uiWith$7, this) != coroutineSingletons) {
                        CoroutineContext coroutineContextI12 = com.google.android.gms.internal.mlkit_genai_prompt.a.i(in.swiggy.android.commons.utils.f.c());
                        TrackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$ioWith$4 trackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$ioWith$12 = new TrackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$ioWith$4(null, lVar, z);
                        this.f67054a = 11;
                    }
                    break;
                }
                return coroutineSingletons;
            case 9:
                kotlin.l.b(obj);
                coroutineContextQ7 = com.google.android.gms.internal.mlkit_genai_prompt.a.q(in.swiggy.android.commons.utils.f.c());
                trackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$uiWith$7 = new TrackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$uiWith$7(pVar2, null, z);
                this.f67054a = 10;
                if (kotlinx.coroutines.n.D(coroutineContextQ7, trackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$uiWith$7, this) != coroutineSingletons) {
                    CoroutineContext coroutineContextI13 = com.google.android.gms.internal.mlkit_genai_prompt.a.i(in.swiggy.android.commons.utils.f.c());
                    TrackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$ioWith$4 trackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$ioWith$13 = new TrackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$ioWith$4(null, lVar, z);
                    this.f67054a = 11;
                    break;
                }
                return coroutineSingletons;
            case 10:
                kotlin.l.b(obj);
                CoroutineContext coroutineContextI14 = com.google.android.gms.internal.mlkit_genai_prompt.a.i(in.swiggy.android.commons.utils.f.c());
                TrackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$ioWith$4 trackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$ioWith$14 = new TrackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$ioWith$4(null, lVar, z);
                this.f67054a = 11;
                break;
            case 11:
                kotlin.l.b(obj);
                return Unit.f87273a;
            default:
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
