package in.swiggy.android.dagger;

import android.app.Application;
import android.content.SharedPreferences;
import androidx.fragment.app.Fragment;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.nux.loginsignup.ui.otp.OtpFragmentV3;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes4.dex */
public final class r4 implements dagger.internal.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w1 f40238a;
    public final s0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f40239c;

    public r4(w1 w1Var, s0 s0Var, int i2) {
        this.f40238a = w1Var;
        this.b = s0Var;
        this.f40239c = i2;
    }

    @Override // javax.inject.a
    public final Object get() {
        s0 s0Var = this.b;
        OtpFragmentV3 otpFragmentV3 = (OtpFragmentV3) s0Var.b;
        w1 w1Var = s0Var.f40250c;
        w1 w1Var2 = this.f40238a;
        int i2 = this.f40239c;
        switch (i2) {
            case 0:
                in.swiggy.android.nux.loginsignup.ui.otp.f fVar = new in.swiggy.android.nux.loginsignup.ui.otp.f(new in.swiggy.android.tejas.feature.auth.b(new in.swiggy.android.tejas.feature.auth.repository.a(in.swiggy.android.tejas.dinersone.feature.dineout.a.b((Retrofit) w1Var.G3.get()), in.swiggy.android.launchApi.aggregated.b.D((Retrofit) w1Var.G3.get()))), new in.swiggy.android.tejas.feature.otprequest.usecase.c(s0Var.a()), new in.swiggy.android.tejas.feature.otprequest.usecase.d(s0Var.a()), new in.swiggy.android.tejas.feature.otprequest.usecase.b(s0Var.a()), new in.swiggy.android.tejas.feature.otprequest.usecase.a(s0Var.a()), (Application) w1Var2.f40460e.f27364a, w1Var2.v(), (in.swiggy.android.nux.loginsignup.analytics.loginsingup.a) s0Var.f40251d.get(), (in.swiggy.android.differentialapps.b) w1Var2.s.get(), (in.swiggy.android.commons.utils.a) w1Var2.f40467l.get());
                fVar.f60996m = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
                fVar.n = (SharedPreferences) w1Var.f40459d.get();
                fVar.o = (in.swiggy.android.commoninterfaces.l) w1Var.e1.get();
                fVar.p = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
                fVar.q = new in.swiggy.android.analytics.gtm.b(10);
                fVar.r = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
                fVar.s = (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get();
                fVar.t = (in.swiggy.android.repositories.interfaces.a) w1Var.o.get();
                fVar.u = (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get();
                fVar.v = (io.reactivex.processors.c) w1Var.B8.get();
                ((in.swiggy.android.nux.loginsignup.ephemeral.c) s0Var.f40253f.get()).getClass();
                in.swiggy.android.nux.loginsignup.ephemeral.b bVar = new in.swiggy.android.nux.loginsignup.ephemeral.b();
                bVar.f60656d = in.swiggy.android.config.e.k();
                bVar.f60657e = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
                fVar.w = bVar;
                fVar.x = (in.swiggy.android.differentialapps.b) w1Var.s.get();
                fVar.y = (IFeatureFlags) w1Var.f40463h.get();
                fVar.B2 = (IFeatureFlags) w1Var.f40463h.get();
                return fVar;
            case 1:
                in.swiggy.android.analytics.interfaces.a aVar = (in.swiggy.android.analytics.interfaces.a) w1Var2.N.get();
                aVar.getClass();
                return new in.swiggy.android.nux.loginsignup.analytics.loginsingup.a(aVar, in.swiggy.android.constants.h.a("OTPFragmentV3"));
            case 2:
                Retrofit.Builder builderF0 = w1Var2.F0();
                in.swiggy.android.tejas.api.a aVar2 = (in.swiggy.android.tejas.api.a) w1Var2.F.get();
                aVar2.getClass();
                ((in.swiggy.android.dependencyconfig.b) aVar2).a();
                Retrofit retrofitBuild = builderF0.baseUrl(in.swiggy.android.tejas.network.retrofit.utils.d.DISCOVERY_API_URL_DEFAULT).build();
                retrofitBuild.getClass();
                in.swiggy.android.nux.loginsignup.ephemeral.c cVar = (in.swiggy.android.nux.loginsignup.ephemeral.c) retrofitBuild.create(in.swiggy.android.nux.loginsignup.ephemeral.c.class);
                com.facebook.appevents.internal.e.i(cVar);
                return cVar;
            case 3:
                in.swiggy.android.nux.onboarding.services.b bVar2 = (in.swiggy.android.nux.onboarding.services.b) s0Var.f40256i.get();
                bVar2.getClass();
                return bVar2.f60894a;
            case 4:
                in.swiggy.android.nux.onboarding.services.c cVarA = g.a((Fragment) s0Var.f40255h.get());
                cVarA.b = new in.swiggy.android.apps.swiggy.a(13);
                cVarA.f60896c = (SharedPreferences) w1Var.f40459d.get();
                cVarA.f60897d = new in.swiggy.android.worker.a();
                cVarA.f60898e = (in.swiggy.android.navigation.a) ((e4) s0Var.f40252e).o.get();
                cVarA.f60899f = (in.swiggy.android.commons.ozone.a) w1Var.M5.get();
                cVarA.f60900g = dagger.internal.b.a(w1Var.P);
                cVarA.f60901h = dagger.internal.b.a(w1Var.f40463h);
                cVarA.f60902i = (in.swiggy.android.discovery.permissions.pushnotification.c) w1Var.i9.get();
                cVarA.f60904k = (io.reactivex.processors.a) w1Var.s8.get();
                return new in.swiggy.android.nux.onboarding.services.b(cVarA, (in.swiggy.android.commons.utils.a) w1Var2.f40467l.get());
            case 5:
                otpFragmentV3.getClass();
                return otpFragmentV3;
            case 6:
                in.swiggy.android.nux.loginsignup.giftreveal.a aVar3 = new in.swiggy.android.nux.loginsignup.giftreveal.a(otpFragmentV3);
                return aVar3;
            default:
                defpackage.e.d(i2);
                return null;
        }
    }
}
