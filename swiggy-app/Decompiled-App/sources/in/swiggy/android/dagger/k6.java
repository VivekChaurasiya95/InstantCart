package in.swiggy.android.dagger;

import android.app.Application;
import android.content.SharedPreferences;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.nux.fragments.V2ForgotPasswordOtpFragment;
import in.swiggy.android.nux.services.LoginSignupServices;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes4.dex */
public final class k6 implements dagger.internal.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w1 f39839a;
    public final l b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f39840c;

    public k6(w1 w1Var, l lVar, int i2) {
        this.f39839a = w1Var;
        this.b = lVar;
        this.f39840c = i2;
    }

    @Override // javax.inject.a
    public final Object get() {
        l lVar = this.b;
        V2ForgotPasswordOtpFragment v2ForgotPasswordOtpFragment = (V2ForgotPasswordOtpFragment) lVar.f39850e;
        w1 w1Var = lVar.b;
        w1 w1Var2 = this.f39839a;
        int i2 = this.f39840c;
        if (i2 != 0) {
            if (i2 == 1) {
                dagger.b bVar = (dagger.b) ((dagger.internal.c) lVar.f39852g).f27364a;
                v2ForgotPasswordOtpFragment.getClass();
                bVar.getClass();
                LoginSignupServices loginSignupServices = new LoginSignupServices(v2ForgotPasswordOtpFragment);
                bVar.injectMembers(loginSignupServices);
                return loginSignupServices;
            }
            if (i2 == 2) {
                in.swiggy.android.tejas.network.b bVar2 = (in.swiggy.android.tejas.network.b) w1Var2.f6.get();
                v2ForgotPasswordOtpFragment.getClass();
                bVar2.getClass();
                return new in.swiggy.android.networkutils.c(v2ForgotPasswordOtpFragment, bVar2);
            }
            if (i2 == 3) {
                return new in.swiggy.android.tejas.feature.home.launchconfig.d(new in.swiggy.android.tejas.feature.home.launchconfig.c(g.h((Retrofit) ((w1) ((a0) lVar.f39851f).b).k2.get()), new in.swiggy.android.tejas.feature.home.launchconfig.transformer.a()));
            }
            if (i2 != 4) {
                defpackage.e.d(i2);
                return null;
            }
            Retrofit.Builder builderF0 = w1Var2.F0();
            in.swiggy.android.tejas.api.a aVar = (in.swiggy.android.tejas.api.a) w1Var2.F.get();
            aVar.getClass();
            ((in.swiggy.android.dependencyconfig.b) aVar).a();
            Retrofit retrofitBuild = builderF0.baseUrl(in.swiggy.android.tejas.network.retrofit.utils.d.DISCOVERY_API_URL_DEFAULT).build();
            retrofitBuild.getClass();
            in.swiggy.android.nux.loginsignup.ephemeral.c cVar = (in.swiggy.android.nux.loginsignup.ephemeral.c) retrofitBuild.create(in.swiggy.android.nux.loginsignup.ephemeral.c.class);
            com.facebook.appevents.internal.e.i(cVar);
            return cVar;
        }
        in.swiggy.android.nux.viewmodels.loginsignup.n nVar = new in.swiggy.android.nux.viewmodels.loginsignup.n((LoginSignupServices) lVar.f39848c.get(), (in.swiggy.android.tejas.apiServices.f) lVar.f39849d.get(), new in.swiggy.android.tejas.feature.auth.a(new in.swiggy.android.tejas.feature.auth.repository.a(in.swiggy.android.tejas.dinersone.feature.dineout.a.b((Retrofit) w1Var.G3.get()), in.swiggy.android.launchApi.aggregated.b.D((Retrofit) w1Var.G3.get()))), (in.swiggy.android.commons.utils.a) w1Var2.f40467l.get(), (in.swiggy.android.differentialapps.b) w1Var2.s.get(), (in.swiggy.android.tejas.feature.home.launchconfig.d) ((k6) lVar.f39854i).get(), (in.swiggy.android.feature.fingerprint.bureau.a) w1Var2.l8.get(), w1Var2.v(), (IFeatureFlags) w1Var2.f40463h.get());
        nVar.f30499g = (in.swiggy.koordinates.compass.core.b) w1Var.v.get();
        w1Var.B();
        nVar.f30500h = (in.swiggy.android.compass.defaulting.d) w1Var.x1.get();
        nVar.f30501i = (in.swiggy.android.repositories.saveablecontexts.d) w1Var.I5.get();
        nVar.f30502j = (in.swiggy.android.repositories.interfaces.a) w1Var.o.get();
        nVar.f30503k = (SharedPreferences) w1Var.f40459d.get();
        nVar.f30504l = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
        nVar.f30505m = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
        nVar.n = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
        nVar.o = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
        nVar.p = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
        nVar.q = (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get();
        nVar.r = (in.swiggy.android.analytics.impl.a) w1Var.Q.get();
        nVar.s = (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get();
        nVar.t = (in.swiggy.android.commonsui.view.fonts.d) w1Var.u5.get();
        nVar.Y = (in.swiggy.android.commoninterfaces.l) w1Var.e1.get();
        nVar.Z = (Application) w1Var.f40460e.f27364a;
        nVar.c0 = new in.swiggy.android.tejas.feature.auth.b(new in.swiggy.android.tejas.feature.auth.repository.a(in.swiggy.android.tejas.dinersone.feature.dineout.a.b((Retrofit) w1Var.G3.get()), in.swiggy.android.launchApi.aggregated.b.D((Retrofit) w1Var.G3.get())));
        IFeatureFlags iFeatureFlags = (IFeatureFlags) w1Var.f40463h.get();
        in.swiggy.android.tejas.feature.otpverification.b cVar2 = new in.swiggy.android.tejas.feature.otpverification.c(in.swiggy.android.food.pageviewmodels.a0.z((Retrofit) w1Var.G3.get()));
        in.swiggy.android.tejas.feature.otpverification.d dVar = new in.swiggy.android.tejas.feature.otpverification.d(in.swiggy.android.food.pageviewmodels.a0.z((Retrofit) w1Var.G3.get()));
        if (com.airbnb.lottie.compose.a.C(iFeatureFlags, "login_and_signup_v3_flow", false)) {
            cVar2 = dVar;
        }
        nVar.p0 = cVar2;
        nVar.A0 = new in.swiggy.android.tejas.feature.user.u(new in.swiggy.android.tejas.feature.user.z((SharedPreferences) w1Var.f40459d.get(), in.swiggy.android.tejas.dinersone.feature.dineout.a.x((Retrofit) w1Var.G3.get()), in.swiggy.android.tejas.dinersone.feature.dineout.a.y((Retrofit) w1Var.L5.get())));
        nVar.C0 = new in.swiggy.android.tejas.feature.user.r(new in.swiggy.android.tejas.feature.user.z((SharedPreferences) w1Var.f40459d.get(), in.swiggy.android.tejas.dinersone.feature.dineout.a.x((Retrofit) w1Var.G3.get()), in.swiggy.android.tejas.dinersone.feature.dineout.a.y((Retrofit) w1Var.L5.get())));
        nVar.c1 = new in.swiggy.android.analytics.gtm.b(10);
        nVar.e1 = w1Var.h0();
        ((in.swiggy.android.nux.loginsignup.ephemeral.c) lVar.f39853h.get()).getClass();
        in.swiggy.android.nux.loginsignup.ephemeral.b bVar3 = new in.swiggy.android.nux.loginsignup.ephemeral.b();
        bVar3.f60656d = in.swiggy.android.config.e.k();
        bVar3.f60657e = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
        nVar.g1 = bVar3;
        nVar.p1 = dagger.internal.b.a(w1Var.P);
        dagger.internal.b.a(w1Var.Q);
        return nVar;
    }
}
