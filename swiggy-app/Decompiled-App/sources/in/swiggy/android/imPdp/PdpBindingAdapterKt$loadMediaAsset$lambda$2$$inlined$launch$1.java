package in.swiggy.android.imPdp;

import in.swiggy.android.imPdp.viewmodels.u;
import in.swiggy.android.mxn.grid.viewmodels.a0;
import in.swiggy.dls.common_component_kit.view.dotIndicator.DotIndicator;
import in.swiggy.dls.im.componentkit.items.AutoScrollRecyclerView;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.imPdp.PdpBindingAdapterKt$loadMediaAsset$lambda$2$$inlined$launch$1", f = "PdpBindingAdapter.kt", l = {156}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
public final class PdpBindingAdapterKt$loadMediaAsset$lambda$2$$inlined$launch$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f52730a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ AutoScrollRecyclerView f52731c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u f52732d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PdpBindingAdapterKt$loadMediaAsset$lambda$2$$inlined$launch$1(kotlin.coroutines.d dVar, AutoScrollRecyclerView autoScrollRecyclerView, u uVar) {
        super(2, dVar);
        this.f52731c = autoScrollRecyclerView;
        this.f52732d = uVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        PdpBindingAdapterKt$loadMediaAsset$lambda$2$$inlined$launch$1 pdpBindingAdapterKt$loadMediaAsset$lambda$2$$inlined$launch$1 = new PdpBindingAdapterKt$loadMediaAsset$lambda$2$$inlined$launch$1(dVar, this.f52731c, this.f52732d);
        pdpBindingAdapterKt$loadMediaAsset$lambda$2$$inlined$launch$1.b = obj;
        return pdpBindingAdapterKt$loadMediaAsset$lambda$2$$inlined$launch$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((PdpBindingAdapterKt$loadMediaAsset$lambda$2$$inlined$launch$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f52730a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            this.b = null;
            this.f52730a = 1;
            if (kotlinx.coroutines.n.l(4000L, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        AutoScrollRecyclerView autoScrollRecyclerView = this.f52731c;
        if (autoScrollRecyclerView.s) {
            autoScrollRecyclerView.y0(0);
            a0 a0Var = (a0) this.f52732d.D4.b;
            if (a0Var != null) {
                WeakReference weakReference = a0Var.f59510g;
                DotIndicator dotIndicator = weakReference != null ? (DotIndicator) weakReference.get() : null;
                if (dotIndicator != null) {
                    in.swiggy.android.commons.utils.interpolator.a aVar = DotIndicator.f79850j;
                    dotIndicator.f(0, false);
                }
            }
        }
        return Unit.f87273a;
    }
}
