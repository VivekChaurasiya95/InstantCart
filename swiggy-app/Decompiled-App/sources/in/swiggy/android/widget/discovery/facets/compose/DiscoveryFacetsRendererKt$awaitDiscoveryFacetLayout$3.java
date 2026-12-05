package in.swiggy.android.widget.discovery.facets.compose;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.widget.discovery.facets.compose.DiscoveryFacetsRendererKt$awaitDiscoveryFacetLayout$3", f = "DiscoveryFacetsRenderer.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "", "responseLayoutApplied"}, k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class DiscoveryFacetsRendererKt$awaitDiscoveryFacetLayout$3 extends SuspendLambda implements Function2<Boolean, kotlin.coroutines.d<? super Boolean>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ boolean f70536a;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        DiscoveryFacetsRendererKt$awaitDiscoveryFacetLayout$3 discoveryFacetsRendererKt$awaitDiscoveryFacetLayout$3 = new DiscoveryFacetsRendererKt$awaitDiscoveryFacetLayout$3(2, dVar);
        discoveryFacetsRendererKt$awaitDiscoveryFacetLayout$3.f70536a = ((Boolean) obj).booleanValue();
        return discoveryFacetsRendererKt$awaitDiscoveryFacetLayout$3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        return ((DiscoveryFacetsRendererKt$awaitDiscoveryFacetLayout$3) create(bool, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z = this.f70536a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        return Boolean.valueOf(z);
    }
}
