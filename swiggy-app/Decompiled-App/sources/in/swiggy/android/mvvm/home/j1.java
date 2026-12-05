package in.swiggy.android.mvvm.home;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class j1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final dagger.a f57586a;
    public final dagger.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final dagger.a f57587c;

    public j1(dagger.a aVar, dagger.a aVar2, dagger.a aVar3) {
        aVar.getClass();
        aVar2.getClass();
        aVar3.getClass();
        this.f57586a = aVar;
        this.b = aVar2;
        this.f57587c = aVar3;
    }

    public final void a(Context context) {
        String name;
        String strK;
        String name2;
        context.getClass();
        dagger.a aVar = this.b;
        ((in.swiggy.android.dependencyconfig.d) ((in.swiggy.android.commons.utils.a) aVar.get())).f41467a.getClass();
        String packageName = context.getApplicationContext().getPackageName();
        if (packageName == null) {
            packageName = "";
        }
        ((in.swiggy.android.dependencyconfig.d) ((in.swiggy.android.commons.utils.a) aVar.get())).f41467a.getClass();
        boolean zEquals = "in.swiggy.android".equals(packageName);
        dagger.a aVar2 = this.f57586a;
        if (!zEquals) {
            ((in.swiggy.android.analytics.newrelic.b) aVar2.get()).a("app-cloned", androidx.compose.ui.unit.a.p("app-cloned-package-name", packageName));
        }
        try {
            String packageName2 = context.getPackageName();
            packageName2.getClass();
            strK = in.swiggy.android.utils.c0.k(context, packageName2);
        } catch (PackageManager.NameNotFoundException e2) {
            if (in.swiggy.android.utils.c0.class.isAnonymousClass()) {
                name2 = in.swiggy.android.utils.c0.class.getName();
                if (name2.length() > 23) {
                    name2 = name2.substring(name2.length() - 23, name2.length());
                }
            } else {
                name2 = in.swiggy.android.utils.c0.class.getSimpleName();
                if (name2.length() > 23) {
                    name2 = name2.substring(0, 23);
                }
            }
            in.swiggy.android.commons.utils.w.l(name2, e2);
            strK = null;
        } catch (NoSuchAlgorithmException e3) {
            if (in.swiggy.android.utils.c0.class.isAnonymousClass()) {
                name = in.swiggy.android.utils.c0.class.getName();
                if (name.length() > 23) {
                    name = name.substring(name.length() - 23, name.length());
                }
            } else {
                name = in.swiggy.android.utils.c0.class.getSimpleName();
                if (name.length() > 23) {
                    name = name.substring(0, 23);
                }
            }
            in.swiggy.android.commons.utils.w.l(name, e3);
            strK = null;
        }
        String string = ((SharedPreferences) this.f57587c.get()).getString("android_release_package_sign", "");
        if (!com.bumptech.glide.d.d0(string) || Intrinsics.e(strK, string)) {
            return;
        }
        HashMap map = new HashMap();
        map.put("invalid-signature-value", strK != null ? strK : "");
        map.put("app-cloned-package-name", packageName);
        ((in.swiggy.android.analytics.newrelic.b) aVar2.get()).a("invalid-signature", map);
    }

    public final void b() {
        String name;
        String name2;
        ((in.swiggy.android.dependencyconfig.d) ((in.swiggy.android.commons.utils.a) this.b.get())).f41467a.getClass();
        boolean zI = in.swiggy.android.feature.logout.a.I();
        dagger.a aVar = this.f57586a;
        if (zI) {
            HashMap map = new HashMap();
            map.put("is_rooted_device", Boolean.TRUE);
            ((in.swiggy.android.analytics.newrelic.b) aVar.get()).a("rooted_device_detected", map);
            if (j1.class.isAnonymousClass()) {
                name2 = j1.class.getName();
                if (name2.length() > 23) {
                    name2 = name2.substring(name2.length() - 23, name2.length());
                }
            } else {
                name2 = j1.class.getSimpleName();
                if (name2.length() > 23) {
                    name2 = name2.substring(0, 23);
                }
            }
            in.swiggy.android.commons.utils.w.i(name2, "rooted_device_detected", new Throwable("rooted_device_detected"));
        }
        if (androidx.work.impl.model.z.I()) {
            HashMap map2 = new HashMap();
            map2.put("is_emulator", Boolean.TRUE);
            ((in.swiggy.android.analytics.newrelic.b) aVar.get()).a("emulator_detected", map2);
            if (j1.class.isAnonymousClass()) {
                name = j1.class.getName();
                if (name.length() > 23) {
                    name = name.substring(name.length() - 23, name.length());
                }
            } else {
                name = j1.class.getSimpleName();
                if (name.length() > 23) {
                    name = name.substring(0, 23);
                }
            }
            in.swiggy.android.commons.utils.w.i(name, "emulator_detected", new Throwable("emulator_detected"));
        }
    }
}
