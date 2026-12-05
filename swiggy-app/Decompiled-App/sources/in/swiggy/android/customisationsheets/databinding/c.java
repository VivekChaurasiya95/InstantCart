package in.swiggy.android.customisationsheets.databinding;

import in.swiggy.android.commons.utils.l;
import in.swiggy.android.customisationsheets.sheets.viewmodels.k;
import in.swiggy.android.customisationsheets.utils.h;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes5.dex */
public final class c implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39214a;
    public k b;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f39214a) {
            case 0:
                k kVar = this.b;
                kVar.J3();
                kVar.w.setValue(new l(in.swiggy.android.customisationsheets.utils.e.f39268a));
                in.swiggy.android.analytics.gtm.c cVarQ = kVar.Q3().q(kVar.f39264l, "click-customization-previously-ordered-half-card-item", "confirm-customization", "", kVar.K3());
                if (kVar.s) {
                    kVar.Q3().d(cVarQ);
                }
                break;
            default:
                k kVar2 = this.b;
                kVar2.w.setValue(new l(h.f39271a));
                in.swiggy.android.analytics.gtm.c cVarQ2 = kVar2.Q3().q(kVar2.f39264l, "click-customization-previously-ordered-half-card-item", "choose-customization", "", kVar2.K3());
                if (kVar2.s) {
                    kVar2.Q3().d(cVarQ2);
                }
                break;
        }
        return null;
    }
}
