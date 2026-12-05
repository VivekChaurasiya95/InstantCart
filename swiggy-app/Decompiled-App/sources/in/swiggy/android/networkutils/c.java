package in.swiggy.android.networkutils;

import android.app.IntentService;
import android.content.Context;
import android.os.SystemClock;
import androidx.work.Worker;
import in.swiggy.android.CommonAppApplication;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.commons.utils.x;
import in.swiggy.android.tejas.apiServices.f;
import in.swiggy.android.tejas.apiServices.g;
import in.swiggy.android.tejas.apiServices.h;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class c extends f {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static int f60312g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static int f60313h = 4;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.repositories.interfaces.a f60314a;
    public io.reactivex.disposables.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.commonsFeature.b f60315c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final x f60316d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final b f60317e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.tejas.network.b f60318f;

    public c(in.swiggy.android.commonsFeature.b bVar, in.swiggy.android.tejas.network.b bVar2) {
        this.f60315c = bVar;
        this.f60318f = bVar2;
        b bVar3 = (b) bVar.getF30397e().getApplicationContext();
        this.f60317e = bVar3;
        CommonAppApplication commonAppApplication = (CommonAppApplication) bVar3;
        dagger.a aVar = commonAppApplication.t;
        if (aVar == null) {
            Intrinsics.l("apiBaseUrl");
            throw null;
        }
        Object obj = aVar.get();
        obj.getClass();
        dagger.a aVar2 = commonAppApplication.f29220f;
        if (aVar2 == null) {
            Intrinsics.l("mUser");
            throw null;
        }
        Object obj2 = aVar2.get();
        obj2.getClass();
        this.f60314a = (in.swiggy.android.repositories.interfaces.a) obj2;
        bVar.getComponentName().getClassName();
        x xVar = ((in.swiggy.android.tejas.network.a) bVar2).networkConnectionSampler;
        if (xVar == null) {
            Intrinsics.l("networkConnectionSampler");
            throw null;
        }
        this.f60316d = xVar;
        Context applicationContext = commonAppApplication.getApplicationContext();
        applicationContext.getClass();
        com.facebook.internal.x.F(new com.amazonaws.waf.mobilesdk.j.f(applicationContext, 6));
    }

    @Override // in.swiggy.android.tejas.apiServices.f
    public final in.swiggy.android.tejas.apiServices.a a() {
        dagger.a aVar = ((in.swiggy.android.tejas.network.a) this.f60318f).checkoutApiService;
        if (aVar != null) {
            return (in.swiggy.android.tejas.apiServices.a) aVar.get();
        }
        Intrinsics.l("checkoutApiService");
        throw null;
    }

    @Override // in.swiggy.android.tejas.apiServices.f
    public final io.reactivex.disposables.a b() {
        if (this.b == null) {
            this.b = new io.reactivex.disposables.a();
        }
        return this.b;
    }

    @Override // in.swiggy.android.tejas.apiServices.f
    public final in.swiggy.android.tejas.apiServices.b c() {
        dagger.a aVar = ((in.swiggy.android.tejas.network.a) this.f60318f).dashApiService;
        if (aVar != null) {
            return (in.swiggy.android.tejas.apiServices.b) aVar.get();
        }
        Intrinsics.l("dashApiService");
        throw null;
    }

    @Override // in.swiggy.android.tejas.apiServices.f
    public final in.swiggy.android.tejas.apiServices.c d() {
        dagger.a aVar = ((in.swiggy.android.tejas.network.a) this.f60318f).discoveryApiService;
        if (aVar != null) {
            return (in.swiggy.android.tejas.apiServices.c) aVar.get();
        }
        Intrinsics.l("discoveryApiService");
        throw null;
    }

    @Override // in.swiggy.android.tejas.apiServices.f
    public final g f() {
        dagger.a aVar = ((in.swiggy.android.tejas.network.a) this.f60318f).posApiService;
        if (aVar != null) {
            return (g) aVar.get();
        }
        Intrinsics.l("posApiService");
        throw null;
    }

    @Override // in.swiggy.android.tejas.apiServices.f
    public final h g() {
        dagger.a aVar = ((in.swiggy.android.tejas.network.a) this.f60318f).profileApiService;
        if (aVar != null) {
            return (h) aVar.get();
        }
        Intrinsics.l("profileApiService");
        throw null;
    }

    @Override // in.swiggy.android.tejas.apiServices.f
    public final e i(in.swiggy.android.tejas.b bVar, io.reactivex.functions.b bVar2, io.reactivex.functions.a aVar) {
        x xVar = this.f60316d;
        long j2 = xVar.b + 1;
        xVar.b = j2;
        if (j2 % 4 == 0) {
            com.facebook.network.connectionclass.e eVar = (com.facebook.network.connectionclass.e) xVar.f32031a.getF87262a();
            if (eVar.b.getAndIncrement() == 0) {
                eVar.f16371c.sendEmptyMessage(1);
                eVar.f16372d = SystemClock.elapsedRealtime();
            }
        }
        return new e(this, aVar, bVar2, bVar);
    }

    @Override // in.swiggy.android.tejas.apiServices.f
    public final io.reactivex.d j(io.reactivex.d dVar) {
        return dVar.f(new in.swiggy.android.menupage.provider.c(this, 18));
    }

    @Override // in.swiggy.android.tejas.apiServices.f
    public final boolean k() {
        in.swiggy.android.commonsFeature.b bVar = this.f60315c;
        boolean z = (bVar instanceof IntentService) || (bVar instanceof Worker);
        w.e("c", "isComponentRunningOnBackgroundThread : " + z + ", class name : " + bVar.getClass().getSimpleName());
        return z;
    }

    @Override // in.swiggy.android.tejas.apiServices.f
    public final void l() {
        io.reactivex.disposables.a aVar = this.b;
        if (aVar != null) {
            aVar.dispose();
        }
        this.b = null;
    }
}
