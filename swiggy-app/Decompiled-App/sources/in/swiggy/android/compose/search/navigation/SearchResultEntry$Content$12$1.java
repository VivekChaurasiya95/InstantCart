package in.swiggy.android.compose.search.navigation;

import androidx.compose.runtime.w2;
import androidx.compose.runtime.y2;
import in.swiggy.android.compose.search.core.f1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.search.navigation.SearchResultEntry$Content$12$1", f = "SearchResultEntry.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class SearchResultEntry$Content$12$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f36286a;
    public final /* synthetic */ i b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ j f36287c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.compose.search.screen.w f36288d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ y2 f36289e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ y2 f36290f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ y2 f36291g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ y2 f36292h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ y2 f36293i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchResultEntry$Content$12$1(boolean z, i iVar, j jVar, in.swiggy.android.compose.search.screen.w wVar, y2 y2Var, y2 y2Var2, y2 y2Var3, y2 y2Var4, y2 y2Var5, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f36286a = z;
        this.b = iVar;
        this.f36287c = jVar;
        this.f36288d = wVar;
        this.f36289e = y2Var;
        this.f36290f = y2Var2;
        this.f36291g = y2Var3;
        this.f36292h = y2Var4;
        this.f36293i = y2Var5;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new SearchResultEntry$Content$12$1(this.f36286a, this.b, this.f36287c, this.f36288d, this.f36289e, this.f36290f, this.f36291g, this.f36292h, this.f36293i, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SearchResultEntry$Content$12$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        in.swiggy.android.compose.search.result.f0 f0Var = ((f1) this.f36289e.getValue()).f36101g;
        if (this.f36286a && f0Var != null) {
            kotlinx.coroutines.flow.c0 c0Var = this.b.f36377c;
            in.swiggy.android.compose.search.state.a aVar = new in.swiggy.android.compose.search.state.a(this.f36287c.f36384a.f34590g, f0Var.f36591a, (in.swiggy.android.compose.search.result.overlays.n) this.f36290f.getValue(), (in.swiggy.android.compose.search.result.veg.f) this.f36291g.getValue(), (String) this.f36292h.getValue(), !f0Var.f36595f, (in.swiggy.android.compose.search.result.loading.g) this.f36293i.getValue(), ((Boolean) ((w2) this.f36288d.b.f37326j).getValue()).booleanValue());
            q0 q0Var = (q0) c0Var;
            q0Var.getClass();
            q0Var.l(null, aVar);
        }
        return Unit.f87273a;
    }
}
