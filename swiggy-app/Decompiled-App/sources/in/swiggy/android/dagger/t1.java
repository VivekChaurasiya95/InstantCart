package in.swiggy.android.dagger;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.work.WorkerParameters;
import com.google.common.collect.ImmutableSet;
import in.swiggy.android.cachemanager.CacheCleanUpWorker;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.feature.fingerprint.TnsApiWorker;
import in.swiggy.android.services.RegistrationWorker;
import in.swiggy.android.tejas.apiinterface.ISpnsApi;
import in.swiggy.android.tejas.feature.tns.IFnaApi;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes.dex */
public final class t1 implements in.swiggy.android.commons.dagger.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f40303a;
    public final /* synthetic */ v1 b;

    public /* synthetic */ t1(v1 v1Var, int i2) {
        this.f40303a = i2;
        this.b = v1Var;
    }

    @Override // in.swiggy.android.commons.dagger.a
    public final androidx.work.q a(Context context, WorkerParameters workerParameters) {
        int i2 = this.f40303a;
        v1 v1Var = this.b;
        switch (i2) {
            case 0:
                w1 w1Var = v1Var.f40412a;
                return new TnsApiWorker(context, workerParameters, (IFnaApi) com.google.android.gms.internal.mlkit_genai_prompt.a.f((Retrofit) w1Var.M6.get(), IFnaApi.class), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (SharedPreferences) w1Var.f40459d.get(), (in.swiggy.koordinates.compass.core.b) w1Var.v.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get(), dagger.internal.b.a(w1Var.N), (IFeatureFlags) w1Var.f40463h.get());
            case 1:
                w1 w1Var2 = v1Var.f40412a;
                return new CacheCleanUpWorker(context, workerParameters, ImmutableSet.r(new in.swiggy.android.cachemanager.datacleaner.b((Context) w1Var2.f40460e.f27364a), new in.swiggy.android.cachemanager.datacleaner.c((Context) w1Var2.f40460e.f27364a, (IFeatureFlags) w1Var2.f40463h.get()), new in.swiggy.android.screenshotcapture.internal.cleanup.a(w1Var2.H0(), w1Var2.g(), (in.swiggy.android.screenshotcapture.internal.f) w1Var2.j2.get(), w1Var2.h())));
            default:
                w1 w1Var3 = v1Var.f40412a;
                in.swiggy.android.repositories.interfaces.a aVar = (in.swiggy.android.repositories.interfaces.a) w1Var3.o.get();
                SharedPreferences sharedPreferences = (SharedPreferences) w1Var3.f40459d.get();
                in.swiggy.android.commons.utils.a aVar2 = (in.swiggy.android.commons.utils.a) w1Var3.f40467l.get();
                in.swiggy.android.analytics.newrelic.b bVar = (in.swiggy.android.analytics.newrelic.b) w1Var3.f40465j.get();
                Retrofit retrofit = (Retrofit) w1Var3.P5.get();
                in.swiggy.android.tejas.a aVar3 = in.swiggy.android.tejas.a.INSTANCE;
                return new RegistrationWorker(context, workerParameters, aVar, sharedPreferences, aVar2, bVar, (ISpnsApi) com.google.android.gms.internal.mlkit_genai_prompt.a.f(retrofit, ISpnsApi.class));
        }
    }
}
