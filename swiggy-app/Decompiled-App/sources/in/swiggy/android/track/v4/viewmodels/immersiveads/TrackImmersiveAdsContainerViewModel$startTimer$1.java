package in.swiggy.android.track.v4.viewmodels.immersiveads;

import in.swiggy.android.tejas.r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.track.v4.viewmodels.immersiveads.TrackImmersiveAdsContainerViewModel$startTimer$1", f = "TrackImmersiveAdsContainerViewModel.kt", l = {r.ERROR_CODE_IRCTC_LANDING_FAILURE, r.ERROR_CODE_REQUEST_TIMEOUT}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class TrackImmersiveAdsContainerViewModel$startTimer$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f67520a;
    public final /* synthetic */ h b;

    /* JADX INFO: renamed from: in.swiggy.android.track.v4.viewmodels.immersiveads.TrackImmersiveAdsContainerViewModel$startTimer$1$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.track.v4.viewmodels.immersiveads.TrackImmersiveAdsContainerViewModel$startTimer$1$1", f = "TrackImmersiveAdsContainerViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ h f67521a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(h hVar, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.f67521a = hVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            return new AnonymousClass1(this.f67521a, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            kotlin.l.b(obj);
            h hVar = this.f67521a;
            Integer num = (Integer) hVar.H.b;
            int iIntValue = ((num != null ? num.intValue() : 0) + 1) % hVar.z.size();
            hVar.F = true;
            hVar.I.f(new Integer(iIntValue));
            hVar.W.invoke(new Integer(iIntValue));
            return Unit.f87273a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TrackImmersiveAdsContainerViewModel$startTimer$1(h hVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = hVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new TrackImmersiveAdsContainerViewModel$startTimer$1(this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((TrackImmersiveAdsContainerViewModel$startTimer$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x001b  */
    /* JADX WARN: Code duplicated, block: B:14:0x0026  */
    /* JADX WARN: Code duplicated, block: B:16:0x0036  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x0034 -> B:11:0x001b). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0049 -> B:11:0x001b). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r7.f67520a
            r2 = 0
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L18
            if (r1 == r4) goto L14
            if (r1 != r3) goto Le
            goto L18
        Le:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.e.f(r7)
            return r2
        L14:
            kotlin.l.b(r8)
            goto L26
        L18:
            kotlin.l.b(r8)
        L1b:
            r7.f67520a = r4
            r5 = 10
            java.lang.Object r8 = kotlinx.coroutines.n.l(r5, r7)
            if (r8 != r0) goto L26
            goto L4b
        L26:
            in.swiggy.android.track.v4.viewmodels.immersiveads.h r8 = r7.b
            float r1 = r8.C
            r5 = 1092616192(0x41200000, float:10.0)
            float r1 = r1 + r5
            r8.C = r1
            int r5 = r8.D
            float r5 = (float) r5
            int r1 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r1 < 0) goto L1b
            in.swiggy.android.commons.utils.s r1 = in.swiggy.android.commons.utils.f.b()
            kotlinx.coroutines.z r1 = r1.w2()
            in.swiggy.android.track.v4.viewmodels.immersiveads.TrackImmersiveAdsContainerViewModel$startTimer$1$1 r5 = new in.swiggy.android.track.v4.viewmodels.immersiveads.TrackImmersiveAdsContainerViewModel$startTimer$1$1
            r5.<init>(r8, r2)
            r7.f67520a = r3
            java.lang.Object r8 = kotlinx.coroutines.n.D(r1, r5, r7)
            if (r8 != r0) goto L1b
        L4b:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: in.swiggy.android.track.v4.viewmodels.immersiveads.TrackImmersiveAdsContainerViewModel$startTimer$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
