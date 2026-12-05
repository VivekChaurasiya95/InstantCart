package in.swiggy.android.search.query.compose;

import androidx.compose.runtime.u2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.search.query.compose.SearchQueryFieldKt$SearchQueryHint$1$1", f = "SearchQueryField.kt", l = {416}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class SearchQueryFieldKt$SearchQueryHint$1$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f63437a;
    public final /* synthetic */ boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ q f63438c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u2 f63439d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchQueryFieldKt$SearchQueryHint$1$1(boolean z, q qVar, u2 u2Var, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = z;
        this.f63438c = qVar;
        this.f63439d = u2Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new SearchQueryFieldKt$SearchQueryHint$1$1(this.b, this.f63438c, this.f63439d, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SearchQueryFieldKt$SearchQueryHint$1$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0041 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:24:0x0052  */
    /* JADX WARN: Code duplicated, block: B:27:0x0060  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x003f -> B:21:0x0042). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:27:0x0060
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            r9 = this;
            in.swiggy.android.search.query.compose.q r0 = r9.f63438c
            kotlinx.collections.immutable.b r0 = r0.b
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r9.f63437a
            androidx.compose.runtime.u2 r3 = r9.f63439d
            r4 = 1
            if (r2 == 0) goto L1a
            if (r2 != r4) goto L13
            kotlin.l.b(r10)
            goto L42
        L13:
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.e.f(r9)
            r9 = 0
            return r9
        L1a:
            kotlin.l.b(r10)
            boolean r10 = r9.b
            if (r10 != 0) goto L24
            kotlin.Unit r9 = kotlin.Unit.f87273a
            return r9
        L24:
            int r10 = r0.size()
            if (r10 != r4) goto L37
            long r5 = r3.i()
            r7 = 0
            int r10 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r10 <= 0) goto L37
            kotlin.Unit r9 = kotlin.Unit.f87273a
            return r9
        L37:
            r9.f63437a = r4
            r5 = 2000(0x7d0, double:9.88E-321)
            java.lang.Object r10 = kotlinx.coroutines.n.l(r5, r9)
            if (r10 != r1) goto L42
            return r1
        L42:
            long r5 = r3.i()
            r7 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            int r10 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            r5 = 1
            if (r10 != 0) goto L52
            goto L57
        L52:
            long r7 = r3.i()
            long r5 = r5 + r7
        L57:
            r3.j(r5)
            int r10 = r0.size()
            if (r10 != r4) goto L37
            kotlin.Unit r9 = kotlin.Unit.f87273a
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: in.swiggy.android.search.query.compose.SearchQueryFieldKt$SearchQueryHint$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
