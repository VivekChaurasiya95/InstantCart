package in.swiggy.android.track.v4.service;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.agreement.jpake.JPAKEParticipant;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.track.v4.service.TrackImmersiveAdsService$hideMapAndShowAds$$inlined$uiWith$1", f = "TrackImmersiveAdsService.kt", l = {JPAKEParticipant.STATE_ROUND_3_VALIDATED, 73, 75}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n"}, d2 = {"T", "Lkotlinx/coroutines/d0;", "<anonymous>"}, k = 3, mv = {2, 2, 0})
public final class TrackImmersiveAdsService$hideMapAndShowAds$$inlined$uiWith$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super in.swiggy.android.track.v4.viewmodels.p>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f67041a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.track.v4.viewmodels.p f67042c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l f67043d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f67044e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public in.swiggy.android.track.v4.viewmodels.p f67045f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public in.swiggy.android.track.v4.viewmodels.p f67046g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f67047h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f67048i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TrackImmersiveAdsService$hideMapAndShowAds$$inlined$uiWith$1(l lVar, in.swiggy.android.track.v4.viewmodels.p pVar, kotlin.coroutines.d dVar, boolean z) {
        super(2, dVar);
        this.f67042c = pVar;
        this.f67043d = lVar;
        this.f67044e = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        TrackImmersiveAdsService$hideMapAndShowAds$$inlined$uiWith$1 trackImmersiveAdsService$hideMapAndShowAds$$inlined$uiWith$1 = new TrackImmersiveAdsService$hideMapAndShowAds$$inlined$uiWith$1(this.f67043d, this.f67042c, dVar, this.f67044e);
        trackImmersiveAdsService$hideMapAndShowAds$$inlined$uiWith$1.b = obj;
        return trackImmersiveAdsService$hideMapAndShowAds$$inlined$uiWith$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((TrackImmersiveAdsService$hideMapAndShowAds$$inlined$uiWith$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:29:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:31:0x00b5  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        in.swiggy.android.track.v4.viewmodels.p pVar;
        int i2;
        int i3;
        in.swiggy.android.track.v4.viewmodels.p pVar2;
        int i4;
        int i5;
        in.swiggy.android.track.v4.viewmodels.p pVar3;
        in.swiggy.android.track.v4.viewmodels.p pVar4;
        in.swiggy.android.track.v4.viewmodels.p pVar5;
        in.swiggy.android.track.v4.viewmodels.immersiveads.j jVar;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i6 = this.f67041a;
        if (i6 == 0) {
            kotlin.l.b(obj);
            boolean z = this.f67042c.K2.f66480g;
            l lVar = this.f67043d;
            if (z) {
                com.google.common.util.concurrent.c.E(lVar);
            }
            lVar.l(false);
            pVar = (in.swiggy.android.track.v4.viewmodels.p) lVar.f67267c.u1();
            this.b = null;
            this.f67045f = pVar;
            this.f67046g = pVar;
            this.f67047h = 0;
            this.f67048i = 0;
            this.f67041a = 1;
            if (pVar.z4(false, 0L, this) != coroutineSingletons) {
                i2 = 0;
                i3 = 0;
                pVar2 = pVar;
            }
            return coroutineSingletons;
        }
        if (i6 == 1) {
            i2 = this.f67048i;
            i3 = this.f67047h;
            pVar = this.f67046g;
            pVar2 = this.f67045f;
            kotlin.l.b(obj);
        } else {
            if (i6 == 2) {
                int i7 = this.f67048i;
                i5 = this.f67047h;
                pVar3 = this.f67046g;
                in.swiggy.android.track.v4.viewmodels.p pVar6 = this.f67045f;
                kotlin.l.b(obj);
                i4 = i7;
                pVar4 = pVar6;
                pVar3.s4(false);
                this.b = null;
                this.f67045f = pVar4;
                this.f67046g = pVar3;
                this.f67047h = i5;
                this.f67048i = i4;
                this.f67041a = 3;
                if (pVar3.r4(false, this) != coroutineSingletons) {
                    pVar5 = pVar3;
                }
                return coroutineSingletons;
            }
            if (i6 != 3) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            pVar5 = this.f67046g;
            pVar4 = this.f67045f;
            kotlin.l.b(obj);
        }
        jVar = pVar5.Q;
        if (jVar != null) {
            jVar.a(this.f67044e, pVar5.D4());
            return pVar4;
        }
        Intrinsics.l("immersiveAdsHelper");
        throw null;
        in.swiggy.android.track.v4.viewmodels.p.O4(pVar, false, 4);
        pVar.H4(false);
        this.b = null;
        this.f67045f = pVar2;
        this.f67046g = pVar;
        this.f67047h = i3;
        this.f67048i = i2;
        this.f67041a = 2;
        if (pVar.t4(false, this) != coroutineSingletons) {
            i4 = i2;
            i5 = i3;
            pVar3 = pVar;
            pVar4 = pVar2;
            pVar3.s4(false);
            this.b = null;
            this.f67045f = pVar4;
            this.f67046g = pVar3;
            this.f67047h = i5;
            this.f67048i = i4;
            this.f67041a = 3;
            if (pVar3.r4(false, this) != coroutineSingletons) {
                pVar5 = pVar3;
                jVar = pVar5.Q;
                if (jVar != null) {
                    jVar.a(this.f67044e, pVar5.D4());
                    return pVar4;
                }
                Intrinsics.l("immersiveAdsHelper");
                throw null;
            }
        }
        return coroutineSingletons;
    }
}
