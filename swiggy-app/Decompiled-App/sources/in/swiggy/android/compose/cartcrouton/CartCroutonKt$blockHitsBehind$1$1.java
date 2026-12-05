package in.swiggy.android.compose.cartcrouton;

import androidx.compose.ui.input.pointer.g0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.cartcrouton.CartCroutonKt$blockHitsBehind$1$1", f = "CartCrouton.kt", l = {570}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/input/pointer/g0;", "", "<anonymous>", "(Landroidx/compose/ui/input/pointer/g0;)V"}, k = 3, mv = {2, 2, 0})
final class CartCroutonKt$blockHitsBehind$1$1 extends RestrictedSuspendLambda implements Function2<g0, kotlin.coroutines.d<? super Unit>, Object> {
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f33119c;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        CartCroutonKt$blockHitsBehind$1$1 cartCroutonKt$blockHitsBehind$1$1 = new CartCroutonKt$blockHitsBehind$1$1(2, dVar);
        cartCroutonKt$blockHitsBehind$1$1.f33119c = obj;
        return cartCroutonKt$blockHitsBehind$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((CartCroutonKt$blockHitsBehind$1$1) create((g0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0027 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:15:0x0038  */
    /* JADX WARN: Code duplicated, block: B:18:0x0044 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:21:0x0032 A[SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0025 -> B:12:0x0028). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:18:0x0044
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        /*
            r5 = this;
            java.lang.Object r0 = r5.f33119c
            androidx.compose.ui.input.pointer.g0 r0 = (androidx.compose.ui.input.pointer.g0) r0
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r5.b
            r3 = 1
            if (r2 == 0) goto L18
            if (r2 != r3) goto L11
            kotlin.l.b(r6)
            goto L28
        L11:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.e.f(r5)
            r5 = 0
            return r5
        L18:
            kotlin.l.b(r6)
        L1b:
            androidx.compose.ui.input.pointer.PointerEventPass r6 = androidx.compose.ui.input.pointer.PointerEventPass.Final
            r5.f33119c = r0
            r5.b = r3
            java.lang.Object r6 = r0.a(r6, r5)
            if (r6 != r1) goto L28
            return r1
        L28:
            androidx.compose.ui.input.pointer.j r6 = (androidx.compose.ui.input.pointer.j) r6
            java.util.List r6 = r6.f7545a
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            java.util.Iterator r6 = r6.iterator()
        L32:
            boolean r2 = r6.hasNext()
            if (r2 == 0) goto L1b
            java.lang.Object r2 = r6.next()
            androidx.compose.ui.input.pointer.q r2 = (androidx.compose.ui.input.pointer.q) r2
            boolean r4 = r2.l()
            if (r4 != 0) goto L32
            r2.a()
            goto L32
        */
        throw new UnsupportedOperationException("Method not decompiled: in.swiggy.android.compose.cartcrouton.CartCroutonKt$blockHitsBehind$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
