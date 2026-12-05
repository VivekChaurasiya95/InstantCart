package in.swiggy.android.imPdp.views;

import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import in.swiggy.android.commons.utils.w;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.imPdp.views.IMPdpFragment$setTransitionPosition$1", f = "IMPdpFragment.kt", l = {522}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class IMPdpFragment$setTransitionPosition$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f53016a;
    public final /* synthetic */ IMPdpFragment b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMPdpFragment$setTransitionPosition$1(IMPdpFragment iMPdpFragment, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = iMPdpFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new IMPdpFragment$setTransitionPosition$1(this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((IMPdpFragment$setTransitionPosition$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f53016a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            this.f53016a = 1;
            if (n.l(10L, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        IMPdpFragment iMPdpFragment = this.b;
        if (iMPdpFragment.getView() == null) {
            return Unit.f87273a;
        }
        in.swiggy.android.commonapp.navigator.a aVar = IMPdpFragment.g2;
        try {
            if (iMPdpFragment.F1().length < 4 || iMPdpFragment.F1()[2] <= 0 || iMPdpFragment.F1()[3] <= 0) {
                iMPdpFragment.L1();
            } else {
                int iD = ((in.swiggy.android.commons.utils.contextservice.b) iMPdpFragment.E1()).b.d();
                int iC = ((in.swiggy.android.commons.utils.contextservice.b) iMPdpFragment.E1()).b.c();
                int i3 = iMPdpFragment.F1()[2];
                int i4 = iMPdpFragment.F1()[3];
                float f2 = i3;
                float fB1 = iMPdpFragment.B1();
                float f3 = (f2 + in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) / fB1;
                float f4 = f2 / 2.0f;
                float f5 = i4 / 2.0f;
                IMPdpChildLayout iMPdpChildLayout = ((in.swiggy.android.imPdp.databinding.d) iMPdpFragment.t1()).E;
                iMPdpChildLayout.setTranslationX(iMPdpChildLayout.getTranslationX() - ((iD / 2) - f4));
                IMPdpChildLayout iMPdpChildLayout2 = ((in.swiggy.android.imPdp.databinding.d) iMPdpFragment.t1()).E;
                iMPdpChildLayout2.setTranslationY(iMPdpChildLayout2.getTranslationY() - ((iC / 2) - f5));
                ((in.swiggy.android.imPdp.databinding.d) iMPdpFragment.t1()).E.setScaleX(f3);
                ((in.swiggy.android.imPdp.databinding.d) iMPdpFragment.t1()).E.setScaleY(f3);
                float f6 = (fB1 + in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) / f2;
                ((in.swiggy.android.imPdp.databinding.d) iMPdpFragment.t1()).x.animate().translationX((iD / 2) - f4).translationY((iC / 2) - f5).setDuration(200L).setInterpolator(new in.swiggy.android.commons.utils.interpolator.a()).start();
                ((in.swiggy.android.imPdp.databinding.d) iMPdpFragment.t1()).E.animate().translationX(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).translationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).setDuration(200L).setInterpolator(new in.swiggy.android.commons.utils.interpolator.a()).start();
                IMPdpChildLayout iMPdpChildLayout3 = ((in.swiggy.android.imPdp.databinding.d) iMPdpFragment.t1()).E;
                iMPdpChildLayout3.getClass();
                iMPdpChildLayout3.animate().scaleX(1.01f).scaleY(1.01f).setDuration(200L).withEndAction(new g(2, iMPdpFragment, iMPdpChildLayout3)).start();
                ((in.swiggy.android.imPdp.databinding.d) iMPdpFragment.t1()).E.animate().alpha(1.0f).setDuration(66L).start();
                ((in.swiggy.android.imPdp.databinding.d) iMPdpFragment.t1()).x.animate().scaleX(f6).scaleY(f6).setStartDelay(20L).setDuration(200L).start();
                ((in.swiggy.android.imPdp.databinding.d) iMPdpFragment.t1()).x.animate().alpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).setDuration(100L).start();
                ((in.swiggy.android.imPdp.databinding.d) iMPdpFragment.t1()).B.animate().alpha(1.0f).setDuration(20L).setStartDelay(180L).start();
                ((in.swiggy.android.imPdp.databinding.d) iMPdpFragment.t1()).B.animate().translationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).setDuration(50L).setStartDelay(180L).start();
                ((in.swiggy.android.imPdp.databinding.d) iMPdpFragment.t1()).C.animate().alpha(1.0f).setDuration(20L).setStartDelay(180L).start();
                ((in.swiggy.android.imPdp.databinding.d) iMPdpFragment.t1()).C.animate().translationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).setDuration(50L).setStartDelay(180L).start();
                ((in.swiggy.android.imPdp.databinding.d) iMPdpFragment.t1()).w.animate().alpha(1.0f).setDuration(100L).start();
                LifecycleOwner viewLifecycleOwner = iMPdpFragment.getViewLifecycleOwner();
                viewLifecycleOwner.getClass();
                n.w(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), null, null, new IMPdpFragment$doAnimation$2(iMPdpFragment, null), 3);
            }
        } catch (Exception e2) {
            w.l("IMPdpFragment", e2);
        }
        return Unit.f87273a;
    }
}
