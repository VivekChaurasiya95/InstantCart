package org.slf4j;

import defpackage.e;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.net.URL;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.ServiceConfigurationError;
import java.util.ServiceLoader;
import java.util.concurrent.LinkedBlockingQueue;
import org.slf4j.helpers.NOPLogger;
import org.slf4j.helpers.f;
import org.slf4j.helpers.g;

/* JADX INFO: loaded from: classes8.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile int f90812a;
    public static final org.slf4j.helpers.b b = new org.slf4j.helpers.b(1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final org.slf4j.helpers.b f90813c = new org.slf4j.helpers.b(0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final boolean f90814d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static volatile org.slf4j.helpers.b f90815e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final String[] f90816f;

    static {
        String property;
        try {
            property = System.getProperty("slf4j.detectLoggerNameMismatch");
        } catch (SecurityException unused) {
            property = null;
        }
        f90814d = property != null ? property.equalsIgnoreCase("true") : false;
        f90816f = new String[]{"2.0"};
    }

    public static ArrayList a() {
        ArrayList arrayList = new ArrayList();
        final ClassLoader classLoader = d.class.getClassLoader();
        String property = System.getProperty("slf4j.provider");
        org.slf4j.helpers.b bVar = null;
        if (property != null && !property.isEmpty()) {
            try {
                org.slf4j.helpers.c.d("Attempting to load provider \"" + property + "\" specified via \"slf4j.provider\" system property");
                bVar = (org.slf4j.helpers.b) classLoader.loadClass(property).getConstructor(null).newInstance(null);
            } catch (ClassCastException e2) {
                org.slf4j.helpers.c.b("Specified SLF4JServiceProvider (" + property + ") does not implement SLF4JServiceProvider interface", e2);
            } catch (ClassNotFoundException e3) {
                e = e3;
                org.slf4j.helpers.c.b("Failed to instantiate the specified SLF4JServiceProvider (" + property + ")", e);
            } catch (IllegalAccessException e4) {
                e = e4;
                org.slf4j.helpers.c.b("Failed to instantiate the specified SLF4JServiceProvider (" + property + ")", e);
            } catch (InstantiationException e5) {
                e = e5;
                org.slf4j.helpers.c.b("Failed to instantiate the specified SLF4JServiceProvider (" + property + ")", e);
            } catch (NoSuchMethodException e6) {
                e = e6;
                org.slf4j.helpers.c.b("Failed to instantiate the specified SLF4JServiceProvider (" + property + ")", e);
            } catch (InvocationTargetException e7) {
                e = e7;
                org.slf4j.helpers.c.b("Failed to instantiate the specified SLF4JServiceProvider (" + property + ")", e);
            }
        }
        if (bVar != null) {
            arrayList.add(bVar);
            return arrayList;
        }
        Iterator it = (System.getSecurityManager() == null ? ServiceLoader.load(org.slf4j.helpers.b.class, classLoader) : (ServiceLoader) AccessController.doPrivileged(new PrivilegedAction() { // from class: org.slf4j.c
            @Override // java.security.PrivilegedAction
            public final Object run() {
                return ServiceLoader.load(org.slf4j.helpers.b.class, classLoader);
            }
        })).iterator();
        while (it.hasNext()) {
            try {
                arrayList.add((org.slf4j.helpers.b) it.next());
            } catch (ServiceConfigurationError e8) {
                org.slf4j.helpers.c.c().println("SLF4J(E): ".concat("A service provider failed to instantiate:\n" + e8.getMessage()));
            }
        }
        return arrayList;
    }

    public static b b(Class cls) {
        int i2;
        b bVarC = c(cls.getName());
        if (f90814d) {
            f fVar = g.f90832a;
            Class cls2 = null;
            if (fVar == null) {
                if (g.b) {
                    fVar = null;
                } else {
                    try {
                        fVar = new f();
                    } catch (SecurityException unused) {
                        fVar = null;
                    }
                    g.f90832a = fVar;
                    g.b = true;
                }
            }
            if (fVar != null) {
                Class[] classContext = fVar.getClassContext();
                String name = g.class.getName();
                int i3 = 0;
                while (i3 < classContext.length && !name.equals(classContext[i3].getName())) {
                    i3++;
                }
                if (i3 >= classContext.length || (i2 = i3 + 2) >= classContext.length) {
                    e.f("Failed to find org.slf4j.helpers.Util or its caller in the stack; this should not happen");
                    return null;
                }
                cls2 = classContext[i2];
            }
            if (cls2 != null && !cls2.isAssignableFrom(cls)) {
                org.slf4j.helpers.c.e("Detected logger name mismatch. Given name: \"" + bVarC.getName() + "\"; computed name: \"" + cls2.getName() + "\".");
                org.slf4j.helpers.c.e("See https://www.slf4j.org/codes.html#loggerNameMismatch for an explanation");
            }
        }
        return bVarC;
    }

    public static b c(String str) {
        org.slf4j.helpers.b bVar;
        a aVar;
        if (f90812a == 0) {
            synchronized (d.class) {
                try {
                    if (f90812a == 0) {
                        f90812a = 1;
                        d();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        int i2 = f90812a;
        if (i2 == 1) {
            bVar = b;
        } else {
            if (i2 == 2) {
                e.f("org.slf4j.LoggerFactory in failed state. Original exception was thrown EARLIER. See also https://www.slf4j.org/codes.html#unsuccessfulInit");
                return null;
            }
            if (i2 == 3) {
                bVar = f90815e;
            } else {
                if (i2 != 4) {
                    e.f("Unreachable code");
                    return null;
                }
                bVar = f90813c;
            }
        }
        switch (bVar.f90822a) {
            case 0:
                aVar = (in.swiggy.dls.componentkit.restaurantlist.usecase.a) bVar.b;
                break;
            default:
                aVar = (org.slf4j.helpers.e) bVar.b;
                break;
        }
        return aVar.b(str);
    }

    public static final void d() {
        try {
            ArrayList arrayListA = a();
            h(arrayListA);
            if (arrayListA.isEmpty()) {
                f90812a = 4;
                org.slf4j.helpers.c.e("No SLF4J providers were found.");
                org.slf4j.helpers.c.e("Defaulting to no-operation (NOP) logger implementation");
                org.slf4j.helpers.c.e("See https://www.slf4j.org/codes.html#noProviders for further details.");
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                try {
                    ClassLoader classLoader = d.class.getClassLoader();
                    Enumeration<URL> systemResources = classLoader == null ? ClassLoader.getSystemResources("org/slf4j/impl/StaticLoggerBinder.class") : classLoader.getResources("org/slf4j/impl/StaticLoggerBinder.class");
                    while (systemResources.hasMoreElements()) {
                        linkedHashSet.add(systemResources.nextElement());
                    }
                } catch (IOException e2) {
                    org.slf4j.helpers.c.b("Error getting resources from path", e2);
                }
                g(linkedHashSet);
            } else {
                f90815e = (org.slf4j.helpers.b) arrayListA.get(0);
                f90815e.getClass();
                f90815e.getClass();
                f90812a = 3;
                f(arrayListA);
            }
            e();
            if (f90812a == 3) {
                try {
                    switch (f90815e.f90822a) {
                        case 0:
                            boolean z = false;
                            for (String str : f90816f) {
                                if ("2.0.99".startsWith(str)) {
                                    z = true;
                                }
                            }
                            if (z) {
                                return;
                            }
                            org.slf4j.helpers.c.e("The requested version 2.0.99 by your slf4j provider is not compatible with " + Arrays.asList(f90816f).toString());
                            org.slf4j.helpers.c.e("See https://www.slf4j.org/codes.html#version_mismatch for further details.");
                            return;
                        default:
                            throw new UnsupportedOperationException();
                    }
                } catch (Throwable th) {
                    org.slf4j.helpers.c.b("Unexpected problem occurred during version sanity check", th);
                }
            }
        } catch (Exception e3) {
            f90812a = 2;
            org.slf4j.helpers.c.b("Failed to instantiate SLF4J LoggerFactory", e3);
            kotlinx.io.a.l("Unexpected initialization failure", e3);
        }
    }

    public static void e() {
        org.slf4j.helpers.b bVar = b;
        synchronized (bVar) {
            try {
                ((org.slf4j.helpers.e) bVar.b).f90830a = true;
                org.slf4j.helpers.e eVar = (org.slf4j.helpers.e) bVar.b;
                eVar.getClass();
                for (org.slf4j.helpers.d dVar : new ArrayList(eVar.b.values())) {
                    dVar.b = c(dVar.f90824a);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        LinkedBlockingQueue linkedBlockingQueue = ((org.slf4j.helpers.e) b.b).f90831c;
        int size = linkedBlockingQueue.size();
        ArrayList<org.slf4j.event.a> arrayList = new ArrayList(128);
        int i2 = 0;
        while (linkedBlockingQueue.drainTo(arrayList, 128) != 0) {
            for (org.slf4j.event.a aVar : arrayList) {
                if (aVar != null) {
                    org.slf4j.helpers.d dVar2 = aVar.b;
                    String str = dVar2.f90824a;
                    if (dVar2.b == null) {
                        e.f("Delegate logger cannot be null at this state.");
                        return;
                    } else if (!(dVar2.b instanceof NOPLogger)) {
                        if (!dVar2.h()) {
                            org.slf4j.helpers.c.e(str);
                        } else if (dVar2.a(aVar.f90819a) && dVar2.h()) {
                            try {
                                dVar2.f90826d.invoke(dVar2.b, aVar);
                            } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException unused) {
                            }
                        }
                    }
                }
                int i3 = i2 + 1;
                if (i2 == 0) {
                    if (aVar.b.h()) {
                        org.slf4j.helpers.c.e("A number (" + size + ") of logging calls during the initialization phase have been intercepted and are");
                        org.slf4j.helpers.c.e("now being replayed. These are subject to the filtering rules of the underlying logging system.");
                        org.slf4j.helpers.c.e("See also https://www.slf4j.org/codes.html#replay");
                    } else if (!(aVar.b.b instanceof NOPLogger)) {
                        org.slf4j.helpers.c.e("The following set of substitute loggers may have been accessed");
                        org.slf4j.helpers.c.e("during the initialization phase. Logging calls during this");
                        org.slf4j.helpers.c.e("phase were not honored. However, subsequent logging calls to these");
                        org.slf4j.helpers.c.e("loggers will work as normally expected.");
                        org.slf4j.helpers.c.e("See also https://www.slf4j.org/codes.html#substituteLogger");
                    }
                }
                i2 = i3;
            }
            arrayList.clear();
        }
        org.slf4j.helpers.e eVar2 = (org.slf4j.helpers.e) b.b;
        eVar2.b.clear();
        eVar2.f90831c.clear();
    }

    public static void f(ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            e.f("No providers were found which is impossible after successful initialization.");
            return;
        }
        if (arrayList.size() > 1) {
            org.slf4j.helpers.c.d("Actual provider is of type [" + arrayList.get(0) + "]");
            return;
        }
        org.slf4j.helpers.c.a("Connected with provider of type [" + ((org.slf4j.helpers.b) arrayList.get(0)).getClass().getName() + "]");
    }

    public static void g(LinkedHashSet linkedHashSet) {
        if (linkedHashSet.isEmpty()) {
            return;
        }
        org.slf4j.helpers.c.e("Class path contains SLF4J bindings targeting slf4j-api versions 1.7.x or earlier.");
        Iterator it = linkedHashSet.iterator();
        while (it.hasNext()) {
            org.slf4j.helpers.c.e("Ignoring binding found at [" + ((URL) it.next()) + "]");
        }
        org.slf4j.helpers.c.e("See https://www.slf4j.org/codes.html#ignoredBindings for an explanation.");
    }

    public static void h(ArrayList arrayList) {
        if (arrayList.size() > 1) {
            org.slf4j.helpers.c.e("Class path contains multiple SLF4J providers.");
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                org.slf4j.helpers.c.e("Found provider [" + ((org.slf4j.helpers.b) it.next()) + "]");
            }
            org.slf4j.helpers.c.e("See https://www.slf4j.org/codes.html#multiple_bindings for an explanation.");
        }
    }
}
