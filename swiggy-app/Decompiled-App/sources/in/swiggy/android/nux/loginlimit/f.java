package in.swiggy.android.nux.loginlimit;

import android.app.Application;
import android.content.Context;
import androidx.lifecycle.ViewModelKt;
import in.swiggy.android.commoninterfaces.l;
import in.swiggy.android.commons.utils.p;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.a0;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.f0;
import kotlinx.coroutines.flow.n;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes6.dex */
public final class f extends in.swiggy.android.base.g {
    public final i D;
    public l E;

    public f(i iVar) {
        this.D = iVar;
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        this.B = "login_limit-error_page";
        n4();
        r4(true);
    }

    @Override // in.swiggy.android.base.g
    public final void n4() {
        in.swiggy.android.analytics.gtm.c cVarT = b4().t(this.B, "impression-manage-devices-devicelimit", "Manage devices", 9999);
        cVarT.getClass();
        b4().a(cVarT);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void p4(Function1 function1, boolean z, boolean z2) {
        final d0 viewModelScope = ViewModelKt.getViewModelScope(this);
        androidx.compose.foundation.selection.h hVar = new androidx.compose.foundation.selection.h(5, function1, z2);
        final i iVar = this.D;
        iVar.getClass();
        viewModelScope.getClass();
        Application application = iVar.f60627e;
        if ((application instanceof in.swiggy.android.nux_kit.interfaces.a ? (in.swiggy.android.nux_kit.interfaces.a) application : null) != null && iVar.f60629g == null) {
            Intrinsics.l("mUser");
            throw null;
        }
        u1 u1Var = iVar.f60628f;
        if (u1Var != null) {
            p.c(u1Var);
        }
        in.swiggy.android.feature.logout.b bVar = iVar.f60631i;
        if (bVar == null) {
            Intrinsics.l("logoutUseCase");
            throw null;
        }
        Context applicationContext = application.getApplicationContext();
        applicationContext.getClass();
        f0 f0VarA = bVar.a(applicationContext);
        kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
        u1 u1VarO = kotlinx.coroutines.flow.i.o(new n(new n(kotlinx.coroutines.flow.i.n(f0VarA, kotlinx.coroutines.scheduling.d.f88225a), new LoginLimitErrorService$performLogout$1(hVar, null), 0), new LoginLimitErrorService$performLogout$2(3, null), 1), kotlinx.coroutines.n.c());
        iVar.f60628f = u1VarO;
        u1VarO.E(new Function1() { // from class: in.swiggy.android.nux.loginlimit.g
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                if (((Throwable) obj) == null) {
                    i iVar2 = iVar;
                    in.swiggy.android.commons.ozone.a aVar = iVar2.f60632j;
                    if (aVar == null) {
                        Intrinsics.l("ozoneTokenFetchAndRefreshManager");
                        throw null;
                    }
                    if (((in.swiggy.android.feature.ozone.c) aVar).f49683a.e()) {
                        in.swiggy.android.commons.ozone.a aVar2 = iVar2.f60632j;
                        if (aVar2 == null) {
                            Intrinsics.l("ozoneTokenFetchAndRefreshManager");
                            throw null;
                        }
                        ((in.swiggy.android.feature.ozone.c) aVar2).f49683a.a();
                        kotlinx.coroutines.scheduling.e eVar2 = o0.f88175a;
                        kotlinx.coroutines.scheduling.d dVar = kotlinx.coroutines.scheduling.d.f88225a;
                        if (iVar2.f60632j == null) {
                            Intrinsics.l("ozoneTokenFetchAndRefreshManager");
                            throw null;
                        }
                        kotlinx.coroutines.n.w(viewModelScope, dVar.plus(new androidx.compose.ui.text.font.n(a0.f87708a, 4)), null, new LoginLimitErrorService$performLogout$3$1(iVar2, null), 2);
                    }
                }
                return Unit.f87273a;
            }
        });
        if (z) {
            q4("click-back-button-logout-devicelimit", "back button logout");
        }
        if (z2) {
            q4("click-logout-button-devicelimit", "Logout from this device");
        }
    }

    public final void q4(String str, String str2) {
        in.swiggy.android.analytics.gtm.c cVarT = b4().t(this.B, str, str2, 9999);
        cVarT.getClass();
        b4().d(cVarT);
    }

    public final void r4(boolean z) {
        if (z) {
            com.facebook.appevents.internal.e.P(a4(), "check_fup_breach_at_launch_api", Boolean.valueOf(z));
        } else {
            a4().edit().remove("check_fup_breach_at_launch_api").apply();
        }
    }
}
