package in.swiggy.dls.do_component_kit.utils;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.dls.do_component_kit.utils.ViewPagerAutoScroller$startAutoScroll$1", f = "ViewPagerAutoScroller.kt", l = {38}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class ViewPagerAutoScroller$startAutoScroll$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f83260a;
    public final /* synthetic */ g b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewPagerAutoScroller$startAutoScroll$1(g gVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = gVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new ViewPagerAutoScroller$startAutoScroll$1(this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ViewPagerAutoScroller$startAutoScroll$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0027 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:14:0x002e  */
    /* JADX WARN: Code duplicated, block: B:15:0x0033  */
    /* JADX WARN: Code duplicated, block: B:17:0x0036  */
    /* JADX WARN: Code duplicated, block: B:19:0x0040  */
    /* JADX WARN: Code duplicated, block: B:20:0x0080  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0025 -> B:12:0x0028). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:15:0x0033
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            in.swiggy.dls.do_component_kit.utils.g r0 = r8.b
            androidx.viewpager2.widget.ViewPager2 r1 = r0.f83268a
            kotlin.coroutines.intrinsics.CoroutineSingletons r2 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r3 = r8.f83260a
            r4 = 1
            if (r3 == 0) goto L18
            if (r3 != r4) goto L11
            kotlin.l.b(r9)
            goto L28
        L11:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.e.f(r8)
            r8 = 0
            return r8
        L18:
            kotlin.l.b(r9)
        L1b:
            in.swiggy.dls.do_component_kit.view.recyclerview.a r9 = r0.b
            long r5 = r9.f83280a
            r8.f83260a = r4
            java.lang.Object r9 = kotlinx.coroutines.n.l(r5, r8)
            if (r9 != r2) goto L28
            return r2
        L28:
            androidx.recyclerview.widget.v0 r9 = r1.getAdapter()
            if (r9 == 0) goto L33
            int r9 = r9.e()
            goto L34
        L33:
            r9 = r4
        L34:
            if (r9 < r4) goto L1b
            int r3 = r1.getCurrentItem()
            int r3 = r3 + r4
            int r3 = r3 % r9
            boolean r9 = r0.f83269c
            if (r9 == 0) goto L80
            r1.getClass()
            int r9 = r1.getWidth()
            int r5 = r1.getCurrentItem()
            int r5 = r3 - r5
            int r5 = r5 * r9
            r9 = 0
            int[] r9 = new int[]{r9, r5}
            android.animation.ValueAnimator r9 = android.animation.ValueAnimator.ofInt(r9)
            kotlin.jvm.internal.Ref$IntRef r5 = new kotlin.jvm.internal.Ref$IntRef
            r5.<init>()
            androidx.core.view.d1 r6 = new androidx.core.view.d1
            r7 = 10
            r6.<init>(r7, r5, r1)
            r9.addUpdateListener(r6)
            in.swiggy.android.clusterwidget.c r5 = new in.swiggy.android.clusterwidget.c
            r6 = 5
            r5.<init>(r1, r3, r6)
            r9.addListener(r5)
            android.view.animation.AccelerateDecelerateInterpolator r3 = new android.view.animation.AccelerateDecelerateInterpolator
            r3.<init>()
            r9.setInterpolator(r3)
            r5 = 300(0x12c, double:1.48E-321)
            r9.setDuration(r5)
            r9.start()
            goto L1b
        L80:
            r1.i(r3, r4)
            goto L1b
        */
        throw new UnsupportedOperationException("Method not decompiled: in.swiggy.dls.do_component_kit.utils.ViewPagerAutoScroller$startAutoScroll$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
