package in.swiggy.android.menupage.databinding;

import in.swiggy.android.tejas.commons.feature.menu.header.model.FasterOutletBanner;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final class h implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f56217a;
    public in.swiggy.android.menupage.subpages.fasteroutletnudge.viewmodel.a b;

    public /* synthetic */ h(int i2) {
        this.f56217a = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String siblingOutletId;
        switch (this.f56217a) {
            case 0:
                this.b.f56601f.setValue(new in.swiggy.android.commons.utils.l(in.swiggy.android.menupage.subpages.outletselector.fragment.navigation.b.f56610a));
                break;
            default:
                in.swiggy.android.menupage.subpages.fasteroutletnudge.viewmodel.a aVar = this.b;
                aVar.u = true;
                FasterOutletBanner fasterOutletBanner = aVar.o;
                if (fasterOutletBanner != null && (siblingOutletId = fasterOutletBanner.getSiblingOutletId()) != null) {
                    aVar.f56601f.setValue(new in.swiggy.android.commons.utils.l(new in.swiggy.android.menupage.subpages.outletselector.fragment.navigation.c(siblingOutletId, 1)));
                    in.swiggy.android.analytics.interfaces.a aVarK = aVar.k();
                    Restaurant restaurant = aVar.n;
                    aVar.k().d(aVarK.q("menu", "click-nudge-change-outlet", restaurant != null ? restaurant.mId : null, "-", aVar.R3()));
                }
                break;
        }
        return null;
    }
}
