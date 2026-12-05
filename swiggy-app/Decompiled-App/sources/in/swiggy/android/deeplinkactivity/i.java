package in.swiggy.android.deeplinkactivity;

import com.facebook.appevents.j;
import com.swiggy.assure.v1.x0;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.w;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final dagger.a f41429a;
    public final in.swiggy.android.commons.utils.a b;

    public i(dagger.a aVar, in.swiggy.android.commons.utils.a aVar2) {
        aVar.getClass();
        aVar2.getClass();
        this.f41429a = aVar;
        this.b = aVar2;
    }

    public final MenuComposeKillSwitchReason a(String str, boolean z, boolean z2) {
        MenuComposeKillSwitchReason menuComposeKillSwitchReason;
        if (!com.bumptech.glide.d.g0(((in.swiggy.android.dependencyconfig.d) this.b).a())) {
            return MenuComposeKillSwitchReason.ALL;
        }
        g gVar = h.Companion;
        dagger.a aVar = this.f41429a;
        String value = ((IFeatureFlags) aVar.get()).getValue("menu_compose_kill_switch");
        gVar.getClass();
        h hVarA = g.a(value);
        boolean zO = j.O(((IFeatureFlags) aVar.get()).getValue("food_compose_migration_m1"), false);
        if (hVarA.a()) {
            menuComposeKillSwitchReason = MenuComposeKillSwitchReason.ALL;
        } else if (!zO) {
            menuComposeKillSwitchReason = MenuComposeKillSwitchReason.XP_M1;
        } else if (hVarA.c() && z) {
            menuComposeKillSwitchReason = MenuComposeKillSwitchReason.IRCTC;
        } else if (hVarA.d() && z2) {
            menuComposeKillSwitchReason = MenuComposeKillSwitchReason.PREORDER;
        } else {
            menuComposeKillSwitchReason = (!hVarA.b() || str == null || StringsKt.T(str)) ? null : MenuComposeKillSwitchReason.CINEPOLIS;
        }
        boolean zA = hVarA.a();
        boolean zC = hVarA.c();
        boolean zD = hVarA.d();
        boolean zB = hVarA.b();
        String value2 = ((IFeatureFlags) aVar.get()).getValue("food_compose_migration_m1");
        boolean z3 = str == null || StringsKt.T(str);
        StringBuilder sbQ = x0.q("MENU_KILL_SWITCH_EVALUATED wp={all=", ",irctc=", ",preorder=", zA, zC);
        com.airbnb.lottie.compose.a.A(sbQ, zD, ",cinepolis=", zB, "} xpM1Value=");
        androidx.compose.ui.unit.a.A(sbQ, value2, " xpM1=", zO, " irctcSource=");
        com.airbnb.lottie.compose.a.A(sbQ, z, " preorderFlow=", z2, " cinepolisCtx=");
        sbQ.append(!z3);
        sbQ.append(" reason=");
        sbQ.append(menuComposeKillSwitchReason);
        w.e("MenuComposeKillSwitch", sbQ.toString());
        return menuComposeKillSwitchReason;
    }
}
