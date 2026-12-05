package kotlinx.coroutines.internal;

import android.os.Looper;
import java.util.Arrays;
import java.util.Iterator;
import java.util.ServiceConfigurationError;

/* JADX INFO: loaded from: classes3.dex */
public abstract class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final kotlinx.coroutines.android.d f88127a;

    static {
        String property;
        int i2 = t.f88135a;
        Object next = null;
        try {
            property = System.getProperty("kotlinx.coroutines.fast.service.loader");
        } catch (SecurityException unused) {
            property = null;
        }
        if (property != null) {
            Boolean.parseBoolean(property);
        }
        try {
            Iterator it = kotlin.sequences.s.o(kotlin.sequences.q.b(Arrays.asList(new kotlinx.coroutines.android.a()).iterator())).iterator();
            if (it.hasNext()) {
                next = it.next();
                if (it.hasNext()) {
                    ((kotlinx.coroutines.android.a) next).getClass();
                    do {
                        ((kotlinx.coroutines.android.a) it.next()).getClass();
                    } while (it.hasNext());
                }
            }
            if (((kotlinx.coroutines.android.a) next) == null) {
                defpackage.e.f("Module with the Main dispatcher is missing. Add dependency providing the Main dispatcher, e.g. 'kotlinx-coroutines-android' and ensure it has the same version as 'kotlinx-coroutines-core'");
                return;
            }
            Looper mainLooper = Looper.getMainLooper();
            if (mainLooper != null) {
                f88127a = new kotlinx.coroutines.android.d(kotlinx.coroutines.android.e.a(mainLooper));
            } else {
                defpackage.e.f("The main looper is not available");
            }
        } catch (Throwable th) {
            throw new ServiceConfigurationError(th.getMessage(), th);
        }
    }
}
