package in.swiggy.android.compose.search.result.filters;

import androidx.compose.runtime.h1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$BooleanRef;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.search.result.filters.SearchSmartFilterPMMKt$searchSmartFilterPMMTouch$1$1$1", f = "SearchSmartFilterPMM.kt", l = {148}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/input/pointer/g0;", "", "<anonymous>", "(Landroidx/compose/ui/input/pointer/g0;)V"}, k = 3, mv = {2, 2, 0})
final class SearchSmartFilterPMMKt$searchSmartFilterPMMTouch$1$1$1 extends RestrictedSuspendLambda implements Function2<androidx.compose.ui.input.pointer.g0, kotlin.coroutines.d<? super Unit>, Object> {
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f36656c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Ref$BooleanRef f36657d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h1 f36658e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ h1 f36659f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ h1 f36660g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchSmartFilterPMMKt$searchSmartFilterPMMTouch$1$1$1(Ref$BooleanRef ref$BooleanRef, h1 h1Var, h1 h1Var2, h1 h1Var3, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f36657d = ref$BooleanRef;
        this.f36658e = h1Var;
        this.f36659f = h1Var2;
        this.f36660g = h1Var3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        SearchSmartFilterPMMKt$searchSmartFilterPMMTouch$1$1$1 searchSmartFilterPMMKt$searchSmartFilterPMMTouch$1$1$1 = new SearchSmartFilterPMMKt$searchSmartFilterPMMTouch$1$1$1(this.f36657d, this.f36658e, this.f36659f, this.f36660g, dVar);
        searchSmartFilterPMMKt$searchSmartFilterPMMTouch$1$1$1.f36656c = obj;
        return searchSmartFilterPMMKt$searchSmartFilterPMMTouch$1$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SearchSmartFilterPMMKt$searchSmartFilterPMMTouch$1$1$1) create((androidx.compose.ui.input.pointer.g0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0027 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:14:0x0036  */
    /* JADX WARN: Code duplicated, block: B:18:0x0050  */
    /* JADX WARN: Code duplicated, block: B:20:0x005a  */
    /* JADX WARN: Code duplicated, block: B:21:0x0068  */
    /* JADX WARN: Code duplicated, block: B:24:0x0076 A[LOOP:0: B:22:0x0070->B:24:0x0076, LOOP_END] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0025 -> B:12:0x0028). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:14:0x0036
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            java.lang.Object r0 = r6.f36656c
            androidx.compose.ui.input.pointer.g0 r0 = (androidx.compose.ui.input.pointer.g0) r0
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r6.b
            r3 = 1
            if (r2 == 0) goto L18
            if (r2 != r3) goto L11
            kotlin.l.b(r7)
            goto L28
        L11:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.e.f(r6)
            r6 = 0
            return r6
        L18:
            kotlin.l.b(r7)
        L1b:
            androidx.compose.ui.input.pointer.PointerEventPass r7 = androidx.compose.ui.input.pointer.PointerEventPass.Initial
            r6.f36656c = r0
            r6.b = r3
            java.lang.Object r7 = r0.a(r7, r6)
            if (r7 != r1) goto L28
            return r1
        L28:
            androidx.compose.ui.input.pointer.j r7 = (androidx.compose.ui.input.pointer.j) r7
            androidx.compose.runtime.h1 r2 = r6.f36658e
            java.lang.Object r4 = r2.getValue()
            in.swiggy.android.compose.search.result.filters.t0 r4 = (in.swiggy.android.compose.search.result.filters.t0) r4
            boolean r4 = r4.f36828a
            if (r4 == 0) goto L1b
            androidx.compose.runtime.h1 r4 = r6.f36659f
            java.lang.Object r4 = r4.getValue()
            kotlin.jvm.functions.Function0 r4 = (kotlin.jvm.functions.Function0) r4
            java.lang.Object r4 = r4.invoke()
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r4 = r4.booleanValue()
            if (r4 == 0) goto L1b
            kotlin.jvm.internal.Ref$BooleanRef r4 = r6.f36657d
            boolean r5 = r4.f87424a
            if (r5 != 0) goto L1b
            java.lang.Object r2 = r2.getValue()
            in.swiggy.android.compose.search.result.filters.t0 r2 = (in.swiggy.android.compose.search.result.filters.t0) r2
            boolean r2 = r2.f36835i
            if (r2 == 0) goto L68
            r4.f87424a = r3
            androidx.compose.runtime.h1 r7 = r6.f36660g
            java.lang.Object r7 = r7.getValue()
            kotlin.jvm.functions.Function0 r7 = (kotlin.jvm.functions.Function0) r7
            r7.invoke()
            goto L1b
        L68:
            java.util.List r7 = r7.f7545a
            java.lang.Iterable r7 = (java.lang.Iterable) r7
            java.util.Iterator r7 = r7.iterator()
        L70:
            boolean r2 = r7.hasNext()
            if (r2 == 0) goto L1b
            java.lang.Object r2 = r7.next()
            androidx.compose.ui.input.pointer.q r2 = (androidx.compose.ui.input.pointer.q) r2
            r2.a()
            goto L70
        */
        throw new UnsupportedOperationException("Method not decompiled: in.swiggy.android.compose.search.result.filters.SearchSmartFilterPMMKt$searchSmartFilterPMMTouch$1$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
