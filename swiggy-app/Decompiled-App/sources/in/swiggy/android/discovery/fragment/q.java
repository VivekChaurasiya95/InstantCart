package in.swiggy.android.discovery.fragment;

import android.content.SharedPreferences;
import android.view.View;
import android.view.ViewStub;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelKt;
import in.swiggy.android.commonapp.databinding.a1;
import in.swiggy.android.commonapp.databinding.h1;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.discovery.usecases.b1;
import in.swiggy.android.mndutils.navigation.u4;
import in.swiggy.android.track.activities.TrackOrderActivity;
import in.swiggy.android.track.v4.repository.TrackOrderType;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class q implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f41929a;
    public final /* synthetic */ Object b;

    public /* synthetic */ q(Object obj, int i2) {
        this.f41929a = i2;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        in.swiggy.android.mndutils.interfaces.t tVar;
        h1 h1Var;
        androidx.compose.runtime.internal.b bVar;
        ViewStub viewStub;
        int i2 = this.f41929a;
        Object objInflate = null;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                DiscoveryWrapperFragment discoveryWrapperFragment = (DiscoveryWrapperFragment) obj2;
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                int i3 = DiscoveryWrapperFragment.g2;
                Object obj3 = discoveryWrapperFragment.F1().get();
                obj3.getClass();
                Object obj4 = discoveryWrapperFragment.D1().get();
                obj4.getClass();
                kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(discoveryWrapperFragment.u1()), null, null, new DiscoveryWrapperFragment$setupClearCart$1$1((in.swiggy.android.discovery.utils.g.b((SharedPreferences) obj3, (IFeatureFlags) obj4) && discoveryWrapperFragment.L1()) ? 7000L : 0L, discoveryWrapperFragment, zBooleanValue, null), 3);
                return Unit.f87273a;
            case 1:
                DiscoveryWrapperFragment discoveryWrapperFragment2 = (DiscoveryWrapperFragment) obj2;
                String str = (String) obj;
                int i4 = DiscoveryWrapperFragment.g2;
                str.getClass();
                if (str.equals("enable_cta")) {
                    ((b1) ((in.swiggy.android.discovery.pageviewmodels.m) discoveryWrapperFragment2.u1()).f42254d.b).d(str, "true");
                } else {
                    ((b1) ((in.swiggy.android.discovery.pageviewmodels.m) discoveryWrapperFragment2.u1()).f42254d.b).d(str, in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
                }
                return Unit.f87273a;
            case 2:
                u4 u4Var = (u4) obj;
                int i5 = DiscoveryWrapperFragment.g2;
                u4Var.getClass();
                Fragment fragmentC = ((DiscoveryWrapperFragment) obj2).H1().c();
                if (fragmentC != null && (fragmentC instanceof DiscoveryFragment)) {
                    in.swiggy.android.discovery.pageviewmodels.k kVar = (in.swiggy.android.discovery.pageviewmodels.k) ((DiscoveryFragment) fragmentC).u1();
                    kVar.getClass();
                    kVar.W2.setValue(new in.swiggy.android.commons.utils.l(u4Var));
                }
                return Unit.f87273a;
            case 3:
                DiscoveryWrapperFragment discoveryWrapperFragment3 = (DiscoveryWrapperFragment) obj2;
                in.swiggy.android.overlays.trackCrouton.dataSource.a aVar = (in.swiggy.android.overlays.trackCrouton.dataSource.a) obj;
                int i6 = DiscoveryWrapperFragment.g2;
                if ((aVar != null ? aVar.f61458a : null) != null && (tVar = discoveryWrapperFragment3.C0) != null) {
                    in.swiggy.android.widget.clustercard.di.a.s(tVar, aVar.f61458a, aVar.f61463g.getId(), aVar.n);
                }
                return Unit.f87273a;
            case 4:
                DiscoveryWrapperFragment discoveryWrapperFragment4 = (DiscoveryWrapperFragment) obj2;
                int i7 = DiscoveryWrapperFragment.g2;
                in.swiggy.android.instamart.imapplauncher.a aVar2 = (in.swiggy.android.instamart.imapplauncher.a) ((b1) ((in.swiggy.android.discovery.pageviewmodels.m) discoveryWrapperFragment4.u1()).f42254d.b).b().f53962f.getValue();
                if (Intrinsics.e(aVar2 != null ? Boolean.valueOf(aVar2.f53949a) : null, Boolean.TRUE)) {
                    if (aVar2 != null && !StringsKt.T(aVar2.b)) {
                        int i8 = DiscoveryWrapperFragment.g2;
                        b1 b1Var = (b1) ((in.swiggy.android.discovery.pageviewmodels.m) discoveryWrapperFragment4.u1()).Z3().get();
                        b1Var.f42773d.a(b1Var.f42773d.v(9999, "store-menu-instamart", "impression-launcher-dialog", "-", androidx.compose.ui.unit.a.q("bl", "IM")));
                    }
                } else if (aVar2 != null) {
                    androidx.transition.h.L(aVar2.b, new q(discoveryWrapperFragment4, 1));
                }
                return Unit.f87273a;
            case 5:
                in.swiggy.android.commons.utils.l lVar = (in.swiggy.android.commons.utils.l) obj;
                int i9 = DiscoveryWrapperFragment.g2;
                Fragment fragmentC2 = ((DiscoveryWrapperFragment) obj2).H1().c();
                if (fragmentC2 != null && (fragmentC2 instanceof DiscoveryFragment)) {
                    in.swiggy.android.discovery.pageviewmodels.k kVar2 = (in.swiggy.android.discovery.pageviewmodels.k) ((DiscoveryFragment) fragmentC2).u1();
                    lVar.getClass();
                    kVar2.getClass();
                    kVar2.H3.setValue(lVar);
                }
                return Unit.f87273a;
            case 6:
                DiscoveryWrapperFragment discoveryWrapperFragment5 = (DiscoveryWrapperFragment) obj2;
                in.swiggy.android.overlays.trackCrouton.dataSource.a aVar3 = (in.swiggy.android.overlays.trackCrouton.dataSource.a) obj;
                int i10 = DiscoveryWrapperFragment.g2;
                if ((aVar3 != null ? aVar3.f61458a : null) != null) {
                    in.swiggy.android.discovery.services.y yVarH1 = discoveryWrapperFragment5.H1();
                    String str2 = aVar3.f61458a;
                    FragmentActivity activity = yVarH1.f42432a.getActivity();
                    if (activity != null) {
                        int i11 = TrackOrderActivity.N;
                        in.swiggy.android.mxn.feature.floatingwidget.view.a.k(activity, str2, TrackOrderType.GIFTING, 8);
                    }
                }
                return Unit.f87273a;
            default:
                a1 a1Var = (a1) obj2;
                boolean zBooleanValue2 = ((Boolean) obj).booleanValue();
                int i12 = DiscoveryFragment.v2;
                if (a1Var != null && (h1Var = a1Var.B) != null && (bVar = h1Var.w) != null) {
                    try {
                        if (bVar.m()) {
                            objInflate = (View) bVar.f6553c;
                        } else if (zBooleanValue2 && (viewStub = (ViewStub) bVar.f6552a) != null) {
                            objInflate = viewStub.inflate();
                        }
                        break;
                    } catch (Exception unused) {
                    }
                }
                return objInflate;
        }
    }
}
