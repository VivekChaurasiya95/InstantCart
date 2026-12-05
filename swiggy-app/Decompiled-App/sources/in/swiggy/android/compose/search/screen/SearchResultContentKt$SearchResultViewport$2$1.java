package in.swiggy.android.compose.search.screen;

import androidx.compose.runtime.h1;
import androidx.compose.runtime.y2;
import in.swiggy.android.widget.compose.kit.h0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.search.screen.SearchResultContentKt$SearchResultViewport$2$1", f = "SearchResultContent.kt", l = {336}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class SearchResultContentKt$SearchResultViewport$2$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f37256a;
    public final /* synthetic */ in.swiggy.android.compose.search.result.f0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f37257c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.foundation.lazy.d0 f37258d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h1 f37259e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ y2 f37260f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ h0 f37261g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ w f37262h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ h1 f37263i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchResultContentKt$SearchResultViewport$2$1(in.swiggy.android.compose.search.result.f0 f0Var, boolean z, androidx.compose.foundation.lazy.d0 d0Var, h1 h1Var, y2 y2Var, h0 h0Var, w wVar, h1 h1Var2, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = f0Var;
        this.f37257c = z;
        this.f37258d = d0Var;
        this.f37259e = h1Var;
        this.f37260f = y2Var;
        this.f37261g = h0Var;
        this.f37262h = wVar;
        this.f37263i = h1Var2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new SearchResultContentKt$SearchResultViewport$2$1(this.b, this.f37257c, this.f37258d, this.f37259e, this.f37260f, this.f37261g, this.f37262h, this.f37263i, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SearchResultContentKt$SearchResultViewport$2$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        in.swiggy.android.compose.search.result.b0 b0Var;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f37256a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            in.swiggy.android.compose.search.result.f0 f0Var = this.b;
            if (f0Var == null || (b0Var = f0Var.f36592c) == null) {
                return Unit.f87273a;
            }
            if (!this.f37257c) {
                return Unit.f87273a;
            }
            kotlinx.coroutines.flow.g gVarI = kotlinx.coroutines.flow.i.i(androidx.compose.runtime.t.y(new in.swiggy.address.v5.ui.map.h(this.f37258d, this.f37259e, 1)));
            com.swiggy.android.dw.state.c cVar = new com.swiggy.android.dw.state.c(b0Var, this.f37260f, this.f37261g, this.f37262h, this.f37263i, 3);
            this.f37256a = 1;
            if (gVarI.collect(cVar, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        return Unit.f87273a;
    }
}
