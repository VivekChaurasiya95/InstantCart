package in.swiggy.android.imPdp.views;

import android.view.ViewPropertyAnimator;
import androidx.databinding.ObservableArrayList;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.recyclerview.widget.RecyclerView;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.imPdp.PdpState;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.z;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlinx.coroutines.n;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class IMPdpFragment$endFragment$1 extends FunctionReferenceImpl implements Function0<Unit> {
    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m304invoke() {
        IMPdpFragment iMPdpFragment = (IMPdpFragment) this.receiver;
        in.swiggy.android.commonapp.navigator.a aVar = IMPdpFragment.g2;
        iMPdpFragment.getClass();
        try {
            if (iMPdpFragment.getView() != null && iMPdpFragment.isAdded()) {
                ((in.swiggy.android.imPdp.viewmodels.h) iMPdpFragment.u1()).c0.f(false);
                in.swiggy.android.widget.instamart.item.kit.pdp.b bVar = iMPdpFragment.W1;
                if (bVar != null) {
                    in.swiggy.android.mvvm.base.a aVarF = bVar.f();
                    if (aVarF != null) {
                        in.swiggy.android.imPdp.viewmodels.h hVar = (in.swiggy.android.imPdp.viewmodels.h) iMPdpFragment.u1();
                        List listC = z.c(aVarF);
                        hVar.getClass();
                        listC.getClass();
                        ObservableArrayList observableArrayList = hVar.f52870h;
                        observableArrayList.clear();
                        Iterator it = listC.iterator();
                        while (it.hasNext()) {
                            observableArrayList.add((in.swiggy.android.mvvm.base.a) it.next());
                        }
                    }
                    iMPdpFragment.X1 = bVar.c();
                }
                if (iMPdpFragment.F1().length < 4) {
                    FragmentActivity activity = iMPdpFragment.getActivity();
                    IMPdpActivity iMPdpActivity = activity instanceof IMPdpActivity ? (IMPdpActivity) activity : null;
                    if (iMPdpActivity != null) {
                        iMPdpActivity.Y0(PdpState.EXITING);
                    }
                    RecyclerView recyclerView = ((in.swiggy.android.imPdp.databinding.d) iMPdpFragment.t1()).x;
                    recyclerView.getClass();
                    recyclerView.setVisibility(8);
                    ((in.swiggy.android.imPdp.databinding.d) iMPdpFragment.t1()).E.clearAnimation();
                    ((in.swiggy.android.imPdp.databinding.d) iMPdpFragment.t1()).x.clearAnimation();
                    ((in.swiggy.android.imPdp.databinding.d) iMPdpFragment.t1()).B.clearAnimation();
                    ((in.swiggy.android.imPdp.databinding.d) iMPdpFragment.t1()).C.clearAnimation();
                    return;
                }
                Integer numZ = ((in.swiggy.android.commons.utils.contextservice.b) iMPdpFragment.E1()).u().z();
                int iD = ((in.swiggy.android.commons.utils.contextservice.b) iMPdpFragment.E1()).b.d();
                int iC = ((in.swiggy.android.commons.utils.contextservice.b) iMPdpFragment.E1()).b.c();
                int i2 = iMPdpFragment.F1()[2];
                int i3 = iMPdpFragment.F1()[3];
                float f2 = i2;
                float fB1 = (f2 + in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) / iMPdpFragment.B1();
                int[] iArrF1 = iMPdpFragment.F1();
                ((in.swiggy.android.imPdp.databinding.d) iMPdpFragment.t1()).E.animate().scaleX(fB1).scaleY(fB1).setStartDelay(20L).setDuration(200L).start();
                ((in.swiggy.android.imPdp.databinding.d) iMPdpFragment.t1()).E.animate().alpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).setStartDelay(20L).setDuration(200L).start();
                ViewPropertyAnimator viewPropertyAnimatorTranslationX = ((in.swiggy.android.imPdp.databinding.d) iMPdpFragment.t1()).E.animate().translationX(iArrF1[0] - ((iD / 2) - (f2 / 2.0f)));
                float f3 = iArrF1[1];
                numZ.getClass();
                viewPropertyAnimatorTranslationX.translationY((f3 - numZ.intValue()) - ((iC / 2) - (i3 / 2.0f))).setDuration(200L).setInterpolator(new in.swiggy.android.commons.utils.interpolator.a()).start();
                ((in.swiggy.android.imPdp.databinding.d) iMPdpFragment.t1()).x.animate().scaleX(1.0f).scaleY(1.0f).setDuration(200L).start();
                ((in.swiggy.android.imPdp.databinding.d) iMPdpFragment.t1()).w.animate().alpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).setDuration(180L).start();
                ((in.swiggy.android.imPdp.databinding.d) iMPdpFragment.t1()).x.animate().translationX(iArrF1[0]).translationY(iArrF1[1] - numZ.intValue()).setDuration(200L).setInterpolator(new in.swiggy.android.commons.utils.interpolator.a()).start();
                ((in.swiggy.android.imPdp.databinding.d) iMPdpFragment.t1()).x.animate().alpha(1.0f).setStartDelay(133L).setDuration(66L).start();
                ((in.swiggy.android.imPdp.databinding.d) iMPdpFragment.t1()).B.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                ((in.swiggy.android.imPdp.databinding.d) iMPdpFragment.t1()).C.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                RecyclerView recyclerView2 = ((in.swiggy.android.imPdp.databinding.d) iMPdpFragment.t1()).x;
                recyclerView2.getClass();
                recyclerView2.setVisibility(0);
                LifecycleOwner viewLifecycleOwner = iMPdpFragment.getViewLifecycleOwner();
                viewLifecycleOwner.getClass();
                n.w(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), null, null, new IMPdpFragment$doOutAnimation$2(iMPdpFragment, null), 3);
            }
        } catch (Exception e2) {
            w.l("IMPdpFragment", e2);
        }
    }

    @Override // kotlin.jvm.functions.Function0
    public final /* bridge */ /* synthetic */ Object invoke() {
        m304invoke();
        return Unit.f87273a;
    }
}
