package in.swiggy.android.discovery.fragment;

import android.view.LayoutInflater;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelKt;
import com.swiggy.gandalf.widgets.v2.RequestMode;
import in.swiggy.android.activities.HomeActivity;
import in.swiggy.android.commonapp.databinding.s1;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class d implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f41911a;
    public final /* synthetic */ DiscoveryFragment b;

    public /* synthetic */ d(DiscoveryFragment discoveryFragment, int i2) {
        this.f41911a = i2;
        this.b = discoveryFragment;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        in.swiggy.android.overlays.trackCrouton.e eVarU5;
        Object obj2;
        int i2 = this.f41911a;
        DiscoveryFragment discoveryFragment = this.b;
        switch (i2) {
            case 0:
                Integer num = (Integer) obj;
                int iIntValue = num.intValue();
                int i3 = DiscoveryFragment.v2;
                if (in.swiggy.android.dish.dishviewmodels.s.R(discoveryFragment.B1())) {
                    Object parentFragment = discoveryFragment.getParentFragment();
                    obj2 = parentFragment instanceof in.swiggy.android.discovery.interfaces.j ? (in.swiggy.android.discovery.interfaces.j) parentFragment : null;
                    if (obj2 != null) {
                        DiscoveryWrapperFragment discoveryWrapperFragment = (DiscoveryWrapperFragment) obj2;
                        ((in.swiggy.android.discovery.pageviewmodels.m) discoveryWrapperFragment.u1()).getClass();
                        discoveryWrapperFragment.I1((discoveryWrapperFragment.getView() == null || ((s1) discoveryWrapperFragment.t1()).w.getTranslationY() > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO || ((in.swiggy.android.discovery.pageviewmodels.k) discoveryFragment.u1()).t4().g3.b) ? false : true);
                    }
                } else {
                    ((in.swiggy.android.discovery.pageviewmodels.k) discoveryFragment.u1()).e4();
                    LayoutInflater.Factory activity = discoveryFragment.getActivity();
                    in.swiggy.android.discovery.interfaces.h hVar = activity instanceof in.swiggy.android.discovery.interfaces.h ? (in.swiggy.android.discovery.interfaces.h) activity : null;
                    if (((hVar == null || (eVarU5 = ((in.swiggy.android.mvvm.home.viewmodel.w) ((HomeActivity) hVar).D0()).u5()) == null) ? null : eVarU5.n) != null) {
                        ((in.swiggy.android.mvvm.services.k) discoveryFragment.H1().get()).n(in.swiggy.android.commonsui.ui.g.dimen_48dp);
                    }
                    kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(discoveryFragment.u1()), null, null, new DiscoveryFragment$onBottomViewHeightChangeListener$1$2(discoveryFragment, iIntValue, null), 3);
                }
                ((in.swiggy.android.discovery.pageviewmodels.k) discoveryFragment.u1()).m4().f41726k.invoke(num);
                return Unit.f87273a;
            case 1:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                int i4 = DiscoveryFragment.v2;
                if (zBooleanValue) {
                    ((in.swiggy.android.discovery.pageviewmodels.k) discoveryFragment.u1()).t5();
                } else {
                    dagger.a aVar = discoveryFragment.Y1;
                    if (aVar == null) {
                        Intrinsics.l("locationComponentService");
                        throw null;
                    }
                    ((in.swiggy.android.fragmentservices.impl.e) aVar.get()).a(false);
                }
                return Unit.f87273a;
            case 2:
                float fFloatValue = ((Float) obj).floatValue();
                int i5 = DiscoveryFragment.v2;
                ((in.swiggy.android.discovery.pageviewmodels.k) discoveryFragment.u1()).m4().e(fFloatValue);
                return Unit.f87273a;
            case 3:
                int i6 = DiscoveryFragment.v2;
                if (((Boolean) obj).booleanValue()) {
                    try {
                        FragmentActivity activity2 = discoveryFragment.getActivity();
                        if (activity2 != null) {
                            activity2.reportFullyDrawn();
                        }
                    } catch (SecurityException e2) {
                        in.swiggy.android.commons.utils.w.l("DiscoveryFragment", e2);
                    }
                    break;
                }
                return Unit.f87273a;
            case 4:
                in.swiggy.android.feature.menuv2.viewmodel.h hVar2 = (in.swiggy.android.feature.menuv2.viewmodel.h) obj;
                int i7 = DiscoveryFragment.v2;
                hVar2.getClass();
                if (hVar2 instanceof in.swiggy.android.feature.menuv2.viewmodel.h) {
                    CTA cta = hVar2.f49596a;
                    if (hVar2.a()) {
                        Object obj3 = ((in.swiggy.android.discovery.pageviewmodels.k) discoveryFragment.u1()).j4().get();
                        obj3.getClass();
                        androidx.camera.core.c.u((in.swiggy.android.listingkit.interfaces.k) obj3, cta.getType(), cta.getLink(), new d(discoveryFragment, 5));
                    }
                }
                return Unit.f87273a;
            case 5:
                int i8 = DiscoveryFragment.v2;
                ((in.swiggy.android.listingkit.handlers.c) discoveryFragment.u1()).x0((String) obj, RequestMode.REQUEST_MODE_VEG_MODE_UPDATE.INSTANCE);
                return Unit.f87273a;
            case 6:
                in.swiggy.android.commons.utils.l lVar = (in.swiggy.android.commons.utils.l) obj;
                int i9 = DiscoveryFragment.v2;
                if (lVar == null) {
                    return Unit.f87273a;
                }
                if (!lVar.b) {
                    in.swiggy.android.mxn.grid.nativemxn.u uVar = (in.swiggy.android.mxn.grid.nativemxn.u) lVar.f32015a;
                    lVar.a();
                    Object activity3 = discoveryFragment.getActivity();
                    obj2 = activity3 instanceof in.swiggy.android.discovery.interfaces.h ? (in.swiggy.android.discovery.interfaces.h) activity3 : null;
                    if (obj2 != null) {
                        in.swiggy.android.mvvm.home.viewmodel.w wVarV1 = ((HomeActivity) obj2).v1();
                        wVarV1.i4();
                        in.swiggy.android.feature.home.bookinghud.j jVarV4 = wVarV1.v4();
                        jVarV4.f49025m = uVar != null;
                        if (uVar != null) {
                            jVarV4.f49016d.f(uVar);
                        }
                        jVarV4.b();
                    }
                }
                return Unit.f87273a;
            default:
                int i10 = DiscoveryFragment.v2;
                discoveryFragment.A1();
                return Unit.f87273a;
        }
    }
}
