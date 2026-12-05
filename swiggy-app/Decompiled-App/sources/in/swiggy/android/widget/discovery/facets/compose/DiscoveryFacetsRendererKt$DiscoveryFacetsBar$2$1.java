package in.swiggy.android.widget.discovery.facets.compose;

import androidx.compose.runtime.h1;
import in.swiggy.android.widget.discovery.facets.compose.kit.DiscoveryFacetsRowType;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.widget.discovery.facets.compose.DiscoveryFacetsRendererKt$DiscoveryFacetsBar$2$1", f = "DiscoveryFacetsRenderer.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class DiscoveryFacetsRendererKt$DiscoveryFacetsBar$2$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f70497a;
    public final /* synthetic */ String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.widget.discovery.facets.compose.kit.l f70498c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h1 f70499d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiscoveryFacetsRendererKt$DiscoveryFacetsBar$2$1(boolean z, String str, in.swiggy.android.widget.discovery.facets.compose.kit.l lVar, h1 h1Var, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f70497a = z;
        this.b = str;
        this.f70498c = lVar;
        this.f70499d = h1Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new DiscoveryFacetsRendererKt$DiscoveryFacetsBar$2$1(this.f70497a, this.b, this.f70498c, this.f70499d, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DiscoveryFacetsRendererKt$DiscoveryFacetsBar$2$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String str;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        if (!this.f70497a || (str = this.b) == null) {
            return Unit.f87273a;
        }
        in.swiggy.android.widget.discovery.facets.compose.kit.k kVar = this.f70498c.f70692e;
        if (kVar == null) {
            return Unit.f87273a;
        }
        DiscoveryFacetsRowType discoveryFacetsRowType = kVar.f70684a;
        Iterator it = kVar.b.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            if (Intrinsics.e(((in.swiggy.android.widget.discovery.facets.compose.kit.b) it.next()).y, str)) {
                this.f70499d.setValue(new t(discoveryFacetsRowType, str, i2, kVar.f70687e));
                return Unit.f87273a;
            }
            i2++;
        }
        i2 = -1;
        this.f70499d.setValue(new t(discoveryFacetsRowType, str, i2, kVar.f70687e));
        return Unit.f87273a;
    }
}
