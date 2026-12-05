package in.swiggy.android.compose.screen.host;

import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.screen.host.MenuClosingTimerKt$MenuClosingTimer$2$1", f = "MenuClosingTimer.kt", l = {76}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class MenuClosingTimerKt$MenuClosingTimer$2$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public in.swiggy.android.widget.menu.header.compose.kit.o1 f34215a;
    public androidx.compose.runtime.g1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Iterator f34216c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f34217d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f34218e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f34219f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.widget.menu.header.compose.kit.o1 f34220g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ List f34221h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.runtime.g1 f34222i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MenuClosingTimerKt$MenuClosingTimer$2$1(in.swiggy.android.widget.menu.header.compose.kit.o1 o1Var, List list, androidx.compose.runtime.g1 g1Var, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f34220g = o1Var;
        this.f34221h = list;
        this.f34222i = g1Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new MenuClosingTimerKt$MenuClosingTimer$2$1(this.f34220g, this.f34221h, this.f34222i, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MenuClosingTimerKt$MenuClosingTimer$2$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x004b  */
    /* JADX WARN: Code duplicated, block: B:17:0x0069 A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0067 -> B:18:0x006a). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            r9 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r9.f34219f
            r2 = 1
            if (r1 == 0) goto L1e
            if (r1 != r2) goto L17
            int r1 = r9.f34218e
            int r3 = r9.f34217d
            java.util.Iterator r4 = r9.f34216c
            androidx.compose.runtime.g1 r5 = r9.b
            in.swiggy.android.widget.menu.header.compose.kit.o1 r6 = r9.f34215a
            kotlin.l.b(r10)
            goto L6a
        L17:
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.e.f(r9)
            r9 = 0
            return r9
        L1e:
            kotlin.l.b(r10)
            androidx.compose.runtime.g1 r10 = r9.f34222i
            r1 = r10
            androidx.compose.runtime.s2 r1 = (androidx.compose.runtime.s2) r1
            r3 = 0
            r1.j(r3)
            in.swiggy.android.widget.menu.header.compose.kit.o1 r1 = r9.f34220g
            if (r1 != 0) goto L31
            kotlin.Unit r9 = kotlin.Unit.f87273a
            return r9
        L31:
            java.util.List r4 = r9.f34221h
            java.util.Collection r4 = (java.util.Collection) r4
            kotlin.ranges.IntRange r4 = kotlin.collections.a0.h(r4)
            java.util.List r4 = kotlin.collections.CollectionsKt.P(r4, r2)
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.util.Iterator r4 = r4.iterator()
            r5 = r10
            r6 = r1
        L45:
            boolean r10 = r4.hasNext()
            if (r10 == 0) goto L71
            java.lang.Object r10 = r4.next()
            java.lang.Number r10 = (java.lang.Number) r10
            int r1 = r10.intValue()
            long r7 = r6.b
            r9.f34215a = r6
            r9.b = r5
            r9.f34216c = r4
            r9.f34217d = r3
            r9.f34218e = r1
            r9.f34219f = r2
            java.lang.Object r10 = kotlinx.coroutines.n.l(r7, r9)
            if (r10 != r0) goto L6a
            return r0
        L6a:
            r10 = r5
            androidx.compose.runtime.s2 r10 = (androidx.compose.runtime.s2) r10
            r10.j(r1)
            goto L45
        L71:
            kotlin.Unit r9 = kotlin.Unit.f87273a
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: in.swiggy.android.compose.screen.host.MenuClosingTimerKt$MenuClosingTimer$2$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
