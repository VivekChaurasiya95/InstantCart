package in.swiggy.android.mvvm.home.viewmodel;

import in.swiggy.android.tejas.oldapi.network.responses.l0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class v extends in.swiggy.android.tejas.oldapi.network.responses.handlers.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ w f57859a;

    public v(w wVar) {
        this.f57859a = wVar;
    }

    @Override // in.swiggy.android.tejas.oldapi.network.responses.handlers.d
    public final void b(in.swiggy.android.tejas.commons.api.models.a aVar) {
        l0 l0Var = aVar != null ? (l0) aVar.getData() : null;
        w wVar = this.f57859a;
        boolean zE = Intrinsics.e(wVar.Z4().getString("android_enable_abuse_breach_feature", "true"), "true");
        if (wVar.Z4().contains("check_fup_breach_at_launch_api") && zE) {
            if (Intrinsics.e(l0Var != null ? Boolean.valueOf(l0Var.getMSwiggyOneAbuseBreach()) : null, Boolean.TRUE) && ((in.swiggy.android.repositories.saveablecontexts.f) wVar.b5()).T() && !wVar.Z4().getBoolean("nuxLocationSetupInProgress", false)) {
                wVar.R4().a(new in.swiggy.android.mvvm.home.w(l0Var != null ? l0Var.getMSwiggyOneDeviceLimit() : null));
            }
        }
    }
}
