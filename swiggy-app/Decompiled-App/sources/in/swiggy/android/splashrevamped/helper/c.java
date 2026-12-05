package in.swiggy.android.splashrevamped.helper;

import android.content.Context;
import androidx.appcompat.widget.AppCompatImageView;
import in.swiggy.android.splashrevamped.fragment.SplashLocationFragmentRevamped;
import in.swiggy.android.tejas.commons.feature.tracking.cards.model.CardContainer;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes7.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SplashLocationFragmentRevamped f64633a;

    public c(SplashLocationFragmentRevamped splashLocationFragmentRevamped) {
        this.f64633a = splashLocationFragmentRevamped;
    }

    public final in.swiggy.android.splashcommon.models.d a(in.swiggy.android.splashcommon.models.d dVar) {
        String str = dVar.f64525a;
        String str2 = dVar.b;
        if (StringsKt.T(str)) {
            return null;
        }
        if ((Intrinsics.e(str2, "lottie") && in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.k(((in.swiggy.android.commons.utils.contextservice.b) ((in.swiggy.android.splashrevamped.viewmodel.a) this.f64633a.u1()).d4()).s(), dVar.f64525a)) || Intrinsics.e(str2, CardContainer.SubTypes.SUBTYPE_MEDIA_IMAGE)) {
            return dVar;
        }
        return null;
    }

    public final void b() {
        SplashLocationFragmentRevamped splashLocationFragmentRevamped = this.f64633a;
        Context f30397e = splashLocationFragmentRevamped.getF30397e();
        if (f30397e == null) {
            return;
        }
        ((in.swiggy.android.splashrevamped.viewmodel.a) splashLocationFragmentRevamped.u1()).O = false;
        boolean z = ((in.swiggy.android.splashrevamped.viewmodel.a) splashLocationFragmentRevamped.u1()).Q;
        ((in.swiggy.android.splashrevamped.viewmodel.a) splashLocationFragmentRevamped.u1()).Q = false;
        if (z && !splashLocationFragmentRevamped.A1().a()) {
            splashLocationFragmentRevamped.B1(true);
        }
        AppCompatImageView appCompatImageView = ((in.swiggy.android.splash_revamped.databinding.d) splashLocationFragmentRevamped.t1()).G;
        in.swiggy.android.splashcommon.models.a aVar = ((in.swiggy.android.splashrevamped.viewmodel.a) splashLocationFragmentRevamped.u1()).p;
        if (aVar == null) {
            Intrinsics.l("splashAppAssetReference");
            throw null;
        }
        appCompatImageView.setImageDrawable(f30397e.getDrawable(aVar.b));
        in.swiggy.android.splashrevamped.viewmodel.a aVar2 = (in.swiggy.android.splashrevamped.viewmodel.a) splashLocationFragmentRevamped.u1();
        aVar2.S3().a(aVar2.S3().v(9999, "location-splash", "impression-splash", "-", androidx.compose.ui.unit.a.q("asset_type", "static")));
    }
}
