package com.google.android.gms.internal.mlkit_genai_prompt;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.ServiceConfigurationError;
import java.util.ServiceLoader;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes4.dex */
public abstract class zzaoi {
    public static zzaob zzb(Class cls) {
        ClassLoader classLoader = zzaoi.class.getClassLoader();
        if (cls.equals(zzaob.class)) {
            try {
                try {
                    return (zzaob) cls.cast(((zzaoi) Class.forName("com.google.protobuf.BlazeGeneratedExtensionRegistryLiteLoader", true, classLoader).getConstructor(null).newInstance(null)).zza());
                } catch (ReflectiveOperationException e2) {
                    throw new IllegalStateException(e2);
                }
            } catch (ClassNotFoundException unused) {
            }
        }
        Iterator it = ServiceLoader.load(zzaoi.class, classLoader).iterator();
        ArrayList arrayList = new ArrayList();
        while (it.hasNext()) {
            try {
                arrayList.add((zzaob) cls.cast(((zzaoi) it.next()).zza()));
            } catch (ServiceConfigurationError e3) {
                Logger.getLogger(zzanu.class.getName()).logp(Level.SEVERE, "com.google.protobuf.GeneratedExtensionRegistryLoader", "load", "Unable to load ".concat(cls.getSimpleName()), (Throwable) e3);
            }
        }
        if (arrayList.size() == 1) {
            return (zzaob) arrayList.get(0);
        }
        if (arrayList.size() == 0) {
            return null;
        }
        try {
            return (zzaob) cls.getMethod("combine", Collection.class).invoke(null, arrayList);
        } catch (ReflectiveOperationException e4) {
            kotlinx.io.a.v(e4);
            return null;
        }
    }

    public abstract zzaob zza();
}
