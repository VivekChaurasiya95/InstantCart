package in.swiggy.android.widget.deal.and.offer.compose;

import androidx.compose.foundation.pager.f0;
import androidx.compose.runtime.t;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.widget.deal.and.offer.compose.DealAndOfferRendererKt$AddonCarouselV3$2$1", f = "DealAndOfferRenderer.kt", l = {1292, 1295}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class DealAndOfferRendererKt$AddonCarouselV3$2$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public AtomicBoolean f70011a;
    public long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f70012c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f70013d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.widget.deal.and.offer.compose.kit.a f70014e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ f0 f70015f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ ArrayList f70016g;

    /* JADX INFO: renamed from: in.swiggy.android.widget.deal.and.offer.compose.DealAndOfferRendererKt$AddonCarouselV3$2$1$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.widget.deal.and.offer.compose.DealAndOfferRendererKt$AddonCarouselV3$2$1$1", f = "DealAndOfferRenderer.kt", l = {1282}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f70017a;
        public final /* synthetic */ f0 b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ AtomicBoolean f70018c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(f0 f0Var, AtomicBoolean atomicBoolean, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.b = f0Var;
            this.f70018c = atomicBoolean;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            return new AnonymousClass1(this.b, this.f70018c, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i2 = this.f70017a;
            if (i2 == 0) {
                kotlin.l.b(obj);
                kotlinx.coroutines.flow.f0 f0VarY = t.y(new androidx.compose.foundation.pager.d(this.b, 7));
                in.swiggy.android.foodcart.fragments.d dVar = new in.swiggy.android.foodcart.fragments.d(this.f70018c, 25);
                this.f70017a = 1;
                if (f0VarY.collect(dVar, this) == coroutineSingletons) {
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DealAndOfferRendererKt$AddonCarouselV3$2$1(in.swiggy.android.widget.deal.and.offer.compose.kit.a aVar, f0 f0Var, ArrayList arrayList, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f70014e = aVar;
        this.f70015f = f0Var;
        this.f70016g = arrayList;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        DealAndOfferRendererKt$AddonCarouselV3$2$1 dealAndOfferRendererKt$AddonCarouselV3$2$1 = new DealAndOfferRendererKt$AddonCarouselV3$2$1(this.f70014e, this.f70015f, this.f70016g, dVar);
        dealAndOfferRendererKt$AddonCarouselV3$2$1.f70013d = obj;
        return dealAndOfferRendererKt$AddonCarouselV3$2$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DealAndOfferRendererKt$AddonCarouselV3$2$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0045  */
    /* JADX WARN: Code duplicated, block: B:16:0x004c  */
    /* JADX WARN: Code duplicated, block: B:20:0x005c A[PHI: r8 r13
  0x005c: PHI (r8v1 long) = (r8v3 long), (r8v5 long) binds: [B:18:0x0059, B:9:0x0021] A[DONT_GENERATE, DONT_INLINE]
  0x005c: PHI (r13v2 java.util.concurrent.atomic.AtomicBoolean) = (r13v3 java.util.concurrent.atomic.AtomicBoolean), (r13v4 java.util.concurrent.atomic.AtomicBoolean) binds: [B:18:0x0059, B:9:0x0021] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:22:0x0064  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x0062 -> B:11:0x003b). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x0068 -> B:11:0x003b). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x0085 -> B:11:0x003b). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            r12 = this;
            java.lang.Object r0 = r12.f70013d
            kotlinx.coroutines.d0 r0 = (kotlinx.coroutines.d0) r0
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r12.f70012c
            r3 = 0
            r4 = 2
            r5 = 0
            androidx.compose.foundation.pager.f0 r6 = r12.f70015f
            r7 = 1
            if (r2 == 0) goto L2a
            if (r2 == r7) goto L21
            if (r2 != r4) goto L1b
            java.util.concurrent.atomic.AtomicBoolean r0 = r12.f70011a
            kotlin.l.b(r13)
            r13 = r0
            goto L3b
        L1b:
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.e.f(r12)
            return r5
        L21:
            long r8 = r12.b
            java.util.concurrent.atomic.AtomicBoolean r0 = r12.f70011a
            kotlin.l.b(r13)
            r13 = r0
            goto L5c
        L2a:
            kotlin.l.b(r13)
            java.util.concurrent.atomic.AtomicBoolean r13 = new java.util.concurrent.atomic.AtomicBoolean
            r13.<init>(r3)
            in.swiggy.android.widget.deal.and.offer.compose.DealAndOfferRendererKt$AddonCarouselV3$2$1$1 r2 = new in.swiggy.android.widget.deal.and.offer.compose.DealAndOfferRendererKt$AddonCarouselV3$2$1$1
            r2.<init>(r6, r13, r5)
            r8 = 3
            kotlinx.coroutines.n.w(r0, r5, r5, r2, r8)
        L3b:
            boolean r0 = r13.getAndSet(r3)
            in.swiggy.android.widget.deal.and.offer.compose.kit.a r2 = r12.f70014e
            long r8 = r2.f70086c
            if (r0 == 0) goto L4d
            long r10 = r2.f70087d
            int r0 = (r10 > r8 ? 1 : (r10 == r8 ? 0 : -1))
            if (r0 >= 0) goto L4c
            goto L4d
        L4c:
            r8 = r10
        L4d:
            r12.f70013d = r5
            r12.f70011a = r13
            r12.b = r8
            r12.f70012c = r7
            java.lang.Object r0 = kotlinx.coroutines.n.l(r8, r12)
            if (r0 != r1) goto L5c
            goto L87
        L5c:
            androidx.compose.foundation.gestures.l r0 = r6.f4377k
            boolean r0 = r0.a()
            if (r0 != 0) goto L3b
            boolean r0 = r13.get()
            if (r0 != 0) goto L3b
            androidx.camera.view.c r0 = r6.f4370d
            int r0 = r0.d()
            int r0 = r0 + r7
            java.util.ArrayList r2 = r12.f70016g
            int r2 = r2.size()
            int r0 = r0 % r2
            r12.f70013d = r5
            r12.f70011a = r13
            r12.b = r8
            r12.f70012c = r4
            r2 = 6
            java.lang.Object r0 = androidx.compose.foundation.pager.f0.g(r6, r0, r5, r12, r2)
            if (r0 != r1) goto L3b
        L87:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: in.swiggy.android.widget.deal.and.offer.compose.DealAndOfferRendererKt$AddonCarouselV3$2$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
