package in.swiggy.android.search.query.compose;

import androidx.compose.runtime.h1;
import androidx.compose.runtime.u2;
import androidx.compose.ui.text.a1;
import androidx.compose.ui.text.input.y;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.search.query.compose.SearchQueryFieldKt$SearchQueryField$1$1", f = "SearchQueryField.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class SearchQueryFieldKt$SearchQueryField$1$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ r f63433a;
    public final /* synthetic */ u2 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ h1 f63434c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchQueryFieldKt$SearchQueryField$1$1(r rVar, u2 u2Var, h1 h1Var, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f63433a = rVar;
        this.b = u2Var;
        this.f63434c = h1Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new SearchQueryFieldKt$SearchQueryField$1$1(this.f63433a, this.b, this.f63434c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SearchQueryFieldKt$SearchQueryField$1$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        y yVar;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        r rVar = this.f63433a;
        long j2 = rVar.f63477d;
        u2 u2Var = this.b;
        boolean z = j2 != u2Var.i();
        h1 h1Var = this.f63434c;
        y yVar2 = (y) h1Var.getValue();
        String str = rVar.f63475a;
        yVar2.getClass();
        str.getClass();
        if (!Intrinsics.e(yVar2.f8540a.b, str) || z) {
            int length = str.length();
            yVar = new y(4, str, com.facebook.appevents.j.e(length, length));
        } else {
            long j3 = yVar2.b;
            int length2 = str.length();
            int i2 = a1.f8308c;
            yVar = y.a(yVar2, null, com.facebook.appevents.j.e(kotlin.ranges.r.d((int) (j3 >> 32), 0, length2), kotlin.ranges.r.d((int) (j3 & 4294967295L), 0, length2)), 5);
        }
        h1Var.setValue(yVar);
        u2Var.j(j2);
        return Unit.f87273a;
    }
}
