package in.swiggy.android.menupage.navigator;

import android.content.Intent;
import android.os.Bundle;
import android.os.SystemClock;
import androidx.fragment.app.FragmentActivity;
import com.facebook.appevents.j;
import com.google.firebase.sessions.settings.RemoteSettings;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.compose.screen.host.ComposeHostActivity;
import in.swiggy.android.compose.screen.host.ComposeHostRoute;
import in.swiggy.android.compose.screen.host.MenuRoute;
import in.swiggy.android.compose.screen.host.WarmLaunchStrategy;
import in.swiggy.android.compose.screen.host.c3;
import in.swiggy.android.compose.screen.host.d3;
import in.swiggy.android.compose.screen.host.q1;
import in.swiggy.android.compose.screen.host.s0;
import in.swiggy.android.compose.screen.host.xh;
import in.swiggy.android.menupage.d;
import in.swiggy.android.tejas.feature.menu.PostableMenuRequest;
import kotlin.Result;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.q;
import kotlin.k;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f56472a;

    public a(d dVar) {
        dVar.getClass();
        this.f56472a = dVar;
    }

    public final boolean a(FragmentActivity fragmentActivity, String str, String str2, String str3, String str4, String str5, boolean z) {
        String str6;
        Object failure;
        String str7;
        str4.getClass();
        d dVar = this.f56472a;
        in.swiggy.android.commoninterfaces.a aVar = dVar.b;
        WarmLaunchStrategy warmLaunchStrategy = null;
        MenuRoute menuRouteF = dVar.f(str, new PostableMenuRequest(null, false, str3, null, null, str2, null, null, null, null, null, null, null, null, null, null, null, null, null, 33554279), str4, null, str5, z);
        if (j.O(((IFeatureFlags) dVar.f56213h.get()).getValue("enable_menu_compose_migration"), true)) {
            aVar.getClass();
            q1 q1Var = s0.f35547h;
            ComposeHostRoute composeHostRoute = q1Var != null ? q1Var.b : null;
            MenuRoute menuRoute = composeHostRoute instanceof MenuRoute ? (MenuRoute) composeHostRoute : null;
            if (menuRoute != null && ((str7 = menuRouteF.f34504j) == null || StringsKt.T(str7))) {
                warmLaunchStrategy = Intrinsics.e(menuRouteF.f34496a, menuRoute.f34496a) ? WarmLaunchStrategy.REUSE : WarmLaunchStrategy.REPLACE_TOP;
            }
        }
        if (warmLaunchStrategy == null) {
            return dVar.b(fragmentActivity, menuRouteF, 341);
        }
        w.e("MenuPrefetchMeasurement", "MENU_LAUNCH_UNWIND restaurant=" + menuRouteF.f34496a + " strategy=" + warmLaunchStrategy);
        if (d3.f34787a.getAndSet(new c3(new xh(menuRouteF, warmLaunchStrategy), SystemClock.elapsedRealtime())) != null) {
            str6 = "request SUPERSEDED by " + q.a(MenuRoute.class).f() + RemoteSettings.FORWARD_SLASH_STRING + warmLaunchStrategy;
        } else {
            str6 = "request placed for " + q.a(MenuRoute.class).f() + RemoteSettings.FORWARD_SLASH_STRING + warmLaunchStrategy;
        }
        LogInstrumentation.d("ComposeHostWarmLaunch", str6);
        aVar.getClass();
        Intent intent = new Intent(fragmentActivity, (Class<?>) ComposeHostActivity.class);
        intent.addFlags(603979776);
        Bundle bundle = new Bundle();
        bundle.putParcelable("compose_host_initial_route", menuRouteF);
        intent.putExtras(bundle);
        try {
            k kVar = Result.b;
            fragmentActivity.startActivity(intent);
            failure = Boolean.TRUE;
        } catch (Throwable th) {
            k kVar2 = Result.b;
            failure = new Result.Failure(th);
        }
        Object obj = Boolean.FALSE;
        if (failure instanceof Result.Failure) {
            failure = obj;
        }
        return ((Boolean) failure).booleanValue();
    }
}
