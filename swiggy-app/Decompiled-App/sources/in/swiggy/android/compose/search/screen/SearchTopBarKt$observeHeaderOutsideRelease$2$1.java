package in.swiggy.android.compose.search.screen;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.search.screen.SearchTopBarKt$observeHeaderOutsideRelease$2$1", f = "SearchTopBar.kt", l = {327}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/input/pointer/g0;", "", "<anonymous>", "(Landroidx/compose/ui/input/pointer/g0;)V"}, k = 3, mv = {2, 2, 0})
final class SearchTopBarKt$observeHeaderOutsideRelease$2$1 extends RestrictedSuspendLambda implements Function2<androidx.compose.ui.input.pointer.g0, kotlin.coroutines.d<? super Unit>, Object> {
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f37277c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g f37278d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Function0 f37279e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchTopBarKt$observeHeaderOutsideRelease$2$1(g gVar, Function0 function0, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f37278d = gVar;
        this.f37279e = function0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        SearchTopBarKt$observeHeaderOutsideRelease$2$1 searchTopBarKt$observeHeaderOutsideRelease$2$1 = new SearchTopBarKt$observeHeaderOutsideRelease$2$1(this.f37278d, this.f37279e, dVar);
        searchTopBarKt$observeHeaderOutsideRelease$2$1.f37277c = obj;
        return searchTopBarKt$observeHeaderOutsideRelease$2$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SearchTopBarKt$observeHeaderOutsideRelease$2$1) create((androidx.compose.ui.input.pointer.g0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0027 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:14:0x0034  */
    /* JADX WARN: Code duplicated, block: B:15:0x003c  */
    /* JADX WARN: Code duplicated, block: B:18:0x0042 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:21:0x004c  */
    /* JADX WARN: Code duplicated, block: B:24:0x0053  */
    /* JADX WARN: Code duplicated, block: B:27:0x0057  */
    /* JADX WARN: Code duplicated, block: B:35:0x006b  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0025 -> B:12:0x0028). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:0:?
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            java.lang.Object r0 = r8.f37277c
            androidx.compose.ui.input.pointer.g0 r0 = (androidx.compose.ui.input.pointer.g0) r0
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r8.b
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L18
            if (r2 != r4) goto L12
            kotlin.l.b(r9)
            goto L28
        L12:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.e.f(r8)
            return r3
        L18:
            kotlin.l.b(r9)
        L1b:
            androidx.compose.ui.input.pointer.PointerEventPass r9 = androidx.compose.ui.input.pointer.PointerEventPass.Final
            r8.f37277c = r0
            r8.b = r4
            java.lang.Object r9 = r0.a(r9, r8)
            if (r9 != r1) goto L28
            return r1
        L28:
            androidx.compose.ui.input.pointer.j r9 = (androidx.compose.ui.input.pointer.j) r9
            java.util.List r2 = r9.f7545a
            java.lang.Object r2 = kotlin.collections.CollectionsKt.firstOrNull(r2)
            androidx.compose.ui.input.pointer.q r2 = (androidx.compose.ui.input.pointer.q) r2
            if (r2 == 0) goto L3c
            long r5 = r2.f7555c
            androidx.compose.ui.geometry.b r2 = new androidx.compose.ui.geometry.b
            r2.<init>(r5)
            goto L3d
        L3c:
            r2 = r3
        L3d:
            int r9 = r9.f7549f
            r5 = 2
            if (r9 != r5) goto L1b
            if (r2 == 0) goto L1b
            long r5 = r2.f6991a
            in.swiggy.android.compose.search.screen.g r9 = r8.f37278d
            androidx.compose.ui.layout.c0 r2 = r9.f37332a
            if (r2 == 0) goto L1b
            boolean r7 = r2.f()
            if (r7 == 0) goto L53
            goto L54
        L53:
            r2 = r3
        L54:
            if (r2 != 0) goto L57
            goto L1b
        L57:
            androidx.compose.ui.geometry.c r7 = r9.b
            if (r7 != 0) goto L5c
            goto L1b
        L5c:
            androidx.compose.ui.geometry.c r9 = r9.f37333c
            if (r9 != 0) goto L61
            goto L1b
        L61:
            long r5 = r2.e0(r5)
            boolean r2 = r7.a(r5)
            if (r2 != 0) goto L1b
            boolean r9 = r9.a(r5)
            if (r9 != 0) goto L1b
            kotlin.jvm.functions.Function0 r9 = r8.f37279e
            r9.invoke()
            goto L1b
        */
        throw new UnsupportedOperationException("Method not decompiled: in.swiggy.android.compose.search.screen.SearchTopBarKt$observeHeaderOutsideRelease$2$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
