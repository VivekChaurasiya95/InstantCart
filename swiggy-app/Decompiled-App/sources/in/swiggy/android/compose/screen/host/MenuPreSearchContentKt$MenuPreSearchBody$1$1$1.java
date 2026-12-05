package in.swiggy.android.compose.screen.host;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.screen.host.MenuPreSearchContentKt$MenuPreSearchBody$1$1$1", f = "MenuPreSearchContent.kt", l = {100}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/input/pointer/g0;", "", "<anonymous>", "(Landroidx/compose/ui/input/pointer/g0;)V"}, k = 3, mv = {2, 2, 0})
final class MenuPreSearchContentKt$MenuPreSearchBody$1$1$1 extends RestrictedSuspendLambda implements Function2<androidx.compose.ui.input.pointer.g0, kotlin.coroutines.d<? super Unit>, Object> {
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f34489c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.ui.platform.f2 f34490d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MenuPreSearchContentKt$MenuPreSearchBody$1$1$1(androidx.compose.ui.platform.f2 f2Var, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f34490d = f2Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        MenuPreSearchContentKt$MenuPreSearchBody$1$1$1 menuPreSearchContentKt$MenuPreSearchBody$1$1$1 = new MenuPreSearchContentKt$MenuPreSearchBody$1$1$1(this.f34490d, dVar);
        menuPreSearchContentKt$MenuPreSearchBody$1$1$1.f34489c = obj;
        return menuPreSearchContentKt$MenuPreSearchBody$1$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MenuPreSearchContentKt$MenuPreSearchBody$1$1$1) create((androidx.compose.ui.input.pointer.g0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0025 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:14:0x0030  */
    /* JADX WARN: Code duplicated, block: B:17:0x003a  */
    /* JADX WARN: Code duplicated, block: B:20:0x0044  */
    /* JADX WARN: Code duplicated, block: B:28:0x004e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:31:0x003e A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0023 -> B:12:0x0026). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:31:0x003e
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        /*
            r5 = this;
            java.lang.Object r0 = r5.f34489c
            androidx.compose.ui.input.pointer.g0 r0 = (androidx.compose.ui.input.pointer.g0) r0
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r5.b
            r3 = 1
            if (r2 == 0) goto L18
            if (r2 != r3) goto L11
            kotlin.l.b(r6)
            goto L26
        L11:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.e.f(r5)
            r5 = 0
            return r5
        L18:
            kotlin.l.b(r6)
        L1b:
            r5.f34489c = r0
            r5.b = r3
            java.lang.Object r6 = androidx.compose.ui.input.pointer.g0.d(r0, r5)
            if (r6 != r1) goto L26
            return r1
        L26:
            androidx.compose.ui.input.pointer.j r6 = (androidx.compose.ui.input.pointer.j) r6
            java.util.List r6 = r6.f7545a
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            boolean r2 = r6 instanceof java.util.Collection
            if (r2 == 0) goto L3a
            r2 = r6
            java.util.Collection r2 = (java.util.Collection) r2
            boolean r2 = r2.isEmpty()
            if (r2 == 0) goto L3a
            goto L1b
        L3a:
            java.util.Iterator r6 = r6.iterator()
        L3e:
            boolean r2 = r6.hasNext()
            if (r2 == 0) goto L1b
            java.lang.Object r2 = r6.next()
            androidx.compose.ui.input.pointer.q r2 = (androidx.compose.ui.input.pointer.q) r2
            boolean r4 = r2.f7556d
            if (r4 == 0) goto L3e
            boolean r2 = r2.f7560h
            if (r2 != 0) goto L3e
            androidx.compose.ui.platform.f2 r6 = r5.f34490d
            if (r6 == 0) goto L1b
            androidx.compose.ui.platform.j1 r6 = (androidx.compose.ui.platform.j1) r6
            r6.a()
            goto L1b
        */
        throw new UnsupportedOperationException("Method not decompiled: in.swiggy.android.compose.screen.host.MenuPreSearchContentKt$MenuPreSearchBody$1$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
