package in.swiggy.android.compose.search.cart;

import androidx.compose.ui.input.pointer.g0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.search.cart.SearchCartBackgroundAnimationKt$SearchCartBackgroundAnimation$2$1$1", f = "SearchCartBackgroundAnimation.kt", l = {47}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/input/pointer/g0;", "", "<anonymous>", "(Landroidx/compose/ui/input/pointer/g0;)V"}, k = 3, mv = {2, 2, 0})
final class SearchCartBackgroundAnimationKt$SearchCartBackgroundAnimation$2$1$1 extends RestrictedSuspendLambda implements Function2<g0, kotlin.coroutines.d<? super Unit>, Object> {
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f36020c;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        SearchCartBackgroundAnimationKt$SearchCartBackgroundAnimation$2$1$1 searchCartBackgroundAnimationKt$SearchCartBackgroundAnimation$2$1$1 = new SearchCartBackgroundAnimationKt$SearchCartBackgroundAnimation$2$1$1(2, dVar);
        searchCartBackgroundAnimationKt$SearchCartBackgroundAnimation$2$1$1.f36020c = obj;
        return searchCartBackgroundAnimationKt$SearchCartBackgroundAnimation$2$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SearchCartBackgroundAnimationKt$SearchCartBackgroundAnimation$2$1$1) create((g0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0025 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:15:0x0036 A[LOOP:0: B:13:0x0030->B:15:0x0036, LOOP_END] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0023 -> B:12:0x0026). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:0:?
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r5) {
        /*
            r4 = this;
            java.lang.Object r0 = r4.f36020c
            androidx.compose.ui.input.pointer.g0 r0 = (androidx.compose.ui.input.pointer.g0) r0
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r4.b
            r3 = 1
            if (r2 == 0) goto L18
            if (r2 != r3) goto L11
            kotlin.l.b(r5)
            goto L26
        L11:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.e.f(r4)
            r4 = 0
            return r4
        L18:
            kotlin.l.b(r5)
        L1b:
            r4.f36020c = r0
            r4.b = r3
            java.lang.Object r5 = androidx.compose.ui.input.pointer.g0.d(r0, r4)
            if (r5 != r1) goto L26
            return r1
        L26:
            androidx.compose.ui.input.pointer.j r5 = (androidx.compose.ui.input.pointer.j) r5
            java.util.List r5 = r5.f7545a
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            java.util.Iterator r5 = r5.iterator()
        L30:
            boolean r2 = r5.hasNext()
            if (r2 == 0) goto L1b
            java.lang.Object r2 = r5.next()
            androidx.compose.ui.input.pointer.q r2 = (androidx.compose.ui.input.pointer.q) r2
            r2.a()
            goto L30
        */
        throw new UnsupportedOperationException("Method not decompiled: in.swiggy.android.compose.search.cart.SearchCartBackgroundAnimationKt$SearchCartBackgroundAnimation$2$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
