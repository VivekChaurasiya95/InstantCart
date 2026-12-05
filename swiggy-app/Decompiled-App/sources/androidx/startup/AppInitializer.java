package androidx.startup;

import android.content.Context;
import android.os.Bundle;
import android.os.Trace;
import com.bumptech.glide.d;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class AppInitializer {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static volatile AppInitializer f12021d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Object f12022e = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f12024c;
    public final HashSet b = new HashSet();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f12023a = new HashMap();

    public AppInitializer(Context context) {
        this.f12024c = context.getApplicationContext();
    }

    public static AppInitializer c(Context context) {
        if (f12021d == null) {
            synchronized (f12022e) {
                try {
                    if (f12021d == null) {
                        f12021d = new AppInitializer(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f12021d;
    }

    public final void a(Bundle bundle) {
        HashSet hashSet;
        String string = this.f12024c.getString(b.androidx_startup);
        if (bundle != null) {
            try {
                HashSet hashSet2 = new HashSet();
                Iterator<String> it = bundle.keySet().iterator();
                while (true) {
                    boolean zHasNext = it.hasNext();
                    hashSet = this.b;
                    if (!zHasNext) {
                        break;
                    }
                    String next = it.next();
                    if (string.equals(bundle.getString(next, null))) {
                        Class<?> cls = Class.forName(next);
                        if (a.class.isAssignableFrom(cls)) {
                            hashSet.add(cls);
                        }
                    }
                }
                Iterator it2 = hashSet.iterator();
                while (it2.hasNext()) {
                    b((Class) it2.next(), hashSet2);
                }
            } catch (ClassNotFoundException e2) {
                throw new StartupException(e2);
            }
        }
    }

    public final Object b(Class cls, HashSet hashSet) {
        Object objCreate;
        HashMap map = this.f12023a;
        if (d.b0()) {
            try {
                Trace.beginSection(d.E0(cls.getSimpleName()));
            } catch (Throwable th) {
                Trace.endSection();
                throw th;
            }
        }
        if (hashSet.contains(cls)) {
            throw new IllegalStateException("Cannot initialize " + cls.getName() + ". Cycle detected.");
        }
        if (map.containsKey(cls)) {
            objCreate = map.get(cls);
        } else {
            hashSet.add(cls);
            try {
                a aVar = (a) cls.getDeclaredConstructor(null).newInstance(null);
                List<Class> listDependencies = aVar.dependencies();
                if (!listDependencies.isEmpty()) {
                    for (Class cls2 : listDependencies) {
                        if (!map.containsKey(cls2)) {
                            b(cls2, hashSet);
                        }
                    }
                }
                objCreate = aVar.create(this.f12024c);
                hashSet.remove(cls);
                map.put(cls, objCreate);
            } catch (Throwable th2) {
                throw new StartupException(th2);
            }
        }
        Trace.endSection();
        return objCreate;
    }

    public final Object d(Class cls) {
        Object objB;
        synchronized (f12022e) {
            try {
                objB = this.f12023a.get(cls);
                if (objB == null) {
                    objB = b(cls, new HashSet());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return objB;
    }
}
