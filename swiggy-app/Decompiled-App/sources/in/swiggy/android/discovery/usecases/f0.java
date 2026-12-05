package in.swiggy.android.discovery.usecases;

import androidx.databinding.ObservableArrayList;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.mndutils.navigation.a4;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class f0 implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f42824a;
    public final /* synthetic */ o0 b;

    public /* synthetic */ f0(o0 o0Var, int i2) {
        this.f42824a = i2;
        this.b = o0Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        in.swiggy.android.discovery.viewmodels.i iVar;
        int i2 = this.f42824a;
        a4 a4Var = a4.f57229a;
        o0 o0Var = this.b;
        switch (i2) {
            case 0:
                o0Var.A.setValue(new in.swiggy.android.commons.utils.l(a4Var));
                o0Var.A3.f(true);
                o0.u5(o0Var);
                return Unit.f87273a;
            case 1:
                return o0Var.f42908d.q();
            case 2:
                IFeatureFlags iFeatureFlags = o0Var.f42911g;
                iFeatureFlags.getClass();
                String value = iFeatureFlags.getValue("im_pdp_ard_changes");
                if (value == null) {
                    value = in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
                }
                return Boolean.valueOf(com.facebook.appevents.j.O(value, false));
            case 3:
                y0 y0Var = o0Var.f42909e;
                if (y0Var != null && (iVar = (in.swiggy.android.discovery.viewmodels.i) ((in.swiggy.android.discovery.pageviewmodels.k) y0Var).M2.b) != null) {
                    iVar.a();
                }
                return Unit.f87273a;
            case 4:
                boolean zR = in.swiggy.android.dish.dishviewmodels.s.R(o0Var.f42908d);
                IFeatureFlags iFeatureFlags2 = o0Var.f42911g;
                in.swiggy.android.apputils.network.d dVar = (in.swiggy.android.apputils.network.d) in.swiggy.android.apputils.network.f.f30376d.getValue();
                iFeatureFlags2.getClass();
                dVar.getClass();
                if (zR && com.facebook.appevents.j.O(iFeatureFlags2.getValue("android_im_network_guard_enabled"), false)) {
                    AtomicBoolean atomicBoolean = in.swiggy.android.apputils.network.f.f30374a;
                    if (in.swiggy.android.apputils.network.f.d(iFeatureFlags2) && !(dVar instanceof in.swiggy.android.apputils.network.a)) {
                        return Unit.f87273a;
                    }
                }
                o0Var.A.setValue(new in.swiggy.android.commons.utils.l(a4Var));
                o0Var.A3.f(true);
                o0.u5(o0Var);
                return Unit.f87273a;
            case 5:
                dagger.a aVar = o0Var.e1;
                if (aVar == null) {
                    Intrinsics.l("clickActionNavigationService");
                    throw null;
                }
                Object obj = aVar.get();
                obj.getClass();
                ((in.swiggy.android.mndutils.interfaces.p) obj).q(o0Var.z4(), false);
                return Unit.f87273a;
            case 6:
                return Integer.valueOf(o0Var.y4().n(in.swiggy.android.commonsui.ui.g.dimen_56dp) + ((in.swiggy.android.commons.utils.contextservice.b) o0Var.f42910f).u().z().intValue());
            case 7:
                return Boolean.valueOf(o0Var.n2);
            case 8:
                return Boolean.valueOf(o0Var.o2);
            case 9:
                String value2 = o0Var.f42911g.getValue("xp_gd_mobile_app_enabled");
                if (value2 == null) {
                    value2 = "true";
                }
                return Boolean.valueOf(com.facebook.appevents.j.O(value2, false));
            case 10:
                o0Var.o2 = true;
                o0Var.C.setValue(new in.swiggy.android.commons.utils.l(new in.swiggy.android.mndutils.navigation.g0(false)));
                return Unit.f87273a;
            case 11:
                return o0Var.f42908d.q();
            case 12:
                in.swiggy.android.viewmodelfactoryutils.error.j jVar = new in.swiggy.android.viewmodelfactoryutils.error.j(in.swiggy.android.commonsui.ui.h.connection_error, "", new f0(o0Var, 3), new f0(o0Var, 4), new f0(o0Var, 5));
                dagger.b bVar = o0Var.U;
                if (bVar != null) {
                    bVar.injectMembers(jVar);
                    return jVar;
                }
                Intrinsics.l("instamartErrorVmFactoryMembersInjector");
                throw null;
            case 13:
                Lazy lazy = o0Var.J3;
                q qVar = o0Var.f42908d;
                boolean zR2 = in.swiggy.android.dish.dishviewmodels.s.R(qVar);
                ObservableArrayList observableArrayList = o0Var.f42916l;
                return zR2 ? new in.swiggy.android.listingkit.b(observableArrayList, o0Var.z4(), o0Var.u, ((Boolean) lazy.getF87262a()).booleanValue()) : new in.swiggy.android.listingkit.f(observableArrayList, (in.swiggy.android.repositories.interfaces.b) null, (IFeatureFlags) null, (Integer) null, (Integer) null, qVar.c(), o0Var.u, ((Boolean) lazy.getF87262a()).booleanValue(), 62);
            default:
                o0 o0Var2 = this.b;
                return new v0(o0Var2.f42908d, o0Var2.f42912h, o0Var2.f42910f, o0Var2, o0Var2.f42911g, o0Var2.r, o0Var2.v, o0Var2.f42914j);
        }
    }
}
