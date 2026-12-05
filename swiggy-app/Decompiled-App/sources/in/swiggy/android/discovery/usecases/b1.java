package in.swiggy.android.discovery.usecases;

import android.content.SharedPreferences;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;

/* JADX INFO: loaded from: classes6.dex */
public final class b1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.imCart.y f42771a;
    public final SharedPreferences b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.mvvm.services.k f42772c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f42773d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.utils.s f42774e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final IFeatureFlags f42775f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final kotlinx.coroutines.flow.j0 f42776g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final kotlinx.coroutines.flow.j0 f42777h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f42778i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f42779j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f42780k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public kotlinx.coroutines.u1 f42781l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public kotlinx.coroutines.u1 f42782m;
    public final Lazy n;

    public b1(in.swiggy.android.imCart.y yVar, SharedPreferences sharedPreferences, in.swiggy.android.mvvm.services.k kVar, in.swiggy.android.analytics.interfaces.a aVar, in.swiggy.android.utils.s sVar, IFeatureFlags iFeatureFlags) {
        yVar.getClass();
        sharedPreferences.getClass();
        kVar.getClass();
        aVar.getClass();
        sVar.getClass();
        iFeatureFlags.getClass();
        this.f42771a = yVar;
        this.b = sharedPreferences;
        this.f42772c = kVar;
        this.f42773d = aVar;
        this.f42774e = sVar;
        this.f42775f = iFeatureFlags;
        kotlinx.coroutines.flow.j0 j0VarB = kotlinx.coroutines.flow.k.b(0, 0, null, 7);
        this.f42776g = j0VarB;
        this.f42777h = j0VarB;
        this.n = LazyKt.lazy(new r(this, 2));
    }

    public final void a() {
        kotlinx.coroutines.u1 u1Var = this.f42781l;
        if (u1Var != null) {
            u1Var.e(null);
        }
        kotlinx.coroutines.u1 u1Var2 = this.f42782m;
        if (u1Var2 != null) {
            u1Var2.e(null);
        }
    }

    public final in.swiggy.android.instamart.imapplauncher.d b() {
        return (in.swiggy.android.instamart.imapplauncher.d) this.n.getF87262a();
    }

    public final void c(kotlinx.coroutines.d0 d0Var) {
        d0Var.getClass();
        this.f42781l = kotlinx.coroutines.n.w(d0Var, null, null, new InstamartAppLauncherHalfCardUseCase$listenForImAppLauncherHalfCard$1(this, null), 3);
        this.f42782m = kotlinx.coroutines.n.w(d0Var, null, null, new InstamartAppLauncherHalfCardUseCase$listenForImAppLauncherHalfCard$2(this, null), 3);
    }

    public final void d(String str, String str2) {
        str.getClass();
        this.f42773d.d(this.f42773d.v(9999, "store-menu-instamart", "click-launcher-dialog-cta", str2, kotlin.collections.p0.i(new Pair("source", str), new Pair("bl", "IM"))));
    }
}
