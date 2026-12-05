package in.swiggy.android.discovery.pageviewmodels;

import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class a implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f42186a;
    public final /* synthetic */ Object b;

    public /* synthetic */ a(Object obj, int i2) {
        this.f42186a = i2;
        this.b = obj;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f42186a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                ((in.swiggy.android.discovery.contextualtrigger.triggers.usecase.c) obj).f41769j.setValue(new in.swiggy.android.commons.utils.l(new in.swiggy.android.contextualtriggerkit.models.b(true)));
                return Unit.f87273a;
            case 1:
                ((in.swiggy.android.dodigitalmenu.ui.bottomsheet.b) obj).invoke();
                return Unit.f87273a;
            case 2:
                ((d0) obj).invoke();
                return Unit.f87273a;
            case 3:
                ((in.swiggy.android.composer.feature.referral.ui.t) obj).invoke();
                return Unit.f87273a;
            default:
                IFeatureFlags iFeatureFlags = ((i0) obj).f42229e;
                return Boolean.valueOf(Intrinsics.e(iFeatureFlags != null ? iFeatureFlags.getValue("ux4_facet_scroll_features_xp") : null, "true"));
        }
    }
}
