package in.swiggy.android.compose.search.screen;

import androidx.compose.runtime.h1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$FloatRef;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.search.screen.SearchResultContentKt$rememberGuidedFilterScroll$1$1", f = "SearchResultContent.kt", l = {973}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class SearchResultContentKt$rememberGuidedFilterScroll$1$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f37264a;
    public final /* synthetic */ androidx.compose.foundation.lazy.d0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ float f37265c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h1 f37266d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ float f37267e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ h1 f37268f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f37269g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchResultContentKt$rememberGuidedFilterScroll$1$1(androidx.compose.foundation.lazy.d0 d0Var, float f2, h1 h1Var, float f3, h1 h1Var2, int i2, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = d0Var;
        this.f37265c = f2;
        this.f37266d = h1Var;
        this.f37267e = f3;
        this.f37268f = h1Var2;
        this.f37269g = i2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new SearchResultContentKt$rememberGuidedFilterScroll$1$1(this.b, this.f37265c, this.f37266d, this.f37267e, this.f37268f, this.f37269g, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SearchResultContentKt$rememberGuidedFilterScroll$1$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f37264a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            Ref$FloatRef ref$FloatRef = new Ref$FloatRef();
            Ref$FloatRef ref$FloatRef2 = new Ref$FloatRef();
            Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
            kotlinx.coroutines.flow.f0 f0VarY = androidx.compose.runtime.t.y(new androidx.compose.foundation.lazy.e(this.b, 12));
            u uVar = new u(ref$ObjectRef, ref$FloatRef, ref$FloatRef2, this.f37265c, this.f37266d, this.f37267e, this.f37268f, this.f37269g);
            this.f37264a = 1;
            if (f0VarY.collect(uVar, this) == coroutineSingletons) {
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
