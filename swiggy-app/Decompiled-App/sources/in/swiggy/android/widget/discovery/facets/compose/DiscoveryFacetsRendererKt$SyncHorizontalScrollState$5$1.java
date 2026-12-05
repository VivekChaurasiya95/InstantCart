package in.swiggy.android.widget.discovery.facets.compose;

import androidx.compose.runtime.h1;
import in.swiggy.android.widget.discovery.facets.compose.kit.DiscoveryFacetsRowType;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.widget.discovery.facets.compose.DiscoveryFacetsRendererKt$SyncHorizontalScrollState$5$1", f = "DiscoveryFacetsRenderer.kt", l = {1242}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class DiscoveryFacetsRendererKt$SyncHorizontalScrollState$5$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f70525a;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.foundation.lazy.d0 f70526c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h1 f70527d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ s f70528e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ DiscoveryFacetsRowType f70529f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ h1 f70530g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ h1 f70531h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ h1 f70532i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiscoveryFacetsRendererKt$SyncHorizontalScrollState$5$1(int i2, androidx.compose.foundation.lazy.d0 d0Var, h1 h1Var, s sVar, DiscoveryFacetsRowType discoveryFacetsRowType, h1 h1Var2, h1 h1Var3, h1 h1Var4, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = i2;
        this.f70526c = d0Var;
        this.f70527d = h1Var;
        this.f70528e = sVar;
        this.f70529f = discoveryFacetsRowType;
        this.f70530g = h1Var2;
        this.f70531h = h1Var3;
        this.f70532i = h1Var4;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new DiscoveryFacetsRendererKt$SyncHorizontalScrollState$5$1(this.b, this.f70526c, this.f70527d, this.f70528e, this.f70529f, this.f70530g, this.f70531h, this.f70532i, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DiscoveryFacetsRendererKt$SyncHorizontalScrollState$5$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f70525a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            if (this.b <= 0) {
                return Unit.f87273a;
            }
            kotlinx.coroutines.flow.g gVarI = kotlinx.coroutines.flow.i.i(androidx.compose.runtime.t.y(new in.swiggy.address.v5.ui.map.h(this.f70526c, this.f70527d, 2)));
            com.swiggy.android.dw.state.c cVar = new com.swiggy.android.dw.state.c(this.f70528e, this.f70529f, this.f70530g, this.f70531h, this.f70532i, 5);
            this.f70525a = 1;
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
