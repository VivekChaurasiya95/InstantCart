package in.swiggy.android.instamart.discovery.landing.compose.screen;

import androidx.databinding.ObservableInt;
import androidx.lifecycle.ViewModelKt;
import in.swiggy.android.widget.tooltip.compose.kit.SpotlightDismissReason;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class a2 implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f53627a;
    public final /* synthetic */ g2 b;

    public /* synthetic */ a2(g2 g2Var, int i2) {
        this.f53627a = i2;
        this.b = g2Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        d dVar;
        int i2 = this.f53627a;
        final g2 g2Var = this.b;
        switch (i2) {
            case 0:
                int i3 = in.swiggy.android.commonsui.ui.h.connection_error;
                g2 g2Var2 = this.b;
                in.swiggy.android.viewmodelfactoryutils.error.j jVar = new in.swiggy.android.viewmodelfactoryutils.error.j(i3, "", new InstamartDiscoveryLandingViewModel$instamartErrorViewModelFactory$2$1(0, g2Var2, g2.class, "launchChangeLocation", "launchChangeLocation()V", 0), new a2(g2Var2, 9), new a2(g2Var2, 10));
                g2Var2.y.injectMembers(jVar);
                return jVar;
            case 1:
                SpotlightDismissReason spotlightDismissReason = SpotlightDismissReason.OVERLAY_CLICK;
                spotlightDismissReason.getClass();
                g2Var.U3().a(spotlightDismissReason);
                return Unit.f87273a;
            case 2:
                SpotlightDismissReason spotlightDismissReason2 = SpotlightDismissReason.CONTENT_CLICK;
                spotlightDismissReason2.getClass();
                g2Var.U3().a(spotlightDismissReason2);
                return Unit.f87273a;
            case 3:
                Object value = g2Var.V.f87960a.getValue();
                List list = null;
                w1 w1Var = value instanceof w1 ? (w1) value : null;
                if (w1Var != null && (dVar = w1Var.f53915f) != null) {
                    list = dVar.f53647c;
                }
                return list == null ? EmptyList.f87280a : list;
            case 4:
                return kotlinx.coroutines.flow.i.r(g2Var.u.A());
            case 5:
                return Integer.valueOf(g2Var.w.n(in.swiggy.android.commonsui.ui.g.dimen_20dp));
            case 6:
                return Integer.valueOf(g2Var.w.n(in.swiggy.android.commonsui.ui.g.dimen_80dp));
            case 7:
                return new in.swiggy.android.compose.instamart.error.b((in.swiggy.android.viewmodelfactoryutils.error.j) g2Var.g1.getF87262a(), ViewModelKt.getViewModelScope(g2Var));
            case 8:
                return new z1(g2Var.n, g2Var.p, g2Var.v, g2Var.f53721i, g2Var.f53716d.f33945h, ViewModelKt.getViewModelScope(g2Var));
            case 9:
                g0 g0Var = g2Var.f53725m;
                Integer num = g0Var.f53710k;
                if (num != null) {
                    g2Var.S3(g0Var.g(num.intValue(), true));
                } else {
                    g2Var.e4();
                }
                return Unit.f87273a;
            case 10:
                Object obj = g2Var.q.get();
                obj.getClass();
                ((in.swiggy.android.mndutils.interfaces.p) obj).q(g2Var.f53716d.f33945h, false);
                return Unit.f87273a;
            case 11:
                return g2Var.V1;
            case 12:
                return kotlinx.coroutines.flow.i.r(g2Var.u.O());
            case 13:
                return kotlinx.coroutines.flow.i.r(g2Var.u.t());
            case 14:
                return com.airbnb.lottie.compose.a.i("true", g2Var.B.getValue("xp_gd_mobile_app_enabled"), false);
            case 15:
                return Integer.valueOf(g2Var.w.n(in.swiggy.android.commonsui.ui.g.dimen_45dp));
            default:
                dagger.a aVar = new dagger.a() { // from class: in.swiggy.android.instamart.discovery.landing.compose.screen.d2
                    @Override // dagger.a
                    public final Object get() {
                        return g2Var.u;
                    }
                };
                in.swiggy.android.mvvm.services.k kVar = g2Var.w;
                ObservableInt observableInt = g2Var.Z;
                in.swiggy.android.discovery.splitpage.b bVar = new in.swiggy.android.discovery.splitpage.b(aVar, kVar, observableInt, false);
                observableInt.z(g2Var.c0);
                return bVar;
        }
    }
}
