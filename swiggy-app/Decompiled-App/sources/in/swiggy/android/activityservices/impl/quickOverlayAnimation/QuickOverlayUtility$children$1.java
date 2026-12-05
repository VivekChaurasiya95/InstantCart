package in.swiggy.android.activityservices.impl.quickOverlayAnimation;

import android.view.View;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.activityservices.impl.quickOverlayAnimation.QuickOverlayUtility$children$1", f = "QuickOverlayUtility.kt", l = {45}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlin/sequences/n;", "Landroid/view/View;", "", "<anonymous>", "(Lkotlin/sequences/n;)V"}, k = 3, mv = {2, 2, 0})
final class QuickOverlayUtility$children$1 extends RestrictedSuspendLambda implements Function2<kotlin.sequences.n, kotlin.coroutines.d<? super Unit>, Object> {
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f29892c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f29893d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f29894e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ View f29895f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QuickOverlayUtility$children$1(View view, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f29895f = view;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        QuickOverlayUtility$children$1 quickOverlayUtility$children$1 = new QuickOverlayUtility$children$1(this.f29895f, dVar);
        quickOverlayUtility$children$1.f29894e = obj;
        return quickOverlayUtility$children$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((QuickOverlayUtility$children$1) create((kotlin.sequences.n) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x002d  */
    /* JADX WARN: Code duplicated, block: B:12:0x0045 A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:11:0x0043 -> B:13:0x0046). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            java.lang.Object r0 = r6.f29894e
            kotlin.sequences.n r0 = (kotlin.sequences.n) r0
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r6.f29893d
            android.view.View r3 = r6.f29895f
            r4 = 1
            if (r2 == 0) goto L1e
            if (r2 != r4) goto L17
            int r2 = r6.f29892c
            int r5 = r6.b
            kotlin.l.b(r7)
            goto L46
        L17:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.e.f(r6)
            r6 = 0
            return r6
        L1e:
            kotlin.l.b(r7)
            r7 = r3
            android.view.ViewGroup r7 = (android.view.ViewGroup) r7
            int r7 = r7.getChildCount()
            r2 = 0
            r5 = r2
            r2 = r7
        L2b:
            if (r5 >= r2) goto L48
            r7 = r3
            android.view.ViewGroup r7 = (android.view.ViewGroup) r7
            android.view.View r7 = r7.getChildAt(r5)
            r7.getClass()
            r6.f29894e = r0
            r6.b = r5
            r6.f29892c = r2
            r6.f29893d = r4
            kotlin.coroutines.intrinsics.CoroutineSingletons r7 = r0.a(r7, r6)
            if (r7 != r1) goto L46
            return r1
        L46:
            int r5 = r5 + r4
            goto L2b
        L48:
            kotlin.Unit r6 = kotlin.Unit.f87273a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: in.swiggy.android.activityservices.impl.quickOverlayAnimation.QuickOverlayUtility$children$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
