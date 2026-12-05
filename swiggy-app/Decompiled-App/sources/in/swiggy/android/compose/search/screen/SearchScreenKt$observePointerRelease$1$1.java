package in.swiggy.android.compose.search.screen;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.search.screen.SearchScreenKt$observePointerRelease$1$1", f = "SearchScreen.kt", l = {681}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/input/pointer/g0;", "", "<anonymous>", "(Landroidx/compose/ui/input/pointer/g0;)V"}, k = 3, mv = {2, 2, 0})
final class SearchScreenKt$observePointerRelease$1$1 extends RestrictedSuspendLambda implements Function2<androidx.compose.ui.input.pointer.g0, kotlin.coroutines.d<? super Unit>, Object> {
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f37275c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Function0 f37276d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchScreenKt$observePointerRelease$1$1(Function0 function0, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f37276d = function0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        SearchScreenKt$observePointerRelease$1$1 searchScreenKt$observePointerRelease$1$1 = new SearchScreenKt$observePointerRelease$1$1(this.f37276d, dVar);
        searchScreenKt$observePointerRelease$1$1.f37275c = obj;
        return searchScreenKt$observePointerRelease$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SearchScreenKt$observePointerRelease$1$1) create((androidx.compose.ui.input.pointer.g0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0027 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:14:0x002f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0025 -> B:12:0x0028). Please report as a decompilation issue!!! */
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
            java.lang.Object r0 = r4.f37275c
            androidx.compose.ui.input.pointer.g0 r0 = (androidx.compose.ui.input.pointer.g0) r0
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r4.b
            r3 = 1
            if (r2 == 0) goto L18
            if (r2 != r3) goto L11
            kotlin.l.b(r5)
            goto L28
        L11:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.e.f(r4)
            r4 = 0
            return r4
        L18:
            kotlin.l.b(r5)
        L1b:
            androidx.compose.ui.input.pointer.PointerEventPass r5 = androidx.compose.ui.input.pointer.PointerEventPass.Final
            r4.f37275c = r0
            r4.b = r3
            java.lang.Object r5 = r0.a(r5, r4)
            if (r5 != r1) goto L28
            return r1
        L28:
            androidx.compose.ui.input.pointer.j r5 = (androidx.compose.ui.input.pointer.j) r5
            int r5 = r5.f7549f
            r2 = 2
            if (r5 != r2) goto L1b
            kotlin.jvm.functions.Function0 r5 = r4.f37276d
            r5.invoke()
            goto L1b
        */
        throw new UnsupportedOperationException("Method not decompiled: in.swiggy.android.compose.search.screen.SearchScreenKt$observePointerRelease$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
