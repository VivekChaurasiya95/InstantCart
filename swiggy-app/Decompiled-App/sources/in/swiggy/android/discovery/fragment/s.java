package in.swiggy.android.discovery.fragment;

import in.swiggy.android.couponless_offers_kit.data.discount.CouponLessCroutonData;
import in.swiggy.android.discovery.usecases.b1;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class s implements kotlinx.coroutines.flow.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f41931a;
    public final /* synthetic */ DiscoveryWrapperFragment b;

    public /* synthetic */ s(DiscoveryWrapperFragment discoveryWrapperFragment, int i2) {
        this.f41931a = i2;
        this.b = discoveryWrapperFragment;
    }

    @Override // kotlinx.coroutines.flow.h
    public final Object emit(Object obj, kotlin.coroutines.d dVar) {
        int i2 = this.f41931a;
        DiscoveryWrapperFragment discoveryWrapperFragment = this.b;
        switch (i2) {
            case 0:
                if (discoveryWrapperFragment.L1()) {
                    discoveryWrapperFragment.H1().A(true);
                } else {
                    discoveryWrapperFragment.H1().A(false);
                }
                break;
            case 1:
                in.swiggy.android.feature.rating.util.a aVar = (in.swiggy.android.feature.rating.util.a) obj;
                aVar.getClass();
                String str = ((in.swiggy.android.discovery.pageviewmodels.m) discoveryWrapperFragment.u1()).X3().w;
                if (str != null && str.equals(aVar.f49989a)) {
                    ((in.swiggy.android.discovery.pageviewmodels.m) discoveryWrapperFragment.u1()).X3().w = null;
                    in.swiggy.android.launchApi.consumers.b.i(((in.swiggy.android.discovery.pageviewmodels.m) discoveryWrapperFragment.u1()).X3());
                    discoveryWrapperFragment.H1().j();
                }
                break;
            case 2:
                CouponLessCroutonData couponLessCroutonData = (CouponLessCroutonData) ((in.swiggy.android.commons.utils.l) obj).a();
                if (couponLessCroutonData != null) {
                    in.swiggy.android.widget.clustercard.di.a.x(discoveryWrapperFragment, couponLessCroutonData, discoveryWrapperFragment.a1(), 4);
                }
                break;
            default:
                in.swiggy.android.commons.utils.l lVar = (in.swiggy.android.commons.utils.l) obj;
                if (discoveryWrapperFragment.L1()) {
                    if (Intrinsics.e((Boolean) lVar.a(), Boolean.TRUE)) {
                        discoveryWrapperFragment.H1().p(true, false);
                    } else {
                        DiscoveryWrapperFragment.A1(discoveryWrapperFragment);
                    }
                    ((b1) ((in.swiggy.android.discovery.pageviewmodels.m) discoveryWrapperFragment.u1()).f42254d.b).a();
                }
                break;
        }
        return Unit.f87273a;
    }
}
