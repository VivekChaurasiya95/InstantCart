package com.google.android.gms.internal.gtm;

import androidx.camera.camera2.internal.l;
import com.google.gson.internal.c;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.ServiceConfigurationError;
import java.util.ServiceLoader;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlinx.io.a;

/* JADX INFO: loaded from: classes4.dex */
abstract class zzxn {
    private static final Logger zza = Logger.getLogger(zzuq.class.getName());
    private static final String zzb = "com.google.android.gms.internal.gtm.zztr";

    public static zzxf zzb(Class cls) {
        String strP;
        ClassLoader classLoader = zzxn.class.getClassLoader();
        if (cls.equals(zzxf.class)) {
            strP = zzb;
        } else {
            if (!cls.getPackage().equals(zzxn.class.getPackage())) {
                c.t(cls.getName());
                return null;
            }
            strP = l.p(cls.getPackage().getName(), ".BlazeGenerated", cls.getSimpleName(), "Loader");
        }
        try {
            try {
                try {
                    try {
                        return (zzxf) cls.cast(((zzxn) Class.forName(strP, true, classLoader).getConstructor(null).newInstance(null)).zza());
                    } catch (InvocationTargetException e2) {
                        throw new IllegalStateException(e2);
                    }
                } catch (NoSuchMethodException e3) {
                    throw new IllegalStateException(e3);
                }
            } catch (IllegalAccessException e4) {
                throw new IllegalStateException(e4);
            } catch (InstantiationException e5) {
                throw new IllegalStateException(e5);
            }
        } catch (ClassNotFoundException unused) {
            Iterator it = ServiceLoader.load(zzxn.class, classLoader).iterator();
            ArrayList arrayList = new ArrayList();
            while (it.hasNext()) {
                try {
                    arrayList.add((zzxf) cls.cast(((zzxn) it.next()).zza()));
                } catch (ServiceConfigurationError e6) {
                    zza.logp(Level.SEVERE, "com.google.protobuf.GeneratedExtensionRegistryLoader", "load", "Unable to load ".concat(cls.getSimpleName()), (Throwable) e6);
                }
            }
            if (arrayList.size() == 1) {
                return (zzxf) arrayList.get(0);
            }
            if (arrayList.size() == 0) {
                return null;
            }
            try {
                return (zzxf) cls.getMethod("combine", Collection.class).invoke(null, arrayList);
            } catch (IllegalAccessException e7) {
                a.v(e7);
                return null;
            } catch (NoSuchMethodException e8) {
                a.v(e8);
                return null;
            } catch (InvocationTargetException e9) {
                a.v(e9);
                return null;
            }
        }
    }

    public abstract zzxf zza();
}
