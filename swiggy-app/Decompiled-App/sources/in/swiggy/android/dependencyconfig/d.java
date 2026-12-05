package in.swiggy.android.dependencyconfig;

import android.content.SharedPreferences;
import com.moengage.core.internal.data.reports.l;
import in.swiggy.android.CommonAppApplication;
import in.swiggy.android.SwiggyApplication;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.network.interceptors.v;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes.dex */
public final class d implements in.swiggy.android.commons.utils.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.commoninterfaces.d f41467a;
    public final CommonAppApplication b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final SharedPreferences f41468c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final dagger.a f41469d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Lazy f41470e;

    public d(dagger.a aVar, in.swiggy.android.commoninterfaces.d dVar, SwiggyApplication swiggyApplication, SharedPreferences sharedPreferences, dagger.a aVar2) {
        aVar.getClass();
        dVar.getClass();
        swiggyApplication.getClass();
        this.f41467a = dVar;
        this.b = swiggyApplication;
        this.f41468c = sharedPreferences;
        this.f41469d = aVar2;
        this.f41470e = LazyKt.lazy(new l(this, 27));
    }

    public final AppType a() {
        ((SwiggyApplication) this.b).getClass();
        return AppType.Swiggy;
    }

    public final int b() {
        boolean zF = f();
        in.swiggy.android.commoninterfaces.d dVar = this.f41467a;
        if (zF) {
            try {
                SharedPreferences sharedPreferences = this.f41468c;
                String string = sharedPreferences != null ? sharedPreferences.getString("geekstats_version_number", "") : null;
                if (string != null && string.length() != 0) {
                    Integer intOrNull = StringsKt.toIntOrNull(string);
                    if (intOrNull != null) {
                        return intOrNull.intValue();
                    }
                    dVar.getClass();
                    return 1895;
                }
            } catch (Exception e2) {
                w.l("AppBuildDetailsImpl", e2);
            }
        }
        dVar.getClass();
        return 1895;
    }

    public final String c() {
        if (f()) {
            SharedPreferences sharedPreferences = this.f41468c;
            String string = sharedPreferences != null ? sharedPreferences.getString("geekstats_device_id", "") : null;
            if (string != null && string.length() != 0) {
                return string;
            }
            this.f41467a.getClass();
            if (com.bumptech.glide.d.e0("")) {
                return StringsKt.u0("").toString();
            }
        }
        return "";
    }

    public final in.swiggy.android.tejas.network.retrofit.utils.d d() {
        in.swiggy.android.repositories.interfaces.b bVar;
        dagger.a aVar = this.f41469d;
        return new in.swiggy.android.tejas.network.retrofit.utils.d(this.f41468c, (aVar == null || (bVar = (in.swiggy.android.repositories.interfaces.b) aVar.get()) == null) ? null : new AppBuildDetailsImpl$getNetworkConfigUtils$1$1(2, bVar, in.swiggy.android.repositories.interfaces.b.class, "getExperimentValue", "getExperimentValue(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", 0));
    }

    public final int e() {
        if (c.f41466a[a().ordinal()] != 1) {
            return b();
        }
        this.f41467a.getClass();
        return 1895;
    }

    public final boolean f() {
        in.swiggy.android.commoninterfaces.d dVar = this.f41467a;
        dVar.getClass();
        dVar.getClass();
        return StringsKt.K("release", "releaseDebuggable", true);
    }

    public final boolean g() {
        String string;
        boolean zF = f();
        in.swiggy.android.commoninterfaces.d dVar = this.f41467a;
        if (!zF) {
            dVar.getClass();
            return true;
        }
        SharedPreferences sharedPreferences = this.f41468c;
        if (sharedPreferences != null && (string = sharedPreferences.getString("geekstats_proto_enabled", "")) != null && string.length() != 0) {
            return v.t(sharedPreferences, "geekstats_proto_enabled", "");
        }
        dVar.getClass();
        return true;
    }
}
