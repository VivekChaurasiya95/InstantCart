package in.swiggy.android.discovery.pageviewmodels;

import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class l implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f42253a;
    public final /* synthetic */ m b;

    public /* synthetic */ l(m mVar, int i2) {
        this.f42253a = i2;
        this.b = mVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f42253a;
        m mVar = this.b;
        switch (i2) {
            case 0:
                if (mVar.g4()) {
                    return BusinessLine.Instamart;
                }
                if (mVar.e4()) {
                    return BusinessLine.Dineout;
                }
                return mVar.f4() ? BusinessLine.Gifting : BusinessLine.Food;
            case 1:
                IFeatureFlags iFeatureFlags = mVar.z;
                if (iFeatureFlags != null) {
                    return iFeatureFlags.getValue("pdp_page_preheat");
                }
                Intrinsics.l("featureFlags");
                throw null;
            case 2:
                IFeatureFlags iFeatureFlags2 = mVar.z;
                if (iFeatureFlags2 != null) {
                    return iFeatureFlags2.getValue("im_pdp_preheat_enabled");
                }
                Intrinsics.l("featureFlags");
                throw null;
            default:
                mVar.x.f(true);
                return Unit.f87273a;
        }
    }
}
