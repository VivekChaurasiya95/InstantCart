package in.swiggy.android.widget.discovery.facets.compose;

import androidx.compose.animation.core.w1;
import androidx.compose.foundation.gestures.v0;
import androidx.compose.foundation.lazy.a0;
import androidx.compose.foundation.lazy.d0;
import com.google.mlkit.common.MlKitException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$FloatRef;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.widget.discovery.facets.compose.DiscoveryFacetsRendererKt$animateDiscoveryFacetScroll$2", f = "DiscoveryFacetsRenderer.kt", l = {1296}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/foundation/gestures/v0;", "", "<anonymous>", "(Landroidx/compose/foundation/gestures/v0;)V"}, k = 3, mv = {2, 2, 0})
final class DiscoveryFacetsRendererKt$animateDiscoveryFacetScroll$2 extends SuspendLambda implements Function2<v0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f70533a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ d0 f70534c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f70535d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiscoveryFacetsRendererKt$animateDiscoveryFacetScroll$2(int i2, d0 d0Var, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f70534c = d0Var;
        this.f70535d = i2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        DiscoveryFacetsRendererKt$animateDiscoveryFacetScroll$2 discoveryFacetsRendererKt$animateDiscoveryFacetScroll$2 = new DiscoveryFacetsRendererKt$animateDiscoveryFacetScroll$2(this.f70535d, this.f70534c, dVar);
        discoveryFacetsRendererKt$animateDiscoveryFacetScroll$2.b = obj;
        return discoveryFacetsRendererKt$animateDiscoveryFacetScroll$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DiscoveryFacetsRendererKt$animateDiscoveryFacetScroll$2) create((v0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        v0 v0Var = (v0) this.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f70533a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            a0 a0Var = new a0(v0Var, this.f70534c, 0);
            float fB = a0Var.b(this.f70535d);
            Ref$FloatRef ref$FloatRef = new Ref$FloatRef();
            w1 w1VarI = androidx.compose.animation.core.c.i(MlKitException.LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE, 0, androidx.compose.animation.core.a0.f2462a, 2);
            in.swiggy.android.instamartcommons.fragments.b bVar = new in.swiggy.android.instamartcommons.fragments.b(19, ref$FloatRef, a0Var);
            this.b = null;
            this.f70533a = 1;
            if (androidx.compose.animation.core.r.d(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, fB, w1VarI, bVar, this, 4) == coroutineSingletons) {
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
