package in.swiggy.android.nux.login;

import androidx.work.impl.model.t;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import in.swiggy.android.commoninterfaces.i;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.nux.services.LoginSignupServices;
import in.swiggy.android.tejas.oldapi.network.responses.m0;
import in.swiggy.android.widget.rxcards.viewmodels.rig.o;
import in.swiggy.koordinates.compass.core.dataModels.j;

/* JADX INFO: loaded from: classes6.dex */
public abstract class h extends in.swiggy.android.base.a {
    public final i D;
    public final in.swiggy.android.tejas.feature.address.v2.usecase.e E;
    public final in.swiggy.android.tejas.feature.home.launchconfig.d F;
    public final in.swiggy.android.feature.fingerprint.bureau.a G;
    public final IFeatureFlags H;

    public h(LoginSignupServices loginSignupServices, in.swiggy.android.tejas.feature.address.v2.usecase.e eVar, in.swiggy.android.tejas.feature.home.launchconfig.d dVar, in.swiggy.android.feature.fingerprint.bureau.a aVar, IFeatureFlags iFeatureFlags) {
        loginSignupServices.getClass();
        dVar.getClass();
        aVar.getClass();
        iFeatureFlags.getClass();
        this.D = loginSignupServices;
        this.E = eVar;
        this.F = dVar;
        this.G = aVar;
        this.H = iFeatureFlags;
    }

    public final void p4() {
        in.swiggy.koordinates.compass.core.dataModels.a aVar = (in.swiggy.koordinates.compass.core.dataModels.a) ((in.swiggy.koordinates.compass.impl.c) X3()).f85012h.getValue();
        in.swiggy.android.logincommon.feature.fingerprint.a.a(new in.swiggy.android.tejas.feature.home.launchconfig.model.b(o.c0(aVar != null ? aVar.f84847a : new in.swiggy.koordinates.core.e(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE)), o.c0(((j) ((in.swiggy.koordinates.compass.impl.c) X3()).f85010f.getValue()).f84864a)), this.F, a4(), d4(), this.G, e4(), b4(), this.H);
    }

    public final void q4(in.swiggy.android.tejas.commons.api.models.a aVar, String str) {
        str.getClass();
        m0 m0Var = (m0) aVar.getData();
        if (m0Var != null) {
            b bVar = new b(this, 1);
            in.swiggy.android.instamartcommons.fragments.splitPageOverlay.e eVar = new in.swiggy.android.instamartcommons.fragments.splitPageOverlay.e(23, this, aVar);
            String str2 = m0Var.mCustomerId;
            str2.getClass();
            in.swiggy.android.nux.feature.address.a.a(new t(new coil.compose.h(this.E.b(str2), 18), 6), eVar, bVar);
        }
    }
}
