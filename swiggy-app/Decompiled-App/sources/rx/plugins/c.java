package rx.plugins;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import defpackage.w;
import java.util.Map;
import java.util.Properties;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes8.dex */
public final class c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final c f91072d = new c();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final b f91073e = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicReference f91074a = new AtomicReference();
    public final AtomicReference b = new AtomicReference();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AtomicReference f91075c;

    public c() {
        new AtomicReference();
        new AtomicReference();
        this.f91075c = new AtomicReference();
    }

    public static Object c(Class cls, Properties properties) {
        Properties properties2 = (Properties) properties.clone();
        String simpleName = cls.getSimpleName();
        String property = properties2.getProperty("rxjava.plugin." + simpleName + ".implementation");
        if (property == null) {
            for (Map.Entry entry : properties2.entrySet()) {
                String string = entry.getKey().toString();
                if (string.startsWith("rxjava.plugin.") && string.endsWith(".class") && simpleName.equals(entry.getValue().toString())) {
                    String strD = w.D("rxjava.plugin.", string.substring(0, string.length() - 6).substring(14), ".impl");
                    String property2 = properties2.getProperty(strD);
                    if (property2 != null) {
                        property = property2;
                        break;
                    }
                    kotlinx.io.a.s(w.n("Implementing class declaration for ", simpleName, " missing: ", strD));
                    return null;
                }
            }
        }
        if (property != null) {
            try {
                return Class.forName(property).asSubclass(cls).newInstance();
            } catch (ClassCastException unused) {
                kotlinx.io.a.s(com.airbnb.lottie.compose.a.n(simpleName, " implementation is not an instance of ", simpleName, ComposeSessionReplayConstants.Formats.COLON_SPACE, property));
            } catch (ClassNotFoundException e2) {
                retrofit2.b.c(w.m(simpleName, " implementation class not found: ", property), e2);
                return null;
            } catch (IllegalAccessException e3) {
                retrofit2.b.c(w.m(simpleName, " implementation not able to be accessed: ", property), e3);
                return null;
            } catch (InstantiationException e4) {
                retrofit2.b.c(w.m(simpleName, " implementation not able to be instantiated: ", property), e4);
                return null;
            }
        }
        return null;
    }

    public final b a() {
        AtomicReference atomicReference = this.f91074a;
        if (atomicReference.get() == null) {
            Object objC = c(b.class, System.getProperties());
            if (objC == null) {
                while (!atomicReference.compareAndSet(null, f91073e) && atomicReference.get() == null) {
                }
            } else {
                b bVar = (b) objC;
                while (!atomicReference.compareAndSet(null, bVar) && atomicReference.get() == null) {
                }
            }
        }
        return (b) atomicReference.get();
    }

    public final a b() {
        AtomicReference atomicReference = this.b;
        if (atomicReference.get() == null) {
            Object objC = c(a.class, System.getProperties());
            if (objC == null) {
                while (!atomicReference.compareAndSet(null, a.f91071a) && atomicReference.get() == null) {
                }
            } else {
                a aVar = (a) objC;
                while (!atomicReference.compareAndSet(null, aVar) && atomicReference.get() == null) {
                }
            }
        }
        return (a) atomicReference.get();
    }

    public final d d() {
        AtomicReference atomicReference = this.f91075c;
        if (atomicReference.get() == null) {
            Object objC = c(d.class, System.getProperties());
            if (objC == null) {
                while (!atomicReference.compareAndSet(null, d.f91076a) && atomicReference.get() == null) {
                }
            } else {
                d dVar = (d) objC;
                while (!atomicReference.compareAndSet(null, dVar) && atomicReference.get() == null) {
                }
            }
        }
        return (d) atomicReference.get();
    }
}
