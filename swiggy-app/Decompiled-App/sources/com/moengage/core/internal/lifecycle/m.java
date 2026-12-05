package com.moengage.core.internal.lifecycle;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import androidx.lifecycle.ProcessLifecycleOwner;
import com.moengage.core.exceptions.LibraryMissingError;
import com.moengage.core.internal.q;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt;

/* JADX INFO: loaded from: classes.dex */
public abstract class m {
    public static i b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static h f24168c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Set f24167a = Collections.synchronizedSet(new LinkedHashSet());

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Object f24169d = new Object();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Object f24170e = new Object();

    public static void a(Context context) {
        try {
            Lazy lazy = com.moengage.core.internal.logger.g.f24176c;
            com.moengage.firebase.a.q(0, null, null, new f(7), 7);
            synchronized (f24169d) {
                if (b != null) {
                    com.moengage.firebase.a.q(0, null, null, new f(8), 7);
                    return;
                }
                i iVar = new i(context);
                com.moengage.firebase.a.q(0, null, null, new f(9), 7);
                ProcessLifecycleOwner.INSTANCE.get().getLifecycle().addObserver(iVar);
                b = iVar;
            }
        } catch (Throwable th) {
            Lazy lazy2 = com.moengage.core.internal.logger.g.f24176c;
            com.moengage.firebase.a.q(1, th, null, new f(7), 4);
            LibraryMissingError libraryMissingError = new LibraryMissingError();
            if (com.google.android.play.core.appupdate.b.f22620c && (th instanceof NoClassDefFoundError)) {
                com.moengage.core.internal.global.b.a().execute(new com.moengage.core.internal.debugger.a(libraryMissingError, 0));
            }
        }
    }

    public static void b(Application application) {
        application.getClass();
        try {
            Map map = q.b;
            map.getClass();
            int i2 = 0;
            if (map.size() > 1) {
                Lazy lazy = com.moengage.core.internal.logger.g.f24176c;
                com.moengage.firebase.a.q(0, null, null, new j(6), 7);
                return;
            }
            Lazy lazy2 = com.moengage.core.internal.logger.g.f24176c;
            com.moengage.firebase.a.q(0, null, null, new j(7), 7);
            com.moengage.core.internal.utils.d.v(new l(application, i2));
            e(application);
            com.moengage.firebase.a.q(0, null, null, new com.moengage.core.internal.debugger.crashtracker.a(25), 7);
            f24167a.clear();
        } catch (Throwable th) {
            Lazy lazy3 = com.moengage.core.internal.logger.g.f24176c;
            com.moengage.firebase.a.q(1, th, null, new com.moengage.core.internal.debugger.crashtracker.a(21), 4);
        }
    }

    public static void c(Application application) {
        application.getClass();
        Lazy lazy = com.moengage.core.internal.logger.g.f24176c;
        int i2 = 0;
        com.moengage.firebase.a.q(0, null, null, new f(6), 7);
        Context applicationContext = application.getApplicationContext();
        applicationContext.getClass();
        try {
            com.moengage.firebase.a.q(0, null, null, new f(10), 7);
            if (com.moengage.core.internal.utils.d.q()) {
                a(applicationContext);
            } else {
                com.moengage.firebase.a.q(0, null, null, new f(15), 7);
                com.moengage.core.internal.utils.d.v(new k(applicationContext, i2));
            }
        } catch (Throwable th) {
            Lazy lazy2 = com.moengage.core.internal.logger.g.f24176c;
            com.moengage.firebase.a.q(1, th, null, new f(10), 4);
        }
        try {
            Lazy lazy3 = com.moengage.core.internal.logger.g.f24176c;
            com.moengage.firebase.a.q(0, null, null, new f(16), 7);
            synchronized (f24169d) {
                if (f24168c != null) {
                    com.moengage.firebase.a.q(0, null, null, new f(17), 7);
                } else {
                    com.moengage.firebase.a.q(0, null, null, new f(18), 7);
                    h hVar = new h(i2);
                    f24168c = hVar;
                    application.registerActivityLifecycleCallbacks(hVar);
                }
            }
        } catch (Throwable th2) {
            Lazy lazy4 = com.moengage.core.internal.logger.g.f24176c;
            com.moengage.firebase.a.q(1, th2, null, new f(16), 4);
        }
    }

    public static void d(Context context) {
        try {
            Set set = f24167a;
            set.getClass();
            Iterator it = CollectionsKt.I0(set).iterator();
            while (it.hasNext()) {
                try {
                    ((com.moengage.core.internal.listeners.a) it.next()).a(context);
                } catch (Throwable th) {
                    Lazy lazy = com.moengage.core.internal.logger.g.f24176c;
                    com.moengage.firebase.a.q(1, th, null, new j(5), 4);
                }
            }
        } catch (Throwable th2) {
            Lazy lazy2 = com.moengage.core.internal.logger.g.f24176c;
            com.moengage.firebase.a.q(1, th2, null, new j(5), 4);
        }
    }

    public static void e(Application application) {
        try {
            Lazy lazy = com.moengage.core.internal.logger.g.f24176c;
            com.moengage.firebase.a.q(0, null, null, new com.moengage.core.internal.debugger.crashtracker.a(26), 7);
            synchronized (f24169d) {
                Map map = q.b;
                map.getClass();
                if (map.size() > 1) {
                    com.moengage.firebase.a.q(0, null, null, new com.moengage.core.internal.debugger.crashtracker.a(27), 7);
                    return;
                }
                h hVar = f24168c;
                if (hVar != null) {
                    com.moengage.firebase.a.q(0, null, null, new com.moengage.core.internal.debugger.crashtracker.a(28), 7);
                    application.unregisterActivityLifecycleCallbacks(hVar);
                    f24168c = null;
                }
            }
        } catch (Throwable th) {
            Lazy lazy2 = com.moengage.core.internal.logger.g.f24176c;
            com.moengage.firebase.a.q(1, th, null, new com.moengage.core.internal.debugger.crashtracker.a(26), 4);
        }
    }

    public static void f(Context context) {
        try {
            Lazy lazy = com.moengage.core.internal.logger.g.f24176c;
            com.moengage.firebase.a.q(0, null, null, new j(2), 7);
            ((com.moengage.core.internal.repository.a) com.moengage.core.internal.storage.h.b.getF87262a()).getClass();
            context.getClass();
            SharedPreferences sharedPreferences = com.moengage.core.internal.storage.h.a(context).f16243a;
            if (sharedPreferences != null ? sharedPreferences.getBoolean("core_is_first_app_open", true) : true) {
                com.moengage.firebase.a.q(0, null, null, new j(3), 7);
                com.moengage.core.internal.storage.h.a(context).putBoolean("core_is_first_app_open", false);
            }
        } catch (Throwable th) {
            Lazy lazy2 = com.moengage.core.internal.logger.g.f24176c;
            com.moengage.firebase.a.q(1, th, null, new j(4), 4);
        }
    }
}
