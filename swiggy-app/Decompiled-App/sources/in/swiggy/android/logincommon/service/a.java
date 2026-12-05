package in.swiggy.android.logincommon.service;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.work.impl.model.j;
import com.google.android.gms.ads.y;
import in.swiggy.android.commoninterfaces.i;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.mvvm.services.m;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.scheduling.d;
import kotlinx.coroutines.scheduling.e;

/* JADX INFO: loaded from: classes6.dex */
public abstract class a extends j implements i {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public SharedPreferences f55585e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public k f55586f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public in.swiggy.android.worker.a f55587g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public in.swiggy.android.navigation.a f55588h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public in.swiggy.android.commons.ozone.a f55589i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public dagger.a f55590j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Application f55591k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(m mVar) {
        super(mVar);
        mVar.getClass();
        Context applicationContext = mVar.getActivity().getApplicationContext();
        applicationContext.getClass();
        this.f55591k = (Application) applicationContext;
    }

    @Override // androidx.work.impl.model.j
    public final void B() {
    }

    public final SharedPreferences G() {
        SharedPreferences sharedPreferences = this.f55585e;
        if (sharedPreferences != null) {
            return sharedPreferences;
        }
        Intrinsics.l("mSharedPreferences");
        throw null;
    }

    public final in.swiggy.android.navigation.a H() {
        in.swiggy.android.navigation.a aVar = this.f55588h;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("navigation");
        throw null;
    }

    public final in.swiggy.android.commons.ozone.a I() {
        in.swiggy.android.commons.ozone.a aVar = this.f55589i;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("ozoneTokenFetchAndRefreshManager");
        throw null;
    }

    public final void J(in.swiggy.android.tejas.commons.api.models.a aVar, in.swiggy.android.repositories.interfaces.a aVar2) {
        aVar.getClass();
        m mVar = (m) this.f12629a;
        Context context = mVar.getF30397e();
        if (context != null) {
            in.swiggy.android.worker.a aVar3 = this.f55587g;
            if (aVar3 == null) {
                Intrinsics.l("fetchUserProfileWorker");
                throw null;
            }
            in.swiggy.android.commons.ozone.a aVarI = I();
            dagger.a aVar4 = this.f55590j;
            if (aVar4 == null) {
                Intrinsics.l("userDetailsUseCase");
                throw null;
            }
            in.swiggy.android.worker.a.a(aVar3, context, aVar2, aVar, aVarI, aVar4);
            y.f20273c = true;
            AppCompatActivity appCompatActivityA0 = mVar.a0();
            appCompatActivityA0.getClass();
            LifecycleCoroutineScope lifecycleScope = LifecycleOwnerKt.getLifecycleScope(appCompatActivityA0);
            e eVar = o0.f88175a;
            n.w(lifecycleScope, d.f88225a, null, new LoginService$onSuccessfulLogin$1$1(this, null), 2);
            SharedPreferences sharedPreferencesF = in.swiggy.android.feature.logout.a.F(context);
            sharedPreferencesF.getClass();
            com.facebook.appevents.internal.e.P(sharedPreferencesF, "home_screen_force_refresh_flag", Boolean.TRUE);
        }
    }

    public final void K() {
        m mVar = (m) this.f12629a;
        Context context = mVar.getF30397e();
        if (context != null) {
            y.f20273c = true;
            AppCompatActivity appCompatActivityA0 = mVar.a0();
            appCompatActivityA0.getClass();
            LifecycleCoroutineScope lifecycleScope = LifecycleOwnerKt.getLifecycleScope(appCompatActivityA0);
            e eVar = o0.f88175a;
            n.w(lifecycleScope, d.f88225a, null, new LoginService$onSuccessfulSharedLogin$1$1(this, null), 2);
            SharedPreferences sharedPreferencesF = in.swiggy.android.feature.logout.a.F(context);
            sharedPreferencesF.getClass();
            com.facebook.appevents.internal.e.P(sharedPreferencesF, "home_screen_force_refresh_flag", Boolean.TRUE);
        }
    }
}
