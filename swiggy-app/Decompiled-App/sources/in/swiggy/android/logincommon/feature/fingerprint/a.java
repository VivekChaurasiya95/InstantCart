package in.swiggy.android.logincommon.feature.fingerprint;

import android.content.SharedPreferences;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.repositories.saveablecontexts.f;
import in.swiggy.android.tejas.feature.home.launchconfig.d;
import in.swiggy.android.tejas.feature.home.launchconfig.model.b;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.flow.q;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.scheduling.e;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes6.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static u1 f55582a;

    public static void a(b bVar, d dVar, SharedPreferences sharedPreferences, in.swiggy.android.repositories.interfaces.a aVar, in.swiggy.android.feature.fingerprint.bureau.a aVar2, in.swiggy.android.analytics.newrelic.b bVar2, in.swiggy.android.analytics.interfaces.a aVar3, IFeatureFlags iFeatureFlags) {
        dVar.getClass();
        sharedPreferences.getClass();
        aVar.getClass();
        aVar2.getClass();
        bVar2.getClass();
        aVar3.getClass();
        iFeatureFlags.getClass();
        if (((f) aVar).T()) {
            u1 u1Var = f55582a;
            if (u1Var != null) {
                u1Var.e(null);
            }
            aVar3.a(aVar3.f(9999, "-", "LAUNCH_CONFIG_API_CALL_STARTED_EVENT", "true", "-"));
            q qVar = new q(dVar.b(bVar), new LaunchConfigUtils$callLaunchConfigApi$1(aVar3, iFeatureFlags, aVar2, bVar2, null), 3);
            e eVar = o0.f88175a;
            f55582a = i.o(i.n(qVar, kotlinx.coroutines.scheduling.d.f88225a), in.swiggy.android.commons.utils.f.a());
        }
    }
}
